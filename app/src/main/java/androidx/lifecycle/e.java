package androidx.lifecycle;

import androidx.lifecycle.e;
import defpackage.ai;
import defpackage.aw1;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.dg0;
import defpackage.f90;
import defpackage.fk0;
import defpackage.k61;
import defpackage.l61;
import defpackage.lg1;
import defpackage.lt2;
import defpackage.nr0;
import defpackage.nw2;
import defpackage.or0;
import defpackage.r7;
import defpackage.r91;
import defpackage.s80;
import defpackage.t62;
import defpackage.t90;
import defpackage.tr0;
import defpackage.w90;
import defpackage.wc1;
import defpackage.zd0;
import defpackage.zx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ q p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.lifecycle.e$a$a, reason: collision with other inner class name */
        static final class C0023a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ q o;
            final /* synthetic */ zx1 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0023a(q qVar, zx1 zx1Var, s80 s80Var) {
                super(2, s80Var);
                this.o = qVar;
                this.p = zx1Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new C0023a(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                this.o.k(this.p);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0023a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            final /* synthetic */ q o;
            final /* synthetic */ zx1 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(q qVar, zx1 zx1Var, s80 s80Var) {
                super(2, s80Var);
                this.o = qVar;
                this.p = zx1Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new b(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                this.o.o(this.p);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q qVar, s80 s80Var) {
            super(2, s80Var);
            this.p = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(t62 t62Var, Object obj) {
            t62Var.r(obj);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, s80Var);
            aVar.o = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [zx1] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            zx1 zx1Var;
            Object e = l61.e();
            ?? r1 = this.n;
            try {
            } catch (Throwable th) {
                f90 U = dg0.c().s0().U(aw1.n);
                b bVar = new b(this.p, r1, null);
                this.o = th;
                this.n = 3;
                if (ai.e(U, bVar, this) != e) {
                    throw th;
                }
            }
            if (r1 == 0) {
                bf2.b(obj);
                final t62 t62Var = (t62) this.o;
                zx1 zx1Var2 = new zx1() { // from class: androidx.lifecycle.d
                    @Override // defpackage.zx1
                    public final void d(Object obj2) {
                        e.a.r(t62.this, obj2);
                    }
                };
                lg1 s0 = dg0.c().s0();
                C0023a c0023a = new C0023a(this.p, zx1Var2, null);
                this.o = zx1Var2;
                this.n = 1;
                zx1Var = zx1Var2;
                if (ai.e(s0, c0023a, this) == e) {
                    return e;
                }
            } else {
                if (r1 != 1) {
                    if (r1 == 2) {
                        zx1 zx1Var3 = (zx1) this.o;
                        bf2.b(obj);
                        r1 = zx1Var3;
                        throw new r91();
                    }
                    if (r1 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.o;
                    bf2.b(obj);
                    throw th2;
                }
                zx1 zx1Var4 = (zx1) this.o;
                bf2.b(obj);
                zx1Var = zx1Var4;
            }
            this.o = zx1Var;
            this.n = 2;
            r1 = zx1Var;
            if (zd0.a(this) == e) {
                return e;
            }
            throw new r91();
        }

        @Override // defpackage.bw0
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(t62 t62Var, s80 s80Var) {
            return ((a) create(t62Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ nr0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements or0 {
            final /* synthetic */ wc1 m;

            a(wc1 wc1Var) {
                this.m = wc1Var;
            }

            @Override // defpackage.or0
            public final Object a(Object obj, s80 s80Var) {
                Object a = this.m.a(obj, s80Var);
                return a == l61.e() ? a : b83.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(nr0 nr0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = nr0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = new b(this.p, s80Var);
            bVar.o = obj;
            return bVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                wc1 wc1Var = (wc1) this.o;
                nr0 nr0Var = this.p;
                a aVar = new a(wc1Var);
                this.n = 1;
                if (nr0Var.b(aVar, this) == e) {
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
        public final Object invoke(wc1 wc1Var, s80 s80Var) {
            return ((b) create(wc1Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final nr0 a(q qVar) {
        k61.e(qVar, "<this>");
        return tr0.i(tr0.e(new a(qVar, null)));
    }

    public static final q b(nr0 nr0Var, f90 f90Var, long j) {
        k61.e(nr0Var, "<this>");
        k61.e(f90Var, "context");
        q a2 = t90.a(f90Var, j, new b(nr0Var, null));
        if (nr0Var instanceof lt2) {
            if (r7.g().b()) {
                a2.q(((lt2) nr0Var).getValue());
                return a2;
            }
            a2.n(((lt2) nr0Var).getValue());
        }
        return a2;
    }

    public static /* synthetic */ q c(nr0 nr0Var, f90 f90Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            f90Var = fk0.m;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return b(nr0Var, f90Var, j);
    }
}
