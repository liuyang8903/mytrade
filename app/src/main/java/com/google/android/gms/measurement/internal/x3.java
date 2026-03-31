package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import defpackage.x42;
import defpackage.xs3;
import defpackage.z3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x3 extends h5 {
    static final Pair x = new Pair("", 0L);
    private SharedPreferences c;
    public v3 d;
    public final t3 e;
    public final t3 f;
    public final w3 g;
    private String h;
    private boolean i;
    private long j;
    public final t3 k;
    public final r3 l;
    public final w3 m;
    public final r3 n;
    public final t3 o;
    public boolean p;
    public final r3 q;
    public final r3 r;
    public final t3 s;
    public final w3 t;
    public final w3 u;
    public final t3 v;
    public final s3 w;

    x3(n4 n4Var) {
        super(n4Var);
        this.k = new t3(this, "session_timeout", 1800000L);
        this.l = new r3(this, "start_new_session", true);
        this.o = new t3(this, "last_pause_time", 0L);
        this.m = new w3(this, "non_personalized_ads", null);
        this.n = new r3(this, "allow_remote_dynamite", false);
        this.e = new t3(this, "first_open_time", 0L);
        this.f = new t3(this, "app_install_time", 0L);
        this.g = new w3(this, "app_instance_id", null);
        this.q = new r3(this, "app_backgrounded", false);
        this.r = new r3(this, "deep_link_retrieval_complete", false);
        this.s = new t3(this, "deep_link_retrieval_attempts", 0L);
        this.t = new w3(this, "firebase_feature_rollouts", null);
        this.u = new w3(this, "deferred_attribution_cache", null);
        this.v = new t3(this, "deferred_attribution_cache_timestamp", 0L);
        this.w = new s3(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.h5
    protected final void i() {
        SharedPreferences sharedPreferences = this.a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.p = z;
        if (!z) {
            SharedPreferences.Editor edit = this.c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.a.z();
        this.d = new v3(this, "health_monitor", Math.max(0L, ((Long) z2.d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.h5
    protected final boolean j() {
        return true;
    }

    protected final SharedPreferences o() {
        h();
        k();
        x42.l(this.c);
        return this.c;
    }

    final Pair p(String str) {
        h();
        long b = this.a.c().b();
        String str2 = this.h;
        if (str2 != null && b < this.j) {
            return new Pair(str2, Boolean.valueOf(this.i));
        }
        this.j = b + this.a.z().r(str, z2.c);
        defpackage.z3.b(true);
        try {
            z3.a a = defpackage.z3.a(this.a.f());
            this.h = "";
            String a2 = a.a();
            if (a2 != null) {
                this.h = a2;
            }
            this.i = a.b();
        } catch (Exception e) {
            this.a.b().q().b("Unable to get advertising id", e);
            this.h = "";
        }
        defpackage.z3.b(false);
        return new Pair(this.h, Boolean.valueOf(this.i));
    }

    final xs3 q() {
        h();
        return xs3.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor edit = o().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    final void t(boolean z) {
        h();
        this.a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = o().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j) {
        return j - this.k.a() > this.o.a();
    }

    final boolean w(int i) {
        return xs3.j(i, o().getInt("consent_source", 100));
    }
}
