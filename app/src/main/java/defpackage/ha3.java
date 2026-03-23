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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ha3 {
    private static final f91 a = new f91("GoogleSignInCommon", new String[0]);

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

    public static pt1 d(ut0 ut0Var, Context context, boolean z) {
        a.a("Signing out", new Object[0]);
        g(context);
        return z ? rt1.b(Status.r, ut0Var) : ut0Var.a(new ca3(ut0Var));
    }

    public static pt1 e(ut0 ut0Var, Context context, boolean z) {
        a.a("Revoking access", new Object[0]);
        String e = ki2.b(context).e();
        g(context);
        return z ? c93.a(e) : ut0Var.a(new fa3(ut0Var));
    }

    public static gu0 f(Intent intent) {
        if (intent == null) {
            return new gu0(null, Status.t);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new gu0(googleSignInAccount, Status.r);
        }
        if (status == null) {
            status = Status.t;
        }
        return new gu0(null, status);
    }

    private static void g(Context context) {
        ia3.a(context).b();
        Iterator it = ut0.b().iterator();
        while (it.hasNext()) {
            ((ut0) it.next()).e();
        }
        vt0.a();
    }
}
