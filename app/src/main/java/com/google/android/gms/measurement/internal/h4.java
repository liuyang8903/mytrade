package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.h4;
import defpackage.bf1;
import defpackage.by3;
import defpackage.dx3;
import defpackage.ed4;
import defpackage.n74;
import defpackage.p04;
import defpackage.q04;
import defpackage.q24;
import defpackage.s04;
import defpackage.s24;
import defpackage.t04;
import defpackage.w24;
import defpackage.w94;
import defpackage.x42;
import defpackage.xc4;
import defpackage.yb4;
import defpackage.z04;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h4 extends t8 implements f {
    private final Map d;
    final Map e;
    final Map f;
    final Map g;
    private final Map h;
    private final Map i;
    final bf1 j;
    final xc4 k;
    private final Map l;
    private final Map m;
    private final Map n;

    h4(d9 d9Var) {
        super(d9Var);
        this.d = new defpackage.z7();
        this.e = new defpackage.z7();
        this.f = new defpackage.z7();
        this.g = new defpackage.z7();
        this.h = new defpackage.z7();
        this.l = new defpackage.z7();
        this.m = new defpackage.z7();
        this.n = new defpackage.z7();
        this.i = new defpackage.z7();
        this.j = new e4(this, 20);
        this.k = new f4(this);
    }

    private final t04 m(String str, byte[] bArr) {
        if (bArr == null) {
            return t04.F();
        }
        try {
            t04 t04Var = (t04) ((s04) g9.C(t04.D(), bArr)).r();
            this.a.b().v().c("Parsed config. version, gmp_app_id", t04Var.Q() ? Long.valueOf(t04Var.B()) : null, t04Var.P() ? t04Var.G() : null);
            return t04Var;
        } catch (RuntimeException e) {
            this.a.b().w().c("Unable to merge remote config. appId", j3.z(str), e);
            return t04.F();
        } catch (n74 e2) {
            this.a.b().w().c("Unable to merge remote config. appId", j3.z(str), e2);
            return t04.F();
        }
    }

    private final void n(String str, s04 s04Var) {
        HashSet hashSet = new HashSet();
        defpackage.z7 z7Var = new defpackage.z7();
        defpackage.z7 z7Var2 = new defpackage.z7();
        defpackage.z7 z7Var3 = new defpackage.z7();
        if (s04Var != null) {
            yb4.c();
            if (this.a.z().B(null, z2.n0)) {
                Iterator it = s04Var.A().iterator();
                while (it.hasNext()) {
                    hashSet.add(((p04) it.next()).A());
                }
            }
            for (int i = 0; i < s04Var.u(); i++) {
                q04 q04Var = (q04) s04Var.v(i).w();
                if (q04Var.w().isEmpty()) {
                    this.a.b().w().a("EventConfig contained null event name");
                } else {
                    String w = q04Var.w();
                    String b = w24.b(q04Var.w());
                    if (!TextUtils.isEmpty(b)) {
                        q04Var.v(b);
                        s04Var.x(i, q04Var);
                    }
                    if (q04Var.z() && q04Var.x()) {
                        z7Var.put(w, Boolean.TRUE);
                    }
                    if (q04Var.A() && q04Var.y()) {
                        z7Var2.put(q04Var.w(), Boolean.TRUE);
                    }
                    if (q04Var.B()) {
                        if (q04Var.u() < 2 || q04Var.u() > 65535) {
                            this.a.b().w().c("Invalid sampling rate. Event name, sample rate", q04Var.w(), Integer.valueOf(q04Var.u()));
                        } else {
                            z7Var3.put(q04Var.w(), Integer.valueOf(q04Var.u()));
                        }
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, z7Var);
        this.g.put(str, z7Var2);
        this.i.put(str, z7Var3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r3 == null) goto L9;
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0093: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:148), block:B:37:0x0093 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void o(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.h4.o(java.lang.String):void");
    }

    private final void p(final String str, t04 t04Var) {
        if (t04Var.z() == 0) {
            this.j.e(str);
            return;
        }
        this.a.b().v().b("EES programs found", Integer.valueOf(t04Var.z()));
        s24 s24Var = (s24) t04Var.K().get(0);
        try {
            dx3 dx3Var = new dx3();
            dx3Var.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.c4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new w94("internal.remoteConfig", new g4(h4.this, str));
                }
            });
            dx3Var.d("internal.appMetadata", new Callable() { // from class: b14
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final h4 h4Var = h4.this;
                    final String str2 = str;
                    return new jd4("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.b4
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            h4 h4Var2 = h4.this;
                            String str3 = str2;
                            j5 R = h4Var2.b.W().R(str3);
                            HashMap hashMap = new HashMap();
                            hashMap.put("platform", "android");
                            hashMap.put("package_name", str3);
                            h4Var2.a.z().q();
                            hashMap.put("gmp_version", 73000L);
                            if (R != null) {
                                String g0 = R.g0();
                                if (g0 != null) {
                                    hashMap.put("app_version", g0);
                                }
                                hashMap.put("app_version_int", Long.valueOf(R.L()));
                                hashMap.put("dynamite_version", Long.valueOf(R.U()));
                            }
                            return hashMap;
                        }
                    });
                }
            });
            dx3Var.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.d4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new ed4(h4.this.k);
                }
            });
            dx3Var.c(s24Var);
            this.j.d(str, dx3Var);
            this.a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(s24Var.z().z()));
            Iterator it = s24Var.z().C().iterator();
            while (it.hasNext()) {
                this.a.b().v().b("EES program activity", ((q24) it.next()).A());
            }
        } catch (by3 unused) {
            this.a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(t04 t04Var) {
        defpackage.z7 z7Var = new defpackage.z7();
        if (t04Var != null) {
            for (z04 z04Var : t04Var.L()) {
                z7Var.put(z04Var.A(), z04Var.B());
            }
        }
        return z7Var;
    }

    static /* bridge */ /* synthetic */ dx3 s(h4 h4Var, String str) {
        h4Var.i();
        x42.f(str);
        if (!h4Var.C(str)) {
            return null;
        }
        if (!h4Var.h.containsKey(str) || h4Var.h.get(str) == null) {
            h4Var.o(str);
        } else {
            h4Var.p(str, (t04) h4Var.h.get(str));
        }
        return (dx3) h4Var.j.h().get(str);
    }

    final void A(String str) {
        h();
        this.h.remove(str);
    }

    final boolean B(String str) {
        h();
        t04 t = t(str);
        if (t == null) {
            return false;
        }
        return t.O();
    }

    public final boolean C(String str) {
        t04 t04Var;
        return (TextUtils.isEmpty(str) || (t04Var = (t04) this.h.get(str)) == null || t04Var.z() == 0) ? false : true;
    }

    final boolean D(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    final boolean E(String str, String str2) {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) {
        Boolean bool;
        h();
        o(str);
        if (D(str) && k9.W(str2)) {
            return true;
        }
        if (G(str) && k9.X(str2)) {
            return true;
        }
        Map map = (Map) this.f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean G(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        x42.f(str);
        s04 s04Var = (s04) m(str, bArr).w();
        if (s04Var == null) {
            return false;
        }
        n(str, s04Var);
        p(str, (t04) s04Var.r());
        this.h.put(str, (t04) s04Var.r());
        this.l.put(str, s04Var.y());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, q((t04) s04Var.r()));
        this.b.W().n(str, new ArrayList(s04Var.z()));
        try {
            s04Var.w();
            bArr = ((t04) s04Var.r()).m();
        } catch (RuntimeException e) {
            this.a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", j3.z(str), e);
        }
        k W = this.b.W();
        x42.f(str);
        W.h();
        W.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (W.a.z().B(null, z2.y0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (W.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                W.a.b().r().b("Failed to update remote config (got 0). appId", j3.z(str));
            }
        } catch (SQLiteException e2) {
            W.a.b().r().c("Error storing remote config. appId", j3.z(str), e2);
        }
        this.h.put(str, (t04) s04Var.r());
        return true;
    }

    final boolean I(String str) {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("device_model") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("google_signals");
    }

    final boolean M(String str) {
        h();
        o(str);
        if (this.e.get(str) != null) {
            return ((Set) this.e.get(str)).contains("os_version") || ((Set) this.e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean N(String str) {
        h();
        o(str);
        return this.e.get(str) != null && ((Set) this.e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.f
    public final String e(String str, String str2) {
        h();
        o(str);
        Map map = (Map) this.d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.t8
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final t04 t(String str) {
        i();
        h();
        x42.f(str);
        o(str);
        return (t04) this.h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.m.get(str);
    }

    final String w(String str) {
        h();
        o(str);
        return (String) this.l.get(str);
    }

    final Set y(String str) {
        h();
        o(str);
        return (Set) this.e.get(str);
    }

    protected final void z(String str) {
        h();
        this.m.put(str, null);
    }
}
