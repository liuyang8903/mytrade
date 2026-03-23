package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vs1 {
    private final vn0 a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements lr0 {
        int q;
        final /* synthetic */ jr0 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(jr0 jr0Var, n70 n70Var) {
            super(1, n70Var);
            this.r = jr0Var;
        }

        public final n70 B(n70 n70Var) {
            return new a(this.r, n70Var);
        }

        @Override // defpackage.lr0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object g(n70 n70Var) {
            return ((a) B(n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            return this.r.b();
        }
    }

    public vs1(ws1 ws1Var, Object obj, d42 d42Var, jr0 jr0Var) {
        v11.e(ws1Var, "config");
        v11.e(jr0Var, "pagingSourceFactory");
        this.a = new qs1(new a(jr0Var, null), obj, ws1Var, d42Var).i();
    }

    public final vn0 a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vs1(ws1 ws1Var, Object obj, jr0 jr0Var) {
        this(ws1Var, obj, null, jr0Var);
        v11.e(ws1Var, "config");
        v11.e(jr0Var, "pagingSourceFactory");
    }
}
