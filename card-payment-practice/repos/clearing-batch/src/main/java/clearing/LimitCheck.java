package clearing;

import java.util.ArrayList;
import java.util.List;

/**
 * 売上確定の前のチェック（架空）。
 *
 * 暗証番号なし（pinless）の売上が、タッチ決済の上限額を超えていないかを見る。
 * 超えているものは、承認の側をすり抜けた不正な売上とみなして、確定から外す。
 * 1 件でも外したら、呼び出し元（ClearingJob）が E-5210 で確定を止める。
 */
public class LimitCheck {

    /** チェックの結果。 */
    public static class Outcome {
        public final List<Sale> valid = new ArrayList<>();
        public final List<Sale> rejected = new ArrayList<>();
    }

    /**
     * 売上を、確定してよいものと、外すものに分ける。
     *
     * @param sales 確定の対象の売上
     * @return 分けた結果
     */
    public Outcome check(List<Sale> sales) {
        Outcome out = new Outcome();
        for (Sale sale : sales) {
            long amount = sale.getAmount();
            if (sale.isPinless() && amount > 10000) {
                out.rejected.add(sale);
                continue;
            }
            out.valid.add(sale);
        }
        return out;
    }
}
