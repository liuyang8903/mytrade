package defpackage;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fm3 extends yo3 {
    private final b8 r;
    private final zx0 s;

    fm3(mb1 mb1Var, zx0 zx0Var, a aVar) {
        super(mb1Var, aVar);
        this.r = new b8();
        this.s = zx0Var;
        this.m.g("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, zx0 zx0Var, d6 d6Var) {
        mb1 d = kb1.d(activity);
        fm3 fm3Var = (fm3) d.l("ConnectionlessLifecycleHelper", fm3.class);
        if (fm3Var == null) {
            fm3Var = new fm3(d, zx0Var, a.m());
        }
        x42.m(d6Var, "ApiKey cannot be null");
        fm3Var.r.add(d6Var);
        zx0Var.b(fm3Var);
    }

    private final void v() {
        if (this.r.isEmpty()) {
            return;
        }
        this.s.b(this);
    }

    @Override // defpackage.kb1
    public final void h() {
        super.h();
        v();
    }

    @Override // defpackage.yo3, defpackage.kb1
    public final void j() {
        super.j();
        v();
    }

    @Override // defpackage.yo3, defpackage.kb1
    public final void k() {
        super.k();
        this.s.c(this);
    }

    @Override // defpackage.yo3
    protected final void m(ConnectionResult connectionResult, int i) {
        this.s.D(connectionResult, i);
    }

    @Override // defpackage.yo3
    protected final void n() {
        this.s.E();
    }

    final b8 t() {
        return this.r;
    }
}
