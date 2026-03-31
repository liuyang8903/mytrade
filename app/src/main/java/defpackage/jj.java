package defpackage;

import defpackage.jm2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class jj {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ p71 p;
        final /* synthetic */ bw0 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: jj$a$a, reason: collision with other inner class name */
        static final class C0106a extends x91 implements nv0 {
            final /* synthetic */ dr2 m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0106a(dr2 dr2Var) {
                super(1);
                this.m = dr2Var;
            }

            public final void a(Throwable th) {
                jm2.a.a(this.m, null, 1, null);
            }

            @Override // defpackage.nv0
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return b83.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p71 p71Var, bw0 bw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = p71Var;
            this.q = bw0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                dr2 dr2Var = (dr2) this.o;
                this.p.h0(new C0106a(dr2Var));
                bw0 bw0Var = this.q;
                this.n = 1;
                if (bw0Var.invoke(dr2Var, this) == e) {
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
        public final Object invoke(dr2 dr2Var, s80 s80Var) {
            return ((a) create(dr2Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final nr0 a(p71 p71Var, bw0 bw0Var) {
        k61.e(p71Var, "controller");
        k61.e(bw0Var, "block");
        return cr2.a(new a(p71Var, bw0Var, null));
    }
}
