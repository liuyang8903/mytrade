package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ka0 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;

    public ka0(y72 y72Var, y72 y72Var2, y72 y72Var3) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
    }

    public static ka0 a(y72 y72Var, y72 y72Var2, y72 y72Var3) {
        return new ka0(y72Var, y72Var2, y72Var3);
    }

    public static ja0 c(Context context, i10 i10Var, i10 i10Var2) {
        return new ja0(context, i10Var, i10Var2);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ja0 get() {
        return c((Context) this.a.get(), (i10) this.b.get(), (i10) this.c.get());
    }
}
