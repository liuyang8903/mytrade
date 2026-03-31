package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class uj2 extends vm0 {
    private final int p;
    private final int q;
    private final long r;
    private final String s;
    private v90 t = t0();

    public uj2(int i, int i2, long j, String str) {
        this.p = i;
        this.q = i2;
        this.r = j;
        this.s = str;
    }

    private final v90 t0() {
        return new v90(this.p, this.q, this.r, this.s);
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        v90.t(this.t, runnable, false, false, 6, null);
    }

    @Override // defpackage.m90
    public void n0(f90 f90Var, Runnable runnable) {
        v90.t(this.t, runnable, false, true, 2, null);
    }

    @Override // defpackage.vm0
    public Executor s0() {
        return this.t;
    }

    public final void u0(Runnable runnable, boolean z, boolean z2) {
        this.t.q(runnable, z, z2);
    }
}
