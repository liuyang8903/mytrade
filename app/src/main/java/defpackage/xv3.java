package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xv3 implements wv3 {
    public static final qo3 a;
    public static final qo3 b;
    public static final qo3 c;
    public static final qo3 d;
    public static final qo3 e;
    public static final qo3 f;
    public static final qo3 g;
    public static final qo3 h;
    public static final qo3 i;
    public static final qo3 j;
    public static final qo3 k;
    public static final qo3 l;
    public static final qo3 m;
    public static final qo3 n;

    static {
        go3 a2 = new go3(yn3.a("com.google.android.gms.measurement")).b().a();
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

    @Override // defpackage.wv3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.wv3
    public final boolean b() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean e() {
        return ((Boolean) g.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean f() {
        return ((Boolean) h.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean g() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean h() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean i() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean j() {
        return ((Boolean) i.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean k() {
        return ((Boolean) j.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean l() {
        return ((Boolean) m.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean m() {
        return ((Boolean) e.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean n() {
        return ((Boolean) n.b()).booleanValue();
    }

    @Override // defpackage.wv3
    public final boolean o() {
        return ((Boolean) l.b()).booleanValue();
    }
}
