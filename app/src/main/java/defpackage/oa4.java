package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class oa4 implements na4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.client.consent_state_v1", true);
        b = a2.f("measurement.client.3p_consent_state_v1", true);
        c = a2.f("measurement.service.consent_state_v1_W36", true);
        d = a2.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // defpackage.na4
    public final long a() {
        return ((Long) d.b()).longValue();
    }
}
