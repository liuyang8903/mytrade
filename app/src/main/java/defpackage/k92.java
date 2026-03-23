package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k92 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;

    public k92(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
    }

    public static k92 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4) {
        return new k92(ny1Var, ny1Var2, ny1Var3, ny1Var4);
    }

    public static x33 c(Context context, rj0 rj0Var, c92 c92Var, p00 p00Var) {
        return (x33) jw1.c(j92.a(context, rj0Var, c92Var, p00Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x33 get() {
        return c((Context) this.a.get(), (rj0) this.b.get(), (c92) this.c.get(), (p00) this.d.get());
    }
}
