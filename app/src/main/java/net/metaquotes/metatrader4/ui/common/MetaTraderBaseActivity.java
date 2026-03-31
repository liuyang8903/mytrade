package net.metaquotes.metatrader4.ui.common;

import android.app.ActionBar;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.a2;
import defpackage.ar1;
import defpackage.as2;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c03;
import defpackage.ci;
import defpackage.d82;
import defpackage.dg3;
import defpackage.f21;
import defpackage.h02;
import defpackage.i93;
import defpackage.k61;
import defpackage.l61;
import defpackage.ml1;
import defpackage.ms0;
import defpackage.nu2;
import defpackage.nw2;
import defpackage.pb1;
import defpackage.pu0;
import defpackage.qc0;
import defpackage.rr1;
import defpackage.s80;
import defpackage.u2;
import defpackage.u80;
import defpackage.vm1;
import defpackage.w90;
import defpackage.y20;
import defpackage.zh1;
import defpackage.zs2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.network.WhiteLabelsLoader;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.terminal.TerminalServers;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;
import net.metaquotes.metatrader4.ui.StartupErrorActivity;
import net.metaquotes.metatrader4.ui.accounts.LoginFragment;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class MetaTraderBaseActivity extends Hilt_MetaTraderBaseActivity implements DialogInterface.OnClickListener, a.b {
    public static final a j0 = new a(null);
    private TradeTransaction T;
    public pu0 U;
    public Set V;
    public h02 W;
    private final Handler X = new Handler(Looper.getMainLooper());
    private final Runnable Y = new d();
    private final d82 Z = new d82() { // from class: rk1
        @Override // defpackage.d82
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.Y0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final d82 a0 = new d82() { // from class: sk1
        @Override // defpackage.d82
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.f1(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final h b0 = new h();
    private final d82 c0 = new d82() { // from class: tk1
        @Override // defpackage.d82
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.d1(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final d82 d0 = new d82() { // from class: uk1
        @Override // defpackage.d82
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.O0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private d82 e0 = new d82() { // from class: vk1
        @Override // defpackage.d82
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.N0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final d82 f0 = new e();
    private final d82 g0 = new g();
    private final d82 h0 = new c();
    private final d82 i0 = new f();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Context context, DialogInterface dialogInterface, int i) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + context.getPackageName()));
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                intent.setData(Uri.parse("https://www.metatrader4.com/ru/download"));
                try {
                    context.startActivity(intent);
                } catch (ActivityNotFoundException unused2) {
                }
            }
            Process.killProcess(Process.myPid());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(DialogInterface dialogInterface, int i) {
            Process.killProcess(Process.myPid());
        }

        public final void c(final Context context) {
            if (context == null) {
                return;
            }
            zh1 zh1Var = new zh1(context);
            zh1Var.F(R.string.old_client);
            zh1Var.M(R.string.update_app, new DialogInterface.OnClickListener() { // from class: al1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MetaTraderBaseActivity.a.d(context, dialogInterface, i);
                }
            });
            zh1Var.I(R.string.close_app, new DialogInterface.OnClickListener() { // from class: bl1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MetaTraderBaseActivity.a.e(dialogInterface, i);
                }
            });
            zh1Var.B(false);
            try {
                zh1Var.w();
            } catch (WindowManager.BadTokenException unused) {
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements d82 {
        c() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            AccountRecord t;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null || (t = vm1.t()) == null) {
                return;
            }
            long j = i;
            if (t.n == j) {
                r0.o(true);
                r0.k(j);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MetaTraderBaseActivity.P0(MetaTraderBaseActivity.this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e implements d82 {
        e() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            Bundle bundle = new Bundle();
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return;
            }
            bundle.putLong("login", r0.h());
            bundle.putBoolean("needOTP", true);
            int i3 = ml1.j() ? R.id.content_dialog : R.id.content;
            pu0 c1 = MetaTraderBaseActivity.this.c1();
            k61.b(c1);
            c1.d(i3, R.id.nav_login, bundle);
            Toast.makeText(MetaTraderBaseActivity.this, R.string.ret_auth_otp_invalid, 0).show();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f implements d82 {
        private f21 m;

        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(f fVar, View view) {
            f21 f21Var = fVar.m;
            if (f21Var != null) {
                f21Var.n2();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(long j, f fVar, View view) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                r0.n(j, true);
            }
            f21 f21Var = fVar.m;
            if (f21Var != null) {
                f21Var.n2();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(f fVar, View view) {
            f21 f21Var = fVar.m;
            if (f21Var != null) {
                f21Var.n2();
            }
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0;
            f21 F2;
            f21 G2;
            f21 f21Var = this.m;
            if ((f21Var == null || !f21Var.G0()) && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
                this.m = new f21().E2(R.drawable.ic_otp_dialog);
                final long h = r0.h();
                if (i == 0) {
                    nu2 nu2Var = nu2.a;
                    String string = MetaTraderBaseActivity.this.getString(R.string.otp_bind_success);
                    k61.d(string, "getString(...)");
                    String format = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(h)}, 1));
                    k61.d(format, "format(...)");
                    f21 f21Var2 = this.m;
                    if (f21Var2 != null) {
                        f21 F22 = f21Var2.F2(format + "\n\n" + MetaTraderBaseActivity.this.getString(R.string.otp_first_bind));
                        if (F22 != null) {
                            F22.G2(MetaTraderBaseActivity.this.getString(R.string.ok), new View.OnClickListener() { // from class: cl1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    MetaTraderBaseActivity.f.e(MetaTraderBaseActivity.f.this, view);
                                }
                            });
                        }
                    }
                } else {
                    f21 f21Var3 = this.m;
                    if (f21Var3 != null && (F2 = f21Var3.F2(MetaTraderBaseActivity.this.getString(R.string.otp_need_bind))) != null && (G2 = F2.G2(MetaTraderBaseActivity.this.getString(R.string.otp_bind), new View.OnClickListener() { // from class: dl1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MetaTraderBaseActivity.f.f(h, this, view);
                        }
                    })) != null) {
                        G2.C2(MetaTraderBaseActivity.this.getString(R.string.cancel), new View.OnClickListener() { // from class: el1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MetaTraderBaseActivity.f.g(MetaTraderBaseActivity.f.this, view);
                            }
                        });
                    }
                }
                f21 f21Var4 = this.m;
                if (f21Var4 != null) {
                    f21Var4.A2(MetaTraderBaseActivity.this.b0(), null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class g implements d82 {
        g() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                Log.w(g.class.getSimpleName(), "Terminal instance is null.");
            } else {
                MetaTraderBaseActivity.this.p1(r0, obj);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class h implements d82 {
        h() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                Log.w(h.class.getSimpleName(), "Terminal instance is null.");
                return;
            }
            if (i == 0) {
                Toast.makeText(MetaTraderBaseActivity.this, R.string.auth_failed, 0).show();
            }
            MetaTraderBaseActivity.this.p1(r0, obj);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class i extends nw2 implements bw0 {
        int n;

        i(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return MetaTraderBaseActivity.this.new i(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                MetaTraderBaseActivity metaTraderBaseActivity = MetaTraderBaseActivity.this;
                this.n = 1;
                if (metaTraderBaseActivity.j1(this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((i) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class j extends u80 {
        int m;
        int n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        j(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return MetaTraderBaseActivity.this.n1(0, 0, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class k extends nw2 implements bw0 {
        int n;
        final /* synthetic */ int p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i, int i2, s80 s80Var) {
            super(2, s80Var);
            this.p = i;
            this.q = i2;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return MetaTraderBaseActivity.this.new k(this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                MetaTraderBaseActivity metaTraderBaseActivity = MetaTraderBaseActivity.this;
                int i2 = this.p;
                int i3 = this.q;
                this.n = 1;
                if (metaTraderBaseActivity.n1(i2, i3, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((k) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class l extends nw2 implements bw0 {
        int n;

        l(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return MetaTraderBaseActivity.this.new l(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                net.metaquotes.metatrader4.ui.otp.c cVar = net.metaquotes.metatrader4.ui.otp.c.a;
                Resources resources = MetaTraderBaseActivity.this.getResources();
                k61.d(resources, "getResources(...)");
                this.n = 1;
                if (net.metaquotes.metatrader4.ui.otp.c.j(cVar, resources, 0, this, 2, null) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((l) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.o1(i2, obj instanceof TradeTransaction ? (TradeTransaction) obj : null);
    }

    public static final /* synthetic */ a2 P0(MetaTraderBaseActivity metaTraderBaseActivity) {
        metaTraderBaseActivity.getClass();
        return null;
    }

    private final void T0() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        boolean a2 = y20.a(this);
        dg3 dg3Var = new dg3(window, window.getDecorView());
        dg3Var.d(!a2);
        dg3Var.c(!a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.q1(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        ci.b(pb1.a(metaTraderBaseActivity), null, null, metaTraderBaseActivity.new i(null), 3, null);
    }

    private final void e1() {
        Settings.o("Main.OldClient", ExceptionHandler.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.e1();
        metaTraderBaseActivity.s1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(net.metaquotes.metatrader4.terminal.a aVar, String str, long j2, MetaTraderBaseActivity metaTraderBaseActivity) {
        ServerRecord serversGet = aVar.serversGet(str);
        if ((serversGet == null ? null : serversGet.hash) == null) {
            Journal.add("UrlScheme", "server not found");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("login", j2);
        bundle.putParcelable("label", serversGet);
        bundle.putBoolean("login_exist", false);
        int i2 = ml1.j() ? R.id.content_dialog : R.id.content;
        pu0 c1 = metaTraderBaseActivity.c1();
        k61.b(c1);
        c1.d(i2, R.id.nav_login, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(MetaTraderBaseActivity metaTraderBaseActivity) {
        pu0 c1 = metaTraderBaseActivity.c1();
        k61.b(c1);
        c1.d(R.id.content, R.id.nav_accounts, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j1(s80 s80Var) {
        new zh1(this).R(R.string.request_no_connection).M(R.string.close, new DialogInterface.OnClickListener() { // from class: wk1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MetaTraderBaseActivity.k1(dialogInterface, i2);
            }
        }).F(R.string.invalid_server).a().show();
        WhiteLabelsLoader whiteLabelsLoader = new WhiteLabelsLoader();
        Set y = TerminalServers.y();
        k61.d(y, "getActual(...)");
        Object g2 = whiteLabelsLoader.g(y, true, s80Var);
        return g2 == l61.e() ? g2 : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(MetaTraderBaseActivity metaTraderBaseActivity, net.metaquotes.metatrader4.terminal.a aVar) {
        metaTraderBaseActivity.getClass();
    }

    private final void m1(Context context, TradeTransaction tradeTransaction) {
        zh1 zh1Var = new zh1(context);
        zh1Var.R(R.string.request_requoted);
        View inflate = View.inflate(context, R.layout.dialog_requote, null);
        ((TextView) inflate.findViewById(R.id.title)).setText(tradeTransaction.toString());
        ((TextView) inflate.findViewById(R.id.prices)).setText(c03.f(tradeTransaction.y, tradeTransaction.p) + "/" + c03.f(tradeTransaction.z, tradeTransaction.p));
        zh1Var.T(inflate);
        zh1Var.I(R.string.reject, this);
        zh1Var.M(R.string.accept, this);
        androidx.appcompat.app.a a2 = zh1Var.a();
        k61.d(a2, "create(...)");
        a2.setCancelable(false);
        if (isFinishing()) {
            return;
        }
        a2.show();
        Window window = a2.getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, -2);
        w1(context, Settings.c("C2DM.Vibration", 2));
        as2.b(2, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n1(int r6, int r7, defpackage.s80 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.j
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j r0 = (net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.j) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j r0 = new net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.q
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.p
            i93 r6 = (defpackage.i93) r6
            java.lang.Object r7 = r0.o
            net.metaquotes.metatrader4.terminal.a r7 = (net.metaquotes.metatrader4.terminal.a) r7
            defpackage.bf2.b(r8)
            goto L66
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            defpackage.bf2.b(r8)
            net.metaquotes.metatrader4.terminal.a r8 = net.metaquotes.metatrader4.terminal.a.r0()
            if (r8 == 0) goto L7b
            net.metaquotes.metatrader4.terminal.b$a r2 = net.metaquotes.metatrader4.terminal.b.a
            i93 r2 = r2.a()
            if (r2 == 0) goto L72
            r4 = 3
            if (r7 == r4) goto L72
            net.metaquotes.metatrader4.terminal.b r4 = new net.metaquotes.metatrader4.terminal.b
            r4.<init>()
            r0.o = r8
            r0.p = r2
            r0.m = r6
            r0.n = r7
            r0.s = r3
            java.lang.Object r6 = r4.c(r8, r2, r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            r7 = r8
            r8 = r6
            r6 = r2
        L66:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L71
            r5.U0(r6)
        L71:
            r8 = r7
        L72:
            java.lang.String r6 = "Main.LastAccount"
            long r7 = r8.h()
            net.metaquotes.metatrader4.tools.Settings.p(r6, r7)
        L7b:
            r5.v1()
            r5.invalidateOptionsMenu()
            b83 r6 = defpackage.b83.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.n1(int, int, s80):java.lang.Object");
    }

    private final void o1(int i2, TradeTransaction tradeTransaction) {
        if (i2 == 138) {
            this.T = tradeTransaction;
            if (tradeTransaction == null) {
                return;
            }
            m1(this, tradeTransaction);
            return;
        }
        if (i2 == 0) {
            as2.b(0, this);
        } else {
            if (i2 == 142 || i2 == 143) {
                return;
            }
            as2.b(1, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1(net.metaquotes.metatrader4.terminal.a aVar, Object obj) {
        if (aVar != null && (obj instanceof Publisher.a)) {
            Publisher.a aVar2 = (Publisher.a) obj;
            long a2 = aVar2.a();
            Object b2 = aVar2.b();
            if (!(b2 instanceof String)) {
                Toast.makeText(this, R.string.auth_failed, 0).show();
                return;
            }
            ServerRecord serversFind = aVar.serversFind((String) b2);
            if (serversFind != null) {
                r1(a2, aVar, serversFind);
            } else {
                Toast.makeText(this, R.string.auth_failed, 0).show();
            }
        }
    }

    private final void r1(long j2, net.metaquotes.metatrader4.terminal.a aVar, ServerRecord serverRecord) {
        if (aVar == null) {
            return;
        }
        boolean z = false;
        if (c1() != null) {
            pu0 c1 = c1();
            k61.b(c1);
            ar1 a2 = c1.a(R.id.content);
            if (a2 != null && a2.r() == R.id.nav_otp_bind) {
                z = true;
            }
        }
        if (ml1.j() || !z) {
            if (serverRecord != null) {
                LoginFragment.S0.a(c1(), j2, serverRecord, false, true);
            } else {
                LoginFragment.S0.a(c1(), aVar.h(), null, false, false);
            }
        }
    }

    private final void w1(Context context, int i2) {
        Vibrator vibrator;
        Vibrator vibrator2;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        if (i2 != 1) {
            if (i2 == 2 && (vibrator2 = (Vibrator) context.getSystemService("vibrator")) != null) {
                vibrator2.vibrate(new long[]{0, 100, 100, 100}, -1);
                return;
            }
            return;
        }
        if (audioManager.getRingerMode() == 1 && (vibrator = (Vibrator) context.getSystemService("vibrator")) != null) {
            vibrator.vibrate(new long[]{0, 100, 100, 100}, -1);
        }
    }

    protected final void U0(i93 i93Var) {
        k61.e(i93Var, "params");
        Bundle bundle = new Bundle();
        String str = i93Var.e;
        if (str != null) {
            bundle.putString("symbols", str);
        }
        String str2 = i93Var.f;
        if (str2 != null) {
            bundle.putString("period", str2);
        }
        if (ml1.j()) {
            t1("trade", bundle);
        }
        if (k61.a("trade", i93Var.d) && !TextUtils.isEmpty(i93Var.e)) {
            i93Var.d = "order";
        }
        t1(i93Var.d, bundle);
    }

    protected final boolean V0() {
        return false;
    }

    public final Set a1() {
        Set set = this.V;
        if (set != null) {
            return set;
        }
        k61.r("activityHosts");
        return null;
    }

    public final h02 b1() {
        h02 h02Var = this.W;
        if (h02Var != null) {
            return h02Var;
        }
        k61.r("orderUseCase");
        return null;
    }

    public final pu0 c1() {
        pu0 pu0Var = this.U;
        if (pu0Var != null) {
            return pu0Var;
        }
        k61.r("router");
        return null;
    }

    protected final void g1() {
        getActionBar();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i2) {
        TradeTransaction tradeTransaction;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (tradeTransaction = this.T) == null) {
            return;
        }
        if (i2 == -2) {
            r0.d(2000, 135, 0, null);
            return;
        }
        if (i2 != -1) {
            return;
        }
        k61.b(tradeTransaction);
        switch (tradeTransaction.r) {
            case 68:
            case 69:
            case 70:
                TradeTransaction tradeTransaction2 = this.T;
                k61.b(tradeTransaction2);
                if (tradeTransaction2.s == 0) {
                    TradeTransaction tradeTransaction3 = this.T;
                    k61.b(tradeTransaction3);
                    TradeTransaction tradeTransaction4 = this.T;
                    k61.b(tradeTransaction4);
                    tradeTransaction3.v = tradeTransaction4.y;
                    break;
                } else {
                    TradeTransaction tradeTransaction5 = this.T;
                    k61.b(tradeTransaction5);
                    if (tradeTransaction5.s == 1) {
                        TradeTransaction tradeTransaction6 = this.T;
                        k61.b(tradeTransaction6);
                        TradeTransaction tradeTransaction7 = this.T;
                        k61.b(tradeTransaction7);
                        tradeTransaction6.v = tradeTransaction7.z;
                        break;
                    } else {
                        return;
                    }
                }
            default:
                TradeTransaction tradeTransaction8 = this.T;
                k61.b(tradeTransaction8);
                if (tradeTransaction8.s == 0) {
                    TradeTransaction tradeTransaction9 = this.T;
                    k61.b(tradeTransaction9);
                    TradeTransaction tradeTransaction10 = this.T;
                    k61.b(tradeTransaction10);
                    tradeTransaction9.v = tradeTransaction10.z;
                    break;
                } else {
                    TradeTransaction tradeTransaction11 = this.T;
                    k61.b(tradeTransaction11);
                    if (tradeTransaction11.s == 1) {
                        TradeTransaction tradeTransaction12 = this.T;
                        k61.b(tradeTransaction12);
                        TradeTransaction tradeTransaction13 = this.T;
                        k61.b(tradeTransaction13);
                        tradeTransaction12.v = tradeTransaction13.y;
                        break;
                    } else {
                        return;
                    }
                }
        }
        r0.tradeTransaction(this.T);
        this.T = null;
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (a1() != null) {
            Iterator it = a1().iterator();
            while (it.hasNext()) {
                ((u2) it.next()).f(this);
            }
        }
        T0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        k61.e(menu, "menu");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 200, this.e0);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        k61.e(menuItem, "item");
        if (menuItem.getItemId() == R.id.menu_new_account) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 1, this.Z);
        r0.f((short) 2, this.a0);
        r0.f((short) 3, this.b0);
        r0.f((short) 5, this.c0);
        r0.f((short) 2000, this.d0);
        r0.f((short) 7003, this.i0);
        r0.f((short) 7002, this.f0);
        r0.f((short) 51, this.g0);
        r0.f((short) 52, this.h0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        try {
            super.onResume();
        } catch (RuntimeException e2) {
            Journal.add("Terminal", "Can't restore state: %1$s", e2.getMessage());
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.e((short) 1, this.Z);
        r0.e((short) 2, this.a0);
        r0.e((short) 3, this.b0);
        r0.e((short) 5, this.c0);
        r0.e((short) 2000, this.d0);
        r0.e((short) 7003, this.i0);
        r0.e((short) 7002, this.f0);
        r0.e((short) 51, this.g0);
        r0.e((short) 52, this.h0);
        q1(r0.networkConnectionState(), 3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        if (net.metaquotes.metatrader4.terminal.a.n0(this, this) == null || zs2.c()) {
            Journal.flush();
            startActivity(new Intent(this, (Class<?>) StartupErrorActivity.class));
            finish();
            return;
        }
        super.onStart();
        Iterator it = a1().iterator();
        while (it.hasNext()) {
            ((u2) it.next()).f(this);
        }
        vm1.n();
        if (V0()) {
            s1();
        }
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.J();
            vm1.m();
        }
        net.metaquotes.metatrader4.terminal.a.p0(!isFinishing());
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void p(net.metaquotes.metatrader4.terminal.a aVar) {
        if (ml1.j()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: xk1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.i1(MetaTraderBaseActivity.this);
            }
        });
    }

    protected final void q1(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == 3) {
                invalidateOptionsMenu();
            }
            Z0();
        } else if (i2 == 1 || i2 == 2) {
            if (i3 == 3) {
                invalidateOptionsMenu();
            }
            W0();
        } else if (i2 == 3) {
            ci.b(pb1.a(this), null, null, new k(i2, i3, null), 3, null);
        }
        invalidateOptionsMenu();
        X0(i2);
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void s(final net.metaquotes.metatrader4.terminal.a aVar, final long j2, final String str) {
        if (j2 <= 0 || aVar == null || str == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: yk1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.h1(a.this, str, j2, this);
            }
        });
    }

    protected final void s1() {
        j0.c(this);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        ActionBar actionBar = getActionBar();
        if (actionBar == null) {
            return;
        }
        if (charSequence == null) {
            actionBar.setTitle((CharSequence) null);
            return;
        }
        Typeface a2 = ms0.a(2, this);
        SpannableString spannableString = new SpannableString(charSequence);
        int length = spannableString.length();
        if (length > 0) {
            spannableString.setSpan(new b(a2), 0, length, 33);
        }
        actionBar.setTitle(spannableString);
    }

    protected final void t1(String str, Bundle bundle) {
        rr1 a2 = rr1.a.l(new rr1.a(), 0, true, false, 4, null).a();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int i2 = R.id.content;
        if (str == null || r0 == null) {
            pu0 c1 = c1();
            k61.b(c1);
            c1.b(R.id.content, R.id.nav_quotes, bundle, a2);
            return;
        }
        if (ml1.j()) {
            pu0 c12 = c1();
            k61.b(c12);
            c12.l();
        }
        int hashCode = str.hashCode();
        if (hashCode != 94623710) {
            if (hashCode != 106006350) {
                if (hashCode == 110621028 && str.equals("trade")) {
                    pu0 c13 = c1();
                    k61.b(c13);
                    c13.b(R.id.content, R.id.nav_trade, bundle, a2);
                    return;
                }
            } else if (str.equals("order")) {
                String string = bundle == null ? null : bundle.getString("symbols");
                MQString mQString = new MQString();
                if (string != null) {
                    mQString.a(string);
                }
                if (r0.selectedIsTradable(mQString)) {
                    h02 b1 = b1();
                    k61.b(b1);
                    b1.g(string);
                } else {
                    pu0 c14 = c1();
                    k61.b(c14);
                    c14.b(R.id.content, R.id.nav_trade, bundle, a2);
                }
                mQString.e();
                return;
            }
        } else if (str.equals("chart")) {
            if (ml1.j()) {
                i2 = R.id.content_right;
            }
            pu0 c15 = c1();
            k61.b(c15);
            c15.d(i2, R.id.nav_chart, bundle);
            return;
        }
        pu0 c16 = c1();
        k61.b(c16);
        c16.b(R.id.content, R.id.nav_quotes, bundle, a2);
    }

    public final void u1() {
        ci.b(pb1.a(this), null, null, new l(null), 3, null);
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void v(final net.metaquotes.metatrader4.terminal.a aVar) {
        runOnUiThread(new Runnable() { // from class: zk1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.l1(MetaTraderBaseActivity.this, aVar);
            }
        });
    }

    protected final void v1() {
        h02 b1 = b1();
        k61.b(b1);
        b1.h();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends MetricAffectingSpan {
        private final Typeface m;
        private final int n;

        public b(Typeface typeface, int i) {
            this.m = typeface;
            this.n = i;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            k61.e(textPaint, "p");
            int i = this.n;
            if (i >= 0) {
                textPaint.setTextSize(i);
            }
            textPaint.setTypeface(this.m);
            textPaint.setFlags(textPaint.getFlags() | ChatMessage.IS_IMAGE);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            k61.e(textPaint, "p");
            int i = this.n;
            if (i >= 0) {
                textPaint.setTextSize(i);
            }
            textPaint.setTypeface(this.m);
            textPaint.setFlags(textPaint.getFlags() | ChatMessage.IS_IMAGE);
        }

        public b(Typeface typeface) {
            this.m = typeface;
            this.n = -1;
        }
    }

    @Override // android.app.Activity
    public void setTitle(int i2) {
        setTitle(getString(i2));
    }

    protected final void W0() {
    }

    protected final void Z0() {
    }

    protected void X0(int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(DialogInterface dialogInterface, int i2) {
    }
}
