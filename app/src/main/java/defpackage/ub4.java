package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ub4 implements tb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;
    public static final t44 e;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.test.boolean_flag", false);
        b = a2.c("measurement.test.double_flag", -3.0d);
        c = a2.d("measurement.test.int_flag", -2L);
        d = a2.d("measurement.test.long_flag", -1L);
        e = a2.e("measurement.test.string_flag", "---");
    }

    @Override // defpackage.tb4
    public final double a() {
        return ((Double) b.b()).doubleValue();
    }

    @Override // defpackage.tb4
    public final long b() {
        return ((Long) c.b()).longValue();
    }

    @Override // defpackage.tb4
    public final long c() {
        return ((Long) d.b()).longValue();
    }

    @Override // defpackage.tb4
    public final String d() {
        return (String) e.b();
    }

    @Override // defpackage.tb4
    public final boolean g() {
        return ((Boolean) a.b()).booleanValue();
    }
}
