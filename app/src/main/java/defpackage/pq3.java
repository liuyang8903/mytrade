package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pq3 extends hp3 implements qq3 {
    public pq3() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.hp3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) xp3.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) xp3.a(parcel, Status.CREATOR);
                xp3.d(parcel);
                x(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) xp3.a(parcel, Status.CREATOR);
                xp3.d(parcel);
                M(status2);
                break;
            case 103:
                Status status3 = (Status) xp3.a(parcel, Status.CREATOR);
                xp3.d(parcel);
                P(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
