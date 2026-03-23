package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.h4;
import defpackage.bx3;
import defpackage.kr3;
import defpackage.kw1;
import defpackage.lk3;
import defpackage.mk3;
import defpackage.mm3;
import defpackage.ok3;
import defpackage.om3;
import defpackage.pk3;
import defpackage.sm3;
import defpackage.tt3;
import defpackage.uw3;
import defpackage.vk3;
import defpackage.vv3;
import defpackage.xh3;
import defpackage.z91;
import defpackage.zg3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h4 extends t8 implements f {
    private final Map d;
    final Map e;
    final Map f;
    final Map g;
    private final Map h;
    private final Map i;
    final z91 j;
    final uw3 k;
    private final Map l;
    private final Map m;
    private final Map n;

    h4(d9 d9Var) {
        super(d9Var);
        this.d = new defpackage.c8();
        this.e = new defpackage.c8();
        this.f = new defpackage.c8();
        this.g = new defpackage.c8();
        this.h = new defpackage.c8();
        this.l = new defpackage.c8();
        this.m = new defpackage.c8();
        this.n = new defpackage.c8();
        this.i = new defpackage.c8();
        this.j = new e4(this, 20);
        this.k = new f4(this);
    }

    private final pk3 m(String str, byte[] bArr) {
        if (bArr == null) {
            return pk3.F();
        }
        try {
            pk3 pk3Var = (pk3) ((ok3) g9.C(pk3.D(), bArr)).q();
            this.a.b().v().c("Parsed config. version, gmp_app_id", pk3Var.Q() ? Long.valueOf(pk3Var.B()) : null, pk3Var.P() ? pk3Var.G() : null);
            return pk3Var;
        } catch (RuntimeException e) {
            this.a.b().w().c("Unable to merge remote config. appId", j3.z(str), e);
            return pk3.F();
        } catch (kr3 e2) {
            this.a.b().w().c("Unable to merge remote config. appId", j3.z(str), e2);
            return pk3.F();
        }
    }

    private final void n(String str, ok3 ok3Var) {
        HashSet hashSet = new HashSet();
        defpackage.c8 c8Var = new defpackage.c8();
        defpackage.c8 c8Var2 = new defpackage.c8();
        defpackage.c8 c8Var3 = new defpackage.c8();
        if (ok3Var != null) {
            vv3.c();
            if (this.a.z().B(null, z2.n0)) {
                Iterator it = ok3Var.z().iterator();
                while (it.hasNext()) {
                    hashSet.add(((lk3) it.next()).A());
                }
            }
            for (int i = 0; i < ok3Var.t(); i++) {
                mk3 mk3Var = (mk3) ok3Var.u(i).w();
                if (mk3Var.v().isEmpty()) {
                    this.a.b().w().a("EventConfig contained null event name");
                } else {
                    String v = mk3Var.v();
                    String b = sm3.b(mk3Var.v());
                    if (!TextUtils.isEmpty(b)) {
                        mk3Var.u(b);
                        ok3Var.w(i, mk3Var);
                    }
                    if (mk3Var.y() && mk3Var.w()) {
                        c8Var.put(v, Boolean.TRUE);
                    }
                    if (mk3Var.z() && mk3Var.x()) {
                        c8Var2.put(mk3Var.v(), Boolean.TRUE);
                    }
                    if (mk3Var.A()) {
                        if (mk3Var.t() < 2 || mk3Var.t() > 65535) {
                            this.a.b().w().c("Invalid sampling rate. Event name, sample rate", mk3Var.v(), Integer.valueOf(mk3Var.t()));
                        } else {
                            c8Var3.put(mk3Var.v(), Integer.valueOf(mk3Var.t()));
                        }
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, c8Var);
        this.g.put(str, c8Var2);
        this.i.put(str, c8Var3);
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

    private final void p(final String str, pk3 pk3Var) {
        if (pk3Var.z() == 0) {
            this.j.e(str);
            return;
        }
        this.a.b().v().b("EES programs found", Integer.valueOf(pk3Var.z()));
        om3 om3Var = (om3) pk3Var.K().get(0);
        try {
            zg3 zg3Var = new zg3();
            zg3Var.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.c4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new tt3("internal.remoteConfig", new g4(h4.this, str));
                }
            });
            zg3Var.d("internal.appMetadata", new Callable() { // from class: xk3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final h4 h4Var = h4.this;
                    final String str2 = str;
                    return new gx3("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.b4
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
            zg3Var.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.d4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new bx3(h4.this.k);
                }
            });
            zg3Var.c(om3Var);
            this.j.d(str, zg3Var);
            this.a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(om3Var.z().z()));
            Iterator it = om3Var.z().C().iterator();
            while (it.hasNext()) {
                this.a.b().v().b("EES program activity", ((mm3) it.next()).A());
            }
        } catch (xh3 unused) {
            this.a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(pk3 pk3Var) {
        defpackage.c8 c8Var = new defpackage.c8();
        if (pk3Var != null) {
            for (vk3 vk3Var : pk3Var.L()) {
                c8Var.put(vk3Var.A(), vk3Var.B());
            }
        }
        return c8Var;
    }

    static /* bridge */ /* synthetic */ zg3 s(h4 h4Var, String str) {
        h4Var.i();
        kw1.f(str);
        if (!h4Var.C(str)) {
            return null;
        }
        if (!h4Var.h.containsKey(str) || h4Var.h.get(str) == null) {
            h4Var.o(str);
        } else {
            h4Var.p(str, (pk3) h4Var.h.get(str));
        }
        return (zg3) h4Var.j.h().get(str);
    }

    final void A(String str) {
        h();
        this.h.remove(str);
    }

    final boolean B(String str) {
        h();
        pk3 t = t(str);
        if (t == null) {
            return false;
        }
        return t.O();
    }

    public final boolean C(String str) {
        pk3 pk3Var;
        return (TextUtils.isEmpty(str) || (pk3Var = (pk3) this.h.get(str)) == null || pk3Var.z() == 0) ? false : true;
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
        kw1.f(str);
        ok3 ok3Var = (ok3) m(str, bArr).w();
        if (ok3Var == null) {
            return false;
        }
        n(str, ok3Var);
        p(str, (pk3) ok3Var.q());
        this.h.put(str, (pk3) ok3Var.q());
        this.l.put(str, ok3Var.x());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, q((pk3) ok3Var.q()));
        this.b.W().n(str, new ArrayList(ok3Var.y()));
        try {
            ok3Var.v();
            bArr = ((pk3) ok3Var.q()).m();
        } catch (RuntimeException e) {
            this.a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", j3.z(str), e);
        }
        k W = this.b.W();
        kw1.f(str);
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
        this.h.put(str, (pk3) ok3Var.q());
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

    protected final pk3 t(String str) {
        i();
        h();
        kw1.f(str);
        o(str);
        return (pk3) this.h.get(str);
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
