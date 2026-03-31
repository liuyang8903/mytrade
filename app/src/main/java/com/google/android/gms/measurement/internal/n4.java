package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.il3;
import defpackage.j10;
import defpackage.p14;
import defpackage.pc0;
import defpackage.sa4;
import defpackage.t44;
import defpackage.ts3;
import defpackage.x42;
import defpackage.xs3;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n4 implements i5 {
    private static volatile n4 H;
    private volatile Boolean A;
    protected Boolean B;
    protected Boolean C;
    private volatile boolean D;
    private int E;
    final long G;
    private final Context a;
    private final String b;
    private final String c;
    private final String d;
    private final boolean e;
    private final c f;
    private final g g;
    private final x3 h;
    private final j3 i;
    private final l4 j;
    private final o8 k;
    private final k9 l;
    private final e3 m;
    private final j10 n;
    private final y6 o;
    private final m6 p;
    private final x1 q;
    private final p6 r;
    private final String s;
    private d3 t;
    private y7 u;
    private o v;
    private b3 w;
    private Boolean y;
    private long z;
    private boolean x = false;
    private final AtomicInteger F = new AtomicInteger(0);

    n4(l5 l5Var) {
        Bundle bundle;
        x42.l(l5Var);
        Context context = l5Var.a;
        c cVar = new c(context);
        this.f = cVar;
        w2.a = cVar;
        this.a = context;
        this.b = l5Var.b;
        this.c = l5Var.c;
        this.d = l5Var.d;
        this.e = l5Var.h;
        this.A = l5Var.e;
        this.s = l5Var.j;
        this.D = true;
        zzcl zzclVar = l5Var.g;
        if (zzclVar != null && (bundle = zzclVar.s) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.s.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        t44.e(context);
        j10 d = pc0.d();
        this.n = d;
        Long l = l5Var.i;
        this.G = l != null ? l.longValue() : d.a();
        this.g = new g(this);
        x3 x3Var = new x3(this);
        x3Var.l();
        this.h = x3Var;
        j3 j3Var = new j3(this);
        j3Var.l();
        this.i = j3Var;
        k9 k9Var = new k9(this);
        k9Var.l();
        this.l = k9Var;
        this.m = new e3(new k5(l5Var, this));
        this.q = new x1(this);
        y6 y6Var = new y6(this);
        y6Var.j();
        this.o = y6Var;
        m6 m6Var = new m6(this);
        m6Var.j();
        this.p = m6Var;
        o8 o8Var = new o8(this);
        o8Var.j();
        this.k = o8Var;
        p6 p6Var = new p6(this);
        p6Var.l();
        this.r = p6Var;
        l4 l4Var = new l4(this);
        l4Var.l();
        this.j = l4Var;
        zzcl zzclVar2 = l5Var.g;
        boolean z = zzclVar2 == null || zzclVar2.n == 0;
        if (context.getApplicationContext() instanceof Application) {
            m6 I = I();
            if (I.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) I.a.a.getApplicationContext();
                if (I.c == null) {
                    I.c = new l6(I, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(I.c);
                    application.registerActivityLifecycleCallbacks(I.c);
                    I.a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        l4Var.z(new m4(this, l5Var));
    }

    public static n4 H(Context context, zzcl zzclVar, Long l) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.q == null || zzclVar.r == null)) {
            zzclVar = new zzcl(zzclVar.m, zzclVar.n, zzclVar.o, zzclVar.p, null, null, zzclVar.s, null);
        }
        x42.l(context);
        x42.l(context.getApplicationContext());
        if (H == null) {
            synchronized (n4.class) {
                try {
                    if (H == null) {
                        H = new n4(new l5(context, zzclVar, l));
                    }
                } finally {
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.s) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            x42.l(H);
            H.A = Boolean.valueOf(zzclVar.s.getBoolean("dataCollectionDefaultEnabled"));
        }
        x42.l(H);
        return H;
    }

    static /* bridge */ /* synthetic */ void e(n4 n4Var, l5 l5Var) {
        n4Var.a().h();
        n4Var.g.w();
        o oVar = new o(n4Var);
        oVar.l();
        n4Var.v = oVar;
        b3 b3Var = new b3(n4Var, l5Var.f);
        b3Var.j();
        n4Var.w = b3Var;
        d3 d3Var = new d3(n4Var);
        d3Var.j();
        n4Var.t = d3Var;
        y7 y7Var = new y7(n4Var);
        y7Var.j();
        n4Var.u = y7Var;
        n4Var.l.m();
        n4Var.h.m();
        n4Var.w.k();
        h3 u = n4Var.b().u();
        n4Var.g.q();
        u.b("App measurement initialized, version", 73000L);
        n4Var.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String s = b3Var.s();
        if (TextUtils.isEmpty(n4Var.b)) {
            if (n4Var.N().T(s)) {
                n4Var.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                n4Var.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(s)));
            }
        }
        n4Var.b().q().a("Debug-level message logging enabled");
        if (n4Var.E != n4Var.F.get()) {
            n4Var.b().r().c("Not all components initialized", Integer.valueOf(n4Var.E), Integer.valueOf(n4Var.F.get()));
        }
        n4Var.x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(g5 g5Var) {
        if (g5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(u3 u3Var) {
        if (u3Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!u3Var.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(u3Var.getClass())));
        }
    }

    private static final void w(h5 h5Var) {
        if (h5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!h5Var.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(h5Var.getClass())));
        }
    }

    public final o A() {
        w(this.v);
        return this.v;
    }

    public final b3 B() {
        v(this.w);
        return this.w;
    }

    public final d3 C() {
        v(this.t);
        return this.t;
    }

    public final e3 D() {
        return this.m;
    }

    public final j3 E() {
        j3 j3Var = this.i;
        if (j3Var == null || !j3Var.n()) {
            return null;
        }
        return j3Var;
    }

    public final x3 F() {
        u(this.h);
        return this.h;
    }

    final l4 G() {
        return this.j;
    }

    public final m6 I() {
        v(this.p);
        return this.p;
    }

    public final p6 J() {
        w(this.r);
        return this.r;
    }

    public final y6 K() {
        v(this.o);
        return this.o;
    }

    public final y7 L() {
        v(this.u);
        return this.u;
    }

    public final o8 M() {
        v(this.k);
        return this.k;
    }

    public final k9 N() {
        u(this.l);
        return this.l;
    }

    public final String O() {
        return this.b;
    }

    public final String P() {
        return this.c;
    }

    public final String Q() {
        return this.d;
    }

    public final String R() {
        return this.s;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final l4 a() {
        w(this.j);
        return this.j;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final j3 b() {
        w(this.i);
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final j10 c() {
        return this.n;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final c d() {
        return this.f;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final Context f() {
        return this.a;
    }

    final void g() {
        this.F.incrementAndGet();
    }

    final /* synthetic */ void h(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        if (i != 200 && i != 204) {
            if (i == 304) {
                i = 304;
            }
            b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
        }
        if (th == null) {
            F().r.a(true);
            if (bArr == null || bArr.length == 0) {
                b().q().a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", "");
                String optString2 = jSONObject.optString("gclid", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                if (TextUtils.isEmpty(optString)) {
                    b().q().a("Deferred Deep Link is empty.");
                    return;
                }
                k9 N = N();
                n4 n4Var = N.a;
                if (!TextUtils.isEmpty(optString) && (queryIntentActivities = N.a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) != null && !queryIntentActivities.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putString("gclid", optString2);
                    bundle.putString("_cis", "ddp");
                    this.p.u("auto", "_cmp", bundle);
                    k9 N2 = N();
                    if (TextUtils.isEmpty(optString)) {
                        return;
                    }
                    try {
                        SharedPreferences.Editor edit = N2.a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                        edit.putString("deeplink", optString);
                        edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                        if (edit.commit()) {
                            N2.a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        N2.a.b().r().b("Failed to persist Deferred Deep Link. exception", e);
                        return;
                    }
                }
                b().w().c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            } catch (JSONException e2) {
                b().r().b("Failed to parse the Deferred Deep Link response. exception", e2);
                return;
            }
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    final void i() {
        this.E++;
    }

    public final void j() {
        a().h();
        w(J());
        String s = B().s();
        Pair p = F().p(s);
        if (!this.g.A() || ((Boolean) p.second).booleanValue() || TextUtils.isEmpty((CharSequence) p.first)) {
            b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        p6 J = J();
        J.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) J.a.a.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            b().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        k9 N = N();
        B().a.g.q();
        URL s2 = N.s(73000L, s, (String) p.first, F().s.a() - 1);
        if (s2 != null) {
            p6 J2 = J();
            p14 p14Var = new p14(this);
            J2.h();
            J2.k();
            x42.l(s2);
            x42.l(p14Var);
            J2.a.a().y(new o6(J2, s, s2, null, null, p14Var, null));
        }
    }

    final void k(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        a().h();
        this.D = z;
    }

    protected final void m(zzcl zzclVar) {
        xs3 xs3Var;
        a().h();
        xs3 q = F().q();
        x3 F = F();
        n4 n4Var = F.a;
        F.h();
        int i = 100;
        int i2 = F.o().getInt("consent_source", 100);
        g gVar = this.g;
        n4 n4Var2 = gVar.a;
        Boolean t = gVar.t("google_analytics_default_allow_ad_storage");
        g gVar2 = this.g;
        n4 n4Var3 = gVar2.a;
        Boolean t2 = gVar2.t("google_analytics_default_allow_analytics_storage");
        if (!(t == null && t2 == null) && F().w(-10)) {
            xs3Var = new xs3(t, t2);
            i = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
                I().G(xs3.b, -10, this.G);
            } else if (TextUtils.isEmpty(B().t()) && zzclVar != null && zzclVar.s != null && F().w(30)) {
                xs3Var = xs3.a(zzclVar.s);
                if (!xs3Var.equals(xs3.b)) {
                    i = 30;
                }
            }
            xs3Var = null;
        }
        if (xs3Var != null) {
            I().G(xs3Var, i, this.G);
            q = xs3Var;
        }
        I().J(q);
        if (F().e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.G));
            F().e.b(this.G);
        }
        I().n.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                k9 N = N();
                String t3 = B().t();
                x3 F2 = F();
                F2.h();
                String string = F2.o().getString("gmp_app_id", null);
                String r = B().r();
                x3 F3 = F();
                F3.h();
                if (N.b0(t3, string, r, F3.o().getString("admob_app_id", null))) {
                    b().u().a("Rechecking which service to use due to a GMP App Id change");
                    x3 F4 = F();
                    F4.h();
                    Boolean r2 = F4.r();
                    SharedPreferences.Editor edit = F4.o().edit();
                    edit.clear();
                    edit.apply();
                    if (r2 != null) {
                        F4.s(r2);
                    }
                    C().q();
                    this.u.Q();
                    this.u.P();
                    F().e.b(this.G);
                    F().g.b(null);
                }
                x3 F5 = F();
                String t4 = B().t();
                F5.h();
                SharedPreferences.Editor edit2 = F5.o().edit();
                edit2.putString("gmp_app_id", t4);
                edit2.apply();
                x3 F6 = F();
                String r3 = B().r();
                F6.h();
                SharedPreferences.Editor edit3 = F6.o().edit();
                edit3.putString("admob_app_id", r3);
                edit3.apply();
            }
            if (!F().q().i(ts3.ANALYTICS_STORAGE)) {
                F().g.b(null);
            }
            I().C(F().g.a());
            sa4.c();
            if (this.g.B(null, z2.e0)) {
                try {
                    N().a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean o = o();
                if (!F().u() && !this.g.E()) {
                    F().t(!o);
                }
                if (o) {
                    I().f0();
                }
                M().d.a();
                L().S(new AtomicReference());
                L().v(F().w.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                b().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                b().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!il3.a(this.a).f() && !this.g.G()) {
                if (!k9.Y(this.a)) {
                    b().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!k9.Z(this.a, false)) {
                    b().r().a("AppMeasurementService not registered/enabled");
                }
            }
            b().r().a("Uploading is not possible. App measurement disabled");
        }
        F().n.a(true);
    }

    public final boolean n() {
        return this.A != null && this.A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        a().h();
        return this.D;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.b);
    }

    protected final boolean r() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        a().h();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.b() - this.z) > 1000)) {
            this.z = this.n.b();
            boolean z = true;
            Boolean valueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (il3.a(this.a).f() || this.g.G() || (k9.Y(this.a) && k9.Z(this.a, false))));
            this.y = valueOf;
            if (valueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    public final boolean s() {
        return this.e;
    }

    public final int x() {
        a().h();
        if (this.g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.D) {
            return 8;
        }
        Boolean r = F().r();
        if (r != null) {
            return r.booleanValue() ? 0 : 3;
        }
        g gVar = this.g;
        c cVar = gVar.a.f;
        Boolean t = gVar.t("firebase_analytics_collection_enabled");
        if (t != null) {
            return t.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final x1 y() {
        x1 x1Var = this.q;
        if (x1Var != null) {
            return x1Var;
        }
        throw new IllegalStateException("Component not created");
    }

    public final g z() {
        return this.g;
    }
}
