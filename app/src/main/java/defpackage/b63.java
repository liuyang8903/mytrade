package defpackage;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b63 extends u83 {
    private final e8 r;
    private final vt0 s;

    b63(n61 n61Var, vt0 vt0Var, a aVar) {
        super(n61Var, aVar);
        this.r = new e8();
        this.s = vt0Var;
        this.m.g("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, vt0 vt0Var, c6 c6Var) {
        n61 d = l61.d(activity);
        b63 b63Var = (b63) d.l("ConnectionlessLifecycleHelper", b63.class);
        if (b63Var == null) {
            b63Var = new b63(d, vt0Var, a.m());
        }
        kw1.m(c6Var, "ApiKey cannot be null");
        b63Var.r.add(c6Var);
        vt0Var.b(b63Var);
    }

    private final void v() {
        if (this.r.isEmpty()) {
            return;
        }
        this.s.b(this);
    }

    @Override // defpackage.l61
    public final void h() {
        super.h();
        v();
    }

    @Override // defpackage.u83, defpackage.l61
    public final void j() {
        super.j();
        v();
    }

    @Override // defpackage.u83, defpackage.l61
    public final void k() {
        super.k();
        this.s.c(this);
    }

    @Override // defpackage.u83
    protected final void m(ConnectionResult connectionResult, int i) {
        this.s.D(connectionResult, i);
    }

    @Override // defpackage.u83
    protected final void n() {
        this.s.E();
    }

    final e8 t() {
        return this.r;
    }
}
