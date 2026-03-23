package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vi0 {
    public static Object a(Object obj, Class cls) {
        if (obj instanceof vs0) {
            return cls.cast(obj);
        }
        if (obj instanceof ws0) {
            return a(((ws0) obj).e(), cls);
        }
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), vs0.class, ws0.class));
    }
}
