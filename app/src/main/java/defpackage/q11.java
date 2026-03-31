package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface q11 extends IInterface {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a extends rl3 implements q11 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: q11$a$a, reason: collision with other inner class name */
        public static class C0166a extends ql3 implements q11 {
            C0166a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // defpackage.q11
            public final Bundle B(Bundle bundle) {
                Parcel e = e();
                sl3.b(e, bundle);
                Parcel g = g(e);
                Bundle bundle2 = (Bundle) sl3.a(g, Bundle.CREATOR);
                g.recycle();
                return bundle2;
            }
        }

        public static q11 e(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return queryLocalInterface instanceof q11 ? (q11) queryLocalInterface : new C0166a(iBinder);
        }
    }

    Bundle B(Bundle bundle);
}
