package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class il0 {
    public static Object a(Object obj, Class cls) {
        if (obj instanceof xw0) {
            return cls.cast(obj);
        }
        if (obj instanceof yw0) {
            return a(((yw0) obj).e(), cls);
        }
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), xw0.class, yw0.class));
    }
}
