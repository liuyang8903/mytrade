package net.metaquotes.metatrader4;

import android.content.Context;
import android.content.Intent;
import android.text.format.DateUtils;
import defpackage.d91;
import defpackage.hn1;
import defpackage.jb2;
import defpackage.ji2;
import defpackage.of1;
import defpackage.pf1;
import defpackage.s70;
import defpackage.ug1;
import defpackage.uy1;
import defpackage.vw0;
import net.metaquotes.channels.AlertsBase;
import net.metaquotes.channels.ChatApi;
import net.metaquotes.channels.d2;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.settings.g;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MT4Application extends b {
    private static boolean r = false;
    private static MT4Application s;
    private a o;
    d2 p;
    jb2 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(String str);
    }

    static {
        uy1 uy1Var = new uy1();
        Publisher.setHandler(uy1Var);
        net.metaquotes.channels.Publisher.setHandler(uy1Var);
    }

    public static Context d() {
        return s;
    }

    private boolean f() {
        return DateUtils.isToday(1757401700370L);
    }

    public static boolean g() {
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        this.q.b(this, false);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.G(str);
        }
    }

    public static boolean i(Context context) {
        try {
            System.loadLibrary("mt4");
            ExceptionHandler.g(context);
            r = true;
        } catch (UnsatisfiedLinkError unused) {
            r = false;
        }
        return r;
    }

    private native boolean initialize();

    public static void j(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            context.startActivity(Intent.makeRestartActivityTask(launchIntentForPackage.getComponent()));
            Runtime.getRuntime().exit(0);
        }
    }

    public static void k(String str) {
        a aVar;
        MT4Application mT4Application = s;
        if (mT4Application == null || (aVar = mT4Application.o) == null) {
            return;
        }
        aVar.a(str);
    }

    private native boolean registration(Context context);

    @Override // net.metaquotes.metatrader4.b, android.app.Application
    public void onCreate() {
        Thread.setDefaultUncaughtExceptionHandler(new ExceptionHandler());
        Settings.j(this);
        g.e();
        of1.f(this);
        pf1.e(this);
        vw0.c(this);
        s70.b("build", vw0.b(this));
        s = this;
        StringBuilder k = ji2.k();
        if (k != null) {
            Journal.setLogPath(k.toString());
        }
        if (!i(this)) {
            r = false;
            System.exit(-1);
            return;
        }
        ji2.s(this);
        AlertsBase.a(ji2.e());
        ChatApi.initialize(this, Journal.getPtr(), 1449);
        super.onCreate();
        this.o = new a() { // from class: ka1
            @Override // net.metaquotes.metatrader4.MT4Application.a
            public final void a(String str) {
                MT4Application.this.h(str);
            }
        };
        if (!registration(d())) {
            r = false;
            Journal.add("Startup", "Native library registration failed");
            return;
        }
        initialize();
        this.q.b(this, false);
        FintezaConnect.initialize(this, new d91(f()), (short) 11, "kbwyexqdujfqmunrjhycknpcwyjgqxemen");
        ug1.z(this);
        if (Settings.a("Preferential.Loaded", false)) {
            FintezaConnect.setCampaignParams(Settings.i("Preferential.UtmCampaign", null), Settings.i("Preferential.UtmSource", null));
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        Journal.shutdown();
        hn1.f(this);
        super.onTerminate();
        if (s == this) {
            s = null;
        }
    }
}
