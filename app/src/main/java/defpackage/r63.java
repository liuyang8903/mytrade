package defpackage;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.e;
import defpackage.u5;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class r63 implements b.c, f73 {
    private final u5.f a;
    private final c6 b;
    private e c = null;
    private Set d = null;
    private boolean e = false;
    final /* synthetic */ vt0 f;

    public r63(vt0 vt0Var, u5.f fVar, c6 c6Var) {
        this.f = vt0Var;
        this.a = fVar;
        this.b = c6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        e eVar;
        if (!this.e || (eVar = this.c) == null) {
            return;
        }
        this.a.b(eVar, this.d);
    }

    @Override // com.google.android.gms.common.internal.b.c
    public final void a(ConnectionResult connectionResult) {
        this.f.n.post(new q63(this, connectionResult));
    }

    @Override // defpackage.f73
    public final void b(ConnectionResult connectionResult) {
        Map map;
        map = this.f.j;
        n63 n63Var = (n63) map.get(this.b);
        if (n63Var != null) {
            n63Var.I(connectionResult);
        }
    }

    @Override // defpackage.f73
    public final void c(e eVar, Set set) {
        if (eVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new ConnectionResult(4));
        } else {
            this.c = eVar;
            this.d = set;
            i();
        }
    }

    @Override // defpackage.f73
    public final void d(int i) {
        Map map;
        boolean z;
        map = this.f.j;
        n63 n63Var = (n63) map.get(this.b);
        if (n63Var != null) {
            z = n63Var.m;
            if (z) {
                n63Var.I(new ConnectionResult(17));
            } else {
                n63Var.e(i);
            }
        }
    }
}
