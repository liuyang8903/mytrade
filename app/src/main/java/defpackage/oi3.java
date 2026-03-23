package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class oi3 extends ni3 {
    final /* synthetic */ Bundle q;
    final /* synthetic */ Activity r;
    final /* synthetic */ ej3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    oi3(ej3 ej3Var, Bundle bundle, Activity activity) {
        super(ej3Var.m, true);
        this.s = ej3Var;
        this.q = bundle;
        this.r = activity;
    }

    @Override // defpackage.ni3
    final void a() {
        Bundle bundle;
        eh3 eh3Var;
        if (this.q != null) {
            bundle = new Bundle();
            if (this.q.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.q.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        eh3Var = this.s.m.i;
        ((eh3) kw1.l(eh3Var)).onActivityCreated(rp1.V(this.r), bundle, this.n);
    }
}
