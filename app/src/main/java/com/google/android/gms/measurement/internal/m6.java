package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.bc4;
import defpackage.c34;
import defpackage.e34;
import defpackage.gb4;
import defpackage.i20;
import defpackage.i84;
import defpackage.sa4;
import defpackage.ts3;
import defpackage.u24;
import defpackage.uu2;
import defpackage.w24;
import defpackage.x42;
import defpackage.xs3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m6 extends u3 {
    protected l6 c;
    private c34 d;
    private final Set e;
    private boolean f;
    private final AtomicReference g;
    private final Object h;
    private xs3 i;
    private int j;
    private final AtomicLong k;
    private long l;
    private int m;
    final q9 n;
    protected boolean o;
    private final j9 p;

    protected m6(n4 n4Var) {
        super(n4Var);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new a6(this);
        this.g = new AtomicReference();
        this.i = new xs3(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new q9(n4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z) {
        h();
        i();
        this.a.b().q().b("Setting app measurement enabled (FE)", bool);
        this.a.F().s(bool);
        if (z) {
            x3 F = this.a.F();
            n4 n4Var = F.a;
            F.h();
            SharedPreferences.Editor edit = F.o().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
        if (this.a.p() || !(bool == null || bool.booleanValue())) {
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        m6 m6Var;
        h();
        String a = this.a.F().m.a();
        if (a == null) {
            m6Var = this;
        } else if ("unset".equals(a)) {
            m6Var = this;
            m6Var.M("app", "_npa", null, this.a.c().a());
        } else {
            m6Var = this;
            m6Var.M("app", "_npa", Long.valueOf(true != "true".equals(a) ? 0L : 1L), m6Var.a.c().a());
        }
        if (!m6Var.a.o() || !m6Var.o) {
            m6Var.a.b().q().a("Updating Scion state (FE)");
            m6Var.a.L().w();
            return;
        }
        m6Var.a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
        f0();
        gb4.c();
        if (m6Var.a.z().B(null, z2.f0)) {
            m6Var.a.M().d.a();
        }
        m6Var.a.a().z(new q5(this));
    }

    static /* bridge */ /* synthetic */ void b0(m6 m6Var, xs3 xs3Var, xs3 xs3Var2) {
        boolean z;
        ts3[] ts3VarArr = {ts3.ANALYTICS_STORAGE, ts3.AD_STORAGE};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            ts3 ts3Var = ts3VarArr[i];
            if (!xs3Var2.i(ts3Var) && xs3Var.i(ts3Var)) {
                z = true;
                break;
            }
            i++;
        }
        boolean l = xs3Var.l(xs3Var2, ts3.ANALYTICS_STORAGE, ts3.AD_STORAGE);
        if (z || l) {
            m6Var.a.B().v();
        }
    }

    static /* synthetic */ void c0(m6 m6Var, xs3 xs3Var, int i, long j, boolean z, boolean z2) {
        m6Var.h();
        m6Var.i();
        if (j <= m6Var.l && xs3.j(m6Var.m, i)) {
            m6Var.a.b().u().b("Dropped out-of-date consent setting, proposed settings", xs3Var);
            return;
        }
        x3 F = m6Var.a.F();
        n4 n4Var = F.a;
        F.h();
        if (!F.w(i)) {
            m6Var.a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor edit = F.o().edit();
        edit.putString("consent_settings", xs3Var.h());
        edit.putInt("consent_source", i);
        edit.apply();
        m6Var.l = j;
        m6Var.m = i;
        m6Var.a.L().t(z);
        if (z2) {
            m6Var.a.L().S(new AtomicReference());
        }
    }

    protected final void A(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.a.a().z(new s5(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    final void B(String str, String str2, long j, Object obj) {
        this.a.a().z(new t5(this, str, str2, obj, j));
    }

    final void C(String str) {
        this.g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.a.c().a());
    }

    public final void E(Bundle bundle, long j) {
        x42.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        x42.l(bundle2);
        u24.a(bundle2, "app_id", String.class, null);
        u24.a(bundle2, "origin", String.class, null);
        u24.a(bundle2, "name", String.class, null);
        u24.a(bundle2, "value", Object.class, null);
        u24.a(bundle2, "trigger_event_name", String.class, null);
        u24.a(bundle2, "trigger_timeout", Long.class, 0L);
        u24.a(bundle2, "timed_out_event_name", String.class, null);
        u24.a(bundle2, "timed_out_event_params", Bundle.class, null);
        u24.a(bundle2, "triggered_event_name", String.class, null);
        u24.a(bundle2, "triggered_event_params", Bundle.class, null);
        u24.a(bundle2, "time_to_live", Long.class, 0L);
        u24.a(bundle2, "expired_event_name", String.class, null);
        u24.a(bundle2, "expired_event_params", Bundle.class, null);
        x42.f(bundle2.getString("name"));
        x42.f(bundle2.getString("origin"));
        x42.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.a.N().n0(string) != 0) {
            this.a.b().r().b("Invalid conditional user property name", this.a.D().f(string));
            return;
        }
        if (this.a.N().j0(string, obj) != 0) {
            this.a.b().r().c("Invalid conditional user property value", this.a.D().f(string), obj);
            return;
        }
        Object p = this.a.N().p(string, obj);
        if (p == null) {
            this.a.b().r().c("Unable to normalize conditional user property value", this.a.D().f(string), obj);
            return;
        }
        u24.b(bundle2, p);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.a.z();
            if (j2 > 15552000000L || j2 < 1) {
                this.a.b().r().c("Invalid conditional user property timeout", this.a.D().f(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.a.z();
        if (j3 > 15552000000L || j3 < 1) {
            this.a.b().r().c("Invalid conditional user property time to live", this.a.D().f(string), Long.valueOf(j3));
        } else {
            this.a.a().z(new v5(this, bundle2));
        }
    }

    public final void F(Bundle bundle, int i, long j) {
        i();
        String g = xs3.g(bundle);
        if (g != null) {
            this.a.b().x().b("Ignoring invalid consent setting", g);
            this.a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(xs3.a(bundle), i, j);
    }

    public final void G(xs3 xs3Var, int i, long j) {
        xs3 xs3Var2;
        boolean z;
        boolean z2;
        xs3 xs3Var3;
        int i2;
        boolean z3;
        i();
        if (i != -10 && xs3Var.e() == null && xs3Var.f() == null) {
            this.a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            try {
                xs3Var2 = this.i;
                boolean z4 = false;
                if (xs3.j(i, this.j)) {
                    z = xs3Var.k(this.i);
                    ts3 ts3Var = ts3.ANALYTICS_STORAGE;
                    z2 = true;
                    if (xs3Var.i(ts3Var) && !this.i.i(ts3Var)) {
                        z4 = true;
                    }
                    xs3 d = xs3Var.d(this.i);
                    this.i = d;
                    this.j = i;
                    boolean z5 = z4;
                    xs3Var3 = d;
                    i2 = -10;
                    z3 = z5;
                } else {
                    z = false;
                    z2 = false;
                    xs3Var3 = xs3Var;
                    i2 = -10;
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            this.a.b().u().b("Ignoring lower-priority consent settings, proposed settings", xs3Var3);
            return;
        }
        long andIncrement = this.k.getAndIncrement();
        if (z) {
            this.g.set(null);
            this.a.a().A(new g6(this, xs3Var3, j, i, andIncrement, z3, xs3Var2));
            return;
        }
        h6 h6Var = new h6(this, xs3Var3, i, andIncrement, z3, xs3Var2);
        if (i == 30 || i == i2) {
            this.a.a().A(h6Var);
        } else {
            this.a.a().z(h6Var);
        }
    }

    public final void H(c34 c34Var) {
        c34 c34Var2;
        h();
        i();
        if (c34Var != null && c34Var != (c34Var2 = this.d)) {
            x42.q(c34Var2 == null, "EventInterceptor already set.");
        }
        this.d = c34Var;
    }

    public final void I(Boolean bool) {
        i();
        this.a.a().z(new f6(this, bool));
    }

    final void J(xs3 xs3Var) {
        h();
        boolean z = (xs3Var.i(ts3.ANALYTICS_STORAGE) && xs3Var.i(ts3.AD_STORAGE)) || this.a.L().A();
        if (z != this.a.p()) {
            this.a.l(z);
            x3 F = this.a.F();
            n4 n4Var = F.a;
            F.h();
            Boolean valueOf = F.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(F.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || valueOf == null || valueOf.booleanValue()) {
                O(Boolean.valueOf(z), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z) {
        L("auto", "_ldl", obj, true, this.a.c().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(java.lang.String r18, java.lang.String r19, java.lang.Object r20, boolean r21, long r22) {
        /*
            r17 = this;
            r0 = r17
            r2 = r19
            r1 = r20
            if (r18 != 0) goto Lb
            java.lang.String r3 = "app"
            goto Ld
        Lb:
            r3 = r18
        Ld:
            r4 = 0
            r5 = 24
            if (r21 == 0) goto L1e
            com.google.android.gms.measurement.internal.n4 r6 = r0.a
            com.google.android.gms.measurement.internal.k9 r6 = r6.N()
            int r6 = r6.n0(r2)
        L1c:
            r13 = r6
            goto L48
        L1e:
            com.google.android.gms.measurement.internal.n4 r6 = r0.a
            com.google.android.gms.measurement.internal.k9 r6 = r6.N()
            java.lang.String r7 = "user property"
            boolean r8 = r6.R(r7, r2)
            r9 = 6
            if (r8 != 0) goto L2f
        L2d:
            r13 = r9
            goto L48
        L2f:
            java.lang.String[] r8 = defpackage.a34.a
            r10 = 0
            boolean r8 = r6.N(r7, r8, r10, r2)
            if (r8 != 0) goto L3b
            r6 = 15
            goto L1c
        L3b:
            com.google.android.gms.measurement.internal.n4 r8 = r6.a
            r8.z()
            boolean r6 = r6.M(r7, r5, r2)
            if (r6 != 0) goto L47
            goto L2d
        L47:
            r13 = r4
        L48:
            r6 = 1
            if (r13 == 0) goto L71
            com.google.android.gms.measurement.internal.n4 r1 = r0.a
            com.google.android.gms.measurement.internal.k9 r1 = r1.N()
            com.google.android.gms.measurement.internal.n4 r3 = r0.a
            r3.z()
            java.lang.String r15 = r1.r(r2, r5, r6)
            if (r2 == 0) goto L60
            int r4 = r2.length()
        L60:
            r16 = r4
            com.google.android.gms.measurement.internal.n4 r1 = r0.a
            com.google.android.gms.measurement.internal.k9 r10 = r1.N()
            com.google.android.gms.measurement.internal.j9 r11 = r0.p
            r12 = 0
            java.lang.String r14 = "_ev"
            r10.B(r11, r12, r13, r14, r15, r16)
            return
        L71:
            if (r1 == 0) goto Lc4
            com.google.android.gms.measurement.internal.n4 r7 = r0.a
            com.google.android.gms.measurement.internal.k9 r7 = r7.N()
            int r11 = r7.j0(r2, r1)
            if (r11 == 0) goto Lb1
            com.google.android.gms.measurement.internal.n4 r3 = r0.a
            com.google.android.gms.measurement.internal.k9 r3 = r3.N()
            com.google.android.gms.measurement.internal.n4 r7 = r0.a
            r7.z()
            java.lang.String r13 = r3.r(r2, r5, r6)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 != 0) goto L99
            boolean r2 = r1 instanceof java.lang.CharSequence
            if (r2 == 0) goto L97
            goto L99
        L97:
            r14 = r4
            goto La2
        L99:
            java.lang.String r1 = r1.toString()
            int r4 = r1.length()
            goto L97
        La2:
            com.google.android.gms.measurement.internal.n4 r1 = r0.a
            com.google.android.gms.measurement.internal.k9 r8 = r1.N()
            com.google.android.gms.measurement.internal.j9 r9 = r0.p
            r10 = 0
            java.lang.String r12 = "_ev"
            r8.B(r9, r10, r11, r12, r13, r14)
            return
        Lb1:
            com.google.android.gms.measurement.internal.n4 r4 = r0.a
            com.google.android.gms.measurement.internal.k9 r4 = r4.N()
            java.lang.Object r5 = r4.p(r2, r1)
            if (r5 == 0) goto Lc3
            r1 = r3
            r3 = r22
            r0.B(r1, r2, r3, r5)
        Lc3:
            return
        Lc4:
            r1 = r3
            r5 = 0
            r0 = r17
            r2 = r19
            r3 = r22
            r0.B(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.m6.L(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void M(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            defpackage.x42.f(r9)
            defpackage.x42.f(r10)
            r8.h()
            r8.i()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L61
            boolean r0 = r11 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L50
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L50
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r10 = r0.toLowerCase(r10)
            java.lang.String r11 = "false"
            boolean r10 = r11.equals(r10)
            r2 = 1
            r0 = 1
            if (r0 == r10) goto L37
            r4 = 0
            goto L38
        L37:
            r4 = r2
        L38:
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.n4 r0 = r8.a
            com.google.android.gms.measurement.internal.x3 r0 = r0.F()
            com.google.android.gms.measurement.internal.w3 r0 = r0.m
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L4a
            java.lang.String r11 = "true"
        L4a:
            r0.b(r11)
            r6 = r10
        L4e:
            r3 = r1
            goto L63
        L50:
            if (r11 != 0) goto L61
            com.google.android.gms.measurement.internal.n4 r10 = r8.a
            com.google.android.gms.measurement.internal.x3 r10 = r10.F()
            com.google.android.gms.measurement.internal.w3 r10 = r10.m
            java.lang.String r0 = "unset"
            r10.b(r0)
            r6 = r11
            goto L4e
        L61:
            r3 = r10
            r6 = r11
        L63:
            com.google.android.gms.measurement.internal.n4 r10 = r8.a
            boolean r10 = r10.o()
            if (r10 != 0) goto L7b
            com.google.android.gms.measurement.internal.n4 r9 = r8.a
            com.google.android.gms.measurement.internal.j3 r9 = r9.b()
            com.google.android.gms.measurement.internal.h3 r9 = r9.v()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.a(r10)
            return
        L7b:
            com.google.android.gms.measurement.internal.n4 r10 = r8.a
            boolean r10 = r10.r()
            if (r10 != 0) goto L84
            return
        L84:
            com.google.android.gms.measurement.internal.zzlc r2 = new com.google.android.gms.measurement.internal.zzlc
            r7 = r9
            r4 = r12
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.n4 r9 = r8.a
            com.google.android.gms.measurement.internal.y7 r9 = r9.L()
            r9.y(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.m6.M(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final void N(e34 e34Var) {
        i();
        x42.l(e34Var);
        if (this.e.remove(e34Var)) {
            return;
        }
        this.a.b().w().a("OnEventListener had not been registered");
    }

    public final int Q(String str) {
        x42.f(str);
        this.a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.a().r(atomicReference, 15000L, "boolean test flag value", new y5(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.a().r(atomicReference, 15000L, "double test flag value", new e6(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.a().r(atomicReference, 15000L, "int test flag value", new d6(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.a().r(atomicReference, 15000L, "long test flag value", new c6(this, atomicReference));
    }

    public final String V() {
        return (String) this.g.get();
    }

    public final String W() {
        r6 r = this.a.K().r();
        if (r != null) {
            return r.b;
        }
        return null;
    }

    public final String X() {
        r6 r = this.a.K().r();
        if (r != null) {
            return r.a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.a().r(atomicReference, 15000L, "String test flag value", new b6(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.a.d();
        if (c.a()) {
            this.a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get conditional user properties", new x5(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return k9.v(list);
        }
        this.a.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        this.a.d();
        if (c.a()) {
            this.a.b().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get user properties", new z5(this, atomicReference, null, str, str2, z));
        List<zzlc> list = (List) atomicReference.get();
        if (list == null) {
            this.a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        defpackage.z7 z7Var = new defpackage.z7(list.size());
        for (zzlc zzlcVar : list) {
            Object m0 = zzlcVar.m0();
            if (m0 != null) {
                z7Var.put(zzlcVar.n, m0);
            }
        }
        return z7Var;
    }

    public final void f0() {
        h();
        i();
        if (this.a.r()) {
            if (this.a.z().B(null, z2.Z)) {
                g z = this.a.z();
                z.a.d();
                Boolean t = z.t("google_analytics_deferred_deep_link_enabled");
                if (t != null && t.booleanValue()) {
                    this.a.b().q().a("Deferred Deep Link feature enabled.");
                    this.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.p5
                        @Override // java.lang.Runnable
                        public final void run() {
                            m6 m6Var = m6.this;
                            m6Var.h();
                            if (m6Var.a.F().r.b()) {
                                m6Var.a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a = m6Var.a.F().s.a();
                            m6Var.a.F().s.b(1 + a);
                            m6Var.a.z();
                            if (a < 5) {
                                m6Var.a.j();
                            } else {
                                m6Var.a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                m6Var.a.F().r.a(true);
                            }
                        }
                    });
                }
            }
            this.a.L().O();
            this.o = false;
            x3 F = this.a.F();
            F.h();
            String string = F.o().getString("previous_os_version", null);
            F.a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = F.o().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.A().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            u("auto", "_ou", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long a = this.a.c().a();
        x42.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", a);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.a.a().z(new w5(this, bundle2));
    }

    public final void p() {
        if (!(this.a.f().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            this.a.F().w.b(new Bundle());
            return;
        }
        Bundle a = this.a.F().w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.N().U(obj)) {
                    this.a.N().B(this.p, null, 27, null, null, 0);
                }
                this.a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (k9.W(str)) {
                this.a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                a.remove(str);
            } else {
                k9 N = this.a.N();
                this.a.z();
                if (N.P("param", str, 100, obj)) {
                    this.a.N().C(a, str, obj);
                }
            }
        }
        this.a.N();
        int m = this.a.z().m();
        if (a.size() > m) {
            int i = 0;
            for (String str2 : new TreeSet(a.keySet())) {
                i++;
                if (i > m) {
                    a.remove(str2);
                }
            }
            this.a.N().B(this.p, null, 26, null, null, 0);
            this.a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.F().w.b(a);
        this.a.L().v(a);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.a.c().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.a.K().E(bundle2, j);
            return;
        }
        boolean z3 = true;
        if (z2 && this.d != null && !k9.W(str2)) {
            z3 = false;
        }
        A(str3, str2, j, bundle2, z2, z3, z, null);
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        n4.t();
        A("auto", str2, this.a.c().a(), bundle, false, true, true, str3);
    }

    final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.a.c().a(), bundle);
    }

    final void v(String str, String str2, long j, Bundle bundle) {
        h();
        boolean z = true;
        if (this.d != null && !k9.W(str2)) {
            z = false;
        }
        w(str, str2, j, bundle, true, z, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void w(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        long j2;
        boolean z4;
        int i;
        long j3;
        String str4;
        ArrayList arrayList;
        long j4;
        Bundle[] bundleArr;
        String str5 = str;
        x42.f(str5);
        x42.l(bundle);
        h();
        i();
        if (!this.a.o()) {
            this.a.b().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List u = this.a.B().u();
        if (u != null && !u.contains(str2)) {
            this.a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                try {
                    (!this.a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.a.f());
                } catch (Exception e) {
                    this.a.b().w().b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                this.a.b().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.a.d();
            M("auto", "_lgclid", bundle.getString("gclid"), this.a.c().a());
        }
        m6 m6Var = this;
        m6Var.a.d();
        if (z && k9.a0(str2)) {
            m6Var.a.N().z(bundle, m6Var.a.F().w.a());
        }
        if (!z3) {
            m6Var.a.d();
            if (!"_iap".equals(str2)) {
                k9 N = m6Var.a.N();
                int i2 = 2;
                if (N.R("event", str2)) {
                    if (N.N("event", w24.a, w24.b, str2)) {
                        N.a.z();
                        if (N.M("event", 40, str2)) {
                            i2 = 0;
                        }
                    } else {
                        i2 = 13;
                    }
                }
                if (i2 != 0) {
                    m6Var.a.b().s().b("Invalid public event name. Event will not be logged (FE)", m6Var.a.D().d(str2));
                    k9 N2 = m6Var.a.N();
                    m6Var.a.z();
                    m6Var.a.N().B(m6Var.p, null, i2, "_ev", N2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        m6Var.a.d();
        r6 s = m6Var.a.K().s(false);
        if (s != null && !bundle.containsKey("_sc")) {
            s.d = true;
        }
        k9.y(s, bundle, z && !z3);
        boolean equals = "am".equals(str5);
        boolean W = k9.W(str2);
        if (!z || m6Var.d == null || W) {
            j2 = j;
            z4 = equals;
        } else {
            if (!equals) {
                m6Var.a.b().q().c("Passing event to registered event handler (FE)", m6Var.a.D().d(str2), m6Var.a.D().b(bundle));
                x42.l(m6Var.d);
                m6Var.d.a(str5, str2, bundle, j);
                return;
            }
            j2 = j;
            z4 = true;
        }
        if (m6Var.a.r()) {
            int k0 = m6Var.a.N().k0(str2);
            if (k0 != 0) {
                m6Var.a.b().s().b("Invalid event name. Event will not be logged (FE)", m6Var.a.D().d(str2));
                k9 N3 = m6Var.a.N();
                m6Var.a.z();
                m6Var.a.N().B(m6Var.p, str3, k0, "_ev", N3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle v0 = m6Var.a.N().v0(str3, str2, bundle, i20.b("_o", "_sn", "_sc", "_si"), z3);
            x42.l(v0);
            m6Var.a.d();
            if (m6Var.a.K().s(false) == null || !"_ae".equals(str2)) {
                i = 0;
                j3 = 0;
            } else {
                m8 m8Var = m6Var.a.M().e;
                j3 = 0;
                long b = m8Var.d.a.c().b();
                i = 0;
                long j5 = b - m8Var.b;
                m8Var.b = b;
                if (j5 > 0) {
                    m6Var.a.N().w(v0, j5);
                }
            }
            sa4.c();
            if (m6Var.a.z().B(null, z2.e0)) {
                if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                    k9 N4 = m6Var.a.N();
                    String string = v0.getString("_ffr");
                    if (uu2.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (i84.a(string, N4.a.F().t.a())) {
                        N4.a.b().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    N4.a.F().t.b(string);
                } else if ("_ae".equals(str2)) {
                    String a = m6Var.a.N().a.F().t.a();
                    if (!TextUtils.isEmpty(a)) {
                        v0.putString("_ffr", a);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(v0);
            if (m6Var.a.F().o.a() > j3 && m6Var.a.F().v(j2) && m6Var.a.F().q.b()) {
                m6Var.a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                str4 = "_ae";
                arrayList = arrayList2;
                j4 = j3;
                M("auto", "_sid", null, m6Var.a.c().a());
                M("auto", "_sno", null, this.a.c().a());
                M("auto", "_se", null, this.a.c().a());
                m6Var = this;
            } else {
                str4 = "_ae";
                arrayList = arrayList2;
                j4 = j3;
            }
            if (v0.getLong("extend_session", j4) == 1) {
                m6Var.a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                m6Var.a.M().d.b(j2, true);
            }
            ArrayList arrayList3 = new ArrayList(v0.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            for (int i3 = i; i3 < size; i3++) {
                String str6 = (String) arrayList3.get(i3);
                if (str6 != null) {
                    m6Var.a.N();
                    Object obj = v0.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList4 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        v0.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i4 = i;
            while (i4 < arrayList.size()) {
                ArrayList arrayList5 = arrayList;
                Bundle bundle2 = (Bundle) arrayList5.get(i4);
                String str7 = i4 != 0 ? "_ep" : str2;
                bundle2.putString("_o", str5);
                if (z2) {
                    bundle2 = m6Var.a.N().u0(bundle2);
                }
                String str8 = str5;
                Bundle bundle3 = bundle2;
                m6Var.a.L().o(new zzaw(str7, new zzau(bundle2), str8, j2), str3);
                if (!z4) {
                    Iterator it = m6Var.e.iterator();
                    while (it.hasNext()) {
                        ((e34) it.next()).a(str, str2, new Bundle(bundle3), j);
                    }
                }
                i4++;
                str5 = str;
                j2 = j;
                arrayList = arrayList5;
            }
            m6Var.a.d();
            if (m6Var.a.K().s(i) == null || !str4.equals(str2)) {
                return;
            }
            m6Var.a.M().e.d(true, true, m6Var.a.c().b());
        }
    }

    public final void x(e34 e34Var) {
        i();
        x42.l(e34Var);
        if (this.e.add(e34Var)) {
            return;
        }
        this.a.b().w().a("OnEventListener already registered");
    }

    public final void y(long j) {
        this.g.set(null);
        this.a.a().z(new u5(this, j));
    }

    final void z(long j, boolean z) {
        h();
        i();
        this.a.b().q().a("Resetting analytics data (FE)");
        o8 M = this.a.M();
        M.h();
        M.e.a();
        bc4.c();
        if (this.a.z().B(null, z2.u0)) {
            this.a.B().v();
        }
        boolean o = this.a.o();
        x3 F = this.a.F();
        F.e.b(j);
        if (!TextUtils.isEmpty(F.a.F().t.a())) {
            F.t.b(null);
        }
        gb4.c();
        g z2 = F.a.z();
        y2 y2Var = z2.f0;
        if (z2.B(null, y2Var)) {
            F.o.b(0L);
        }
        if (!F.a.z().E()) {
            F.t(!o);
        }
        F.u.b(null);
        F.v.b(0L);
        F.w.b(null);
        if (z) {
            this.a.L().q();
        }
        gb4.c();
        if (this.a.z().B(null, y2Var)) {
            this.a.M().d.a();
        }
        this.o = !o;
    }
}
