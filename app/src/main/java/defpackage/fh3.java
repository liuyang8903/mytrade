package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fh3 extends zf3 implements hh3 {
    fh3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // defpackage.hh3
    public final void a(Bundle bundle) {
        Parcel e = e();
        bg3.e(e, bundle);
        h(1, e);
    }
}
