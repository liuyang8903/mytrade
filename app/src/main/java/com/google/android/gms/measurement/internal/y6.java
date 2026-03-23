package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import defpackage.ep3;
import defpackage.kw1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y6 extends u3 {
    private volatile r6 c;
    private volatile r6 d;
    protected r6 e;
    private final Map f;
    private Activity g;
    private volatile boolean h;
    private volatile r6 i;
    private r6 j;
    private boolean k;
    private final Object l;

    public y6(n4 n4Var) {
        super(n4Var);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    private final r6 F(Activity activity) {
        kw1.l(activity);
        r6 r6Var = (r6) this.f.get(activity);
        if (r6Var == null) {
            r6 r6Var2 = new r6(null, t(activity.getClass(), "Activity"), this.a.N().r0());
            this.f.put(activity, r6Var2);
            r6Var = r6Var2;
        }
        return this.i != null ? this.i : r6Var;
    }

    private final void G(Activity activity, r6 r6Var, boolean z) {
        r6 r6Var2;
        r6 r6Var3 = this.c == null ? this.d : this.c;
        if (r6Var.b == null) {
            r6Var2 = new r6(r6Var.a, activity != null ? t(activity.getClass(), "Activity") : null, r6Var.c, r6Var.e, r6Var.f);
        } else {
            r6Var2 = r6Var;
        }
        this.d = this.c;
        this.c = r6Var2;
        this.a.a().z(new t6(this, r6Var2, r6Var3, this.a.c().b(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(r6 r6Var, r6 r6Var2, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z2 = false;
        boolean z3 = (r6Var2 != null && r6Var2.c == r6Var.c && ep3.a(r6Var2.b, r6Var.b) && ep3.a(r6Var2.a, r6Var.a)) ? false : true;
        if (z && this.e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            k9.y(r6Var, bundle2, true);
            if (r6Var2 != null) {
                String str = r6Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = r6Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", r6Var2.c);
            }
            if (z2) {
                m8 m8Var = this.a.M().e;
                long j3 = j - m8Var.b;
                m8Var.b = j;
                if (j3 > 0) {
                    this.a.N().w(bundle2, j3);
                }
            }
            if (!this.a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != r6Var.e ? "auto" : "app";
            long a = this.a.c().a();
            if (r6Var.e) {
                long j4 = r6Var.f;
                if (j4 != 0) {
                    j2 = j4;
                    this.a.I().v(str3, "_vs", j2, bundle2);
                }
            }
            j2 = a;
            this.a.I().v(str3, "_vs", j2, bundle2);
        }
        if (z2) {
            p(this.e, true, j);
        }
        this.e = r6Var;
        if (r6Var.e) {
            this.j = r6Var;
        }
        this.a.L().u(r6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(r6 r6Var, boolean z, long j) {
        this.a.y().n(this.a.c().b());
        if (!this.a.M().e.d(r6Var != null && r6Var.d, z, j) || r6Var == null) {
            return;
        }
        r6Var.d = false;
    }

    static /* bridge */ /* synthetic */ void w(y6 y6Var, Bundle bundle, r6 r6Var, r6 r6Var2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        y6Var.o(r6Var, r6Var2, j, true, y6Var.a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long b = this.a.c().b();
        if (!this.a.z().D()) {
            this.c = null;
            this.a.a().z(new v6(this, b));
        } else {
            r6 F = F(activity);
            this.d = this.c;
            this.c = null;
            this.a.a().z(new w6(this, F, b));
        }
    }

    public final void B(Activity activity) {
        synchronized (this.l) {
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (this.a.z().D()) {
                    this.i = null;
                    this.a.a().z(new x6(this));
                }
            }
        }
        if (!this.a.z().D()) {
            this.c = this.i;
            this.a.a().z(new u6(this));
        } else {
            G(activity, F(activity), false);
            x1 y = this.a.y();
            y.a.a().z(new w0(y, y.a.c().b()));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        r6 r6Var;
        if (!this.a.z().D() || bundle == null || (r6Var = (r6) this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", r6Var.c);
        bundle2.putString("name", r6Var.a);
        bundle2.putString("referrer_name", r6Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.n4 r0 = r3.a
            com.google.android.gms.measurement.internal.g r0 = r0.z()
            boolean r0 = r0.D()
            if (r0 != 0) goto L1c
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            java.lang.String r5 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r4.a(r5)
            return
        L1c:
            com.google.android.gms.measurement.internal.r6 r0 = r3.c
            if (r0 != 0) goto L30
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            java.lang.String r5 = "setCurrentScreen cannot be called while no activity active"
            r4.a(r5)
            return
        L30:
            java.util.Map r1 = r3.f
            java.lang.Object r1 = r1.get(r4)
            if (r1 != 0) goto L48
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            java.lang.String r5 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r4.a(r5)
            return
        L48:
            if (r6 != 0) goto L54
            java.lang.Class r6 = r4.getClass()
            java.lang.String r1 = "Activity"
            java.lang.String r6 = r3.t(r6, r1)
        L54:
            java.lang.String r1 = r0.b
            boolean r1 = defpackage.ep3.a(r1, r6)
            java.lang.String r0 = r0.a
            boolean r0 = defpackage.ep3.a(r0, r5)
            if (r1 == 0) goto L75
            if (r0 != 0) goto L65
            goto L75
        L65:
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            java.lang.String r5 = "setCurrentScreen cannot be called with the same class and name"
            r4.a(r5)
            return
        L75:
            r0 = 100
            if (r5 == 0) goto La3
            int r1 = r5.length()
            if (r1 <= 0) goto L8b
            com.google.android.gms.measurement.internal.n4 r1 = r3.a
            r1.z()
            int r1 = r5.length()
            if (r1 > r0) goto L8b
            goto La3
        L8b:
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            int r5 = r5.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = "Invalid screen name length in setCurrentScreen. Length"
            r4.b(r6, r5)
            return
        La3:
            if (r6 == 0) goto Lcf
            int r1 = r6.length()
            if (r1 <= 0) goto Lb7
            com.google.android.gms.measurement.internal.n4 r1 = r3.a
            r1.z()
            int r1 = r6.length()
            if (r1 > r0) goto Lb7
            goto Lcf
        Lb7:
            com.google.android.gms.measurement.internal.n4 r4 = r3.a
            com.google.android.gms.measurement.internal.j3 r4 = r4.b()
            com.google.android.gms.measurement.internal.h3 r4 = r4.x()
            int r5 = r6.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = "Invalid class name length in setCurrentScreen. Length"
            r4.b(r6, r5)
            return
        Lcf:
            com.google.android.gms.measurement.internal.n4 r0 = r3.a
            com.google.android.gms.measurement.internal.j3 r0 = r0.b()
            com.google.android.gms.measurement.internal.h3 r0 = r0.v()
            if (r5 != 0) goto Lde
            java.lang.String r1 = "null"
            goto Ldf
        Lde:
            r1 = r5
        Ldf:
            java.lang.String r2 = "Setting current screen to name, class"
            r0.c(r2, r1, r6)
            com.google.android.gms.measurement.internal.r6 r0 = new com.google.android.gms.measurement.internal.r6
            com.google.android.gms.measurement.internal.n4 r1 = r3.a
            com.google.android.gms.measurement.internal.k9 r1 = r1.N()
            long r1 = r1.r0()
            r0.<init>(r5, r6, r1)
            java.util.Map r5 = r3.f
            r5.put(r4, r0)
            r5 = 1
            r3.G(r4, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.y6.D(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r2 > 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r4 > 100) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.y6.E(android.os.Bundle, long):void");
    }

    @Override // com.google.android.gms.measurement.internal.u3
    protected final boolean n() {
        return false;
    }

    public final r6 r() {
        return this.c;
    }

    public final r6 s(boolean z) {
        i();
        h();
        if (!z) {
            return this.e;
        }
        r6 r6Var = this.e;
        return r6Var != null ? r6Var : this.j;
    }

    final String t(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] split = canonicalName.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : "";
        int length2 = str2.length();
        this.a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.a.z();
        return str2.substring(0, 100);
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new r6(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void z(Activity activity) {
        synchronized (this.l) {
            try {
                if (activity == this.g) {
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.a.z().D()) {
            this.f.remove(activity);
        }
    }
}
