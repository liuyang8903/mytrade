package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class cg3 extends zf3 implements eg3 {
    cg3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // defpackage.eg3
    public final Bundle a(Bundle bundle) {
        Parcel e = e();
        bg3.e(e, bundle);
        Parcel g = g(1, e);
        Bundle bundle2 = (Bundle) bg3.a(g, Bundle.CREATOR);
        g.recycle();
        return bundle2;
    }
}
