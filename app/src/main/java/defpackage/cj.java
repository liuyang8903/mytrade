package defpackage;

import android.content.Context;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.ReferralDetails;
import net.metaquotes.metatrader4.network.BrokerInfo;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cj {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return cj.this.f(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        /* synthetic */ Object m;
        int o;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return cj.this.g(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return cj.this.h(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        int u;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return cj.this.n(null, null, null, null, this);
        }
    }

    private final Object b(Context context, u50 u50Var, s80 s80Var) {
        ArrayList arrayList = new ArrayList();
        if (u50Var != null) {
            arrayList.addAll(u50Var.b());
            c(context, u50Var);
        }
        Object n = n(context, arrayList, u50Var != null ? u50Var.e() : null, u50Var != null ? u50Var.c() : null, s80Var);
        return n == l61.e() ? n : b83.a;
    }

    private final void c(Context context, u50 u50Var) {
        v50 a2 = u50Var.a();
        if (a2 != null && !TextUtils.isEmpty(a2.b()) && !TextUtils.isEmpty(a2.a())) {
            Settings.r("city", a2.a());
            net.metaquotes.metatrader4.terminal.a.t0(a2.b());
        }
        String d2 = u50Var.d();
        if (d2 != null && d2.length() != 0) {
            try {
                z73.c(context, d2);
            } catch (o61 e) {
                ExceptionHandler.d(new RuntimeException("Can't set confirmed _fz_uniq. utm_cookie: [" + d2 + "]", e));
            }
        }
        List b2 = u50Var.b();
        if (!b2.isEmpty()) {
            String str = (String) b2.get(0);
            if (str.length() > 0) {
                FintezaConnect.setBrokerServerName(Uri.encode(str));
            }
        }
        new fa3().a(u50Var.e(), u50Var.c(), b2.isEmpty() ? null : (String) b2.get(0), false);
    }

    private final void d(Context context, lc0 lc0Var) {
        y52.g(lc0Var.b());
        new fa3().a(lc0Var.d(), lc0Var.c(), lc0Var.a(), true);
        z73.d(context);
        Settings.m("Preferential.Decoded", true);
    }

    private final void e(Context context, ReferralDetails referralDetails) {
        Settings.q("Referral", referralDetails);
        z73.e(context);
        if (referralDetails.q == 0) {
            o(referralDetails.o, referralDetails.n, referralDetails.m);
            String str = referralDetails.m;
            k61.d(str, "utm");
            p(str, context);
        }
    }

    private final void i(Context context) {
        if (m()) {
            return;
        }
        z73.d(context);
        Settings.m("Preferential.Decoded", true);
        z73.f(context);
    }

    private final List j(Set set, List list) {
        if (set.contains("MetaQuotes-Demo")) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        BrokerInfo brokerInfo = null;
        while (it.hasNext()) {
            BrokerInfo brokerInfo2 = (BrokerInfo) it.next();
            Iterator<qh> it2 = brokerInfo2.getServers().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(brokerInfo2);
                    break;
                }
                if (vu2.x("MetaQuotes-Demo", it2.next().f(), true)) {
                    brokerInfo = brokerInfo2;
                    break;
                }
            }
        }
        return (!arrayList.isEmpty() || brokerInfo == null) ? arrayList : j20.d(brokerInfo);
    }

    private final String k() {
        return "https://download.terminal.free/cdn/mobile/mt4/android/confirm";
    }

    private final String l(String str) {
        String str2;
        if (str == null || vu2.W(str)) {
            str2 = "";
        } else {
            str2 = "?" + str;
        }
        return "https://content.finteza.com/api/google/campaign/decode" + str2;
    }

    private final boolean m() {
        return Settings.a("Preferential.Decoded", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(android.content.Context r5, java.util.List r6, java.lang.String r7, java.lang.String r8, defpackage.s80 r9) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj.n(android.content.Context, java.util.List, java.lang.String, java.lang.String, s80):java.lang.Object");
    }

    private final void o(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
            urlQuerySanitizer.setAllowUnregisteredParamaters(true);
            urlQuerySanitizer.parseQuery(str);
            List<UrlQuerySanitizer.ParameterValuePair> parameterList = urlQuerySanitizer.getParameterList();
            int size = parameterList.size();
            for (int i = 0; i < size; i++) {
                UrlQuerySanitizer.ParameterValuePair parameterValuePair = parameterList.get(i);
                if (parameterValuePair != null && !TextUtils.equals(parameterValuePair.mValue, "(not set)")) {
                    hashMap.put(parameterValuePair.mParameter, parameterValuePair.mValue);
                }
            }
        }
        hashMap.put("utm_referer_install", String.valueOf(j));
        hashMap.put("utm_referer_click", String.valueOf(j2));
        FintezaConnect.pushEventOur("Install AppStore", hashMap);
    }

    private final void p(String str, Context context) {
        Map a2 = jd2.a.a(str);
        String str2 = (String) a2.get("ref_id");
        if (a2.containsKey("server")) {
            FintezaConnect.setBrokerServerName(Uri.encode((String) a2.get("server")));
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        try {
            z73.c(context, str2);
        } catch (o61 e) {
            ExceptionHandler.d(new RuntimeException("Can't set confirmed _fz_uniq. InstallReferrer: [" + str + "]", e));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0117, code lost:
    
        if (b(r4, r10, r0) != r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
    
        if (r10 == r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(android.content.Context r9, defpackage.s80 r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj.f(android.content.Context, s80):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(1:24))|11|12|(2:14|15)|17))|26|6|7|(0)(0)|11|12|(0)|17) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(defpackage.s80 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof cj.b
            if (r0 == 0) goto L13
            r0 = r7
            cj$b r0 = (cj.b) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            cj$b r0 = new cj$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            defpackage.bf2.b(r7)     // Catch: java.lang.Exception -> L61
            goto L4b
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            defpackage.bf2.b(r7)
            net.metaquotes.metatrader4.network.b r7 = new net.metaquotes.metatrader4.network.b     // Catch: java.lang.Exception -> L61
            r7.<init>()     // Catch: java.lang.Exception -> L61
            java.lang.String r2 = r6.k()     // Catch: java.lang.Exception -> L61
            java.lang.String r5 = defpackage.i11.a()     // Catch: java.lang.Exception -> L61
            r0.o = r4     // Catch: java.lang.Exception -> L61
            java.lang.Object r7 = r7.b(r2, r5, r0)     // Catch: java.lang.Exception -> L61
            if (r7 != r1) goto L4b
            return r1
        L4b:
            net.metaquotes.metatrader4.network.c r7 = (net.metaquotes.metatrader4.network.c) r7     // Catch: java.lang.Exception -> L61
            boolean r0 = r7 instanceof net.metaquotes.metatrader4.network.c.b
            if (r0 == 0) goto L61
            w50 r0 = new w50
            r0.<init>()
            net.metaquotes.metatrader4.network.c$b r7 = (net.metaquotes.metatrader4.network.c.b) r7
            java.lang.String r7 = r7.a()
            u50 r7 = r0.a(r7)
            return r7
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj.g(s80):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:20|21))(3:22|23|(1:25))|12|13|(2:15|16)(1:18)))|27|6|7|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r7, defpackage.s80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof cj.c
            if (r0 == 0) goto L13
            r0 = r8
            cj$c r0 = (cj.c) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            cj$c r0 = new cj$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.m
            java.lang.String r7 = (java.lang.String) r7
            defpackage.bf2.b(r8)     // Catch: java.lang.Exception -> L58
            goto L55
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            defpackage.bf2.b(r8)
            net.metaquotes.metatrader4.network.b r8 = new net.metaquotes.metatrader4.network.b     // Catch: java.lang.Exception -> L58
            r8.<init>()     // Catch: java.lang.Exception -> L58
            java.lang.String r2 = r6.l(r7)     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = defpackage.i11.a()     // Catch: java.lang.Exception -> L58
            java.lang.Object r7 = defpackage.hs2.a(r7)     // Catch: java.lang.Exception -> L58
            r0.m = r7     // Catch: java.lang.Exception -> L58
            r0.p = r4     // Catch: java.lang.Exception -> L58
            java.lang.Object r8 = r8.b(r2, r5, r0)     // Catch: java.lang.Exception -> L58
            if (r8 != r1) goto L55
            return r1
        L55:
            net.metaquotes.metatrader4.network.c r8 = (net.metaquotes.metatrader4.network.c) r8     // Catch: java.lang.Exception -> L58
            goto L59
        L58:
            r8 = r3
        L59:
            boolean r7 = r8 instanceof net.metaquotes.metatrader4.network.c.b
            if (r7 == 0) goto L6d
            mc0 r7 = new mc0
            r7.<init>()
            net.metaquotes.metatrader4.network.c$b r8 = (net.metaquotes.metatrader4.network.c.b) r8
            java.lang.String r8 = r8.a()
            lc0 r7 = r7.b(r8)
            return r7
        L6d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj.h(java.lang.String, s80):java.lang.Object");
    }
}
