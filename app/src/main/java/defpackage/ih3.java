package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ih3 extends zf3 implements jh3 {
    ih3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // defpackage.jh3
    public final int d() {
        Parcel g = g(2, e());
        int readInt = g.readInt();
        g.recycle();
        return readInt;
    }

    @Override // defpackage.jh3
    public final void i(String str, String str2, Bundle bundle, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.e(e, bundle);
        e.writeLong(j);
        h(1, e);
    }
}
