package androidx.lifecycle;

import androidx.lifecycle.e;
import defpackage.ae0;
import defpackage.bc0;
import defpackage.bo0;
import defpackage.do1;
import defpackage.g52;
import defpackage.j80;
import defpackage.jb1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.nh;
import defpackage.oh2;
import defpackage.px1;
import defpackage.qu2;
import defpackage.sh0;
import defpackage.t71;
import defpackage.u41;
import defpackage.u7;
import defpackage.v11;
import defpackage.vn0;
import defpackage.w11;
import defpackage.wn0;
import defpackage.yp1;
import defpackage.z70;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ q s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.lifecycle.e$a$a, reason: collision with other inner class name */
        static final class C0024a extends mk2 implements zr0 {
            int q;
            final /* synthetic */ q r;
            final /* synthetic */ yp1 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0024a(q qVar, yp1 yp1Var, n70 n70Var) {
                super(2, n70Var);
                this.r = qVar;
                this.s = yp1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((C0024a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new C0024a(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                this.r.k(this.s);
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends mk2 implements zr0 {
            int q;
            final /* synthetic */ q r;
            final /* synthetic */ yp1 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(q qVar, yp1 yp1Var, n70 n70Var) {
                super(2, n70Var);
                this.r = qVar;
                this.s = yp1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((b) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new b(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                this.r.o(this.s);
                return qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q qVar, n70 n70Var) {
            super(2, n70Var);
            this.s = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void D(px1 px1Var, Object obj) {
            px1Var.y(obj);
        }

        @Override // defpackage.zr0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object r(px1 px1Var, n70 n70Var) {
            return ((a) s(px1Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, n70Var);
            aVar.r = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [yp1] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // defpackage.cc
        public final Object x(Object obj) {
            yp1 yp1Var;
            Object c = w11.c();
            ?? r1 = this.q;
            try {
            } catch (Throwable th) {
                z70 N = ae0.c().j0().N(do1.n);
                b bVar = new b(this.s, r1, null);
                this.r = th;
                this.q = 3;
                if (nh.c(N, bVar, this) != c) {
                    throw th;
                }
            }
            if (r1 == 0) {
                g52.b(obj);
                final px1 px1Var = (px1) this.r;
                yp1 yp1Var2 = new yp1() { // from class: androidx.lifecycle.d
                    @Override // defpackage.yp1
                    public final void d(Object obj2) {
                        e.a.D(px1.this, obj2);
                    }
                };
                jb1 j0 = ae0.c().j0();
                C0024a c0024a = new C0024a(this.s, yp1Var2, null);
                this.r = yp1Var2;
                this.q = 1;
                yp1Var = yp1Var2;
                if (nh.c(j0, c0024a, this) == c) {
                    return c;
                }
            } else {
                if (r1 != 1) {
                    if (r1 == 2) {
                        yp1 yp1Var3 = (yp1) this.r;
                        g52.b(obj);
                        r1 = yp1Var3;
                        throw new u41();
                    }
                    if (r1 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.r;
                    g52.b(obj);
                    throw th2;
                }
                yp1 yp1Var4 = (yp1) this.r;
                g52.b(obj);
                yp1Var = yp1Var4;
            }
            this.r = yp1Var;
            this.q = 2;
            r1 = yp1Var;
            if (bc0.a(this) == c) {
                return c;
            }
            throw new u41();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ vn0 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a implements wn0 {
            final /* synthetic */ t71 m;

            a(t71 t71Var) {
                this.m = t71Var;
            }

            @Override // defpackage.wn0
            public final Object a(Object obj, n70 n70Var) {
                Object a = this.m.a(obj, n70Var);
                return a == w11.c() ? a : qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(vn0 vn0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = vn0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(t71 t71Var, n70 n70Var) {
            return ((b) s(t71Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = new b(this.s, n70Var);
            bVar.r = obj;
            return bVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                t71 t71Var = (t71) this.r;
                vn0 vn0Var = this.s;
                a aVar = new a(t71Var);
                this.q = 1;
                if (vn0Var.b(aVar, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public static final vn0 a(q qVar) {
        v11.e(qVar, "<this>");
        return bo0.i(bo0.e(new a(qVar, null)));
    }

    public static final q b(vn0 vn0Var, z70 z70Var, long j) {
        v11.e(vn0Var, "<this>");
        v11.e(z70Var, "context");
        q a2 = j80.a(z70Var, j, new b(vn0Var, null));
        if (vn0Var instanceof oh2) {
            if (u7.g().b()) {
                a2.q(((oh2) vn0Var).getValue());
                return a2;
            }
            a2.n(((oh2) vn0Var).getValue());
        }
        return a2;
    }

    public static /* synthetic */ q c(vn0 vn0Var, z70 z70Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z70Var = sh0.m;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return b(vn0Var, z70Var, j);
    }
}
