package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.j3;
import com.google.android.gms.measurement.internal.n4;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x04 {
    private final w04 a;

    public x04(w04 w04Var) {
        x42.l(w04Var);
        this.a = w04Var;
    }

    public final void a(Context context, Intent intent) {
        n4 H = n4.H(context, null, null);
        j3 b = H.b();
        if (intent == null) {
            b.w().a("Receiver called with null intent");
            return;
        }
        H.d();
        String action = intent.getAction();
        b.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                b.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            b.v().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }
}
