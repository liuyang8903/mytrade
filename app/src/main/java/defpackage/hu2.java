package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hu2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements dw0 {
        int n;
        private /* synthetic */ Object o;

        a(s80 s80Var) {
            super(3, s80Var);
        }

        @Override // defpackage.dw0
        public /* bridge */ /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
            return o((vc2) obj, ((Boolean) obj2).booleanValue(), (s80) obj3);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            vc2 vc2Var = (vc2) this.o;
            this.n = 1;
            Object a = vc2Var.a(this);
            return a == e ? e : a;
        }

        public final Object o(vc2 vc2Var, boolean z, s80 s80Var) {
            a aVar = new a(s80Var);
            aVar.o = vc2Var;
            return aVar.invokeSuspend(b83.a);
        }
    }

    public static final Object a(gu2 gu2Var, s80 s80Var) {
        return gu2Var.b(new a(null), s80Var);
    }
}
