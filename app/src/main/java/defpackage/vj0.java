package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vj0 implements jl0 {
    private final ny1 a;

    public vj0(ny1 ny1Var) {
        this.a = ny1Var;
    }

    public static vj0 a(ny1 ny1Var) {
        return new vj0(ny1Var);
    }

    public static String c(Context context) {
        return (String) jw1.c(tj0.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.a.get());
    }
}
