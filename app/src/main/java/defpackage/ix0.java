package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ix0 extends IInterface {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a extends we3 implements ix0 {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static ix0 g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof ix0 ? (ix0) queryLocalInterface : new se3(iBinder);
        }
    }
}
