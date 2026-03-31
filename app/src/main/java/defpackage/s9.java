package defpackage;

import android.os.SystemClock;
import defpackage.p71;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s9 {
    public static final a l = new a(null);
    private final b a;
    private hw2 b;
    private w90 c;
    private lv0 d;
    private final Object e;
    private final long f;
    private final AtomicInteger g;
    private AtomicLong h;
    private fw2 i;
    private boolean j;
    private p71 k;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        long a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return s9.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                long j = s9.this.f;
                this.n = 1;
                if (zd0.b(j, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            s9.this.e();
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public s9(long j, TimeUnit timeUnit, b bVar) {
        k61.e(timeUnit, "timeUnit");
        k61.e(bVar, "watch");
        this.a = bVar;
        this.e = new Object();
        this.f = timeUnit.toMillis(j);
        this.g = new AtomicInteger(0);
        this.h = new AtomicLong(bVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        synchronized (this.e) {
            try {
                if (this.a.a() - this.h.get() < this.f) {
                    return;
                }
                if (this.g.get() != 0) {
                    return;
                }
                lv0 lv0Var = this.d;
                if (lv0Var == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                lv0Var.invoke();
                fw2 fw2Var = this.i;
                if (fw2Var != null && fw2Var.isOpen()) {
                    fw2Var.close();
                }
                this.i = null;
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.e) {
            try {
                this.j = true;
                p71 p71Var = this.k;
                if (p71Var != null) {
                    p71.a.a(p71Var, null, 1, null);
                }
                this.k = null;
                fw2 fw2Var = this.i;
                if (fw2Var != null) {
                    fw2Var.close();
                }
                this.i = null;
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        w90 w90Var;
        p71 b2;
        int decrementAndGet = this.g.decrementAndGet();
        if (decrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.h.set(this.a.a());
        if (decrementAndGet == 0) {
            w90 w90Var2 = this.c;
            if (w90Var2 == null) {
                k61.r("coroutineScope");
                w90Var = null;
            } else {
                w90Var = w90Var2;
            }
            b2 = ci.b(w90Var, null, null, new c(null), 3, null);
            this.k = b2;
        }
    }

    public final Object h(nv0 nv0Var) {
        k61.e(nv0Var, "block");
        try {
            return nv0Var.invoke(j());
        } finally {
            g();
        }
    }

    public final fw2 i() {
        return this.i;
    }

    public final fw2 j() {
        p71 p71Var = this.k;
        hw2 hw2Var = null;
        if (p71Var != null) {
            p71.a.a(p71Var, null, 1, null);
        }
        this.k = null;
        this.g.incrementAndGet();
        if (this.j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.e) {
            fw2 fw2Var = this.i;
            if (fw2Var != null && fw2Var.isOpen()) {
                return fw2Var;
            }
            hw2 hw2Var2 = this.b;
            if (hw2Var2 == null) {
                k61.r("delegateOpenHelper");
            } else {
                hw2Var = hw2Var2;
            }
            fw2 O = hw2Var.O();
            this.i = O;
            return O;
        }
    }

    public final void k(w90 w90Var) {
        k61.e(w90Var, "coroutineScope");
        this.c = w90Var;
    }

    public final void l(hw2 hw2Var) {
        k61.e(hw2Var, "delegateOpenHelper");
        if (hw2Var instanceof x9) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.b = hw2Var;
    }

    public final void m(lv0 lv0Var) {
        k61.e(lv0Var, "onAutoClose");
        this.d = lv0Var;
    }

    public /* synthetic */ s9(long j, TimeUnit timeUnit, b bVar, int i, qc0 qc0Var) {
        this(j, timeUnit, (i & 4) != 0 ? new b() { // from class: r9
            @Override // s9.b
            public final long a() {
                long b2;
                b2 = s9.b();
                return b2;
            }
        } : bVar);
    }
}
