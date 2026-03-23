package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kf1 implements jl0 {
    private final ny1 a;
    private final ny1 b;

    public kf1(ny1 ny1Var, ny1 ny1Var2) {
        this.a = ny1Var;
        this.b = ny1Var2;
    }

    public static kf1 a(ny1 ny1Var, ny1 ny1Var2) {
        return new kf1(ny1Var, ny1Var2);
    }

    public static jf1 c(Context context, Object obj) {
        return new jf1(context, (x80) obj);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jf1 get() {
        return c((Context) this.a.get(), this.b.get());
    }
}
