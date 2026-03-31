package defpackage;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mq3 {
    private static mq3 d;
    final du2 a;
    GoogleSignInAccount b;
    GoogleSignInOptions c;

    private mq3(Context context) {
        du2 b = du2.b(context);
        this.a = b;
        this.b = b.c();
        this.c = b.d();
    }

    public static synchronized mq3 a(Context context) {
        mq3 d2;
        synchronized (mq3.class) {
            d2 = d(context.getApplicationContext());
        }
        return d2;
    }

    private static synchronized mq3 d(Context context) {
        synchronized (mq3.class) {
            mq3 mq3Var = d;
            if (mq3Var != null) {
                return mq3Var;
            }
            mq3 mq3Var2 = new mq3(context);
            d = mq3Var2;
            return mq3Var2;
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
