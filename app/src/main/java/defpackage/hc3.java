package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class hc3 extends we3 implements kc3 {
    public static kc3 g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return queryLocalInterface instanceof kc3 ? (kc3) queryLocalInterface : new dc3(iBinder);
    }
}
