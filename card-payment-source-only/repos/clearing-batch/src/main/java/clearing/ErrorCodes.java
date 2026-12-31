package clearing;

/** エラーコード（架空）。 */
public final class ErrorCodes {
    /** 売上確定に失敗しました。確定の対象の売上が、処理の途中で変わったときに出す。 */
    public static final String E5103 = "E-5103";
    /** 上限額を超えた売上があります。上限額のチェックで外した売上があるときに出す。 */
    public static final String E5210 = "E-5210";
    /** 加盟店マスタを読めません。 */
    public static final String E4120 = "E-4120";

    private ErrorCodes() {}
}
