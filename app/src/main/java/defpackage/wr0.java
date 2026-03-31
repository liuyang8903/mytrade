package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class wr0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ nr0 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nr0 nr0Var, s80 s80Var) {
            super(2, s80Var);
            this.o = nr0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 nr0Var = this.o;
                this.n = 1;
                if (tr0.g(nr0Var, this) == e) {
                    return e;
                }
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
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(nr0 nr0Var, s80 s80Var) {
        Object b = nr0Var.b(dw1.m, s80Var);
        return b == l61.e() ? b : b83.a;
    }

    public static final Object b(nr0 nr0Var, bw0 bw0Var, s80 s80Var) {
        Object g = tr0.g(xr0.b(tr0.A(nr0Var, bw0Var), 0, null, 2, null), s80Var);
        return g == l61.e() ? g : b83.a;
    }

    public static final Object c(or0 or0Var, nr0 nr0Var, s80 s80Var) {
        tr0.p(or0Var);
        Object b = nr0Var.b(or0Var, s80Var);
        return b == l61.e() ? b : b83.a;
    }

    public static final p71 d(nr0 nr0Var, w90 w90Var) {
        p71 b;
        b = ci.b(w90Var, null, null, new a(nr0Var, null), 3, null);
        return b;
    }
}
