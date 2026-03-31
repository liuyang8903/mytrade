package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.e;
import defpackage.z02;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o8 {
    private final e.f a;
    private final jc1 b;
    private final f90 c;
    private final f90 d;
    private final mo1 e;
    private int f;
    private final AtomicReference g;
    private final a12 h;
    private final AtomicInteger i;
    private final nr0 j;
    private final nr0 k;
    private final AtomicReference l;
    private final CopyOnWriteArrayList m;
    private final nv0 n;
    private final ra1 o;
    private final b p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        public static final a m = new a();

        a() {
            super(0);
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Runnable {
        private AtomicReference m = new AtomicReference(null);

        b() {
        }

        public final AtomicReference a() {
            return this.m;
        }

        @Override // java.lang.Runnable
        public void run() {
            e30 e30Var = (e30) this.m.get();
            if (e30Var != null) {
                Iterator it = o8.this.m.iterator();
                while (it.hasNext()) {
                    ((nv0) it.next()).invoke(e30Var);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements nv0 {
        c() {
            super(1);
        }

        public final void a(e30 e30Var) {
            k61.e(e30Var, "loadState");
            if (!((Boolean) o8.this.m().getValue()).booleanValue()) {
                Iterator it = o8.this.m.iterator();
                while (it.hasNext()) {
                    ((nv0) it.next()).invoke(e30Var);
                }
            } else {
                Handler q = o8.this.q();
                o8 o8Var = o8.this;
                q.removeCallbacks(o8Var.p);
                o8Var.p.a().set(e30Var);
                q.post(o8Var.p);
            }
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((e30) obj);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;
        /* synthetic */ boolean o;

        d(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            d dVar = new d(s80Var);
            dVar.o = ((Boolean) obj).booleanValue();
            return dVar;
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return o(((Boolean) obj).booleanValue(), (s80) obj2);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return qg.a(!this.o);
        }

        public final Object o(boolean z, s80 s80Var) {
            return ((d) create(Boolean.valueOf(z), s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e extends a12 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends u80 {
            Object m;
            Object n;
            Object o;
            Object p;
            /* synthetic */ Object q;
            int s;

            a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.q = obj;
                this.s |= Integer.MIN_VALUE;
                return e.this.v(null, this);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            final /* synthetic */ z02.e o;
            final /* synthetic */ o8 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(z02.e eVar, o8 o8Var, s80 s80Var) {
                super(2, s80Var);
                this.o = eVar;
                this.p = o8Var;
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
                return l22.a(this.o.b(), this.o.a(), this.p.a);
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        e(f90 f90Var) {
            super(f90Var, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // defpackage.a12
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object v(defpackage.z02 r8, defpackage.s80 r9) {
            /*
                Method dump skipped, instructions count: 586
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.e.v(z02, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ nr0 p;
        final /* synthetic */ o8 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ o8 n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: o8$f$a$a, reason: collision with other inner class name */
            public static final class C0158a extends u80 {
                /* synthetic */ Object m;
                int n;
                Object p;
                Object q;
                Object r;

                public C0158a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(or0 or0Var, o8 o8Var) {
                this.n = o8Var;
                this.m = or0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x00a6, code lost:
            
                if (r9.a(r8, r0) != r1) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
            
                if (defpackage.tr0.u(r9, r5, r0) != r1) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof o8.f.a.C0158a
                    if (r0 == 0) goto L13
                    r0 = r9
                    o8$f$a$a r0 = (o8.f.a.C0158a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    o8$f$a$a r0 = new o8$f$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    r6 = 0
                    if (r2 == 0) goto L55
                    if (r2 == r5) goto L45
                    if (r2 == r4) goto L39
                    if (r2 != r3) goto L31
                    defpackage.bf2.b(r9)
                    goto La9
                L31:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L39:
                    java.lang.Object r8 = r0.q
                    or0 r8 = (defpackage.or0) r8
                    java.lang.Object r2 = r0.p
                    e30 r2 = (defpackage.e30) r2
                    defpackage.bf2.b(r9)
                    goto L9a
                L45:
                    java.lang.Object r8 = r0.r
                    or0 r8 = (defpackage.or0) r8
                    java.lang.Object r2 = r0.q
                    e30 r2 = (defpackage.e30) r2
                    java.lang.Object r5 = r0.p
                    o8$f$a r5 = (o8.f.a) r5
                    defpackage.bf2.b(r9)
                    goto L80
                L55:
                    defpackage.bf2.b(r9)
                    or0 r9 = r7.m
                    e30 r8 = (defpackage.e30) r8
                    o8 r2 = r7.n
                    mo1 r2 = r2.m()
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 == 0) goto L9c
                    r0.p = r7
                    r0.q = r8
                    r0.r = r9
                    r0.n = r5
                    java.lang.Object r2 = defpackage.ol3.a(r0)
                    if (r2 != r1) goto L7d
                    goto La8
                L7d:
                    r5 = r7
                    r2 = r8
                    r8 = r9
                L80:
                    o8 r9 = r5.n
                    mo1 r9 = r9.m()
                    o8$d r5 = new o8$d
                    r5.<init>(r6)
                    r0.p = r2
                    r0.q = r8
                    r0.r = r6
                    r0.n = r4
                    java.lang.Object r9 = defpackage.tr0.u(r9, r5, r0)
                    if (r9 != r1) goto L9a
                    goto La8
                L9a:
                    r9 = r8
                    r8 = r2
                L9c:
                    r0.p = r6
                    r0.q = r6
                    r0.n = r3
                    java.lang.Object r8 = r9.a(r8, r0)
                    if (r8 != r1) goto La9
                La8:
                    return r1
                La9:
                    b83 r8 = defpackage.b83.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: o8.f.a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(nr0 nr0Var, s80 s80Var, o8 o8Var) {
            super(2, s80Var);
            this.p = nr0Var;
            this.q = o8Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            f fVar = new f(this.p, s80Var, this.q);
            fVar.o = obj;
            return fVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                or0 or0Var = (or0) this.o;
                nr0 nr0Var = this.p;
                a aVar = new a(or0Var, this.q);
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
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((f) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class g extends nw2 implements bw0 {
        int n;
        final /* synthetic */ int p;
        final /* synthetic */ x02 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, x02 x02Var, s80 s80Var) {
            super(2, s80Var);
            this.p = i;
            this.q = x02Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return o8.this.new g(this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                if (o8.this.i.get() == this.p) {
                    a12 s = o8.this.s();
                    x02 x02Var = this.q;
                    this.n = 1;
                    if (s.o(x02Var, this) == e) {
                        return e;
                    }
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
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((g) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public o8(e.f fVar, jc1 jc1Var, f90 f90Var, f90 f90Var2) {
        k61.e(fVar, "diffCallback");
        k61.e(jc1Var, "updateCallback");
        k61.e(f90Var, "mainDispatcher");
        k61.e(f90Var2, "workerDispatcher");
        this.a = fVar;
        this.b = jc1Var;
        this.c = f90Var;
        this.d = f90Var2;
        this.e = nt2.a(Boolean.FALSE);
        this.g = new AtomicReference(null);
        e eVar = new e(f90Var);
        this.h = eVar;
        this.i = new AtomicInteger(0);
        this.j = tr0.y(tr0.v(new f(xr0.b(tr0.q(eVar.q()), -1, null, 2, null), null, this)), dg0.c());
        this.k = eVar.r();
        this.l = new AtomicReference(null);
        this.m = new CopyOnWriteArrayList();
        this.n = new c();
        this.o = va1.a(a.m);
        this.p = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler q() {
        return (Handler) this.o.getValue();
    }

    public final void k(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        if (this.l.get() == null) {
            l(this.n);
        }
        this.m.add(nv0Var);
    }

    public final void l(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.l.set(nv0Var);
        this.h.m(nv0Var);
    }

    public final mo1 m() {
        return this.e;
    }

    public final Object n(int i) {
        Object value;
        Object value2;
        Object value3;
        try {
            mo1 mo1Var = this.e;
            do {
                value2 = mo1Var.getValue();
                ((Boolean) value2).getClass();
            } while (!mo1Var.c(value2, Boolean.TRUE));
            this.f = i;
            k22 k22Var = (k22) this.g.get();
            Object c2 = k22Var != null ? p8.c(k22Var, i) : this.h.p(i);
            mo1 mo1Var2 = this.e;
            do {
                value3 = mo1Var2.getValue();
                ((Boolean) value3).getClass();
            } while (!mo1Var2.c(value3, Boolean.FALSE));
            return c2;
        } catch (Throwable th) {
            mo1 mo1Var3 = this.e;
            do {
                value = mo1Var3.getValue();
                ((Boolean) value).getClass();
            } while (!mo1Var3.c(value, Boolean.FALSE));
            throw th;
        }
    }

    public final int o() {
        k22 k22Var = (k22) this.g.get();
        return k22Var != null ? k22Var.d() : this.h.s();
    }

    public final nr0 p() {
        return this.j;
    }

    public final nr0 r() {
        return this.k;
    }

    public final a12 s() {
        return this.h;
    }

    public final Object t(int i) {
        Object d2;
        k22 k22Var = (k22) this.g.get();
        if (k22Var == null) {
            return this.h.t(i);
        }
        d2 = p8.d(k22Var, i);
        return d2;
    }

    public final void u(nv0 nv0Var) {
        nv0 nv0Var2;
        k61.e(nv0Var, "listener");
        this.m.remove(nv0Var);
        if (!this.m.isEmpty() || (nv0Var2 = (nv0) this.l.get()) == null) {
            return;
        }
        this.h.w(nv0Var2);
    }

    public final void v(i iVar, x02 x02Var) {
        k61.e(iVar, "lifecycle");
        k61.e(x02Var, "pagingData");
        ci.b(m.a(iVar), null, null, new g(this.i.incrementAndGet(), x02Var, null), 3, null);
    }
}
