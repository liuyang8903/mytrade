package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c23 implements do0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private static final c23 a = new c23();
    }

    public static c23 a() {
        return a.a;
    }

    public static i10 c() {
        return (i10) w42.c(a23.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i10 get() {
        return c();
    }
}
