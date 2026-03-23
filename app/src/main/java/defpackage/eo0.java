package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class eo0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ vn0 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(vn0 vn0Var, n70 n70Var) {
            super(2, n70Var);
            this.r = vn0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new a(this.r, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                vn0 vn0Var = this.r;
                this.q = 1;
                if (bo0.g(vn0Var, this) == c) {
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

    public static final Object a(vn0 vn0Var, n70 n70Var) {
        Object b = vn0Var.b(go1.m, n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    public static final Object b(vn0 vn0Var, zr0 zr0Var, n70 n70Var) {
        Object g = bo0.g(fo0.b(bo0.y(vn0Var, zr0Var), 0, null, 2, null), n70Var);
        return g == w11.c() ? g : qu2.a;
    }

    public static final Object c(wn0 wn0Var, vn0 vn0Var, n70 n70Var) {
        bo0.o(wn0Var);
        Object b = vn0Var.b(wn0Var, n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    public static final t21 d(vn0 vn0Var, l80 l80Var) {
        t21 b;
        b = oh.b(l80Var, null, null, new a(vn0Var, null), 3, null);
        return b;
    }
}
