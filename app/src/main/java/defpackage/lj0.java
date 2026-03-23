package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class lj0 extends c80 {
    private long o;
    private boolean p;
    private y7 q;

    private final long k0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void o0(lj0 lj0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        lj0Var.n0(z);
    }

    public final void j0(boolean z) {
        long k0 = this.o - k0(z);
        this.o = k0;
        if (k0 <= 0 && this.p) {
            shutdown();
        }
    }

    public final void l0(xd0 xd0Var) {
        y7 y7Var = this.q;
        if (y7Var == null) {
            y7Var = new y7();
            this.q = y7Var;
        }
        y7Var.addLast(xd0Var);
    }

    protected long m0() {
        y7 y7Var = this.q;
        return (y7Var == null || y7Var.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void n0(boolean z) {
        this.o += k0(z);
        if (z) {
            return;
        }
        this.p = true;
    }

    public final boolean p0() {
        return this.o >= k0(true);
    }

    public final boolean q0() {
        y7 y7Var = this.q;
        if (y7Var != null) {
            return y7Var.isEmpty();
        }
        return true;
    }

    public final boolean r0() {
        xd0 xd0Var;
        y7 y7Var = this.q;
        if (y7Var == null || (xd0Var = (xd0) y7Var.w()) == null) {
            return false;
        }
        xd0Var.run();
        return true;
    }

    public abstract void shutdown();
}
