package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ls3 extends av3 implements os3 {
    public static os3 g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return queryLocalInterface instanceof os3 ? (os3) queryLocalInterface : new hs3(iBinder);
    }
}
