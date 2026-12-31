package auth;

/** 承認の取消（架空）。 */
public class CancelService {

    private final AuthorizationStore store;

    public CancelService(AuthorizationStore store) {
        this.store = store;
    }

    /**
     * 承認を取り消す。状態を APPROVED から CANCELLED に書き換える。
     * 夜の売上確定（clearing-batch）が動いている間も受け付ける。
     */
    public void cancel(String authId) {
        store.updateStatus(authId, "CANCELLED");
    }
}
