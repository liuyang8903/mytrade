package defpackage;

import defpackage.p02;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class bo1 {
    private final w90 a;
    private final x02 b;
    private final ti c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return bo1.this.new a(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                bo1.this.d();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((a) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements dw0 {
        int n;

        b(s80 s80Var) {
            super(3, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                bo1.this.d();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(or0 or0Var, Throwable th, s80 s80Var) {
            return bo1.this.new b(s80Var).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements lv0 {
        c() {
            super(0);
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p02.b invoke() {
            return bo1.this.c.f();
        }
    }

    public bo1(w90 w90Var, x02 x02Var, j2 j2Var) {
        k61.e(w90Var, "scope");
        k61.e(x02Var, "parent");
        this.a = w90Var;
        this.b = x02Var;
        this.c = new ti(x02Var.b(), w90Var);
    }

    public final x02 b() {
        return new x02(tr0.D(tr0.F(this.c.g(), new a(null)), new b(null)), this.b.d(), this.b.c(), new c());
    }

    public final Object c(s80 s80Var) {
        this.c.e();
        return b83.a;
    }

    public final j2 d() {
        return null;
    }
}
