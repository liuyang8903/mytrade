package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s52 {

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
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jo1 jo1Var = (jo1) this.o;
                bf2.b(obj);
                return jo1Var;
            }
            bf2.b(obj);
            jo1 c = ((n52) this.o).c();
            bw0 bw0Var = this.p;
            this.o = c;
            this.n = 1;
            return bw0Var.invoke(c, this) == e ? e : c;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n52 n52Var, s80 s80Var) {
            return ((a) create(n52Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(tb0 tb0Var, bw0 bw0Var, s80 s80Var) {
        return tb0Var.a(new a(bw0Var, null), s80Var);
    }
}
