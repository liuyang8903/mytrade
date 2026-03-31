package defpackage;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rn3 extends im3 implements wn3 {
    public rn3() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.im3
    protected final boolean V(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 3:
                bn3.b(parcel);
                break;
            case 4:
                bn3.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                bn3.b(parcel);
                break;
            case 7:
                bn3.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) bn3.a(parcel, zak.CREATOR);
                bn3.b(parcel);
                w(zakVar);
                break;
            case 9:
                bn3.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
