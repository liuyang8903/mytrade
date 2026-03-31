package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ib4 implements hb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        b = a2.f("measurement.client.sessions.check_on_startup", true);
        c = a2.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // defpackage.hb4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.hb4
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }
}
