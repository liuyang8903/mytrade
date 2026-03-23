package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lv3 implements kv3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = a2.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = a2.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = a2.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // defpackage.kv3
    public final boolean a() {
        return ((Boolean) c.b()).booleanValue();
    }
}
