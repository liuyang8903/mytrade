package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c32 {
    private static long a = 0;
    private static HashSet b = null;
    private static long c = 0;
    private static int d = 0;
    private static long e = 0;
    private static int f = 0;
    private static boolean g = false;
    private static long h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a implements Serializable {
        public long m;
        public long n;

        public String toString() {
            return "Session started: " + yn2.e(this.m * 1000) + " ,duration: " + this.n;
        }

        private a() {
            this.m = 0L;
            this.n = 0L;
        }
    }

    public static void a() {
        Settings.p("RateDialog.Timeout", 0L);
    }

    public static int b() {
        return f;
    }

    public static long c() {
        return a;
    }

    public static long d() {
        return e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002c, code lost:
    
        if (r4 <= r6) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e() {
        /*
            boolean r0 = defpackage.c32.g
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            java.lang.String r0 = "RateDialog.Timeout"
            r2 = -1
            long r4 = net.metaquotes.metatrader4.tools.Settings.d(r0, r2)
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            r8 = 0
            int r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r10 != 0) goto L26
            r2 = 432000(0x69780, double:2.134364E-318)
            long r6 = r6 + r2
            net.metaquotes.metatrader4.tools.Settings.p(r0, r6)
            g()
            goto L2f
        L26:
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 == 0) goto L73
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 <= 0) goto L2f
            goto L73
        L2f:
            java.lang.String r2 = "Trade.SuccessCounter"
            long r2 = net.metaquotes.metatrader4.tools.Settings.d(r2, r8)
            r4 = 2
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 >= 0) goto L3c
            return r1
        L3c:
            java.lang.String r2 = "RateDialog.ShowCount"
            r3 = 1
            int r2 = net.metaquotes.metatrader4.tools.Settings.c(r2, r3)
            int r4 = defpackage.c32.d
            int r4 = r4 + r3
            long r4 = (long) r4
            r8 = 5
            r10 = 5
            int r11 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r11 < 0) goto L5e
            long r4 = defpackage.c32.c
            long r8 = defpackage.c32.a
            long r8 = r6 - r8
            long r4 = r4 + r8
            r8 = 600(0x258, double:2.964E-321)
            int r11 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r11 < 0) goto L5e
            if (r2 > r10) goto L5e
            r1 = 1
        L5e:
            if (r2 <= r10) goto L73
            long r2 = defpackage.c32.e
            int r4 = defpackage.c32.f
            long r8 = defpackage.c32.h
            defpackage.qj0.q(r2, r4, r8)
            r2 = 604800(0x93a80, double:2.98811E-318)
            long r6 = r6 + r2
            net.metaquotes.metatrader4.tools.Settings.p(r0, r6)
            g()
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c32.e():boolean");
    }

    public static void f() {
        Settings.p("RateDialog.Timeout", (System.currentTimeMillis() / 1000) + 2592000);
    }

    private static void g() {
        Settings.o("RateDialog.ShowCount", 1);
    }

    public static void h(int i, long j) {
        if (Settings.d("RateDialog.Timeout", -1L) == 0) {
            g = true;
            return;
        }
        a = System.currentTimeMillis() / 1000;
        d = 0;
        c = 0L;
        f = 0;
        e = 0L;
        h = j / 1000;
        try {
            b = (HashSet) Settings.f("RateDialog.SessionInfo");
        } catch (ClassCastException unused) {
            b = null;
        }
        if (b != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = b.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar != null) {
                    long j2 = aVar.m;
                    long j3 = aVar.n;
                    long j4 = j2 + j3;
                    long j5 = a;
                    if (j5 - j4 < 259200 || j4 >= h) {
                        if (j5 - j4 < 259200) {
                            c += j3;
                            d++;
                        }
                        if (j4 >= h) {
                            e += j3;
                            f++;
                        }
                    } else {
                        arrayList.add(aVar);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                b.removeAll(arrayList);
            }
        }
        int c2 = Settings.c("Build.Version", 0);
        if (Settings.a("RateDialog.NeedUpdate", false)) {
            if (c2 < i) {
                Settings.p("RateDialog.Timeout", a + 432000);
                Settings.o("Build.Version", i);
            } else {
                g = true;
            }
        }
        if (c2 == 0) {
            Settings.o("Build.Version", i);
        } else {
            if (c2 >= i || c2 == -1) {
                return;
            }
            Settings.p("RateDialog.Timeout", a + 432000);
            Settings.o("Build.Version", i);
        }
    }

    public static void i() {
        if (g) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        a aVar = new a();
        long j = a;
        aVar.m = j;
        long j2 = currentTimeMillis - j;
        aVar.n = j2;
        if (j2 > 10) {
            if (b == null) {
                b = new HashSet();
            }
            b.add(aVar);
            Settings.q("RateDialog.SessionInfo", b);
        }
    }

    public static void j() {
        Settings.m("RateDialog.NeedUpdate", true);
    }

    public static void k() {
        int c2 = Settings.c("RateDialog.ShowCount", 1);
        if (c2 <= 5) {
            Settings.o("RateDialog.ShowCount", c2 + 1);
        }
    }
}
