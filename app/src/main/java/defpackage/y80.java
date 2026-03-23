package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y80 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;

    public y80(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
    }

    public static y80 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3) {
        return new y80(ny1Var, ny1Var2, ny1Var3);
    }

    public static x80 c(Context context, p00 p00Var, p00 p00Var2) {
        return new x80(context, p00Var, p00Var2);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x80 get() {
        return c((Context) this.a.get(), (p00) this.b.get(), (p00) this.c.get());
    }
}
