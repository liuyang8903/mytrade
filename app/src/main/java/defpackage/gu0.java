package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gu0 implements c52 {
    private final Status m;
    private final GoogleSignInAccount n;

    public gu0(GoogleSignInAccount googleSignInAccount, Status status) {
        this.n = googleSignInAccount;
        this.m = status;
    }

    @Override // defpackage.c52
    public Status W() {
        return this.m;
    }

    public GoogleSignInAccount a() {
        return this.n;
    }
}
