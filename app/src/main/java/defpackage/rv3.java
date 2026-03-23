package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rv3 implements qv3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;
    public static final qo3 e;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.test.boolean_flag", false);
        b = a2.c("measurement.test.double_flag", -3.0d);
        c = a2.d("measurement.test.int_flag", -2L);
        d = a2.d("measurement.test.long_flag", -1L);
        e = a2.e("measurement.test.string_flag", "---");
    }

    @Override // defpackage.qv3
    public final double a() {
        return ((Double) b.b()).doubleValue();
    }

    @Override // defpackage.qv3
    public final long b() {
        return ((Long) c.b()).longValue();
    }

    @Override // defpackage.qv3
    public final long c() {
        return ((Long) d.b()).longValue();
    }

    @Override // defpackage.qv3
    public final String d() {
        return (String) e.b();
    }

    @Override // defpackage.qv3
    public final boolean g() {
        return ((Boolean) a.b()).booleanValue();
    }
}
