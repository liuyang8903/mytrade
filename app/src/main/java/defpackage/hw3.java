package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hw3 extends ew3 implements iw3 {
    public static iw3 g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return queryLocalInterface instanceof iw3 ? (iw3) queryLocalInterface : new gw3(iBinder);
    }
}
