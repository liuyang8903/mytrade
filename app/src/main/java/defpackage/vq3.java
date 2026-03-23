package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class vq3 implements ks3 {
    private static final vq3 a = new vq3();

    private vq3() {
    }

    public static vq3 c() {
        return a;
    }

    @Override // defpackage.ks3
    public final js3 a(Class cls) {
        if (!br3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (js3) br3.x(cls.asSubclass(br3.class)).y(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // defpackage.ks3
    public final boolean b(Class cls) {
        return br3.class.isAssignableFrom(cls);
    }
}
