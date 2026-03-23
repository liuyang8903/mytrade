package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i92 implements jl0 {
    private final ny1 a;

    public i92(ny1 ny1Var) {
        this.a = ny1Var;
    }

    public static c92 a(p00 p00Var) {
        return (c92) jw1.c(h92.a(p00Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static i92 b(ny1 ny1Var) {
        return new i92(ny1Var);
    }

    @Override // defpackage.ny1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public c92 get() {
        return a((p00) this.a.get());
    }
}
