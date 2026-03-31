package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lq3 {
    private static final he1 a = new he1("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static Intent b(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getFallbackSignInIntent()", new Object[0]);
        Intent a2 = a(context, googleSignInOptions);
        a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return a2;
    }

    public static Intent c(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = a(context, googleSignInOptions);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public static x12 d(yx0 yx0Var, Context context, boolean z) {
        a.a("Signing out", new Object[0]);
        g(context);
        return z ? z12.b(Status.r, yx0Var) : yx0Var.a(new gq3(yx0Var));
    }

    public static x12 e(yx0 yx0Var, Context context, boolean z) {
        a.a("Revoking access", new Object[0]);
        String e = du2.b(context).e();
        g(context);
        return z ? gp3.a(e) : yx0Var.a(new jq3(yx0Var));
    }

    public static ky0 f(Intent intent) {
        if (intent == null) {
            return new ky0(null, Status.t);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new ky0(googleSignInAccount, Status.r);
        }
        if (status == null) {
            status = Status.t;
        }
        return new ky0(null, status);
    }

    private static void g(Context context) {
        mq3.a(context).b();
        Iterator it = yx0.b().iterator();
        while (it.hasNext()) {
            ((yx0) it.next()).e();
        }
        zx0.a();
    }
}
