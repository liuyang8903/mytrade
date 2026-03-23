package defpackage;

import defpackage.ps1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class di1 {
    private final l80 a;
    private final xs1 b;
    private final di c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;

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
            return di1.this.new a(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                di1.this.d();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements bs0 {
        int q;

        b(n70 n70Var) {
            super(3, n70Var);
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Throwable th, n70 n70Var) {
            return di1.this.new b(n70Var).x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                di1.this.d();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements jr0 {
        c() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ps1.b b() {
            return di1.this.c.f();
        }
    }

    public di1(l80 l80Var, xs1 xs1Var, q2 q2Var) {
        v11.e(l80Var, "scope");
        v11.e(xs1Var, "parent");
        this.a = l80Var;
        this.b = xs1Var;
        this.c = new di(xs1Var.b(), l80Var);
    }

    public final xs1 b() {
        return new xs1(bo0.B(bo0.D(this.c.g(), new a(null)), new b(null)), this.b.d(), this.b.c(), new c());
    }

    public final Object c(n70 n70Var) {
        this.c.e();
        return qu2.a;
    }

    public final q2 d() {
        return null;
    }
}
