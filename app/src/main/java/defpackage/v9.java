package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class v9 {
    public static final a m = new a(null);
    public ik2 a;
    private final Handler b;
    private Runnable c;
    private final Object d;
    private long e;
    private final Executor f;
    private int g;
    private long h;
    private hk2 i;
    private boolean j;
    private final Runnable k;
    private final Runnable l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public v9(long j, TimeUnit timeUnit, Executor executor) {
        v11.e(timeUnit, "autoCloseTimeUnit");
        v11.e(executor, "autoCloseExecutor");
        this.b = new Handler(Looper.getMainLooper());
        this.d = new Object();
        this.e = timeUnit.toMillis(j);
        this.f = executor;
        this.h = SystemClock.uptimeMillis();
        this.k = new Runnable() { // from class: t9
            @Override // java.lang.Runnable
            public final void run() {
                v9.f(v9.this);
            }
        };
        this.l = new Runnable() { // from class: u9
            @Override // java.lang.Runnable
            public final void run() {
                v9.c(v9.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(v9 v9Var) {
        qu2 qu2Var;
        v11.e(v9Var, "this$0");
        synchronized (v9Var.d) {
            try {
                if (SystemClock.uptimeMillis() - v9Var.h < v9Var.e) {
                    return;
                }
                if (v9Var.g != 0) {
                    return;
                }
                Runnable runnable = v9Var.c;
                if (runnable != null) {
                    runnable.run();
                    qu2Var = qu2.a;
                } else {
                    qu2Var = null;
                }
                if (qu2Var == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                hk2 hk2Var = v9Var.i;
                if (hk2Var != null && hk2Var.isOpen()) {
                    hk2Var.close();
                }
                v9Var.i = null;
                qu2 qu2Var2 = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(v9 v9Var) {
        v11.e(v9Var, "this$0");
        v9Var.f.execute(v9Var.l);
    }

    public final void d() {
        synchronized (this.d) {
            try {
                this.j = true;
                hk2 hk2Var = this.i;
                if (hk2Var != null) {
                    hk2Var.close();
                }
                this.i = null;
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.d) {
            try {
                int i = this.g;
                if (i <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i2 = i - 1;
                this.g = i2;
                if (i2 == 0) {
                    if (this.i == null) {
                        return;
                    } else {
                        this.b.postDelayed(this.k, this.e);
                    }
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object g(lr0 lr0Var) {
        v11.e(lr0Var, "block");
        try {
            return lr0Var.g(j());
        } finally {
            e();
        }
    }

    public final hk2 h() {
        return this.i;
    }

    public final ik2 i() {
        ik2 ik2Var = this.a;
        if (ik2Var != null) {
            return ik2Var;
        }
        v11.r("delegateOpenHelper");
        return null;
    }

    public final hk2 j() {
        synchronized (this.d) {
            this.b.removeCallbacks(this.k);
            this.g++;
            if (this.j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            hk2 hk2Var = this.i;
            if (hk2Var != null && hk2Var.isOpen()) {
                return hk2Var;
            }
            hk2 H = i().H();
            this.i = H;
            return H;
        }
    }

    public final void k(ik2 ik2Var) {
        v11.e(ik2Var, "delegateOpenHelper");
        m(ik2Var);
    }

    public final void l(Runnable runnable) {
        v11.e(runnable, "onAutoClose");
        this.c = runnable;
    }

    public final void m(ik2 ik2Var) {
        v11.e(ik2Var, "<set-?>");
        this.a = ik2Var;
    }
}
