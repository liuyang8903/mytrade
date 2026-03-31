package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class ax0 implements ck1 {
    private static final ax0 a = new ax0();

    private ax0() {
    }

    public static ax0 c() {
        return a;
    }

    @Override // defpackage.ck1
    public bk1 a(Class cls) {
        if (!bx0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (bk1) bx0.u(cls.asSubclass(bx0.class)).i();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }

    @Override // defpackage.ck1
    public boolean b(Class cls) {
        return bx0.class.isAssignableFrom(cls);
    }
}
