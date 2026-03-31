package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ob4 implements nb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = a2.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = a2.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = a2.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // defpackage.nb4
    public final boolean a() {
        return ((Boolean) c.b()).booleanValue();
    }
}
