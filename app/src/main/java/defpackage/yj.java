package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yj extends pj {
    private final Iterable p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ vn0 r;
        final /* synthetic */ tb2 s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(vn0 vn0Var, tb2 tb2Var, n70 n70Var) {
            super(2, n70Var);
            this.r = vn0Var;
            this.s = tb2Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new a(this.r, this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                vn0 vn0Var = this.r;
                tb2 tb2Var = this.s;
                this.q = 1;
                if (vn0Var.b(tb2Var, this) == c) {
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

    public /* synthetic */ yj(Iterable iterable, z70 z70Var, int i, jh jhVar, int i2, sa0 sa0Var) {
        this(iterable, (i2 & 2) != 0 ? sh0.m : z70Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? jh.SUSPEND : jhVar);
    }

    @Override // defpackage.pj
    protected Object g(px1 px1Var, n70 n70Var) {
        tb2 tb2Var = new tb2(px1Var);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            oh.b(px1Var, null, null, new a((vn0) it.next(), tb2Var, null), 3, null);
        }
        return qu2.a;
    }

    @Override // defpackage.pj
    protected pj h(z70 z70Var, int i, jh jhVar) {
        return new yj(this.p, z70Var, i, jhVar);
    }

    @Override // defpackage.pj
    public k32 o(l80 l80Var) {
        return nx1.c(l80Var, this.m, this.n, k());
    }

    public yj(Iterable iterable, z70 z70Var, int i, jh jhVar) {
        super(z70Var, i, jhVar);
        this.p = iterable;
    }
}
