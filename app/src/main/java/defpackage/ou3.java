package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ou3 implements nu3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.collection.event_safelist", true);
        b = a2.f("measurement.service.store_null_safelist", true);
        c = a2.f("measurement.service.store_safelist", true);
    }

    @Override // defpackage.nu3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.nu3
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.nu3
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }
}
