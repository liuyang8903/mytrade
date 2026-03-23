package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class d92 extends gk0 {
    private final int p;
    private final int q;
    private final long r;
    private final String s;
    private k80 t = k0();

    public d92(int i, int i2, long j, String str) {
        this.p = i;
        this.q = i2;
        this.r = j;
        this.s = str;
    }

    private final k80 k0() {
        return new k80(this.p, this.q, this.r, this.s);
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        k80.q(this.t, runnable, null, false, 6, null);
    }

    @Override // defpackage.c80
    public void g0(z70 z70Var, Runnable runnable) {
        k80.q(this.t, runnable, null, true, 2, null);
    }

    @Override // defpackage.gk0
    public Executor j0() {
        return this.t;
    }

    public final void l0(Runnable runnable, en2 en2Var, boolean z) {
        this.t.n(runnable, en2Var, z);
    }
}
