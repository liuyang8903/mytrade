package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t61 extends c80 implements ac0 {
    private static final AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(t61.class, "runningWorkers");
    private final c80 o;
    private final int p;
    private final /* synthetic */ ac0 q;
    private final r81 r;
    private volatile int runningWorkers;
    private final Object s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                    g80.a(sh0.m, th);
                }
                Runnable l0 = t61.this.l0();
                if (l0 == null) {
                    return;
                }
                this.m = l0;
                i++;
                if (i >= 16 && t61.this.o.h0(t61.this)) {
                    t61.this.o.X(t61.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t61(c80 c80Var, int i) {
        this.o = c80Var;
        this.p = i;
        ac0 ac0Var = c80Var instanceof ac0 ? (ac0) c80Var : null;
        this.q = ac0Var == null ? ua0.a() : ac0Var;
        this.r = new r81(false);
        this.s = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable l0() {
        while (true) {
            Runnable runnable = (Runnable) this.r.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.s) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = t;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.r.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    private final boolean m0() {
        synchronized (this.s) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = t;
            if (atomicIntegerFieldUpdater.get(this) >= this.p) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        Runnable l0;
        this.r.a(runnable);
        if (t.get(this) >= this.p || !m0() || (l0 = l0()) == null) {
            return;
        }
        this.o.X(this, new a(l0));
    }

    @Override // defpackage.c80
    public void g0(z70 z70Var, Runnable runnable) {
        Runnable l0;
        this.r.a(runnable);
        if (t.get(this) >= this.p || !m0() || (l0 = l0()) == null) {
            return;
        }
        this.o.g0(this, new a(l0));
    }

    @Override // defpackage.ac0
    public void x(long j, wi wiVar) {
        this.q.x(j, wiVar);
    }
}
