package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vh3 extends fb3 implements ek3 {
    vh3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // defpackage.ek3
    public final String c() {
        Parcel g = g(1, e());
        String readString = g.readString();
        g.recycle();
        return readString;
    }

    @Override // defpackage.ek3
    public final boolean r(boolean z) {
        Parcel e = e();
        wg3.a(e, true);
        Parcel g = g(2, e);
        boolean b = wg3.b(g);
        g.recycle();
        return b;
    }
}
