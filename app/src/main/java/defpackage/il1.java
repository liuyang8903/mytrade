package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class il1 implements do0 {
    private final y72 a;
    private final y72 b;

    public il1(y72 y72Var, y72 y72Var2) {
        this.a = y72Var;
        this.b = y72Var2;
    }

    public static il1 a(y72 y72Var, y72 y72Var2) {
        return new il1(y72Var, y72Var2);
    }

    public static hl1 c(Context context, Object obj) {
        return new hl1(context, (ja0) obj);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hl1 get() {
        return c((Context) this.a.get(), this.b.get());
    }
}
