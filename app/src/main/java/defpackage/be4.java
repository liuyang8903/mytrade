package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class be4 extends av3 implements nr3 {
    public be4() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static nr3 g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return queryLocalInterface instanceof nr3 ? (nr3) queryLocalInterface : new wd4(iBinder);
    }

    @Override // defpackage.av3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            u11 d = d();
            parcel2.writeNoException();
            cx3.d(parcel2, d);
        } else {
            if (i != 2) {
                return false;
            }
            int c = c();
            parcel2.writeNoException();
            parcel2.writeInt(c);
        }
        return true;
    }
}
