package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mx3 extends dw3 implements nx3 {
    mx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // defpackage.nx3
    public final int d() {
        Parcel g = g(2, e());
        int readInt = g.readInt();
        g.recycle();
        return readInt;
    }

    @Override // defpackage.nx3
    public final void i(String str, String str2, Bundle bundle, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.e(e, bundle);
        e.writeLong(j);
        h(1, e);
    }
}
