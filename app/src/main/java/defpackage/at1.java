package defpackage;

import defpackage.ps1;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class at1 {
    private final z70 a;
    private gw0 b;
    private au2 c;
    private us1 d;
    private final ei1 e;
    private final CopyOnWriteArrayList f;
    private final cg2 g;
    private volatile boolean h;
    private volatile int i;
    private final ji1 j;
    private final oh2 k;
    private final ii1 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        a() {
            super(0);
        }

        public final void a() {
            at1.this.l.l(qu2.a);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements au2 {
        private boolean a;
        private boolean b;

        @Override // defpackage.au2
        public void a() {
            this.a = true;
        }

        @Override // defpackage.au2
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements lr0 {
        int q;
        final /* synthetic */ xs1 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a implements wn0 {
            final /* synthetic */ at1 m;
            final /* synthetic */ xs1 n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: at1$c$a$a, reason: collision with other inner class name */
            static final class C0063a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ ps1 r;
                final /* synthetic */ at1 s;
                final /* synthetic */ xs1 t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0063a(ps1 ps1Var, at1 at1Var, xs1 xs1Var, n70 n70Var) {
                    super(2, n70Var);
                    this.r = ps1Var;
                    this.s = at1Var;
                    this.t = xs1Var;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0063a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0063a(this.r, this.s, this.t, n70Var);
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
                
                    if (defpackage.k53.a(r12) == r0) goto L79;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x01dd, code lost:
                
                    if (defpackage.k53.a(r12) == r0) goto L79;
                 */
                /* JADX WARN: Removed duplicated region for block: B:10:0x0236  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x024b A[LOOP:0: B:15:0x0245->B:17:0x024b, LOOP_END] */
                @Override // defpackage.cc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object x(java.lang.Object r13) {
                    /*
                        Method dump skipped, instructions count: 618
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: at1.c.a.C0063a.x(java.lang.Object):java.lang.Object");
                }
            }

            a(at1 at1Var, xs1 xs1Var) {
                this.m = at1Var;
                this.n = xs1Var;
            }

            @Override // defpackage.wn0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(ps1 ps1Var, n70 n70Var) {
                et1 et1Var = et1.a;
                if (et1Var.a(2)) {
                    et1Var.b(2, "Collected " + ps1Var, null);
                }
                Object c = nh.c(this.m.a, new C0063a(ps1Var, this.m, this.n, null), n70Var);
                return c == w11.c() ? c : qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(xs1 xs1Var, n70 n70Var) {
            super(1, n70Var);
            this.s = xs1Var;
        }

        public final n70 B(n70 n70Var) {
            return at1.this.new c(this.s, n70Var);
        }

        @Override // defpackage.lr0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object g(n70 n70Var) {
            return ((c) B(n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                at1.this.x(this.s.d());
                vn0 b = this.s.b();
                a aVar = new a(at1.this, this.s);
                this.q = 1;
                if (b.b(aVar, this) == c) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends p70 {
        int A;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        int v;
        int w;
        boolean x;
        /* synthetic */ Object y;

        d(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.y = obj;
            this.A |= Integer.MIN_VALUE;
            return at1.this.u(null, 0, 0, false, null, null, null, this);
        }
    }

    public at1(z70 z70Var, xs1 xs1Var) {
        ps1.b a2;
        v11.e(z70Var, "mainContext");
        this.a = z70Var;
        this.c = new b();
        this.d = us1.e.a(xs1Var != null ? xs1Var.a() : null);
        ei1 ei1Var = new ei1();
        if (xs1Var != null && (a2 = xs1Var.a()) != null) {
            ei1Var.h(a2.k(), a2.g());
        }
        this.e = ei1Var;
        this.f = new CopyOnWriteArrayList();
        this.g = new cg2(false, 1, null);
        this.j = qh2.a(Boolean.FALSE);
        this.k = ei1Var.f();
        this.l = te2.a(0, 64, jh.DROP_OLDEST);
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
    public final java.lang.Object u(java.util.List r8, int r9, int r10, boolean r11, defpackage.x71 r12, defpackage.x71 r13, defpackage.gw0 r14, defpackage.n70 r15) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at1.u(java.util.List, int, int, boolean, x71, x71, gw0, n70):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(au2 au2Var) {
        au2 au2Var2 = this.c;
        this.c = au2Var;
        if (au2Var2 instanceof b) {
            b bVar = (b) au2Var2;
            if (bVar.d()) {
                au2Var.a();
            }
            if (bVar.c()) {
                au2Var.b();
            }
        }
    }

    public final void m(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.e.b(lr0Var);
    }

    public final void n(jr0 jr0Var) {
        v11.e(jr0Var, "listener");
        this.f.add(jr0Var);
    }

    public final Object o(xs1 xs1Var, n70 n70Var) {
        Object c2 = cg2.c(this.g, 0, new c(xs1Var, null), n70Var, 1, null);
        return c2 == w11.c() ? c2 : qu2.a;
    }

    public final Object p(int i) {
        Object value;
        Object value2;
        ji1 ji1Var = this.j;
        do {
            value = ji1Var.getValue();
            ((Boolean) value).getClass();
        } while (!ji1Var.d(value, Boolean.TRUE));
        this.h = true;
        this.i = i;
        et1 et1Var = et1.a;
        if (et1Var.a(2)) {
            et1Var.b(2, "Accessing item index[" + i + ']', null);
        }
        gw0 gw0Var = this.b;
        if (gw0Var != null) {
            gw0Var.a(this.d.f(i));
        }
        Object k = this.d.k(i);
        ji1 ji1Var2 = this.j;
        do {
            value2 = ji1Var2.getValue();
            ((Boolean) value2).getClass();
        } while (!ji1Var2.d(value2, Boolean.FALSE));
        return k;
    }

    public final oh2 q() {
        return this.k;
    }

    public final vn0 r() {
        return bo0.a(this.l);
    }

    public final int s() {
        return this.d.d();
    }

    public final Object t(int i) {
        return this.d.k(i);
    }

    public abstract Object v(zs1 zs1Var, n70 n70Var);

    public final void w(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.e.g(lr0Var);
    }

    public /* synthetic */ at1(z70 z70Var, xs1 xs1Var, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? ae0.c() : z70Var, (i & 2) != 0 ? null : xs1Var);
    }
}
