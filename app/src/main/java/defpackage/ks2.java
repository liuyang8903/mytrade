package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ks2 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;
    private final ny1 e;

    public ks2(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
        this.e = ny1Var5;
    }

    public static ks2 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        return new ks2(ny1Var, ny1Var2, ny1Var3, ny1Var4, ny1Var5);
    }

    public static is2 c(p00 p00Var, p00 p00Var2, a92 a92Var, nv2 nv2Var, c33 c33Var) {
        return new is2(p00Var, p00Var2, a92Var, nv2Var, c33Var);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public is2 get() {
        return c((p00) this.a.get(), (p00) this.b.get(), (a92) this.c.get(), (nv2) this.d.get(), (c33) this.e.get());
    }
}
