package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r72 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;
    private final ny1 e;

    public r72(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
        this.e = ny1Var5;
    }

    public static r72 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        return new r72(ny1Var, ny1Var2, ny1Var3, ny1Var4, ny1Var5);
    }

    public static q72 c(p00 p00Var, p00 p00Var2, Object obj, Object obj2, ny1 ny1Var) {
        return new q72(p00Var, p00Var2, (sj0) obj, (q92) obj2, ny1Var);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q72 get() {
        return c((p00) this.a.get(), (p00) this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
