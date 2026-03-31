package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h52 implements tb0 {
    private final tb0 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;
        final /* synthetic */ bw0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(bw0 bw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = bw0Var;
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
                n52 n52Var = (n52) this.o;
                bw0 bw0Var = this.p;
                this.n = 1;
                obj = bw0Var.invoke(n52Var, this);
                if (obj == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            n52 n52Var2 = (n52) obj;
            k61.c(n52Var2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((jo1) n52Var2).f();
            return n52Var2;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n52 n52Var, s80 s80Var) {
            return ((a) create(n52Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public h52(tb0 tb0Var) {
        k61.e(tb0Var, "delegate");
        this.a = tb0Var;
    }

    @Override // defpackage.tb0
    public Object a(bw0 bw0Var, s80 s80Var) {
        return this.a.a(new a(bw0Var, null), s80Var);
    }

    @Override // defpackage.tb0
    public nr0 b() {
        return this.a.b();
    }
}
