package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class na3 extends z83 implements IInterface {
    na3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void V(ma3 ma3Var, GoogleSignInOptions googleSignInOptions) {
        Parcel e = e();
        t93.c(e, ma3Var);
        t93.b(e, googleSignInOptions);
        g(o22.V0, e);
    }

    public final void h(ma3 ma3Var, GoogleSignInOptions googleSignInOptions) {
        Parcel e = e();
        t93.c(e, ma3Var);
        t93.b(e, googleSignInOptions);
        g(o22.U0, e);
    }
}
