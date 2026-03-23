package defpackage;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n73 extends e63 implements s73 {
    public n73() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.e63
    protected final boolean V(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 3:
                x63.b(parcel);
                break;
            case 4:
                x63.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                x63.b(parcel);
                break;
            case 7:
                x63.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) x63.a(parcel, zak.CREATOR);
                x63.b(parcel);
                w(zakVar);
                break;
            case 9:
                x63.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
