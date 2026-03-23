package defpackage;

import defpackage.t21;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ye {
    private final i80 a;
    private final zr0 b;
    private final long c;
    private final l80 d;
    private final jr0 e;
    private t21 f;
    private t21 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;

        a(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return ye.this.new a(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                long j = ye.this.c;
                this.q = 1;
                if (bc0.b(j, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            if (!ye.this.a.h()) {
                t21 t21Var = ye.this.f;
                if (t21Var != null) {
                    t21.a.a(t21Var, null, 1, null);
                }
                ye.this.f = null;
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = ye.this.new b(n70Var);
            bVar.r = obj;
            return bVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                u71 u71Var = new u71(ye.this.a, ((l80) this.r).L());
                zr0 zr0Var = ye.this.b;
                this.q = 1;
                if (zr0Var.r(u71Var, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            ye.this.e.b();
            return qu2.a;
        }
    }

    public ye(i80 i80Var, zr0 zr0Var, long j, l80 l80Var, jr0 jr0Var) {
        v11.e(i80Var, "liveData");
        v11.e(zr0Var, "block");
        v11.e(l80Var, "scope");
        v11.e(jr0Var, "onDone");
        this.a = i80Var;
        this.b = zr0Var;
        this.c = j;
        this.d = l80Var;
        this.e = jr0Var;
    }

    public final void g() {
        t21 b2;
        if (this.g != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        b2 = oh.b(this.d, ae0.c().j0(), null, new a(null), 2, null);
        this.g = b2;
    }

    public final void h() {
        t21 b2;
        t21 t21Var = this.g;
        if (t21Var != null) {
            t21.a.a(t21Var, null, 1, null);
        }
        this.g = null;
        if (this.f != null) {
            return;
        }
        b2 = oh.b(this.d, null, null, new b(null), 3, null);
        this.f = b2;
    }
}
