package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wm1 {
    private static volatile String e = "";
    Comparator a = new a();
    private ArrayList b = new ArrayList(15);
    private final c c = new c();
    private Thread d = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e6 e6Var, e6 e6Var2) {
            if (e6Var.e() != e6Var2.e()) {
                if (e6Var.e() == -1) {
                    return -1;
                }
                if (e6Var2.e() == -1) {
                    return 1;
                }
            }
            return e6Var.e() - e6Var2.e();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wm1.this.g();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends e6 {
        c() {
            super(0);
        }

        @Override // defpackage.e6
        public String f() {
            return e6.c();
        }
    }

    public wm1() {
        String a2 = e6.a();
        if (!TextUtils.equals(a2, Settings.i("MQAPI.Points.Domain", null))) {
            Settings.p("MQAPI.Points.Rescan", 0L);
            Settings.r("MQAPI.Points.Domain", a2);
            return;
        }
        if (Settings.d("MQAPI.Points.Rescan", -1L) <= SystemClock.elapsedRealtime()) {
            return;
        }
        Object f = Settings.f("MQAPI.Points.Store");
        if (f instanceof ArrayList) {
            try {
                ArrayList arrayList = (ArrayList) f;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (obj instanceof e6) {
                            this.b.add((e6) obj);
                        }
                    }
                }
                d();
            } catch (ClassCastException unused) {
            }
        }
    }

    private boolean b(HttpURLConnection httpURLConnection) {
        String headerField;
        return (httpURLConnection == null || (headerField = httpURLConnection.getHeaderField("X-Service")) == null || headerField.compareTo("MQL5 API") != 0) ? false : true;
    }

    private void d() {
        e6 i = i();
        if (i.d() != 0) {
            FintezaConnect.setApiPoint(i.b(), i.e());
            Settings.r("mql5.cdn.api.point", i.b());
        }
    }

    private synchronized void f() {
        if (this.d == null && this.b.size() <= 0) {
            Thread thread = new Thread(new b(), "ApiScan");
            this.d = thread;
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Journal.debug("Api begin scan", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 15; i++) {
            e6 e6Var = new e6(i);
            boolean m = m(e6Var);
            boolean z = e6Var.e() != -1;
            if (m && z) {
                arrayList.add(e6Var);
                Journal.debug("Point=" + e6Var.f() + ", ping=" + e6Var.e(), new Object[0]);
            } else {
                Journal.debug("Point=" + e6Var.f() + ", bad ping", new Object[0]);
            }
        }
        Journal.debug("Api end scan", new Object[0]);
        p(arrayList);
        q(arrayList);
    }

    private static long j(int i) {
        if (i > 200) {
            return 1209600000L;
        }
        if (i > 50) {
            return 1728000000L;
        }
        return i > 0 ? 2592000000L : 1209600000L;
    }

    private HttpURLConnection k(String str, String str2, String str3) {
        HttpURLConnection a2 = g11.a(new URL(str3));
        if (a2 == null) {
            return null;
        }
        a2.setConnectTimeout(9000);
        a2.setReadTimeout(3000);
        a2.setUseCaches(false);
        a2.setRequestMethod(str);
        String a3 = i11.a();
        if (!TextUtils.isEmpty(a3)) {
            a2.setRequestProperty("User-Agent", i11.d(a3));
        }
        if (str2 != null) {
            a2.setRequestProperty("Cookie", i11.d(str2));
        }
        return a2;
    }

    private boolean m(e6 e6Var) {
        boolean z = false;
        z = false;
        z = false;
        if (e6Var == null) {
            return false;
        }
        String f = e6Var.f();
        String c2 = new x80().a("server", e).c();
        if (!TextUtils.isEmpty(c2) && !TextUtils.isEmpty(f)) {
            try {
                HttpURLConnection k = k("HEAD", c2, f);
                if (k == null) {
                    return false;
                }
                if (k.getResponseCode() != 200) {
                    e6Var.g(-1);
                    k.disconnect();
                    return false;
                }
                boolean z2 = false;
                for (int i = 0; i < 1; i++) {
                    try {
                        int n = n(c2, f);
                        e6Var.g(n);
                        if (n != -1) {
                            z2 = true;
                        }
                    } catch (IOException | RuntimeException unused) {
                        z = z2;
                        e6Var.g(-1);
                        return z;
                    }
                }
                k.disconnect();
                return z2;
            } catch (IOException | RuntimeException unused2) {
            }
        }
        return z;
    }

    private int n(String str, String str2) {
        HttpURLConnection k = k("HEAD", str, str2);
        if (k == null) {
            return -1;
        }
        try {
            long nanoTime = System.nanoTime();
            if (k.getResponseCode() != 200) {
                return -1;
            }
            long nanoTime2 = (System.nanoTime() - nanoTime) / 1000000;
            if (b(k)) {
                return (int) Math.min(Math.max(1L, nanoTime2), 10000L);
            }
            return -1;
        } finally {
            k.disconnect();
        }
    }

    public static void o(String str) {
        if (str == null) {
            e = "";
        } else {
            e = str;
        }
    }

    private synchronized void p(ArrayList arrayList) {
        try {
            Collections.sort(arrayList, this.a);
            this.b = arrayList;
            if (arrayList.size() > 0) {
                Settings.q("MQAPI.Points.Store", arrayList);
            }
            d();
            this.d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void q(ArrayList arrayList) {
        try {
            if (arrayList.size() == 0) {
                return;
            }
            int e2 = ((e6) arrayList.get(0)).e();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int e3 = ((e6) obj).e();
                boolean z = true;
                boolean z2 = e3 != -1;
                if (e3 >= e2) {
                    z = false;
                }
                if (z2 && z) {
                    e2 = e3;
                }
            }
            Settings.p("MQAPI.Points.Rescan", SystemClock.elapsedRealtime() + j(e2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c() {
        if (this.b.size() == 0) {
            f();
        }
    }

    public void e(int i) {
        e6 e6Var = new e6(i);
        e6Var.g(1000);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            e6 e6Var2 = (e6) obj;
            if (e6Var2.d() == e6Var.d()) {
                arrayList.add(e6Var);
            } else {
                arrayList.add(e6Var2);
            }
        }
        p(arrayList);
    }

    public e6 h() {
        return this.c;
    }

    public synchronized e6 i() {
        for (int i = 0; i < this.b.size(); i++) {
            e6 e6Var = (e6) this.b.get(i);
            if (e6Var.e() != -1) {
                return e6Var;
            }
        }
        return this.c;
    }

    public synchronized void l(int i) {
        if (i == 0) {
            return;
        }
        try {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                e6 e6Var = (e6) obj;
                if (e6Var.d() == i) {
                    e6Var.g(-1);
                    break;
                }
            }
            Settings.q("MQAPI.Points.Store", this.b);
            Settings.p("MQAPI.Points.Rescan", 0L);
        } catch (Throwable th) {
            throw th;
        }
    }
}
