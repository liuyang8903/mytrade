package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sb1 extends m90 implements yd0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(sb1.class, "runningWorkers$volatile");
    private final /* synthetic */ yd0 o;
    private final m90 p;
    private final int q;
    private final String r;
    private volatile /* synthetic */ int runningWorkers$volatile;
    private final td1 s;
    private final Object t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a implements Runnable {
        private Runnable m;

        public a(Runnable runnable) {
            this.m = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                try {
                    this.m.run();
                } catch (Throwable th) {
                    q90.a(fk0.m, th);
                }
                Runnable v0 = sb1.this.v0();
                if (v0 == null) {
                    return;
                }
                this.m = v0;
                i++;
                if (i >= 16 && sb1.this.p.o0(sb1.this)) {
                    sb1.this.p.m0(sb1.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sb1(m90 m90Var, int i, String str) {
        yd0 yd0Var = m90Var instanceof yd0 ? (yd0) m90Var : null;
        this.o = yd0Var == null ? sc0.a() : yd0Var;
        this.p = m90Var;
        this.q = i;
        this.r = str;
        this.s = new td1(false);
        this.t = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable v0() {
        while (true) {
            Runnable runnable = (Runnable) this.s.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.t) {
                u.decrementAndGet(this);
                if (this.s.c() == 0) {
                    return null;
                }
                u.incrementAndGet(this);
            }
        }
    }

    private final boolean w0() {
        synchronized (this.t) {
            if (u.get(this) >= this.q) {
                return false;
            }
            u.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.yd0
    public void E(long j, mj mjVar) {
        this.o.E(j, mjVar);
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        Runnable v0;
        this.s.a(runnable);
        if (u.get(this) >= this.q || !w0() || (v0 = v0()) == null) {
            return;
        }
        this.p.m0(this, new a(v0));
    }

    @Override // defpackage.m90
    public void n0(f90 f90Var, Runnable runnable) {
        Runnable v0;
        this.s.a(runnable);
        if (u.get(this) >= this.q || !w0() || (v0 = v0()) == null) {
            return;
        }
        this.p.n0(this, new a(v0));
    }

    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        tb1.a(i);
        return i >= this.q ? tb1.b(this, str) : super.q0(i, str);
    }

    @Override // defpackage.m90
    public String toString() {
        String str = this.r;
        if (str != null) {
            return str;
        }
        return this.p + ".limitedParallelism(" + this.q + ')';
    }

    @Override // defpackage.yd0
    public og0 w(long j, Runnable runnable, f90 f90Var) {
        return this.o.w(j, runnable, f90Var);
    }
}
