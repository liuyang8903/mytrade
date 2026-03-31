package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rb4 implements qb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        b = a2.f("measurement.lifecycle.app_backgrounded_tracking", true);
        c = a2.f("measurement.lifecycle.app_in_background_parameter", false);
        d = a2.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // defpackage.qb4
    public final boolean a() {
        return ((Boolean) c.b()).booleanValue();
    }
}
