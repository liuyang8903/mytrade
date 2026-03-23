package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zu3 implements tu3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = a2.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = a2.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = a2.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // defpackage.tu3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.tu3
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.tu3
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.tu3
    public final boolean d() {
        return ((Boolean) d.b()).booleanValue();
    }
}
