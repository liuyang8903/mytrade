package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class u71 implements t71 {
    private i80 a;
    private final z70 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ Object s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, n70 n70Var) {
            super(2, n70Var);
            this.s = obj;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return u71.this.new a(this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                i80 b = u71.this.b();
                this.q = 1;
                if (b.u(this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            u71.this.b().q(this.s);
            return qu2.a;
        }
    }

    public u71(i80 i80Var, z70 z70Var) {
        v11.e(i80Var, "target");
        v11.e(z70Var, "context");
        this.a = i80Var;
        this.b = z70Var.N(ae0.c().j0());
    }

    @Override // defpackage.t71
    public Object a(Object obj, n70 n70Var) {
        Object c = nh.c(this.b, new a(obj, null), n70Var);
        return c == w11.c() ? c : qu2.a;
    }

    public final i80 b() {
        return this.a;
    }
}
