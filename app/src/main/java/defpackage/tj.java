package defpackage;

import defpackage.q70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class tj extends pj {
    protected final vn0 p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        /* synthetic */ Object r;

        a(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((a) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = tj.this.new a(n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wn0 wn0Var = (wn0) this.r;
                tj tjVar = tj.this;
                this.q = 1;
                if (tjVar.s(wn0Var, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public tj(vn0 vn0Var, z70 z70Var, int i, jh jhVar) {
        super(z70Var, i, jhVar);
        this.p = vn0Var;
    }

    static /* synthetic */ Object p(tj tjVar, wn0 wn0Var, n70 n70Var) {
        if (tjVar.n == -3) {
            z70 e = n70Var.e();
            z70 d = a80.d(e, tjVar.m);
            if (v11.a(d, e)) {
                Object s = tjVar.s(wn0Var, n70Var);
                return s == w11.c() ? s : qu2.a;
            }
            q70.b bVar = q70.b;
            if (v11.a(d.b(bVar), e.b(bVar))) {
                Object r = tjVar.r(wn0Var, d, n70Var);
                return r == w11.c() ? r : qu2.a;
            }
        }
        Object b = super.b(wn0Var, n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    static /* synthetic */ Object q(tj tjVar, px1 px1Var, n70 n70Var) {
        Object s = tjVar.s(new tb2(px1Var), n70Var);
        return s == w11.c() ? s : qu2.a;
    }

    private final Object r(wn0 wn0Var, z70 z70Var, n70 n70Var) {
        wn0 d;
        d = sj.d(wn0Var, n70Var.e());
        Object c = sj.c(z70Var, d, null, new a(null), n70Var, 4, null);
        return c == w11.c() ? c : qu2.a;
    }

    @Override // defpackage.pj, defpackage.vn0
    public Object b(wn0 wn0Var, n70 n70Var) {
        return p(this, wn0Var, n70Var);
    }

    @Override // defpackage.pj
    protected Object g(px1 px1Var, n70 n70Var) {
        return q(this, px1Var, n70Var);
    }

    protected abstract Object s(wn0 wn0Var, n70 n70Var);

    @Override // defpackage.pj
    public String toString() {
        return this.p + " -> " + super.toString();
    }
}
