package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cb4 implements wa4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).a();
        a = a2.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = a2.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = a2.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = a2.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // defpackage.wa4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.wa4
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.wa4
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.wa4
    public final boolean d() {
        return ((Boolean) d.b()).booleanValue();
    }
}
