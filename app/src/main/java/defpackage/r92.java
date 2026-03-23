package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r92 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;

    public r92(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
    }

    public static r92 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3) {
        return new r92(ny1Var, ny1Var2, ny1Var3);
    }

    public static q92 c(Context context, String str, int i) {
        return new q92(context, str, i);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q92 get() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }
}
