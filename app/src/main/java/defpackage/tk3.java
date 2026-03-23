package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.j3;
import com.google.android.gms.measurement.internal.n4;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tk3 {
    private final sk3 a;

    public tk3(sk3 sk3Var) {
        kw1.l(sk3Var);
        this.a = sk3Var;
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
