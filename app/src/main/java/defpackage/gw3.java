package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gw3 extends dw3 implements iw3 {
    gw3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // defpackage.iw3
    public final Bundle a(Bundle bundle) {
        Parcel e = e();
        fw3.e(e, bundle);
        Parcel g = g(1, e);
        Bundle bundle2 = (Bundle) fw3.a(g, Bundle.CREATOR);
        g.recycle();
        return bundle2;
    }
}
