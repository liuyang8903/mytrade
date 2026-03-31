package net.metaquotes.metatrader4;

import android.content.Context;
import android.content.Intent;
import android.text.format.DateUtils;
import android.util.Log;
import defpackage.eu2;
import defpackage.f82;
import defpackage.fe1;
import defpackage.i11;
import defpackage.im2;
import defpackage.k61;
import defpackage.ml1;
import defpackage.nl1;
import defpackage.qc0;
import defpackage.tt1;
import defpackage.vm1;
import defpackage.x80;
import defpackage.zs2;
import net.metaquotes.channels.AlertsBase;
import net.metaquotes.channels.ChatApi;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.settings.g;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class MT4Application extends Hilt_MT4Application {
    public static final a s = new a(null);
    private static MT4Application t;
    private b o;
    public e2 p;
    public im2 q;
    public NotificationsBase r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final Context a() {
            return MT4Application.t;
        }

        public final void b() {
            try {
                System.loadLibrary("mt4");
            } catch (UnsatisfiedLinkError e) {
                Log.e("MetaTrader4", e.getMessage(), e);
                zs2.a("Initialize error: " + e.getMessage() + ".");
            }
        }

        public final void c(Context context) {
            k61.e(context, "context");
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                context.startActivity(Intent.makeRestartActivityTask(launchIntentForPackage.getComponent()));
                Runtime.getRuntime().exit(0);
            }
        }

        public final void d(String str) {
            if (MT4Application.t == null) {
                return;
            }
            MT4Application mT4Application = MT4Application.t;
            k61.b(mT4Application);
            b bVar = mT4Application.o;
            if (bVar == null) {
                return;
            }
            bVar.a(str);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a(String str);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements b {
        c() {
        }

        @Override // net.metaquotes.metatrader4.MT4Application.b
        public void a(String str) {
            MT4Application.this.h().b(MT4Application.this, false);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                r0.G(str);
            }
        }
    }

    static {
        f82 f82Var = new f82();
        Publisher.setHandler(f82Var);
        net.metaquotes.channels.Publisher.setHandler(f82Var);
    }

    public static final Context f() {
        return s.a();
    }

    private final boolean i() {
        return DateUtils.isToday(1772720709423L);
    }

    private final native boolean initialize(Context context);

    public static final void j(Context context) {
        s.c(context);
    }

    public static final void k(String str) {
        s.d(str);
    }

    public final NotificationsBase g() {
        NotificationsBase notificationsBase = this.r;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        k61.r("notificationsBase");
        return null;
    }

    public final im2 h() {
        im2 im2Var = this.q;
        if (im2Var != null) {
            return im2Var;
        }
        k61.r("sendBindRequest");
        return null;
    }

    @Override // net.metaquotes.metatrader4.Hilt_MT4Application, android.app.Application
    public void onCreate() {
        Thread.setDefaultUncaughtExceptionHandler(new ExceptionHandler());
        s.b();
        eu2.r(this);
        ExceptionHandler.g(this);
        Settings.j(this);
        g.e();
        ml1.f(this);
        nl1.e(this);
        i11.c(this);
        x80.b("build", i11.b(this));
        t = this;
        StringBuilder j = eu2.j();
        if (j != null) {
            Journal.setLogPath(j.toString());
        }
        try {
            if (!initialize(this)) {
                Journal.add("Startup", "Native library registration failed");
                zs2.a("Native library registration failed. Not registered.");
            }
        } catch (Throwable th) {
            zs2.a("Native library registration failed: " + th.getMessage());
        }
        AlertsBase.a(eu2.e());
        ChatApi.initialize(this, Journal.getPtr(), 1460);
        super.onCreate();
        NotificationsBase g = g();
        StringBuilder o = eu2.o(s.a());
        if (!g.b(o != null ? o.toString() : null)) {
            Journal.add("MT4App", "Can't load notification base.");
        }
        this.o = new c();
        h().b(this, false);
        FintezaConnect.initialize(this, new fe1(i()), (short) 11, "kbwyexqdujfqmunrjhycknpcwyjgqxemen");
        vm1.A(this);
        if (Settings.a("Preferential.Loaded", false)) {
            FintezaConnect.setCampaignParams(Settings.i("Preferential.UtmCampaign", null), Settings.i("Preferential.UtmSource", null));
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        Journal.shutdown();
        tt1.f(this);
        g().c();
        super.onTerminate();
        if (t == this) {
            t = null;
        }
    }
}
