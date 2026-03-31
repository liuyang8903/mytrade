package defpackage;

import defpackage.p71;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gf {
    private final s90 a;
    private final bw0 b;
    private final long c;
    private final w90 d;
    private final lv0 e;
    private p71 f;
    private p71 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return gf.this.new a(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                long j = gf.this.c;
                this.n = 1;
                if (zd0.b(j, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            if (!gf.this.a.h()) {
                p71 p71Var = gf.this.f;
                if (p71Var != null) {
                    p71.a.a(p71Var, null, 1, null);
                }
                gf.this.f = null;
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = gf.this.new b(s80Var);
            bVar.o = obj;
            return bVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                xc1 xc1Var = new xc1(gf.this.a, ((w90) this.o).E());
                bw0 bw0Var = gf.this.b;
                this.n = 1;
                if (bw0Var.invoke(xc1Var, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            gf.this.e.invoke();
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public gf(s90 s90Var, bw0 bw0Var, long j, w90 w90Var, lv0 lv0Var) {
        k61.e(s90Var, "liveData");
        k61.e(bw0Var, "block");
        k61.e(w90Var, "scope");
        k61.e(lv0Var, "onDone");
        this.a = s90Var;
        this.b = bw0Var;
        this.c = j;
        this.d = w90Var;
        this.e = lv0Var;
    }

    public final void g() {
        p71 b2;
        if (this.g != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        b2 = ci.b(this.d, dg0.c().s0(), null, new a(null), 2, null);
        this.g = b2;
    }

    public final void h() {
        p71 b2;
        p71 p71Var = this.g;
        if (p71Var != null) {
            p71.a.a(p71Var, null, 1, null);
        }
        this.g = null;
        if (this.f != null) {
            return;
        }
        b2 = ci.b(this.d, null, null, new b(null), 3, null);
        this.f = b2;
    }
}
