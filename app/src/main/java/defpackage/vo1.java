package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vo1 extends m90 implements yd0 {
    private final /* synthetic */ yd0 o;
    private final m90 p;
    private final String q;

    /* JADX WARN: Multi-variable type inference failed */
    public vo1(m90 m90Var, String str) {
        yd0 yd0Var = m90Var instanceof yd0 ? (yd0) m90Var : null;
        this.o = yd0Var == null ? sc0.a() : yd0Var;
        this.p = m90Var;
        this.q = str;
    }

    @Override // defpackage.yd0
    public void E(long j, mj mjVar) {
        this.o.E(j, mjVar);
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        this.p.m0(f90Var, runnable);
    }

    @Override // defpackage.m90
    public void n0(f90 f90Var, Runnable runnable) {
        this.p.n0(f90Var, runnable);
    }

    @Override // defpackage.m90
    public boolean o0(f90 f90Var) {
        return this.p.o0(f90Var);
    }

    @Override // defpackage.m90
    public String toString() {
        return this.q;
    }

    @Override // defpackage.yd0
    public og0 w(long j, Runnable runnable, f90 f90Var) {
        return this.o.w(j, runnable, f90Var);
    }
}
