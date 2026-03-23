package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yx3 extends we3 implements jb3 {
    public yx3() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static jb3 g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return queryLocalInterface instanceof jb3 ? (jb3) queryLocalInterface : new tx3(iBinder);
    }

    @Override // defpackage.we3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ix0 d = d();
            parcel2.writeNoException();
            yg3.d(parcel2, d);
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
