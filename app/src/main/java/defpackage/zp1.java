package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zp1 extends yg0 {
    private final yg0 m;
    private final float n;

    public zp1(yg0 yg0Var, float f) {
        this.m = yg0Var;
        this.n = f;
    }

    @Override // defpackage.yg0
    boolean b() {
        return this.m.b();
    }

    @Override // defpackage.yg0
    public void d(float f, float f2, float f3, je2 je2Var) {
        this.m.d(f, f2 - this.n, f3, je2Var);
    }
}
