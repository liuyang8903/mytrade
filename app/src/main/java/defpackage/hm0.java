package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hm0 implements do0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private static final hm0 a = new hm0();
    }

    public static hm0 a() {
        return a.a;
    }

    public static String b() {
        return (String) w42.c(gm0.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.y72
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
