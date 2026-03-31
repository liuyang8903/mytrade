package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cu2 implements Runnable {
    private final q62 m;
    private final qs2 n;
    private final boolean o;
    private final int p;

    public cu2(q62 q62Var, qs2 qs2Var, boolean z, int i) {
        k61.e(q62Var, "processor");
        k61.e(qs2Var, "token");
        this.m = q62Var;
        this.n = qs2Var;
        this.o = z;
        this.p = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean r = this.o ? this.m.r(this.n, this.p) : this.m.s(this.n, this.p);
        ge1.e().a(ge1.i("StopWorkRunnable"), "StopWorkRunnable for " + this.n.a().b() + "; Processor.stopWork = " + r);
    }
}
