package auth;

/** 承認（架空）。 */
public class AuthorizationService {

    private final ContactlessCheck contactlessCheck;
    private final AuthorizationStore store;

    public AuthorizationService(ContactlessCheck contactlessCheck, AuthorizationStore store) {
        this.contactlessCheck = contactlessCheck;
        this.store = store;
    }

    public AuthResult authorize(AuthRequest req) {
        ContactlessCheck.Result r = contactlessCheck.check(req);
        if (r == ContactlessCheck.Result.PIN_REQUIRED) {
            // 上限額を超えたタッチ決済は、暗証番号を入れてやり直してもらう
            return AuthResult.pinRequired();
        }
        // pinless は、暗証番号なしで承認したか。夜の売上確定（clearing-batch）が読む
        boolean pinless = req.isContactless() && !req.hasPin();
        store.save(req.getId(), req.getAmount(), pinless, "APPROVED");
        return AuthResult.approved(req.getId());
    }
}
