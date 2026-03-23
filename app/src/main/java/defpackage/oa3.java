package defpackage;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.a;
import com.google.android.gms.auth.api.signin.b;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oa3 extends ja3 {
    private final Context e;

    public oa3(Context context) {
        this.e = context;
    }

    private final void g() {
        if (cu2.a(this.e, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 41);
        sb.append("Calling UID ");
        sb.append(callingUid);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }

    @Override // defpackage.ka3
    public final void k() {
        g();
        Context context = this.e;
        ki2 b = ki2.b(context);
        GoogleSignInAccount c = b.c();
        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.x;
        if (c != null) {
            googleSignInOptions = b.d();
        }
        b a = a.a(context, googleSignInOptions);
        if (c != null) {
            a.r();
        } else {
            a.s();
        }
    }

    @Override // defpackage.ka3
    public final void v() {
        g();
        ia3.a(this.e).b();
    }
}
