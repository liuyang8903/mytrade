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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class vg1 {
    private static volatile String e = "";
    Comparator a = new a();
    private ArrayList b = new ArrayList(15);
    private final c c = new c();
    private Thread d = null;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d6 d6Var, d6 d6Var2) {
            if (d6Var.d() != d6Var2.d()) {
                if (d6Var.d() == -1) {
                    return -1;
                }
                if (d6Var2.d() == -1) {
                    return 1;
                }
            }
            return d6Var.d() - d6Var2.d();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vg1.this.g();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends d6 {
        c() {
            super(0);
        }

        @Override // defpackage.d6
        public String e() {
            return d6.b();
        }
    }

    public vg1() {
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
                        if (obj instanceof d6) {
                            this.b.add((d6) obj);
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
        d6 h = h();
        if (h.c() != 0) {
            FintezaConnect.setApiPoint(h.a(), h.d());
            Settings.r("mql5.cdn.api.point", h.a());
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
            d6 d6Var = new d6(i);
            boolean k = k(d6Var);
            boolean z = d6Var.d() != -1;
            if (k && z) {
                arrayList.add(d6Var);
                Journal.debug("Point=" + d6Var.e() + ", ping=" + d6Var.d(), new Object[0]);
            } else {
                Journal.debug("Point=" + d6Var.e() + ", bad ping", new Object[0]);
            }
        }
        Journal.debug("Api end scan", new Object[0]);
        n(arrayList);
        o(arrayList);
    }

    private static long i(int i) {
        if (i > 200) {
            return 1209600000L;
        }
        if (i > 50) {
            return 1728000000L;
        }
        return i > 0 ? 2592000000L : 1209600000L;
    }

    private HttpURLConnection j(String str, String str2, String str3) {
        HttpURLConnection a2 = tw0.a(new URL(str3));
        if (a2 == null) {
            return null;
        }
        a2.setConnectTimeout(9000);
        a2.setReadTimeout(3000);
        a2.setUseCaches(false);
        a2.setRequestMethod(str);
        String a3 = vw0.a();
        if (!TextUtils.isEmpty(a3)) {
            a2.setRequestProperty("User-Agent", vw0.d(a3));
        }
        if (str2 != null) {
            a2.setRequestProperty("Cookie", vw0.d(str2));
        }
        return a2;
    }

    private boolean k(d6 d6Var) {
        boolean z = false;
        z = false;
        z = false;
        if (d6Var == null) {
            return false;
        }
        String e2 = d6Var.e();
        String c2 = new s70().a("server", e).c();
        if (!TextUtils.isEmpty(c2) && !TextUtils.isEmpty(e2)) {
            try {
                HttpURLConnection j = j("HEAD", c2, e2);
                if (j == null) {
                    return false;
                }
                if (j.getResponseCode() != 200) {
                    d6Var.f(-1);
                    j.disconnect();
                    return false;
                }
                boolean z2 = false;
                for (int i = 0; i < 1; i++) {
                    try {
                        int l = l(c2, e2);
                        d6Var.f(l);
                        if (l != -1) {
                            z2 = true;
                        }
                    } catch (IOException | RuntimeException unused) {
                        z = z2;
                        d6Var.f(-1);
                        return z;
                    }
                }
                j.disconnect();
                return z2;
            } catch (IOException | RuntimeException unused2) {
            }
        }
        return z;
    }

    private int l(String str, String str2) {
        HttpURLConnection j = j("HEAD", str, str2);
        if (j == null) {
            return -1;
        }
        try {
            long nanoTime = System.nanoTime();
            if (j.getResponseCode() != 200) {
                return -1;
            }
            long nanoTime2 = (System.nanoTime() - nanoTime) / 1000000;
            if (b(j)) {
                return (int) Math.min(Math.max(1L, nanoTime2), 10000L);
            }
            return -1;
        } finally {
            j.disconnect();
        }
    }

    public static void m(String str) {
        if (str == null) {
            e = "";
        } else {
            e = str;
        }
    }

    private synchronized void n(ArrayList arrayList) {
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

    private synchronized void o(ArrayList arrayList) {
        try {
            if (arrayList.size() == 0) {
                return;
            }
            int d = ((d6) arrayList.get(0)).d();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int d2 = ((d6) obj).d();
                boolean z = true;
                boolean z2 = d2 != -1;
                if (d2 >= d) {
                    z = false;
                }
                if (z2 && z) {
                    d = d2;
                }
            }
            Settings.p("MQAPI.Points.Rescan", SystemClock.elapsedRealtime() + i(d));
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
        d6 d6Var = new d6(i);
        d6Var.f(1000);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            d6 d6Var2 = (d6) obj;
            if (d6Var2.c() == d6Var.c()) {
                arrayList.add(d6Var);
            } else {
                arrayList.add(d6Var2);
            }
        }
        n(arrayList);
    }

    public synchronized d6 h() {
        for (int i = 0; i < this.b.size(); i++) {
            d6 d6Var = (d6) this.b.get(i);
            if (d6Var.d() != -1) {
                return d6Var;
            }
        }
        return this.c;
    }
}
