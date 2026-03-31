package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yl0 extends m90 {
    private long o;
    private boolean p;
    private v7 q;

    public static /* synthetic */ void t0(yl0 yl0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        yl0Var.s0(z);
    }

    private final long u0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void y0(yl0 yl0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        yl0Var.x0(z);
    }

    public final boolean A0() {
        v7 v7Var = this.q;
        if (v7Var != null) {
            return v7Var.isEmpty();
        }
        return true;
    }

    public abstract long B0();

    public final boolean C0() {
        ag0 ag0Var;
        v7 v7Var = this.q;
        if (v7Var == null || (ag0Var = (ag0) v7Var.x()) == null) {
            return false;
        }
        ag0Var.run();
        return true;
    }

    public boolean D0() {
        return false;
    }

    @Override // defpackage.m90
    public final m90 q0(int i, String str) {
        tb1.a(i);
        return tb1.b(this, str);
    }

    public final void s0(boolean z) {
        long u0 = this.o - u0(z);
        this.o = u0;
        if (u0 <= 0 && this.p) {
            shutdown();
        }
    }

    public abstract void shutdown();

    public final void v0(ag0 ag0Var) {
        v7 v7Var = this.q;
        if (v7Var == null) {
            v7Var = new v7();
            this.q = v7Var;
        }
        v7Var.addLast(ag0Var);
    }

    protected long w0() {
        v7 v7Var = this.q;
        return (v7Var == null || v7Var.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void x0(boolean z) {
        this.o += u0(z);
        if (z) {
            return;
        }
        this.p = true;
    }

    public final boolean z0() {
        return this.o >= u0(true);
    }
}
