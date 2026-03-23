package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fv3 implements ev3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        b = a2.f("measurement.client.sessions.check_on_startup", true);
        c = a2.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // defpackage.ev3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.ev3
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }
}
