package net.metaquotes.metatrader4.ui.otp;

import android.content.res.Resources;
import defpackage.ai;
import defpackage.ar0;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.dg0;
import defpackage.j20;
import defpackage.k61;
import defpackage.l61;
import defpackage.mr2;
import defpackage.nw2;
import defpackage.qc0;
import defpackage.s80;
import defpackage.vu2;
import defpackage.w90;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c {
    public static final c a = new c();
    private static final List b = j20.m("cn.pool.ntp.org", "asia.pool.ntp.org");

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.otp.c$a$a, reason: collision with other inner class name */
        public static final class C0153a extends a {
            private final String a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0153a(String str) {
                super(null);
                k61.e(str, "message");
                this.a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0153a) && k61.a(this.a, ((C0153a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.a + ")";
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b extends a {
            private final long a;
            private final long b;
            private final String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, long j2, String str) {
                super(null);
                k61.e(str, "server");
                this.a = j;
                this.b = j2;
                this.c = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.a == bVar.a && this.b == bVar.b && k61.a(this.c, bVar.c);
            }

            public int hashCode() {
                return (((ar0.a(this.a) * 31) + ar0.a(this.b)) * 31) + this.c.hashCode();
            }

            public String toString() {
                return "Success(delta=" + this.a + ", syncTime=" + this.b + ", server=" + this.c + ")";
            }
        }

        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ Resources o;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Resources resources, int i, s80 s80Var) {
            super(2, s80Var);
            this.o = resources;
            this.p = i;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new b(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            c cVar = c.a;
            String f = cVar.f(this.o);
            a.b k = cVar.k(f, this.p);
            if (k != null) {
                return k;
            }
            Iterator it = c.b.iterator();
            while (it.hasNext()) {
                a.b k2 = c.a.k((String) it.next(), this.p);
                if (k2 != null) {
                    return k2;
                }
            }
            return new a.C0153a("All NTP servers failed (tried: " + f + ", " + j20.c0(c.b, ", ", null, null, 0, null, null, 62, null) + ")");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(Resources resources) {
        try {
            int identifier = Resources.getSystem().getIdentifier("config_ntpServer", "string", "android");
            if (identifier != 0) {
                String string = resources.getString(identifier);
                k61.d(string, "getString(...)");
                if (!vu2.W(string)) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return "pool.ntp.org";
    }

    public static /* synthetic */ Object j(c cVar, Resources resources, int i, s80 s80Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1000;
        }
        return cVar.i(resources, i, s80Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a.b k(String str, int i) {
        String str2;
        Exception exc;
        try {
            mr2 mr2Var = new mr2();
            mr2Var.d(str, i);
            long a2 = mr2Var.a();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                if (a2 < 1440430036) {
                    Journal.add("Time", "Server \"" + str + "\" returned incorrect time");
                    return null;
                }
                long j = (currentTimeMillis - a2) / 1000;
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                Settings.p("OTP.TimeDelta", j);
                Settings.p("OTP.SyncTime", currentTimeMillis);
                if (r0 != null) {
                    r0.setUnixTimeDelta(j);
                }
                Journal.add("Time", "Synchronized with server: \"" + str + "\", delta: " + j);
                str2 = str;
                try {
                    return new a.b(j, currentTimeMillis, str2);
                } catch (Exception e) {
                    e = e;
                    exc = e;
                    Journal.add("Time", "Server \"" + str2 + "\" failed: " + exc.getMessage());
                    return null;
                }
            } catch (Exception e2) {
                exc = e2;
                str2 = str;
                Journal.add("Time", "Server \"" + str2 + "\" failed: " + exc.getMessage());
                return null;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = str;
        }
    }

    public final long d() {
        return System.currentTimeMillis() - (Settings.d("OTP.TimeDelta", 0L) * 1000);
    }

    public final Long e() {
        long d = Settings.d("OTP.SyncTime", -1L);
        if (d == -1) {
            return null;
        }
        return Long.valueOf(d);
    }

    public final long g() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            return r0.getSyncTime() * 1000;
        }
        return 0L;
    }

    public final boolean h() {
        Long e = e();
        if (e != null) {
            return System.currentTimeMillis() - e.longValue() > 86400000;
        }
        return true;
    }

    public final Object i(Resources resources, int i, s80 s80Var) {
        return ai.e(dg0.b(), new b(resources, i, null), s80Var);
    }
}
