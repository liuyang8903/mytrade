package defpackage;

import defpackage.f90;
import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ng2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ bw0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: ng2$a$a, reason: collision with other inner class name */
        static final class C0155a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ z30 p;
            final /* synthetic */ bw0 q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0155a(z30 z30Var, bw0 bw0Var, s80 s80Var) {
                super(2, s80Var);
                this.p = z30Var;
                this.q = bw0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0155a c0155a = new C0155a(this.p, this.q, s80Var);
                c0155a.o = obj;
                return c0155a;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                z30 z30Var;
                Object b;
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    w90 w90Var = (w90) this.o;
                    z30 z30Var2 = this.p;
                    bw0 bw0Var = this.q;
                    try {
                        we2.a aVar = we2.n;
                        this.o = z30Var2;
                        this.n = 1;
                        obj = bw0Var.invoke(w90Var, this);
                        if (obj == e) {
                            return e;
                        }
                        z30Var = z30Var2;
                    } catch (Throwable th) {
                        th = th;
                        z30Var = z30Var2;
                        we2.a aVar2 = we2.n;
                        b = we2.b(bf2.a(th));
                        b40.c(z30Var, b);
                        return b83.a;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z30Var = (z30) this.o;
                    try {
                        bf2.b(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        we2.a aVar22 = we2.n;
                        b = we2.b(bf2.a(th));
                        b40.c(z30Var, b);
                        return b83.a;
                    }
                }
                b = we2.b(obj);
                b40.c(z30Var, b);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0155a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            final /* synthetic */ z30 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(z30 z30Var, s80 s80Var) {
                super(2, s80Var);
                this.o = z30Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new b(this.o, s80Var);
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
                z30 z30Var = this.o;
                this.n = 1;
                Object c0 = z30Var.c0(this);
                return c0 == e ? e : c0;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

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
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            f90.b c = ((w90) this.o).E().c(v80.b);
            k61.b(c);
            v80 v80Var = (v80) c;
            z30 b2 = b40.b(null, 1, null);
            ai.a(ox0.m, v80Var, aa0.p, new C0155a(b2, this.p, null));
            while (!b2.d0()) {
                try {
                    return ai.c(v80Var, new b(b2, null));
                } catch (InterruptedException unused) {
                }
            }
            return b2.j();
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(bw0 bw0Var) {
        Object b;
        k61.e(bw0Var, "block");
        Thread.interrupted();
        b = bi.b(null, new a(bw0Var, null), 1, null);
        return b;
    }
}
