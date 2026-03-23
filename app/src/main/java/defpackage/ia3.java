package defpackage;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ia3 {
    private static ia3 d;
    final ki2 a;
    GoogleSignInAccount b;
    GoogleSignInOptions c;

    private ia3(Context context) {
        ki2 b = ki2.b(context);
        this.a = b;
        this.b = b.c();
        this.c = b.d();
    }

    public static synchronized ia3 a(Context context) {
        ia3 d2;
        synchronized (ia3.class) {
            d2 = d(context.getApplicationContext());
        }
        return d2;
    }

    private static synchronized ia3 d(Context context) {
        synchronized (ia3.class) {
            ia3 ia3Var = d;
            if (ia3Var != null) {
                return ia3Var;
            }
            ia3 ia3Var2 = new ia3(context);
            d = ia3Var2;
            return ia3Var2;
        }
    }

    public final synchronized void b() {
        this.a.a();
        this.b = null;
        this.c = null;
    }

    public final synchronized void c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.a.f(googleSignInAccount, googleSignInOptions);
        this.b = googleSignInAccount;
        this.c = googleSignInOptions;
    }
}
