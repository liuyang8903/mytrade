package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lb4 implements kb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;
    public static final t44 e;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.client.global_params", true);
        b = a2.f("measurement.service.global_params_in_payload", true);
        c = a2.f("measurement.service.clear_global_params_on_uninstall", true);
        d = a2.f("measurement.service.global_params", true);
        e = a2.d("measurement.id.service.global_params", 0L);
    }

    @Override // defpackage.kb4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.kb4
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }
}
