package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class sy3 extends ry3 {
    final /* synthetic */ Bundle q;
    final /* synthetic */ Activity r;
    final /* synthetic */ iz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    sy3(iz3 iz3Var, Bundle bundle, Activity activity) {
        super(iz3Var.m, true);
        this.s = iz3Var;
        this.q = bundle;
        this.r = activity;
    }

    @Override // defpackage.ry3
    final void a() {
        Bundle bundle;
        ix3 ix3Var;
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
        ix3Var = this.s.m.i;
        ((ix3) x42.l(ix3Var)).onActivityCreated(qx1.V(this.r), bundle, this.n);
    }
}
