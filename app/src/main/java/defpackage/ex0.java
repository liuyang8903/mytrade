package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ex0 extends IInterface {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a extends n53 implements ex0 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ex0$a$a, reason: collision with other inner class name */
        public static class C0095a extends m53 implements ex0 {
            C0095a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // defpackage.ex0
            public final Bundle B(Bundle bundle) {
                Parcel e = e();
                o53.b(e, bundle);
                Parcel g = g(e);
                Bundle bundle2 = (Bundle) o53.a(g, Bundle.CREATOR);
                g.recycle();
                return bundle2;
            }
        }

        public static ex0 e(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return queryLocalInterface instanceof ex0 ? (ex0) queryLocalInterface : new C0095a(iBinder);
        }
    }

    Bundle B(Bundle bundle);
}
