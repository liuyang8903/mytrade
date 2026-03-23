package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gh3 extends ag3 implements hh3 {
    public gh3() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // defpackage.ag3
    protected final boolean e(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) bg3.a(parcel, Bundle.CREATOR);
        bg3.c(parcel);
        a(bundle);
        parcel2.writeNoException();
        return true;
    }
}
