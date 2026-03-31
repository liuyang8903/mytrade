package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface u11 extends IInterface {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a extends av3 implements u11 {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static u11 g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof u11 ? (u11) queryLocalInterface : new wu3(iBinder);
        }
    }
}
