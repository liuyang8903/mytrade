package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.e;
import defpackage.zs1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r8 {
    private final e.f a;
    private final f71 b;
    private final z70 c;
    private final z70 d;
    private final ji1 e;
    private int f;
    private final AtomicReference g;
    private final at1 h;
    private final AtomicInteger i;
    private final vn0 j;
    private final vn0 k;
    private final AtomicReference l;
    private final CopyOnWriteArrayList m;
    private final lr0 n;
    private final t51 o;
    private final b p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        public static final a n = new a();

        a() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler b() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements Runnable {
        private AtomicReference m = new AtomicReference(null);

        b() {
        }

        public final AtomicReference a() {
            return this.m;
        }

        @Override // java.lang.Runnable
        public void run() {
            e20 e20Var = (e20) this.m.get();
            if (e20Var != null) {
                Iterator it = r8.this.m.iterator();
                while (it.hasNext()) {
                    ((lr0) it.next()).g(e20Var);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements lr0 {
        c() {
            super(1);
        }

        public final void a(e20 e20Var) {
            v11.e(e20Var, "loadState");
            if (!((Boolean) r8.this.m().getValue()).booleanValue()) {
                Iterator it = r8.this.m.iterator();
                while (it.hasNext()) {
                    ((lr0) it.next()).g(e20Var);
                }
            } else {
                Handler q = r8.this.q();
                r8 r8Var = r8.this;
                q.removeCallbacks(r8Var.p);
                r8Var.p.a().set(e20Var);
                q.post(r8Var.p);
            }
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((e20) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends mk2 implements zr0 {
        int q;
        /* synthetic */ boolean r;

        d(n70 n70Var) {
            super(2, n70Var);
        }

        public final Object B(boolean z, n70 n70Var) {
            return ((d) s(Boolean.valueOf(z), n70Var)).x(qu2.a);
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return B(((Boolean) obj).booleanValue(), (n70) obj2);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            d dVar = new d(n70Var);
            dVar.r = ((Boolean) obj).booleanValue();
            return dVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            return ig.a(!this.r);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e extends at1 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends p70 {
            Object p;
            Object q;
            Object r;
            Object s;
            /* synthetic */ Object t;
            int v;

            a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
                return e.this.v(null, this);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends mk2 implements zr0 {
            int q;
            final /* synthetic */ zs1.e r;
            final /* synthetic */ r8 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(zs1.e eVar, r8 r8Var, n70 n70Var) {
                super(2, n70Var);
                this.r = eVar;
                this.s = r8Var;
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
                return fu1.a(this.r.b(), this.r.a(), this.s.a);
            }
        }

        e(z70 z70Var) {
            super(z70Var, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // defpackage.at1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object v(defpackage.zs1 r8, defpackage.n70 r9) {
            /*
                Method dump skipped, instructions count: 586
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: r8.e.v(zs1, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ vn0 s;
        final /* synthetic */ r8 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a implements wn0 {
            final /* synthetic */ wn0 m;
            final /* synthetic */ r8 n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: r8$f$a$a, reason: collision with other inner class name */
            public static final class C0175a extends p70 {
                /* synthetic */ Object p;
                int q;
                Object s;
                Object t;
                Object u;

                public C0175a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(wn0 wn0Var, r8 r8Var) {
                this.n = r8Var;
                this.m = wn0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x00a6, code lost:
            
                if (r9.a(r8, r0) != r1) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
            
                if (defpackage.bo0.s(r9, r5, r0) != r1) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.n70 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof r8.f.a.C0175a
                    if (r0 == 0) goto L13
                    r0 = r9
                    r8$f$a$a r0 = (r8.f.a.C0175a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    r8$f$a$a r0 = new r8$f$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    r6 = 0
                    if (r2 == 0) goto L55
                    if (r2 == r5) goto L45
                    if (r2 == r4) goto L39
                    if (r2 != r3) goto L31
                    defpackage.g52.b(r9)
                    goto La9
                L31:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L39:
                    java.lang.Object r8 = r0.t
                    wn0 r8 = (defpackage.wn0) r8
                    java.lang.Object r2 = r0.s
                    e20 r2 = (defpackage.e20) r2
                    defpackage.g52.b(r9)
                    goto L9a
                L45:
                    java.lang.Object r8 = r0.u
                    wn0 r8 = (defpackage.wn0) r8
                    java.lang.Object r2 = r0.t
                    e20 r2 = (defpackage.e20) r2
                    java.lang.Object r5 = r0.s
                    r8$f$a r5 = (r8.f.a) r5
                    defpackage.g52.b(r9)
                    goto L80
                L55:
                    defpackage.g52.b(r9)
                    wn0 r9 = r7.m
                    e20 r8 = (defpackage.e20) r8
                    r8 r2 = r7.n
                    ji1 r2 = r2.m()
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 == 0) goto L9c
                    r0.s = r7
                    r0.t = r8
                    r0.u = r9
                    r0.q = r5
                    java.lang.Object r2 = defpackage.k53.a(r0)
                    if (r2 != r1) goto L7d
                    goto La8
                L7d:
                    r5 = r7
                    r2 = r8
                    r8 = r9
                L80:
                    r8 r9 = r5.n
                    ji1 r9 = r9.m()
                    r8$d r5 = new r8$d
                    r5.<init>(r6)
                    r0.s = r2
                    r0.t = r8
                    r0.u = r6
                    r0.q = r4
                    java.lang.Object r9 = defpackage.bo0.s(r9, r5, r0)
                    if (r9 != r1) goto L9a
                    goto La8
                L9a:
                    r9 = r8
                    r8 = r2
                L9c:
                    r0.s = r6
                    r0.t = r6
                    r0.q = r3
                    java.lang.Object r8 = r9.a(r8, r0)
                    if (r8 != r1) goto La9
                La8:
                    return r1
                La9:
                    qu2 r8 = defpackage.qu2.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: r8.f.a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(vn0 vn0Var, n70 n70Var, r8 r8Var) {
            super(2, n70Var);
            this.s = vn0Var;
            this.t = r8Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((f) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            f fVar = new f(this.s, n70Var, this.t);
            fVar.r = obj;
            return fVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wn0 wn0Var = (wn0) this.r;
                vn0 vn0Var = this.s;
                a aVar = new a(wn0Var, this.t);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class g extends mk2 implements zr0 {
        int q;
        final /* synthetic */ int s;
        final /* synthetic */ xs1 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, xs1 xs1Var, n70 n70Var) {
            super(2, n70Var);
            this.s = i;
            this.t = xs1Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((g) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return r8.this.new g(this.s, this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                if (r8.this.i.get() == this.s) {
                    at1 s = r8.this.s();
                    xs1 xs1Var = this.t;
                    this.q = 1;
                    if (s.o(xs1Var, this) == c) {
                        return c;
                    }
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

    public r8(e.f fVar, f71 f71Var, z70 z70Var, z70 z70Var2) {
        v11.e(fVar, "diffCallback");
        v11.e(f71Var, "updateCallback");
        v11.e(z70Var, "mainDispatcher");
        v11.e(z70Var2, "workerDispatcher");
        this.a = fVar;
        this.b = f71Var;
        this.c = z70Var;
        this.d = z70Var2;
        this.e = qh2.a(Boolean.FALSE);
        this.g = new AtomicReference(null);
        e eVar = new e(z70Var);
        this.h = eVar;
        this.i = new AtomicInteger(0);
        this.j = bo0.w(bo0.t(new f(fo0.b(bo0.p(eVar.q()), -1, null, 2, null), null, this)), ae0.c());
        this.k = eVar.r();
        this.l = new AtomicReference(null);
        this.m = new CopyOnWriteArrayList();
        this.n = new c();
        this.o = w51.a(a.n);
        this.p = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler q() {
        return (Handler) this.o.getValue();
    }

    public final void k(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        if (this.l.get() == null) {
            l(this.n);
        }
        this.m.add(lr0Var);
    }

    public final void l(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.l.set(lr0Var);
        this.h.m(lr0Var);
    }

    public final ji1 m() {
        return this.e;
    }

    public final Object n(int i) {
        Object value;
        Object value2;
        Object value3;
        try {
            ji1 ji1Var = this.e;
            do {
                value2 = ji1Var.getValue();
                ((Boolean) value2).getClass();
            } while (!ji1Var.d(value2, Boolean.TRUE));
            this.f = i;
            eu1 eu1Var = (eu1) this.g.get();
            Object c2 = eu1Var != null ? s8.c(eu1Var, i) : this.h.p(i);
            ji1 ji1Var2 = this.e;
            do {
                value3 = ji1Var2.getValue();
                ((Boolean) value3).getClass();
            } while (!ji1Var2.d(value3, Boolean.FALSE));
            return c2;
        } catch (Throwable th) {
            ji1 ji1Var3 = this.e;
            do {
                value = ji1Var3.getValue();
                ((Boolean) value).getClass();
            } while (!ji1Var3.d(value, Boolean.FALSE));
            throw th;
        }
    }

    public final int o() {
        eu1 eu1Var = (eu1) this.g.get();
        return eu1Var != null ? eu1Var.d() : this.h.s();
    }

    public final vn0 p() {
        return this.j;
    }

    public final vn0 r() {
        return this.k;
    }

    public final at1 s() {
        return this.h;
    }

    public final Object t(int i) {
        Object d2;
        eu1 eu1Var = (eu1) this.g.get();
        if (eu1Var == null) {
            return this.h.t(i);
        }
        d2 = s8.d(eu1Var, i);
        return d2;
    }

    public final void u(lr0 lr0Var) {
        lr0 lr0Var2;
        v11.e(lr0Var, "listener");
        this.m.remove(lr0Var);
        if (!this.m.isEmpty() || (lr0Var2 = (lr0) this.l.get()) == null) {
            return;
        }
        this.h.w(lr0Var2);
    }

    public final void v(i iVar, xs1 xs1Var) {
        v11.e(iVar, "lifecycle");
        v11.e(xs1Var, "pagingData");
        oh.b(m.a(iVar), null, null, new g(this.i.incrementAndGet(), xs1Var, null), 3, null);
    }
}
