package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q73 implements or0 {
    private final f90 m;
    private final Object n;
    private final bw0 o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;
        final /* synthetic */ or0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(or0 or0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = or0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                Object obj2 = this.o;
                or0 or0Var = this.p;
                this.n = 1;
                if (or0Var.a(obj2, this) == e) {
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
        public final Object invoke(Object obj, s80 s80Var) {
            return ((a) create(obj, s80Var)).invokeSuspend(b83.a);
        }
    }

    public q73(or0 or0Var, f90 f90Var) {
        this.m = f90Var;
        this.n = g13.g(f90Var);
        this.o = new a(or0Var, null);
    }

    @Override // defpackage.or0
    public Object a(Object obj, s80 s80Var) {
        Object b = kk.b(this.m, obj, this.n, this.o, s80Var);
        return b == l61.e() ? b : b83.a;
    }
}
