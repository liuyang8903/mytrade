package defpackage;

import defpackage.rk;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class x50 extends xh {
    private final int y;
    private final th z;

    public x50(int i, th thVar, nv0 nv0Var) {
        super(i, nv0Var);
        this.y = i;
        this.z = thVar;
        if (thVar == th.m) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kd2.b(xh.class).b() + " instead").toString());
        }
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
    }

    static /* synthetic */ Object p1(x50 x50Var, Object obj, s80 s80Var) {
        p73 c;
        Object r1 = x50Var.r1(obj, true);
        if (!(r1 instanceof rk.a)) {
            return b83.a;
        }
        rk.e(r1);
        nv0 nv0Var = x50Var.n;
        if (nv0Var == null || (c = az1.c(nv0Var, obj, null, 2, null)) == null) {
            throw x50Var.k0();
        }
        nm0.a(c, x50Var.k0());
        throw c;
    }

    private final Object q1(Object obj, boolean z) {
        nv0 nv0Var;
        p73 c;
        Object r = super.r(obj);
        if (rk.i(r) || rk.h(r)) {
            return r;
        }
        if (!z || (nv0Var = this.n) == null || (c = az1.c(nv0Var, obj, null, 2, null)) == null) {
            return rk.b.c(b83.a);
        }
        throw c;
    }

    private final Object r1(Object obj, boolean z) {
        return this.z == th.o ? q1(obj, z) : f1(obj);
    }

    @Override // defpackage.xh, defpackage.jm2
    public Object g(Object obj, s80 s80Var) {
        return p1(this, obj, s80Var);
    }

    @Override // defpackage.xh, defpackage.jm2
    public Object r(Object obj) {
        return r1(obj, false);
    }

    @Override // defpackage.xh
    protected boolean y0() {
        return this.z == th.n;
    }
}
