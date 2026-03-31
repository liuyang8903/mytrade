package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t51 implements do0 {
    private static final t51 b = new t51(null);
    private final Object a;

    private t51(Object obj) {
        this.a = obj;
    }

    public static do0 a(Object obj) {
        return new t51(w42.c(obj, "instance cannot be null"));
    }

    @Override // defpackage.y72
    public Object get() {
        return this.a;
    }
}
