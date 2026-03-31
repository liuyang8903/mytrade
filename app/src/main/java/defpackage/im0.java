package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class im0 implements do0 {
    private final y72 a;

    public im0(y72 y72Var) {
        this.a = y72Var;
    }

    public static im0 a(y72 y72Var) {
        return new im0(y72Var);
    }

    public static String c(Context context) {
        return (String) w42.c(gm0.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.a.get());
    }
}
