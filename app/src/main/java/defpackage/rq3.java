package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rq3 extends dp3 implements IInterface {
    rq3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void V(qq3 qq3Var, GoogleSignInOptions googleSignInOptions) {
        Parcel e = e();
        xp3.c(e, qq3Var);
        xp3.b(e, googleSignInOptions);
        g(103, e);
    }

    public final void h(qq3 qq3Var, GoogleSignInOptions googleSignInOptions) {
        Parcel e = e();
        xp3.c(e, qq3Var);
        xp3.b(e, googleSignInOptions);
        g(102, e);
    }
}
