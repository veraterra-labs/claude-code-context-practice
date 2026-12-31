package auth;

/**
 * タッチ決済で、暗証番号の入力を省いてよいかを決める（架空）。
 *
 * 用語：
 *   contactless … タッチ決済（カードや端末をかざす支払い）
 *   pinless     … 暗証番号なしの決済
 *
 * 設計書「承認_タッチ決済」シート「2. 上限額」に対応する。
 */
public class ContactlessCheck {

    /** 判定の結果。 */
    public enum Result {
        /** 暗証番号なしで承認してよい。 */
        PINLESS_OK,
        /** 暗証番号の入力を求める。 */
        PIN_REQUIRED,
        /** タッチ決済ではない（この判定の対象外）。 */
        NOT_CONTACTLESS
    }

    private final Settings settings;

    public ContactlessCheck(Settings settings) {
        this.settings = settings;
    }

    /**
     * 判定する。
     *
     * @param req 承認の依頼
     * @return 判定の結果
     */
    public Result check(AuthRequest req) {
        if (!req.isContactless()) {
            return Result.NOT_CONTACTLESS;
        }
        if (req.hasPin()) {
            // 暗証番号が入っていれば、上限額は見ない
            return Result.PINLESS_OK;
        }

        // 上限額は設定値で持つ（application.yml）。
        // 変えるときは、設定値だけを変えればよい作りにしてある。
        // ※ 夜の売上確定（clearing-batch）の側は、この設定値を読んでいない。
        long limit = settings.getLong("contactless.limit");
        boolean pinless = req.getAmount() <= limit;
        return pinless ? Result.PINLESS_OK : Result.PIN_REQUIRED;
    }
}
