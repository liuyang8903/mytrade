package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kx3 extends ew3 implements lx3 {
    public kx3() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // defpackage.ew3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) fw3.a(parcel, Bundle.CREATOR);
        fw3.c(parcel);
        a(bundle);
        parcel2.writeNoException();
        return true;
    }
}
