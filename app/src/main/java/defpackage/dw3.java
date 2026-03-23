package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dw3 implements cw3 {
    public static final qo3 a;
    public static final qo3 b;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.collection.enable_session_stitching_token.client.dev", false);
        b = a2.f("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // defpackage.cw3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.cw3
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.cw3
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }
}
