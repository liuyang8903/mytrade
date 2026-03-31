package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y64 implements n84 {
    private static final y64 a = new y64();

    private y64() {
    }

    public static y64 c() {
        return a;
    }

    @Override // defpackage.n84
    public final m84 a(Class cls) {
        if (!e74.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (m84) e74.x(cls.asSubclass(e74.class)).y(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // defpackage.n84
    public final boolean b(Class cls) {
        return e74.class.isAssignableFrom(cls);
    }
}
