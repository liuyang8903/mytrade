package defpackage;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.e;
import defpackage.v5;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vm3 implements b.c, jn3 {
    private final v5.f a;
    private final d6 b;
    private e c = null;
    private Set d = null;
    private boolean e = false;
    final /* synthetic */ zx0 f;

    public vm3(zx0 zx0Var, v5.f fVar, d6 d6Var) {
        this.f = zx0Var;
        this.a = fVar;
        this.b = d6Var;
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
        this.f.n.post(new um3(this, connectionResult));
    }

    @Override // defpackage.jn3
    public final void b(ConnectionResult connectionResult) {
        Map map;
        map = this.f.j;
        rm3 rm3Var = (rm3) map.get(this.b);
        if (rm3Var != null) {
            rm3Var.I(connectionResult);
        }
    }

    @Override // defpackage.jn3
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

    @Override // defpackage.jn3
    public final void d(int i) {
        Map map;
        boolean z;
        map = this.f.j;
        rm3 rm3Var = (rm3) map.get(this.b);
        if (rm3Var != null) {
            z = rm3Var.m;
            if (z) {
                rm3Var.I(new ConnectionResult(17));
            } else {
                rm3Var.e(i);
            }
        }
    }
}
