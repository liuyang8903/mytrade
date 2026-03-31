package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xc1 implements wc1 {
    private s90 a;
    private final f90 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ Object p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, s80 s80Var) {
            super(2, s80Var);
            this.p = obj;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return xc1.this.new a(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                s90 b = xc1.this.b();
                this.n = 1;
                if (b.u(this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            xc1.this.b().q(this.p);
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public xc1(s90 s90Var, f90 f90Var) {
        k61.e(s90Var, "target");
        k61.e(f90Var, "context");
        this.a = s90Var;
        this.b = f90Var.U(dg0.c().s0());
    }

    @Override // defpackage.wc1
    public Object a(Object obj, s80 s80Var) {
        Object e = ai.e(this.b, new a(obj, null), s80Var);
        return e == l61.e() ? e : b83.a;
    }

    public final s90 b() {
        return this.a;
    }
}
