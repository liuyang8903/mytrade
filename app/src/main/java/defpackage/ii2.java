package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ii2 implements Runnable {
    private final mx1 m;
    private final gh2 n;
    private final boolean o;
    private final int p;

    public ii2(mx1 mx1Var, gh2 gh2Var, boolean z, int i) {
        v11.e(mx1Var, "processor");
        v11.e(gh2Var, "token");
        this.m = mx1Var;
        this.n = gh2Var;
        this.o = z;
        this.p = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean s = this.o ? this.m.s(this.n, this.p) : this.m.t(this.n, this.p);
        e91.e().a(e91.i("StopWorkRunnable"), "StopWorkRunnable for " + this.n.a().b() + "; Processor.stopWork = " + s);
    }
}
