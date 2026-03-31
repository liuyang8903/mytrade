package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zx3 extends jr3 implements i04 {
    zx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // defpackage.i04
    public final String c() {
        Parcel g = g(1, e());
        String readString = g.readString();
        g.recycle();
        return readString;
    }

    @Override // defpackage.i04
    public final boolean r(boolean z) {
        Parcel e = e();
        ax3.a(e, true);
        Parcel g = g(2, e);
        boolean b = ax3.b(g);
        g.recycle();
        return b;
    }
}
