package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import defpackage.dl3;
import defpackage.vh3;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dl3 {
    private final aj3 a;
    private final Context b;
    private final String c;
    private final WorkerParameters.a d;
    private final androidx.work.c e;
    private final kz2 f;
    private final androidx.work.a g;
    private final l10 h;
    private final et0 i;
    private final WorkDatabase j;
    private final bj3 k;
    private final le0 l;
    private final List m;
    private final String n;
    private final c40 o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private final androidx.work.a a;
        private final kz2 b;
        private final et0 c;
        private final WorkDatabase d;
        private final aj3 e;
        private final List f;
        private final Context g;
        private androidx.work.c h;
        private WorkerParameters.a i;

        public a(Context context, androidx.work.a aVar, kz2 kz2Var, et0 et0Var, WorkDatabase workDatabase, aj3 aj3Var, List list) {
            k61.e(context, "context");
            k61.e(aVar, "configuration");
            k61.e(kz2Var, "workTaskExecutor");
            k61.e(et0Var, "foregroundProcessor");
            k61.e(workDatabase, "workDatabase");
            k61.e(aj3Var, "workSpec");
            k61.e(list, "tags");
            this.a = aVar;
            this.b = kz2Var;
            this.c = et0Var;
            this.d = workDatabase;
            this.e = aj3Var;
            this.f = list;
            Context applicationContext = context.getApplicationContext();
            k61.d(applicationContext, "getApplicationContext(...)");
            this.g = applicationContext;
            this.i = new WorkerParameters.a();
        }

        public final dl3 a() {
            return new dl3(this);
        }

        public final Context b() {
            return this.g;
        }

        public final androidx.work.a c() {
            return this.a;
        }

        public final et0 d() {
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

        public final aj3 h() {
            return this.e;
        }

        public final kz2 i() {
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
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class b {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a extends b {
            private final c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c.a aVar) {
                super(null);
                k61.e(aVar, "result");
                this.a = aVar;
            }

            public final c.a a() {
                return this.a;
            }

            public /* synthetic */ a(c.a aVar, int i, qc0 qc0Var) {
                this((i & 1) != 0 ? new c.a.C0055a() : aVar);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: dl3$b$b, reason: collision with other inner class name */
        public static final class C0088b extends b {
            private final c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0088b(c.a aVar) {
                super(null);
                k61.e(aVar, "result");
                this.a = aVar;
            }

            public final c.a a() {
                return this.a;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class c extends b {
            private final int a;

            public c(int i) {
                super(null);
                this.a = i;
            }

            public final int a() {
                return this.a;
            }

            public /* synthetic */ c(int i, int i2, qc0 qc0Var) {
                this((i2 & 1) != 0 ? -256 : i);
            }
        }

        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ dl3 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(dl3 dl3Var, s80 s80Var) {
                super(2, s80Var);
                this.o = dl3Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.o, s80Var);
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
                dl3 dl3Var = this.o;
                this.n = 1;
                Object v = dl3Var.v(this);
                return v == e ? e : v;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        c(s80 s80Var) {
            super(2, s80Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean r(b bVar, dl3 dl3Var) {
            boolean u;
            if (bVar instanceof b.C0088b) {
                u = dl3Var.r(((b.C0088b) bVar).a());
            } else if (bVar instanceof b.a) {
                dl3Var.y(((b.a) bVar).a());
                u = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new yv1();
                }
                u = dl3Var.u(((b.c) bVar).a());
            }
            return Boolean.valueOf(u);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return dl3.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            String str;
            final b aVar;
            Object e = l61.e();
            int i = this.n;
            int i2 = 1;
            c.a aVar2 = null;
            byte b = 0;
            byte b2 = 0;
            byte b3 = 0;
            try {
                if (i == 0) {
                    bf2.b(obj);
                    c40 c40Var = dl3.this.o;
                    a aVar3 = new a(dl3.this, null);
                    this.n = 1;
                    obj = ai.e(c40Var, aVar3, this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                aVar = (b) obj;
            } catch (zk3 e2) {
                aVar = new b.c(e2.a());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i2, b3 == true ? 1 : 0);
            } catch (Throwable th) {
                str = fl3.a;
                ge1.e().d(str, "Unexpected error in WorkerWrapper", th);
                aVar = new b.a(b2 == true ? 1 : 0, i2, b == true ? 1 : 0);
            }
            WorkDatabase workDatabase = dl3.this.j;
            final dl3 dl3Var = dl3.this;
            Object N = workDatabase.N(new Callable() { // from class: el3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean r;
                    r = dl3.c.r(dl3.b.this, dl3Var);
                    return r;
                }
            });
            k61.d(N, "runInTransaction(...)");
            return N;
        }

        @Override // defpackage.bw0
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return dl3.this.v(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends nw2 implements bw0 {
        int n;
        final /* synthetic */ androidx.work.c p;
        final /* synthetic */ ft0 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.work.c cVar, ft0 ft0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = cVar;
            this.q = ft0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return dl3.this.new e(this.p, this.q, s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        
            if (defpackage.rh3.b(r4, r5, r6, r7, r8, r9) == r0) goto L16;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r10.n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r11)
                return r11
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                defpackage.bf2.b(r11)
                r9 = r10
                goto L42
            L1f:
                defpackage.bf2.b(r11)
                dl3 r11 = defpackage.dl3.this
                android.content.Context r4 = defpackage.dl3.d(r11)
                dl3 r11 = defpackage.dl3.this
                aj3 r5 = r11.m()
                androidx.work.c r6 = r10.p
                ft0 r7 = r10.q
                dl3 r11 = defpackage.dl3.this
                kz2 r8 = defpackage.dl3.f(r11)
                r10.n = r3
                r9 = r10
                java.lang.Object r11 = defpackage.rh3.b(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L42
                goto L7b
            L42:
                java.lang.String r11 = defpackage.fl3.a()
                dl3 r1 = defpackage.dl3.this
                ge1 r3 = defpackage.ge1.e()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Starting work for "
                r4.append(r5)
                aj3 r1 = r1.m()
                java.lang.String r1 = r1.c
                r4.append(r1)
                java.lang.String r1 = r4.toString()
                r3.a(r11, r1)
                androidx.work.c r11 = r9.p
                mc1 r11 = r11.m()
                java.lang.String r1 = "startWork(...)"
                defpackage.k61.d(r11, r1)
                androidx.work.c r1 = r9.p
                r9.n = r2
                java.lang.Object r11 = defpackage.fl3.d(r11, r1, r10)
                if (r11 != r0) goto L7c
            L7b:
                return r0
            L7c:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: dl3.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((e) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public dl3(a aVar) {
        c40 b2;
        k61.e(aVar, "builder");
        aj3 h = aVar.h();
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
        this.k = g.W();
        this.l = g.R();
        List f = aVar.f();
        this.m = f;
        this.n = k(f);
        b2 = y71.b(null, 1, null);
        this.o = b2;
    }

    private final boolean A() {
        Object N = this.j.N(new Callable() { // from class: cl3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean B;
                B = dl3.B(dl3.this);
                return B;
            }
        });
        k61.d(N, "runInTransaction(...)");
        return ((Boolean) N).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B(dl3 dl3Var) {
        boolean z;
        if (dl3Var.k.q(dl3Var.c) == vh3.c.m) {
            dl3Var.k.i(vh3.c.n, dl3Var.c);
            dl3Var.k.w(dl3Var.c);
            dl3Var.k.h(dl3Var.c, -256);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private final String k(List list) {
        return "Work [ id=" + this.c + ", tags={ " + j20.c0(list, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    private final boolean n(c.a aVar) {
        String str;
        String str2;
        String str3;
        if (aVar instanceof c.a.C0056c) {
            str3 = fl3.a;
            ge1.e().f(str3, "Worker result SUCCESS for " + this.n);
            return this.a.o() ? t() : z(aVar);
        }
        if (aVar instanceof c.a.b) {
            str2 = fl3.a;
            ge1.e().f(str2, "Worker result RETRY for " + this.n);
            return s(-256);
        }
        str = fl3.a;
        ge1.e().f(str, "Worker result FAILURE for " + this.n);
        if (this.a.o()) {
            return t();
        }
        if (aVar == null) {
            aVar = new c.a.C0055a();
        }
        return y(aVar);
    }

    private final void p(String str) {
        List o = j20.o(str);
        while (!o.isEmpty()) {
            String str2 = (String) j20.D(o);
            if (this.k.q(str2) != vh3.c.r) {
                this.k.i(vh3.c.p, str2);
            }
            o.addAll(this.l.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(c.a aVar) {
        vh3.c q = this.k.q(this.c);
        this.j.V().a(this.c);
        if (q == null) {
            return false;
        }
        if (q == vh3.c.n) {
            return n(aVar);
        }
        if (q.e()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int i) {
        this.k.i(vh3.c.m, this.c);
        this.k.l(this.c, this.h.a());
        this.k.y(this.c, this.a.i());
        this.k.c(this.c, -1L);
        this.k.h(this.c, i);
        return true;
    }

    private final boolean t() {
        this.k.l(this.c, this.h.a());
        this.k.i(vh3.c.m, this.c);
        this.k.s(this.c);
        this.k.y(this.c, this.a.i());
        this.k.b(this.c);
        this.k.c(this.c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i) {
        String str;
        String str2;
        String str3;
        if (k61.a(this.a.f(), Boolean.TRUE)) {
            str3 = fl3.a;
            ge1.e().a(str3, "Worker " + this.a.c + " was interrupted. Backing off.");
            s(i);
            return true;
        }
        vh3.c q = this.k.q(this.c);
        if (q == null || q.e()) {
            str = fl3.a;
            ge1.e().a(str, "Status for " + this.c + " is " + q + " ; not doing any work");
            return false;
        }
        str2 = fl3.a;
        ge1.e().a(str2, "Status for " + this.c + " is " + q + "; not doing any work and rescheduling for later execution");
        this.k.i(vh3.c.m, this.c);
        this.k.h(this.c, i);
        this.k.c(this.c, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(defpackage.s80 r23) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl3.v(s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(dl3 dl3Var) {
        String str;
        String str2;
        aj3 aj3Var = dl3Var.a;
        if (aj3Var.b != vh3.c.m) {
            str2 = fl3.a;
            ge1.e().a(str2, dl3Var.a.c + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!aj3Var.o() && !dl3Var.a.n()) || dl3Var.h.a() >= dl3Var.a.c()) {
            return Boolean.FALSE;
        }
        ge1 e2 = ge1.e();
        str = fl3.a;
        e2.a(str, "Delaying execution for " + dl3Var.a.c + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 x(androidx.work.c cVar, boolean z, String str, dl3 dl3Var, Throwable th) {
        if (th instanceof zk3) {
            cVar.n(((zk3) th).a());
        }
        if (z && str != null) {
            dl3Var.g.n().c(str, dl3Var.a.hashCode());
        }
        return b83.a;
    }

    private final boolean z(c.a aVar) {
        String str;
        this.k.i(vh3.c.o, this.c);
        k61.c(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.b e2 = ((c.a.C0056c) aVar).e();
        k61.d(e2, "getOutputData(...)");
        this.k.k(this.c, e2);
        long a2 = this.h.a();
        for (String str2 : this.l.a(this.c)) {
            if (this.k.q(str2) == vh3.c.q && this.l.b(str2)) {
                str = fl3.a;
                ge1.e().f(str, "Setting status to enqueued for " + str2);
                this.k.i(vh3.c.m, str2);
                this.k.l(str2, a2);
            }
        }
        return false;
    }

    public final uh3 l() {
        return hk3.a(this.a);
    }

    public final aj3 m() {
        return this.a;
    }

    public final void o(int i) {
        this.o.e(new zk3(i));
    }

    public final mc1 q() {
        c40 b2;
        m90 a2 = this.f.a();
        b2 = y71.b(null, 1, null);
        return tc1.k(a2.U(b2), null, new c(null), 2, null);
    }

    public final boolean y(c.a aVar) {
        k61.e(aVar, "result");
        p(this.c);
        androidx.work.b e2 = ((c.a.C0055a) aVar).e();
        k61.d(e2, "getOutputData(...)");
        this.k.y(this.c, this.a.i());
        this.k.k(this.c, e2);
        return false;
    }
}
