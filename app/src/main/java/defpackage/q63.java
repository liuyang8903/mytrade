package defpackage;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import defpackage.u5;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class q63 implements Runnable {
    final /* synthetic */ ConnectionResult m;
    final /* synthetic */ r63 n;

    q63(r63 r63Var, ConnectionResult connectionResult) {
        this.n = r63Var;
        this.m = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        c6 c6Var;
        u5.f fVar;
        u5.f fVar2;
        u5.f fVar3;
        u5.f fVar4;
        r63 r63Var = this.n;
        map = r63Var.f.j;
        c6Var = r63Var.b;
        n63 n63Var = (n63) map.get(c6Var);
        if (n63Var == null) {
            return;
        }
        if (!this.m.i0()) {
            n63Var.H(this.m, null);
            return;
        }
        this.n.e = true;
        fVar = this.n.a;
        if (fVar.n()) {
            this.n.i();
            return;
        }
        try {
            r63 r63Var2 = this.n;
            fVar3 = r63Var2.a;
            fVar4 = r63Var2.a;
            fVar3.b(null, fVar4.a());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            fVar2 = this.n.a;
            fVar2.d("Failed to get service from broker.");
            n63Var.H(new ConnectionResult(10), null);
        }
    }
}
