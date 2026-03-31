package defpackage;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import defpackage.v5;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class um3 implements Runnable {
    final /* synthetic */ ConnectionResult m;
    final /* synthetic */ vm3 n;

    um3(vm3 vm3Var, ConnectionResult connectionResult) {
        this.n = vm3Var;
        this.m = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        d6 d6Var;
        v5.f fVar;
        v5.f fVar2;
        v5.f fVar3;
        v5.f fVar4;
        vm3 vm3Var = this.n;
        map = vm3Var.f.j;
        d6Var = vm3Var.b;
        rm3 rm3Var = (rm3) map.get(d6Var);
        if (rm3Var == null) {
            return;
        }
        if (!this.m.q0()) {
            rm3Var.H(this.m, null);
            return;
        }
        this.n.e = true;
        fVar = this.n.a;
        if (fVar.n()) {
            this.n.i();
            return;
        }
        try {
            vm3 vm3Var2 = this.n;
            fVar3 = vm3Var2.a;
            fVar4 = vm3Var2.a;
            fVar3.b(null, fVar4.a());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            fVar2 = this.n.a;
            fVar2.d("Failed to get service from broker.");
            rm3Var.H(new ConnectionResult(10), null);
        }
    }
}
