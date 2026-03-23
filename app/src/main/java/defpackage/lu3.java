package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lu3 implements ku3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.client.consent_state_v1", true);
        b = a2.f("measurement.client.3p_consent_state_v1", true);
        c = a2.f("measurement.service.consent_state_v1_W36", true);
        d = a2.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // defpackage.ku3
    public final long a() {
        return ((Long) d.b()).longValue();
    }
}
