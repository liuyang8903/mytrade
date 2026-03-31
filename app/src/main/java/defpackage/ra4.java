package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ra4 implements qa4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.collection.event_safelist", true);
        b = a2.f("measurement.service.store_null_safelist", true);
        c = a2.f("measurement.service.store_safelist", true);
    }

    @Override // defpackage.qa4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.qa4
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.qa4
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }
}
