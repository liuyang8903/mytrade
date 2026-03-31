package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ac4 implements zb4 {
    public static final t44 a;
    public static final t44 b;
    public static final t44 c;
    public static final t44 d;
    public static final t44 e;
    public static final t44 f;
    public static final t44 g;
    public static final t44 h;
    public static final t44 i;
    public static final t44 j;
    public static final t44 k;
    public static final t44 l;
    public static final t44 m;
    public static final t44 n;

    static {
        j44 a2 = new j44(b44.a("com.google.android.gms.measurement")).b().a();
        a = a2.f("measurement.redaction.app_instance_id", true);
        b = a2.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        c = a2.f("measurement.redaction.config_redacted_fields", true);
        d = a2.f("measurement.redaction.device_info", true);
        e = a2.f("measurement.redaction.e_tag", true);
        f = a2.f("measurement.redaction.enhanced_uid", true);
        g = a2.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        h = a2.f("measurement.redaction.google_signals", true);
        i = a2.f("measurement.redaction.no_aiid_in_config_request", true);
        j = a2.f("measurement.redaction.retain_major_os_version", true);
        k = a2.f("measurement.redaction.scion_payload_generator", true);
        l = a2.f("measurement.redaction.upload_redacted_fields", true);
        m = a2.f("measurement.redaction.upload_subdomain_override", true);
        n = a2.f("measurement.redaction.user_id", true);
    }

    @Override // defpackage.zb4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.zb4
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean e() {
        return ((Boolean) g.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean f() {
        return ((Boolean) h.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean g() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean h() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean i() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean j() {
        return ((Boolean) i.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean k() {
        return ((Boolean) j.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean l() {
        return ((Boolean) m.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean m() {
        return ((Boolean) e.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean n() {
        return ((Boolean) n.b()).booleanValue();
    }

    @Override // defpackage.zb4
    public final boolean o() {
        return ((Boolean) l.b()).booleanValue();
    }
}
