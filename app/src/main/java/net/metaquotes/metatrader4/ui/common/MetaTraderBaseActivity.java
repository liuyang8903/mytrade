package net.metaquotes.metatrader4.ui.common;

import android.app.ActionBar;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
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
import defpackage.b3;
import defpackage.dg2;
import defpackage.g52;
import defpackage.h2;
import defpackage.hs1;
import defpackage.ji2;
import defpackage.jl1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.of1;
import defpackage.oh;
import defpackage.p70;
import defpackage.q61;
import defpackage.qi2;
import defpackage.qu2;
import defpackage.ro0;
import defpackage.rq0;
import defpackage.sa0;
import defpackage.sg2;
import defpackage.sk1;
import defpackage.sv2;
import defpackage.sy1;
import defpackage.tx0;
import defpackage.ug1;
import defpackage.v11;
import defpackage.w11;
import defpackage.y10;
import defpackage.yn2;
import defpackage.z13;
import defpackage.zr0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.metatrader4.MT4Application;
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
import net.metaquotes.metatrader4.ui.LoadErrorActivity;
import net.metaquotes.metatrader4.ui.accounts.LoginFragment;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class MetaTraderBaseActivity extends Hilt_MetaTraderBaseActivity implements DialogInterface.OnClickListener, a.b {
    public static final a l0 = new a(null);
    private TradeTransaction U;
    public rq0 V;
    public Set W;
    public hs1 X;
    private dg2 a0;
    private final Handler Y = new Handler(Looper.getMainLooper());
    private final Runnable Z = new d();
    private final sy1 b0 = new sy1() { // from class: te1
        @Override // defpackage.sy1
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.X0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final sy1 c0 = new sy1() { // from class: ue1
        @Override // defpackage.sy1
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.e1(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final h d0 = new h();
    private final sy1 e0 = new sy1() { // from class: ve1
        @Override // defpackage.sy1
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.c1(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final sy1 f0 = new sy1() { // from class: we1
        @Override // defpackage.sy1
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.N0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private sy1 g0 = new sy1() { // from class: xe1
        @Override // defpackage.sy1
        public final void a(int i2, int i3, Object obj) {
            MetaTraderBaseActivity.M0(MetaTraderBaseActivity.this, i2, i3, obj);
        }
    };
    private final sy1 h0 = new e();
    private final sy1 i0 = new g();
    private final sy1 j0 = new c();
    private final sy1 k0 = new f();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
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
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage(R.string.old_client);
            builder.setPositiveButton(R.string.update_app, new DialogInterface.OnClickListener() { // from class: cf1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MetaTraderBaseActivity.a.d(context, dialogInterface, i);
                }
            });
            builder.setNegativeButton(R.string.close_app, new DialogInterface.OnClickListener() { // from class: df1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MetaTraderBaseActivity.a.e(dialogInterface, i);
                }
            });
            builder.setCancelable(false);
            try {
                builder.show();
            } catch (WindowManager.BadTokenException unused) {
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements sy1 {
        c() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            AccountRecord t;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null || (t = ug1.t()) == null) {
                return;
            }
            long j = i;
            if (t.n == j) {
                r0.o(true);
                r0.k(j);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MetaTraderBaseActivity.O0(MetaTraderBaseActivity.this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e implements sy1 {
        e() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            Bundle bundle = new Bundle();
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return;
            }
            bundle.putLong("login", r0.h());
            bundle.putBoolean("needOTP", true);
            int i3 = of1.j() ? R.id.content_dialog : R.id.content;
            rq0 b1 = MetaTraderBaseActivity.this.b1();
            v11.b(b1);
            b1.d(i3, R.id.nav_login, bundle);
            Toast.makeText(MetaTraderBaseActivity.this, R.string.ret_auth_otp_invalid, 0).show();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f implements sy1 {
        private tx0 m;

        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(f fVar, View view) {
            tx0 tx0Var = fVar.m;
            if (tx0Var != null) {
                tx0Var.n2();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(long j, f fVar, View view) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                r0.n(j, true);
            }
            tx0 tx0Var = fVar.m;
            if (tx0Var != null) {
                tx0Var.n2();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(f fVar, View view) {
            tx0 tx0Var = fVar.m;
            if (tx0Var != null) {
                tx0Var.n2();
            }
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0;
            tx0 G2;
            tx0 H2;
            tx0 tx0Var = this.m;
            if ((tx0Var == null || !tx0Var.G0()) && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
                this.m = new tx0().F2(R.drawable.ic_otp_dialog);
                final long h = r0.h();
                if (i == 0) {
                    qi2 qi2Var = qi2.a;
                    String string = MetaTraderBaseActivity.this.getString(R.string.otp_bind_success);
                    v11.d(string, "getString(...)");
                    String format = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(h)}, 1));
                    v11.d(format, "format(...)");
                    tx0 tx0Var2 = this.m;
                    if (tx0Var2 != null) {
                        tx0 G22 = tx0Var2.G2(format + "\n\n" + MetaTraderBaseActivity.this.getString(R.string.otp_first_bind));
                        if (G22 != null) {
                            G22.H2(MetaTraderBaseActivity.this.getString(R.string.ok), new View.OnClickListener() { // from class: ef1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    MetaTraderBaseActivity.f.e(MetaTraderBaseActivity.f.this, view);
                                }
                            });
                        }
                    }
                } else {
                    tx0 tx0Var3 = this.m;
                    if (tx0Var3 != null && (G2 = tx0Var3.G2(MetaTraderBaseActivity.this.getString(R.string.otp_need_bind))) != null && (H2 = G2.H2(MetaTraderBaseActivity.this.getString(R.string.otp_bind), new View.OnClickListener() { // from class: ff1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MetaTraderBaseActivity.f.f(h, this, view);
                        }
                    })) != null) {
                        H2.D2(MetaTraderBaseActivity.this.getString(R.string.cancel), new View.OnClickListener() { // from class: gf1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MetaTraderBaseActivity.f.g(MetaTraderBaseActivity.f.this, view);
                            }
                        });
                    }
                }
                tx0 tx0Var4 = this.m;
                if (tx0Var4 != null) {
                    tx0Var4.B2(MetaTraderBaseActivity.this.Z(), null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class g implements sy1 {
        g() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                Log.w(g.class.getSimpleName(), "Terminal instance is null.");
            } else {
                MetaTraderBaseActivity.this.o1(r0, obj);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class h implements sy1 {
        h() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                Log.w(h.class.getSimpleName(), "Terminal instance is null.");
                return;
            }
            if (i == 0) {
                Toast.makeText(MetaTraderBaseActivity.this, R.string.auth_failed, 0).show();
            }
            MetaTraderBaseActivity.this.o1(r0, obj);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class i extends mk2 implements zr0 {
        int q;

        i(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((i) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return MetaTraderBaseActivity.this.new i(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                MetaTraderBaseActivity metaTraderBaseActivity = MetaTraderBaseActivity.this;
                this.q = 1;
                if (metaTraderBaseActivity.i1(this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class j extends p70 {
        int p;
        int q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        j(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return MetaTraderBaseActivity.this.m1(0, 0, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class k extends mk2 implements zr0 {
        int q;
        final /* synthetic */ int s;
        final /* synthetic */ int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i, int i2, n70 n70Var) {
            super(2, n70Var);
            this.s = i;
            this.t = i2;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((k) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return MetaTraderBaseActivity.this.new k(this.s, this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                MetaTraderBaseActivity metaTraderBaseActivity = MetaTraderBaseActivity.this;
                int i2 = this.s;
                int i3 = this.t;
                this.q = 1;
                if (metaTraderBaseActivity.m1(i2, i3, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.n1(i2, (TradeTransaction) obj);
    }

    public static final /* synthetic */ h2 O0(MetaTraderBaseActivity metaTraderBaseActivity) {
        metaTraderBaseActivity.getClass();
        return null;
    }

    private final void S0() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        v11.d(decorView, "getDecorView(...)");
        boolean a2 = y10.a(this);
        if (Build.VERSION.SDK_INT >= 23) {
            new z13(window, decorView).d(!a2);
        } else {
            decorView.setSystemUiVisibility(a2 ? 0 : 8192);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.p1(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        oh.b(q61.a(metaTraderBaseActivity), null, null, metaTraderBaseActivity.new i(null), 3, null);
    }

    private final void d1() {
        Settings.o("Main.OldClient", ExceptionHandler.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(MetaTraderBaseActivity metaTraderBaseActivity, int i2, int i3, Object obj) {
        metaTraderBaseActivity.d1();
        metaTraderBaseActivity.r1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(net.metaquotes.metatrader4.terminal.a aVar, String str, long j2, MetaTraderBaseActivity metaTraderBaseActivity) {
        ServerRecord serversGet = aVar.serversGet(str);
        if ((serversGet == null ? null : serversGet.hash) == null) {
            Journal.add("UrlScheme", "server not found");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("login", j2);
        bundle.putParcelable("label", serversGet);
        bundle.putBoolean("login_exist", false);
        int i2 = of1.j() ? R.id.content_dialog : R.id.content;
        rq0 b1 = metaTraderBaseActivity.b1();
        v11.b(b1);
        b1.d(i2, R.id.nav_login, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(MetaTraderBaseActivity metaTraderBaseActivity) {
        rq0 b1 = metaTraderBaseActivity.b1();
        v11.b(b1);
        b1.d(R.id.content, R.id.nav_accounts, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i1(n70 n70Var) {
        new AlertDialog.Builder(this).setTitle(R.string.request_no_connection).setPositiveButton(R.string.close, new DialogInterface.OnClickListener() { // from class: ye1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MetaTraderBaseActivity.j1(dialogInterface, i2);
            }
        }).setMessage(R.string.invalid_server).create().show();
        WhiteLabelsLoader whiteLabelsLoader = new WhiteLabelsLoader();
        Set y = TerminalServers.y();
        v11.d(y, "getActual(...)");
        Object f2 = whiteLabelsLoader.f(y, true, n70Var);
        return f2 == w11.c() ? f2 : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(MetaTraderBaseActivity metaTraderBaseActivity, net.metaquotes.metatrader4.terminal.a aVar) {
        metaTraderBaseActivity.getClass();
    }

    private final void l1(Context context, TradeTransaction tradeTransaction) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.request_requoted);
        View inflate = View.inflate(context, R.layout.dialog_requote, null);
        ((TextView) inflate.findViewById(R.id.title)).setText(tradeTransaction.toString());
        ((TextView) inflate.findViewById(R.id.prices)).setText(yn2.f(tradeTransaction.y, tradeTransaction.p) + "/" + yn2.f(tradeTransaction.z, tradeTransaction.p));
        builder.setView(inflate);
        builder.setNegativeButton(R.string.reject, this);
        builder.setPositiveButton(R.string.accept, this);
        AlertDialog create = builder.create();
        create.setCancelable(false);
        if (isFinishing()) {
            return;
        }
        create.show();
        Window window = create.getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, -2);
        v1(context, Settings.c("C2DM.Vibration", 2));
        sg2.b(2, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1(int r6, int r7, defpackage.n70 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.j
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j r0 = (net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.j) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j r0 = new net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity$j
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.t
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.v
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.s
            sv2 r6 = (defpackage.sv2) r6
            java.lang.Object r7 = r0.r
            net.metaquotes.metatrader4.terminal.a r7 = (net.metaquotes.metatrader4.terminal.a) r7
            defpackage.g52.b(r8)
            goto L66
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            defpackage.g52.b(r8)
            net.metaquotes.metatrader4.terminal.a r8 = net.metaquotes.metatrader4.terminal.a.r0()
            if (r8 == 0) goto L7b
            net.metaquotes.metatrader4.terminal.b$a r2 = net.metaquotes.metatrader4.terminal.b.a
            sv2 r2 = r2.a()
            if (r2 == 0) goto L72
            r4 = 3
            if (r7 == r4) goto L72
            net.metaquotes.metatrader4.terminal.b r4 = new net.metaquotes.metatrader4.terminal.b
            r4.<init>()
            r0.r = r8
            r0.s = r2
            r0.p = r6
            r0.q = r7
            r0.v = r3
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
            r5.T0(r6)
        L71:
            r8 = r7
        L72:
            java.lang.String r6 = "Main.LastAccount"
            long r7 = r8.h()
            net.metaquotes.metatrader4.tools.Settings.p(r6, r7)
        L7b:
            r5.u1()
            r5.invalidateOptionsMenu()
            qu2 r6 = defpackage.qu2.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.m1(int, int, n70):java.lang.Object");
    }

    private final void n1(int i2, TradeTransaction tradeTransaction) {
        if (i2 == 138) {
            this.U = tradeTransaction;
            if (tradeTransaction == null) {
                return;
            }
            l1(this, tradeTransaction);
            return;
        }
        if (i2 == 0) {
            sg2.b(0, this);
        } else {
            if (i2 == 142 || i2 == 143) {
                return;
            }
            sg2.b(1, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o1(net.metaquotes.metatrader4.terminal.a aVar, Object obj) {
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
                q1(a2, aVar, serversFind);
            } else {
                Toast.makeText(this, R.string.auth_failed, 0).show();
            }
        }
    }

    private final void q1(long j2, net.metaquotes.metatrader4.terminal.a aVar, ServerRecord serverRecord) {
        if (aVar == null) {
            return;
        }
        boolean z = false;
        if (b1() != null) {
            rq0 b1 = b1();
            v11.b(b1);
            sk1 a2 = b1.a(R.id.content);
            if (a2 != null && a2.s() == R.id.nav_otp_bind) {
                z = true;
            }
        }
        if (of1.j() || !z) {
            if (serverRecord != null) {
                LoginFragment.S0.a(b1(), j2, serverRecord, false, true);
            } else {
                LoginFragment.S0.a(b1(), aVar.h(), null, false, false);
            }
        }
    }

    private final void v1(Context context, int i2) {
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

    protected final void T0(sv2 sv2Var) {
        v11.e(sv2Var, "params");
        Bundle bundle = new Bundle();
        String str = sv2Var.e;
        if (str != null) {
            bundle.putString("symbols", str);
        }
        String str2 = sv2Var.f;
        if (str2 != null) {
            bundle.putString("period", str2);
        }
        if (of1.j()) {
            s1("trade", bundle);
        }
        if (v11.a("trade", sv2Var.d) && !TextUtils.isEmpty(sv2Var.e)) {
            sv2Var.d = "order";
        }
        s1(sv2Var.d, bundle);
    }

    protected final boolean U0() {
        return false;
    }

    public final Set Z0() {
        Set set = this.W;
        if (set != null) {
            return set;
        }
        v11.r("activityHosts");
        return null;
    }

    public final hs1 a1() {
        hs1 hs1Var = this.X;
        if (hs1Var != null) {
            return hs1Var;
        }
        v11.r("orderUseCase");
        return null;
    }

    public final rq0 b1() {
        rq0 rq0Var = this.V;
        if (rq0Var != null) {
            return rq0Var;
        }
        v11.r("router");
        return null;
    }

    protected final void f1() {
        getActionBar();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i2) {
        TradeTransaction tradeTransaction;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (tradeTransaction = this.U) == null) {
            return;
        }
        if (i2 == -2) {
            r0.d(2000, 135, 0, null);
            return;
        }
        if (i2 != -1) {
            return;
        }
        v11.b(tradeTransaction);
        switch (tradeTransaction.r) {
            case 68:
            case 69:
            case 70:
                TradeTransaction tradeTransaction2 = this.U;
                v11.b(tradeTransaction2);
                if (tradeTransaction2.s == 0) {
                    TradeTransaction tradeTransaction3 = this.U;
                    v11.b(tradeTransaction3);
                    TradeTransaction tradeTransaction4 = this.U;
                    v11.b(tradeTransaction4);
                    tradeTransaction3.v = tradeTransaction4.y;
                    break;
                } else {
                    TradeTransaction tradeTransaction5 = this.U;
                    v11.b(tradeTransaction5);
                    if (tradeTransaction5.s == 1) {
                        TradeTransaction tradeTransaction6 = this.U;
                        v11.b(tradeTransaction6);
                        TradeTransaction tradeTransaction7 = this.U;
                        v11.b(tradeTransaction7);
                        tradeTransaction6.v = tradeTransaction7.z;
                        break;
                    } else {
                        return;
                    }
                }
            default:
                TradeTransaction tradeTransaction8 = this.U;
                v11.b(tradeTransaction8);
                if (tradeTransaction8.s == 0) {
                    TradeTransaction tradeTransaction9 = this.U;
                    v11.b(tradeTransaction9);
                    TradeTransaction tradeTransaction10 = this.U;
                    v11.b(tradeTransaction10);
                    tradeTransaction9.v = tradeTransaction10.z;
                    break;
                } else {
                    TradeTransaction tradeTransaction11 = this.U;
                    v11.b(tradeTransaction11);
                    if (tradeTransaction11.s == 1) {
                        TradeTransaction tradeTransaction12 = this.U;
                        v11.b(tradeTransaction12);
                        TradeTransaction tradeTransaction13 = this.U;
                        v11.b(tradeTransaction13);
                        tradeTransaction12.v = tradeTransaction13.y;
                        break;
                    } else {
                        return;
                    }
                }
        }
        r0.tradeTransaction(this.U);
        this.U = null;
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Z0() != null) {
            Iterator it = Z0().iterator();
            while (it.hasNext()) {
                ((b3) it.next()).f(this);
            }
        }
        S0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        v11.e(menu, "menu");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 200, this.g0);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        v11.e(menuItem, "item");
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
        r0.f((short) 1, this.b0);
        r0.f((short) 2, this.c0);
        r0.f((short) 3, this.d0);
        r0.f((short) 5, this.e0);
        r0.f((short) 2000, this.f0);
        r0.f((short) 7003, this.k0);
        r0.f((short) 7002, this.h0);
        r0.f((short) 51, this.i0);
        r0.f((short) 52, this.j0);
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
        r0.e((short) 1, this.b0);
        r0.e((short) 2, this.c0);
        r0.e((short) 3, this.d0);
        r0.e((short) 5, this.e0);
        r0.e((short) 2000, this.f0);
        r0.e((short) 7003, this.k0);
        r0.e((short) 7002, this.h0);
        r0.e((short) 51, this.i0);
        r0.e((short) 52, this.j0);
        p1(r0.networkConnectionState(), 3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        net.metaquotes.metatrader4.terminal.a n0 = net.metaquotes.metatrader4.terminal.a.n0(this, this);
        int i2 = R.string.device_not_supported;
        if (n0 == null) {
            super.onStart();
            Intent intent = new Intent(this, (Class<?>) LoadErrorActivity.class);
            if (!ji2.t()) {
                i2 = R.string.sdcard_not_mounted;
            }
            intent.putExtra("message", i2);
            startActivity(intent);
            finish();
            return;
        }
        super.onStart();
        if (Z0() != null) {
            Iterator it = Z0().iterator();
            while (it.hasNext()) {
                ((b3) it.next()).f(this);
            }
        }
        ug1.n();
        if (!MT4Application.g()) {
            Intent intent2 = new Intent(this, (Class<?>) LoadErrorActivity.class);
            intent2.putExtra("message", R.string.device_not_supported);
            startActivity(intent2);
            finish();
            return;
        }
        if (ji2.t()) {
            if (U0()) {
                r1();
            }
        } else {
            Intent intent3 = new Intent(this, (Class<?>) LoadErrorActivity.class);
            intent3.putExtra("message", R.string.sdcard_not_mounted);
            startActivity(intent3);
            finish();
        }
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.J();
            ug1.m();
        }
        net.metaquotes.metatrader4.terminal.a.p0(!isFinishing());
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void p(net.metaquotes.metatrader4.terminal.a aVar) {
        if (of1.j()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: ze1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.h1(MetaTraderBaseActivity.this);
            }
        });
    }

    protected final void p1(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == 3) {
                invalidateOptionsMenu();
            }
            Y0();
        } else if (i2 == 1 || i2 == 2) {
            if (i3 == 3) {
                invalidateOptionsMenu();
            }
            V0();
        } else if (i2 == 3) {
            oh.b(q61.a(this), null, null, new k(i2, i3, null), 3, null);
        }
        invalidateOptionsMenu();
        W0(i2);
    }

    protected final void r1() {
        l0.c(this);
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void s(final net.metaquotes.metatrader4.terminal.a aVar, final long j2, final String str) {
        if (j2 <= 0 || aVar == null || str == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: af1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.g1(a.this, str, j2, this);
            }
        });
    }

    protected final void s1(String str, Bundle bundle) {
        jl1 a2 = jl1.a.l(new jl1.a(), 0, true, false, 4, null).a();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int i2 = R.id.content;
        if (str == null || r0 == null) {
            rq0 b1 = b1();
            v11.b(b1);
            b1.b(R.id.content, R.id.nav_quotes, bundle, a2);
            return;
        }
        if (of1.j()) {
            rq0 b12 = b1();
            v11.b(b12);
            b12.l();
        }
        int hashCode = str.hashCode();
        if (hashCode != 94623710) {
            if (hashCode != 106006350) {
                if (hashCode == 110621028 && str.equals("trade")) {
                    rq0 b13 = b1();
                    v11.b(b13);
                    b13.b(R.id.content, R.id.nav_trade, bundle, a2);
                    return;
                }
            } else if (str.equals("order")) {
                String string = bundle == null ? null : bundle.getString("symbols");
                MQString mQString = new MQString();
                if (string != null) {
                    mQString.a(string);
                }
                if (r0.selectedIsTradable(mQString)) {
                    hs1 a1 = a1();
                    v11.b(a1);
                    a1.g(string);
                } else {
                    rq0 b14 = b1();
                    v11.b(b14);
                    b14.b(R.id.content, R.id.nav_trade, bundle, a2);
                }
                mQString.e();
                return;
            }
        } else if (str.equals("chart")) {
            if (of1.j()) {
                i2 = R.id.content_right;
            }
            rq0 b15 = b1();
            v11.b(b15);
            b15.d(i2, R.id.nav_chart, bundle);
            return;
        }
        rq0 b16 = b1();
        v11.b(b16);
        b16.b(R.id.content, R.id.nav_quotes, bundle, a2);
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
        Typeface a2 = ro0.a(2, this);
        SpannableString spannableString = new SpannableString(charSequence);
        int length = spannableString.length();
        if (length > 0) {
            spannableString.setSpan(new b(a2), 0, length, 33);
        }
        actionBar.setTitle(spannableString);
    }

    @Override // net.metaquotes.metatrader4.terminal.a.b
    public void t(final net.metaquotes.metatrader4.terminal.a aVar) {
        runOnUiThread(new Runnable() { // from class: bf1
            @Override // java.lang.Runnable
            public final void run() {
                MetaTraderBaseActivity.k1(MetaTraderBaseActivity.this, aVar);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if (r0.getStatus() == android.os.AsyncTask.Status.FINISHED) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1() {
        /*
            r2 = this;
            dg2 r0 = r2.a0
            if (r0 == 0) goto Lf
            defpackage.v11.b(r0)
            android.os.AsyncTask$Status r0 = r0.getStatus()
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.FINISHED
            if (r0 != r1) goto L1a
        Lf:
            dg2 r0 = new dg2
            android.content.res.Resources r1 = r2.getResources()
            r0.<init>(r1)
            r2.a0 = r0
        L1a:
            dg2 r0 = r2.a0
            defpackage.v11.b(r0)
            android.os.AsyncTask$Status r0 = r0.getStatus()
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.PENDING
            if (r0 != r1) goto L32
            dg2 r0 = r2.a0
            defpackage.v11.b(r0)
            r1 = 0
            java.lang.Void[] r1 = new java.lang.Void[r1]
            r0.execute(r1)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity.t1():void");
    }

    protected final void u1() {
        hs1 a1 = a1();
        v11.b(a1);
        a1.h();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends MetricAffectingSpan {
        private final Typeface m;
        private final int n;

        public b(Typeface typeface, int i) {
            this.m = typeface;
            this.n = i;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            v11.e(textPaint, "p");
            int i = this.n;
            if (i >= 0) {
                textPaint.setTextSize(i);
            }
            textPaint.setTypeface(this.m);
            textPaint.setFlags(textPaint.getFlags() | ChatMessage.IS_IMAGE);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            v11.e(textPaint, "p");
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

    protected final void V0() {
    }

    protected final void Y0() {
    }

    protected void W0(int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(DialogInterface dialogInterface, int i2) {
    }
}
