package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ky0 implements xe2 {
    private final Status m;
    private final GoogleSignInAccount n;

    public ky0(GoogleSignInAccount googleSignInAccount, Status status) {
        this.n = googleSignInAccount;
        this.m = status;
    }

    public GoogleSignInAccount a() {
        return this.n;
    }

    @Override // defpackage.xe2
    public Status c0() {
        return this.m;
    }
}
