package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ov3 implements nv3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        b = a2.f("measurement.lifecycle.app_backgrounded_tracking", true);
        c = a2.f("measurement.lifecycle.app_in_background_parameter", false);
        d = a2.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // defpackage.nv3
    public final boolean a() {
        return ((Boolean) c.b()).booleanValue();
    }
}
