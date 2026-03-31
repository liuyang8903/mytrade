package defpackage;

import defpackage.p02;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a12 {
    private final f90 a;
    private t01 b;
    private i73 c;
    private u02 d;
    private final co1 e;
    private final CopyOnWriteArrayList f;
    private final kr2 g;
    private volatile boolean h;
    private volatile int i;
    private final mo1 j;
    private final lt2 k;
    private final lo1 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        a() {
            super(0);
        }

        public final void a() {
            a12.this.l.g(b83.a);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements i73 {
        private boolean a;
        private boolean b;

        @Override // defpackage.i73
        public void a() {
            this.a = true;
        }

        @Override // defpackage.i73
        public void b() {
            this.b = true;
        }

        public final boolean c() {
            return this.b;
        }

        public final boolean d() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements nv0 {
        int n;
        final /* synthetic */ x02 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements or0 {
            final /* synthetic */ a12 m;
            final /* synthetic */ x02 n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: a12$c$a$a, reason: collision with other inner class name */
            static final class C0000a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ p02 o;
                final /* synthetic */ a12 p;
                final /* synthetic */ x02 q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0000a(p02 p02Var, a12 a12Var, x02 x02Var, s80 s80Var) {
                    super(2, s80Var);
                    this.o = p02Var;
                    this.p = a12Var;
                    this.q = x02Var;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0000a(this.o, this.p, this.q, s80Var);
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x01f3, code lost:
                
                    if (r13.v(r1, r12) != r0) goto L80;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:68:0x00b7, code lost:
                
                    if (r13.v(r1, r12) != r0) goto L28;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x007c, code lost:
                
                    if (r3.u(r4, r5, r6, true, r8, r9, r10, r11) == r0) goto L79;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:81:0x00a0, code lost:
                
                    if (defpackage.ol3.a(r12) == r0) goto L79;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x01dd, code lost:
                
                    if (defpackage.ol3.a(r12) == r0) goto L79;
                 */
                /* JADX WARN: Removed duplicated region for block: B:10:0x0236  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x024b A[LOOP:0: B:15:0x0245->B:17:0x024b, LOOP_END] */
                @Override // defpackage.hc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        Method dump skipped, instructions count: 618
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: a12.c.a.C0000a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0000a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            a(a12 a12Var, x02 x02Var) {
                this.m = a12Var;
                this.n = x02Var;
            }

            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(p02 p02Var, s80 s80Var) {
                e12 e12Var = e12.a;
                if (e12Var.a(2)) {
                    e12Var.b(2, "Collected " + p02Var, null);
                }
                Object e = ai.e(this.m.a, new C0000a(p02Var, this.m, this.n, null), s80Var);
                return e == l61.e() ? e : b83.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(x02 x02Var, s80 s80Var) {
            super(1, s80Var);
            this.p = x02Var;
        }

        @Override // defpackage.hc
        public final s80 create(s80 s80Var) {
            return a12.this.new c(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                a12.this.x(this.p.d());
                nr0 b = this.p.b();
                a aVar = new a(a12.this, this.p);
                this.n = 1;
                if (b.b(aVar, this) == e) {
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

        @Override // defpackage.nv0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s80 s80Var) {
            return ((c) create(s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        int s;
        int t;
        boolean u;
        /* synthetic */ Object v;
        int x;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.x |= Integer.MIN_VALUE;
            return a12.this.u(null, 0, 0, false, null, null, null, this);
        }
    }

    public a12(f90 f90Var, x02 x02Var) {
        p02.b a2;
        k61.e(f90Var, "mainContext");
        this.a = f90Var;
        this.c = new b();
        this.d = u02.e.a(x02Var != null ? x02Var.a() : null);
        co1 co1Var = new co1();
        if (x02Var != null && (a2 = x02Var.a()) != null) {
            co1Var.h(a2.k(), a2.g());
        }
        this.e = co1Var;
        this.f = new CopyOnWriteArrayList();
        this.g = new kr2(false, 1, null);
        this.j = nt2.a(Boolean.FALSE);
        this.k = co1Var.f();
        this.l = wp2.a(0, 64, th.n);
        n(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(java.util.List r8, int r9, int r10, boolean r11, defpackage.ad1 r12, defpackage.ad1 r13, defpackage.t01 r14, defpackage.s80 r15) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a12.u(java.util.List, int, int, boolean, ad1, ad1, t01, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(i73 i73Var) {
        i73 i73Var2 = this.c;
        this.c = i73Var;
        if (i73Var2 instanceof b) {
            b bVar = (b) i73Var2;
            if (bVar.d()) {
                i73Var.a();
            }
            if (bVar.c()) {
                i73Var.b();
            }
        }
    }

    public final void m(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.e.b(nv0Var);
    }

    public final void n(lv0 lv0Var) {
        k61.e(lv0Var, "listener");
        this.f.add(lv0Var);
    }

    public final Object o(x02 x02Var, s80 s80Var) {
        Object c2 = kr2.c(this.g, 0, new c(x02Var, null), s80Var, 1, null);
        return c2 == l61.e() ? c2 : b83.a;
    }

    public final Object p(int i) {
        Object value;
        Object value2;
        mo1 mo1Var = this.j;
        do {
            value = mo1Var.getValue();
            ((Boolean) value).getClass();
        } while (!mo1Var.c(value, Boolean.TRUE));
        this.h = true;
        this.i = i;
        e12 e12Var = e12.a;
        if (e12Var.a(2)) {
            e12Var.b(2, "Accessing item index[" + i + ']', null);
        }
        t01 t01Var = this.b;
        if (t01Var != null) {
            t01Var.a(this.d.f(i));
        }
        Object k = this.d.k(i);
        mo1 mo1Var2 = this.j;
        do {
            value2 = mo1Var2.getValue();
            ((Boolean) value2).getClass();
        } while (!mo1Var2.c(value2, Boolean.FALSE));
        return k;
    }

    public final lt2 q() {
        return this.k;
    }

    public final nr0 r() {
        return tr0.a(this.l);
    }

    public final int s() {
        return this.d.d();
    }

    public final Object t(int i) {
        return this.d.k(i);
    }

    public abstract Object v(z02 z02Var, s80 s80Var);

    public final void w(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.e.g(nv0Var);
    }

    public /* synthetic */ a12(f90 f90Var, x02 x02Var, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? dg0.c() : f90Var, (i & 2) != 0 ? null : x02Var);
    }
}
