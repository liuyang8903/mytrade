package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class bk2 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;
    private final y72 d;

    public bk2(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
        this.d = y72Var4;
    }

    public static bk2 a(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4) {
        return new bk2(y72Var, y72Var2, y72Var3, y72Var4);
    }

    public static xi3 c(Context context, em0 em0Var, tj2 tj2Var, i10 i10Var) {
        return (xi3) w42.c(ak2.a(context, em0Var, tj2Var, i10Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xi3 get() {
        return c((Context) this.a.get(), (em0) this.b.get(), (tj2) this.c.get(), (i10) this.d.get());
    }
}
