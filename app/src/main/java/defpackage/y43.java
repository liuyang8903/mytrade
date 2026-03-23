package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import defpackage.y43;
import defpackage.z23;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y43 {
    private final a43 a;
    private final Context b;
    private final String c;
    private final WorkerParameters.a d;
    private final androidx.work.c e;
    private final hn2 f;
    private final androidx.work.a g;
    private final s00 h;
    private final hp0 i;
    private final WorkDatabase j;
    private final b43 k;
    private final pc0 l;
    private final List m;
    private final String n;
    private final c30 o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private final androidx.work.a a;
        private final hn2 b;
        private final hp0 c;
        private final WorkDatabase d;
        private final a43 e;
        private final List f;
        private final Context g;
        private androidx.work.c h;
        private WorkerParameters.a i;

        public a(Context context, androidx.work.a aVar, hn2 hn2Var, hp0 hp0Var, WorkDatabase workDatabase, a43 a43Var, List list) {
            v11.e(context, "context");
            v11.e(aVar, "configuration");
            v11.e(hn2Var, "workTaskExecutor");
            v11.e(hp0Var, "foregroundProcessor");
            v11.e(workDatabase, "workDatabase");
            v11.e(a43Var, "workSpec");
            v11.e(list, "tags");
            this.a = aVar;
            this.b = hn2Var;
            this.c = hp0Var;
            this.d = workDatabase;
            this.e = a43Var;
            this.f = list;
            Context applicationContext = context.getApplicationContext();
            v11.d(applicationContext, "context.applicationContext");
            this.g = applicationContext;
            this.i = new WorkerParameters.a();
        }

        public final y43 a() {
            return new y43(this);
        }

        public final Context b() {
            return this.g;
        }

        public final androidx.work.a c() {
            return this.a;
        }

        public final hp0 d() {
            return this.c;
        }

        public final WorkerParameters.a e() {
            return this.i;
        }

        public final List f() {
            return this.f;
        }

        public final WorkDatabase g() {
            return this.d;
        }

        public final a43 h() {
            return this.e;
        }

        public final hn2 i() {
            return this.b;
        }

        public final androidx.work.c j() {
            return this.h;
        }

        public final a k(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.i = aVar;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static abstract class b {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends b {
            private final c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c.a aVar) {
                super(null);
                v11.e(aVar, "result");
                this.a = aVar;
            }

            public final c.a a() {
                return this.a;
            }

            public /* synthetic */ a(c.a aVar, int i, sa0 sa0Var) {
                this((i & 1) != 0 ? new c.a.C0056a() : aVar);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: y43$b$b, reason: collision with other inner class name */
        public static final class C0189b extends b {
            private final c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0189b(c.a aVar) {
                super(null);
                v11.e(aVar, "result");
                this.a = aVar;
            }

            public final c.a a() {
                return this.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class c extends b {
            private final int a;

            public c(int i) {
                super(null);
                this.a = i;
            }

            public final int a() {
                return this.a;
            }

            public /* synthetic */ c(int i, int i2, sa0 sa0Var) {
                this((i2 & 1) != 0 ? -256 : i);
            }
        }

        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            final /* synthetic */ y43 r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(y43 y43Var, n70 n70Var) {
                super(2, n70Var);
                this.r = y43Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new a(this.r, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                    return obj;
                }
                g52.b(obj);
                y43 y43Var = this.r;
                this.q = 1;
                Object v = y43Var.v(this);
                return v == c ? c : v;
            }
        }

        c(n70 n70Var) {
            super(2, n70Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean D(b bVar, y43 y43Var) {
            boolean u;
            if (bVar instanceof b.C0189b) {
                u = y43Var.r(((b.C0189b) bVar).a());
            } else if (bVar instanceof b.a) {
                y43Var.x(((b.a) bVar).a());
                u = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new bo1();
                }
                u = y43Var.u(((b.c) bVar).a());
            }
            return Boolean.valueOf(u);
        }

        @Override // defpackage.zr0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((c) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return y43.this.new c(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            String str;
            final b aVar;
            Object c = w11.c();
            int i = this.q;
            int i2 = 1;
            c.a aVar2 = null;
            byte b = 0;
            byte b2 = 0;
            byte b3 = 0;
            try {
                if (i == 0) {
                    g52.b(obj);
                    c30 c30Var = y43.this.o;
                    a aVar3 = new a(y43.this, null);
                    this.q = 1;
                    obj = nh.c(c30Var, aVar3, this);
                    if (obj == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                aVar = (b) obj;
            } catch (v43 e) {
                aVar = new b.c(e.a());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i2, b3 == true ? 1 : 0);
            } catch (Throwable th) {
                str = a53.a;
                e91.e().d(str, "Unexpected error in WorkerWrapper", th);
                aVar = new b.a(b2 == true ? 1 : 0, i2, b == true ? 1 : 0);
            }
            WorkDatabase workDatabase = y43.this.j;
            final y43 y43Var = y43.this;
            Object B = workDatabase.B(new Callable() { // from class: z43
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean D;
                    D = y43.c.D(y43.b.this, y43Var);
                    return D;
                }
            });
            v11.d(B, "workDatabase.runInTransa…          }\n            )");
            return B;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        d(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return y43.this.v(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends z41 implements lr0 {
        final /* synthetic */ androidx.work.c n;
        final /* synthetic */ boolean o;
        final /* synthetic */ String p;
        final /* synthetic */ y43 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.work.c cVar, boolean z, String str, y43 y43Var) {
            super(1);
            this.n = cVar;
            this.o = z;
            this.p = str;
            this.q = y43Var;
        }

        public final void a(Throwable th) {
            if (th instanceof v43) {
                this.n.n(((v43) th).a());
            }
            if (!this.o || this.p == null) {
                return;
            }
            this.q.g.n().c(this.p, this.q.m().hashCode());
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class f extends mk2 implements zr0 {
        int q;
        final /* synthetic */ androidx.work.c s;
        final /* synthetic */ ip0 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.work.c cVar, ip0 ip0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = cVar;
            this.t = ip0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((f) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return y43.this.new f(this.s, this.t, n70Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        
            if (defpackage.u23.b(r4, r5, r6, r7, r8, r9) == r0) goto L16;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r10.q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.g52.b(r11)
                return r11
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                defpackage.g52.b(r11)
                r9 = r10
                goto L42
            L1f:
                defpackage.g52.b(r11)
                y43 r11 = defpackage.y43.this
                android.content.Context r4 = defpackage.y43.c(r11)
                y43 r11 = defpackage.y43.this
                a43 r5 = r11.m()
                androidx.work.c r6 = r10.s
                ip0 r7 = r10.t
                y43 r11 = defpackage.y43.this
                hn2 r8 = defpackage.y43.f(r11)
                r10.q = r3
                r9 = r10
                java.lang.Object r11 = defpackage.u23.b(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L42
                goto L7b
            L42:
                java.lang.String r11 = defpackage.a53.a()
                y43 r1 = defpackage.y43.this
                e91 r3 = defpackage.e91.e()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Starting work for "
                r4.append(r5)
                a43 r1 = r1.m()
                java.lang.String r1 = r1.c
                r4.append(r1)
                java.lang.String r1 = r4.toString()
                r3.a(r11, r1)
                androidx.work.c r11 = r9.s
                j71 r11 = r11.m()
                java.lang.String r1 = "worker.startWork()"
                defpackage.v11.d(r11, r1)
                androidx.work.c r1 = r9.s
                r9.q = r2
                java.lang.Object r11 = defpackage.a53.d(r11, r1, r10)
                if (r11 != r0) goto L7c
            L7b:
                return r0
            L7c:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: y43.f.x(java.lang.Object):java.lang.Object");
        }
    }

    public y43(a aVar) {
        c30 b2;
        v11.e(aVar, "builder");
        a43 h = aVar.h();
        this.a = h;
        this.b = aVar.b();
        this.c = h.a;
        this.d = aVar.e();
        this.e = aVar.j();
        this.f = aVar.i();
        androidx.work.a c2 = aVar.c();
        this.g = c2;
        this.h = c2.a();
        this.i = aVar.d();
        WorkDatabase g = aVar.g();
        this.j = g;
        this.k = g.K();
        this.l = g.F();
        List f2 = aVar.f();
        this.m = f2;
        this.n = k(f2);
        b2 = e31.b(null, 1, null);
        this.o = b2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A(y43 y43Var) {
        boolean z;
        if (y43Var.k.q(y43Var.c) == z23.c.ENQUEUED) {
            y43Var.k.i(z23.c.RUNNING, y43Var.c);
            y43Var.k.w(y43Var.c);
            y43Var.k.h(y43Var.c, -256);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private final String k(List list) {
        return "Work [ id=" + this.c + ", tags={ " + j10.X(list, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    private final boolean n(c.a aVar) {
        String str;
        String str2;
        String str3;
        if (aVar instanceof c.a.C0057c) {
            str3 = a53.a;
            e91.e().f(str3, "Worker result SUCCESS for " + this.n);
            return this.a.n() ? t() : y(aVar);
        }
        if (aVar instanceof c.a.b) {
            str2 = a53.a;
            e91.e().f(str2, "Worker result RETRY for " + this.n);
            return s(-256);
        }
        str = a53.a;
        e91.e().f(str, "Worker result FAILURE for " + this.n);
        if (this.a.n()) {
            return t();
        }
        if (aVar == null) {
            aVar = new c.a.C0056a();
        }
        return x(aVar);
    }

    private final void p(String str) {
        List m = j10.m(str);
        while (!m.isEmpty()) {
            String str2 = (String) j10.A(m);
            if (this.k.q(str2) != z23.c.CANCELLED) {
                this.k.i(z23.c.FAILED, str2);
            }
            m.addAll(this.l.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(c.a aVar) {
        z23.c q = this.k.q(this.c);
        this.j.J().a(this.c);
        if (q == null) {
            return false;
        }
        if (q == z23.c.RUNNING) {
            return n(aVar);
        }
        if (q.b()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int i) {
        this.k.i(z23.c.ENQUEUED, this.c);
        this.k.l(this.c, this.h.a());
        this.k.y(this.c, this.a.h());
        this.k.c(this.c, -1L);
        this.k.h(this.c, i);
        return true;
    }

    private final boolean t() {
        this.k.l(this.c, this.h.a());
        this.k.i(z23.c.ENQUEUED, this.c);
        this.k.s(this.c);
        this.k.y(this.c, this.a.h());
        this.k.b(this.c);
        this.k.c(this.c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i) {
        String str;
        String str2;
        z23.c q = this.k.q(this.c);
        if (q == null || q.b()) {
            str = a53.a;
            e91.e().a(str, "Status for " + this.c + " is " + q + " ; not doing any work");
            return false;
        }
        str2 = a53.a;
        e91.e().a(str2, "Status for " + this.c + " is " + q + "; not doing any work and rescheduling for later execution");
        this.k.i(z23.c.ENQUEUED, this.c);
        this.k.h(this.c, i);
        this.k.c(this.c, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(defpackage.n70 r23) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y43.v(n70):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(y43 y43Var) {
        String str;
        String str2;
        a43 a43Var = y43Var.a;
        if (a43Var.b != z23.c.ENQUEUED) {
            str2 = a53.a;
            e91.e().a(str2, y43Var.a.c + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!a43Var.n() && !y43Var.a.m()) || y43Var.h.a() >= y43Var.a.c()) {
            return Boolean.FALSE;
        }
        e91 e2 = e91.e();
        str = a53.a;
        e2.a(str, "Delaying execution for " + y43Var.a.c + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    private final boolean y(c.a aVar) {
        String str;
        this.k.i(z23.c.SUCCEEDED, this.c);
        v11.c(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.b e2 = ((c.a.C0057c) aVar).e();
        v11.d(e2, "success.outputData");
        this.k.k(this.c, e2);
        long a2 = this.h.a();
        for (String str2 : this.l.a(this.c)) {
            if (this.k.q(str2) == z23.c.BLOCKED && this.l.b(str2)) {
                str = a53.a;
                e91.e().f(str, "Setting status to enqueued for " + str2);
                this.k.i(z23.c.ENQUEUED, str2);
                this.k.l(str2, a2);
            }
        }
        return false;
    }

    private final boolean z() {
        Object B = this.j.B(new Callable() { // from class: x43
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean A;
                A = y43.A(y43.this);
                return A;
            }
        });
        v11.d(B, "workDatabase.runInTransa…e\n            }\n        )");
        return ((Boolean) B).booleanValue();
    }

    public final x23 l() {
        return g43.a(this.a);
    }

    public final a43 m() {
        return this.a;
    }

    public final void o(int i) {
        this.o.c(new v43(i));
    }

    public final j71 q() {
        c30 b2;
        c80 a2 = this.f.a();
        b2 = e31.b(null, 1, null);
        return q71.k(a2.N(b2), null, new c(null), 2, null);
    }

    public final boolean x(c.a aVar) {
        v11.e(aVar, "result");
        p(this.c);
        androidx.work.b e2 = ((c.a.C0056a) aVar).e();
        v11.d(e2, "failure.outputData");
        this.k.y(this.c, this.a.h());
        this.k.k(this.c, e2);
        return false;
    }
}
