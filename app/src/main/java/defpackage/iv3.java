package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class iv3 implements hv3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;
    public static final qo3 e;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.client.global_params", true);
        b = a2.f("measurement.service.global_params_in_payload", true);
        c = a2.f("measurement.service.clear_global_params_on_uninstall", true);
        d = a2.f("measurement.service.global_params", true);
        e = a2.d("measurement.id.service.global_params", 0L);
    }

    @Override // defpackage.hv3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.hv3
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }
}
