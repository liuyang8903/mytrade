package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lk2 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;

    public lk2(y72 y72Var, y72 y72Var2, y72 y72Var3) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
    }

    public static lk2 a(y72 y72Var, y72 y72Var2, y72 y72Var3) {
        return new lk2(y72Var, y72Var2, y72Var3);
    }

    public static kk2 c(Context context, String str, int i) {
        return new kk2(context, str, i);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kk2 get() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }
}
