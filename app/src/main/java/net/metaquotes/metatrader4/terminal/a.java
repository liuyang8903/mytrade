package net.metaquotes.metatrader4.terminal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.hn1;
import defpackage.sv2;
import defpackage.sy1;
import defpackage.tv2;
import defpackage.tw1;
import java.lang.ref.WeakReference;
import java.util.Locale;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a extends TerminalMail {
    private static a l;
    private static int n;
    private static final Object m = new Object();
    private static final Handler o = new Handler(Looper.getMainLooper());
    private static c p = null;
    private static final sy1 q = new C0139a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.terminal.a$a, reason: collision with other inner class name */
    class C0139a implements sy1 {
        C0139a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            synchronized (a.m) {
                try {
                    if (a.l != null && MT4Application.g()) {
                        a aVar = a.l;
                        boolean z = true;
                        if (i != 1) {
                            z = false;
                        }
                        aVar.networkSetAvailable(z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void p(a aVar);

        void s(a aVar, long j, String str);

        void t(a aVar);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.m) {
                try {
                    if (a.l != null) {
                        a.o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private c() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends Thread {
        private final WeakReference m;
        private final b n;
        private final sv2 o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.terminal.a$d$a, reason: collision with other inner class name */
        class RunnableC0140a implements Runnable {
            final /* synthetic */ long m;

            RunnableC0140a(long j) {
                this.m = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.l.k(this.m);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Context context) {
            if (a.l == null) {
                return false;
            }
            if (a.l.z(context)) {
                return true;
            }
            Journal.add("Terminal", "Can't restore bases.");
            a.l.f((short) 32766, a.q);
            a.l.shutdown();
            a.l = null;
            a.n = 0;
            if (a.p != null) {
                a.o.removeCallbacks(a.p);
                a.p = null;
            }
            return false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AccountRecord c;
            Context context = (Context) this.m.get();
            if (context == null) {
                return;
            }
            synchronized (a.m) {
                try {
                    if (a.l == null) {
                        if (a.p != null) {
                            a.o.removeCallbacks(a.p);
                            a.p = null;
                        }
                        a.n = 0;
                        return;
                    }
                    if (b(context)) {
                        b bVar = this.n;
                        if (bVar != null) {
                            bVar.t(a.l);
                            if (a.l.accountsTotal() != 0) {
                                long d = Settings.d("Main.LastAccount", 0L);
                                sv2 sv2Var = this.o;
                                if (sv2Var != null) {
                                    long j = sv2Var.a;
                                    if (j != -1) {
                                        d = j;
                                    } else if (!TextUtils.isEmpty(sv2Var.c) && (c = tv2.c(a.r0(), this.o.c, d)) != null) {
                                        d = c.n;
                                    }
                                }
                                if (d == 0) {
                                    this.n.p(a.l);
                                } else if (a.l.accountsGet(d) != null) {
                                    new Thread(new RunnableC0140a(d)).start();
                                } else if (this.o != null) {
                                    this.n.s(a.l, d, this.o.c);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private d(Context context, b bVar, sv2 sv2Var) {
            this.n = bVar;
            this.m = new WeakReference(context);
            this.o = sv2Var;
            setName("RestoreThread");
        }
    }

    protected a(Context context) {
        super(context);
        if (!initialize(context)) {
            throw new ClassNotFoundException();
        }
        b0(context);
        setUnixTimeDelta(Settings.d("OTP.TimeDelta", 0L));
    }

    public static a n0(Context context, b bVar) {
        synchronized (m) {
            try {
                c cVar = p;
                if (cVar != null) {
                    o.removeCallbacks(cVar);
                    p = null;
                }
                if (context instanceof Activity) {
                    ExceptionHandler.h(context.getClass().getSimpleName());
                }
                a aVar = l;
                if (aVar != null) {
                    n++;
                    return aVar;
                }
                try {
                    MQString.b();
                } catch (ExceptionInInitializerError unused) {
                }
                MQString.d();
                n = 0;
                if (!MT4Application.g()) {
                    return null;
                }
                try {
                    Journal.initialize(context);
                    l = new a(context);
                    l.E(Settings.e());
                    String e = new tw1(context).e();
                    if (e != null) {
                        l.G(e);
                    }
                    l.H(Settings.i("Preferential.UtmCampaign", null));
                    hn1.e(context.getApplicationContext());
                    l.e((short) 32766, q);
                    l.networkSetAvailable(hn1.c());
                    Journal.add("Terminal", "Terminal instance created");
                    if (bVar != null) {
                        new d(context, bVar, net.metaquotes.metatrader4.terminal.b.a.a()).start();
                    } else if (!d.b(context)) {
                        return null;
                    }
                    n = 1;
                    return l;
                } catch (ClassNotFoundException unused2) {
                    l = null;
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o0() {
        a aVar = l;
        if (aVar == null) {
            return;
        }
        aVar.f((short) 32766, q);
        l.o(true);
        l.B(TerminalNative._sAppContext);
        Journal.add("Terminal", "Terminal instance shutdown");
        Journal.flush();
        l.shutdown();
        l = null;
        p = null;
        Context context = TerminalNative._sAppContext;
        if (context != null) {
            hn1.f(context);
        }
        TerminalNative._sAppContext = null;
    }

    public static void p0(boolean z) {
        a aVar;
        synchronized (m) {
            try {
                int i = n;
                if (i != 0 && (aVar = l) != null) {
                    int i2 = i - 1;
                    n = i2;
                    if (i2 <= 0) {
                        n = 0;
                        if (!z) {
                            o0();
                            return;
                        }
                        aVar.historyChartSave();
                        Journal.flush();
                        if (p == null) {
                            p = new c();
                        }
                        o.postDelayed(p, 180000L);
                    }
                }
            } finally {
            }
        }
    }

    public static String q0(String str) {
        return Settings.i("Status", str);
    }

    public static a r0() {
        a aVar;
        synchronized (m) {
            aVar = l;
        }
        return aVar;
    }

    public static void t0(String str) {
        Locale[] availableLocales = Locale.getAvailableLocales();
        if (str == null || TextUtils.isEmpty(str) || str.length() < 2) {
            return;
        }
        String substring = str.substring(0, 2);
        for (int i = 0; i < availableLocales.length; i++) {
            if (substring.compareToIgnoreCase(availableLocales[i].getCountry()) == 0) {
                Settings.r("Status", availableLocales[i].getDisplayCountry(Locale.ENGLISH));
                Settings.p("Status.RequestTIme", System.currentTimeMillis());
            }
        }
    }

    public boolean s0() {
        return networkConnectionState() == 3;
    }
}
