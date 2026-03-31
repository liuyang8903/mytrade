package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gc4 implements fc4 {
    public static final t44 a;
    public static final t44 b;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.collection.enable_session_stitching_token.client.dev", false);
        b = a2.f("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // defpackage.fc4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.fc4
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.fc4
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }
}
