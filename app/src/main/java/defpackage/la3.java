package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class la3 extends d93 implements ma3 {
    public la3() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.d93
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case o22.T0 /* 101 */:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) t93.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) t93.a(parcel, Status.CREATOR);
                t93.d(parcel);
                x(googleSignInAccount, status);
                break;
            case o22.U0 /* 102 */:
                Status status2 = (Status) t93.a(parcel, Status.CREATOR);
                t93.d(parcel);
                M(status2);
                break;
            case o22.V0 /* 103 */:
                Status status3 = (Status) t93.a(parcel, Status.CREATOR);
                t93.d(parcel);
                P(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
