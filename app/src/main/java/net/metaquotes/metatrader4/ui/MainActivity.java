package net.metaquotes.metatrader4.ui;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.v;
import defpackage.au1;
import defpackage.bo1;
import defpackage.c32;
import defpackage.fy2;
import defpackage.g52;
import defpackage.ji2;
import defpackage.jr0;
import defpackage.k90;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oe1;
import defpackage.of1;
import defpackage.oh;
import defpackage.q61;
import defpackage.qu2;
import defpackage.re2;
import defpackage.rq0;
import defpackage.rv2;
import defpackage.s32;
import defpackage.sa0;
import defpackage.sy1;
import defpackage.t51;
import defpackage.u41;
import defpackage.u80;
import defpackage.ug0;
import defpackage.v11;
import defpackage.w11;
import defpackage.wn0;
import defpackage.wu2;
import defpackage.xc0;
import defpackage.z41;
import defpackage.z80;
import defpackage.zr0;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.d2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.a;
import net.metaquotes.metatrader4.ui.selected.SelectedFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class MainActivity extends Hilt_MainActivity implements SelectedFragment.b, rq0.a, View.OnClickListener {
    public static final b y0 = new b(null);
    private TextView o0;
    private au1 p0;
    public NotificationsBase q0;
    public d2 r0;
    public rv2 s0;
    private final a n0 = new a();
    private final t51 t0 = new e0(s32.b(net.metaquotes.metatrader4.ui.a.class), new f(this), new e(this), new g(null, this));
    private final sy1 u0 = new d();
    private final sy1 v0 = new sy1() { // from class: eb1
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            MainActivity.L1(MainActivity.this, i, i2, obj);
        }
    };
    private final sy1 w0 = new sy1() { // from class: fb1
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            MainActivity.A1(MainActivity.this, i, i2, obj);
        }
    };
    private final sy1 x0 = new sy1() { // from class: gb1
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            MainActivity.z1(MainActivity.this, i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a implements View.OnClickListener {
        private View m;
        private ImageView n;
        private ImageView o;
        private ImageView p;
        private ImageView q;
        private ImageView r;
        private ImageView s;
        private boolean t;

        public a() {
        }

        public final int a(int i) {
            switch (i) {
                case R.id.bottom_bar_chart /* 2131361990 */:
                    return R.id.nav_chart;
                case R.id.bottom_bar_chat /* 2131361991 */:
                    return R.id.nav_chat_dialogs_mt5;
                case R.id.bottom_bar_history /* 2131361992 */:
                    return R.id.nav_history;
                case R.id.bottom_bar_news /* 2131361993 */:
                    return R.id.nav_news;
                case R.id.bottom_bar_quotes /* 2131361994 */:
                    return R.id.nav_quotes;
                case R.id.bottom_bar_trade /* 2131361995 */:
                    return R.id.nav_trade;
                default:
                    throw new IllegalArgumentException("Unsupported BottomBar button click");
            }
        }

        public final void b() {
            View view;
            if (of1.j() || (view = this.m) == null) {
                return;
            }
            v11.b(view);
            view.setVisibility(8);
            this.t = true;
        }

        public final void c() {
            this.m = MainActivity.this.findViewById(R.id.bottom_bar);
            this.n = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_quotes);
            this.o = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_chart);
            this.p = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_trade);
            this.q = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_history);
            this.r = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_news);
            this.s = (ImageView) MainActivity.this.findViewById(R.id.bottom_bar_chat);
            ImageView imageView = this.n;
            if (imageView != null) {
                v11.b(imageView);
                imageView.setOnClickListener(this);
            }
            ImageView imageView2 = this.o;
            if (imageView2 != null) {
                v11.b(imageView2);
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.p;
            if (imageView3 != null) {
                v11.b(imageView3);
                imageView3.setOnClickListener(this);
            }
            ImageView imageView4 = this.q;
            if (imageView4 != null) {
                v11.b(imageView4);
                imageView4.setOnClickListener(this);
            }
            ImageView imageView5 = this.r;
            if (imageView5 != null) {
                v11.b(imageView5);
                imageView5.setOnClickListener(this);
            }
            ImageView imageView6 = this.s;
            if (imageView6 != null) {
                v11.b(imageView6);
                imageView6.setOnClickListener(this);
            }
        }

        public final void d(Configuration configuration) {
            View view;
            if (of1.j() || configuration == null || (view = this.m) == null) {
                return;
            }
            int i = configuration.orientation;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                v11.b(view);
                view.setVisibility(8);
                return;
            }
            if (this.t) {
                return;
            }
            v11.b(view);
            view.setVisibility(0);
        }

        public final void e(int i) {
            ImageView imageView = this.n;
            if (imageView == null || this.o == null || this.p == null || this.q == null || this.r == null || this.s == null) {
                return;
            }
            v11.b(imageView);
            imageView.setSelected(false);
            ImageView imageView2 = this.o;
            v11.b(imageView2);
            imageView2.setSelected(false);
            ImageView imageView3 = this.p;
            v11.b(imageView3);
            imageView3.setSelected(false);
            ImageView imageView4 = this.q;
            v11.b(imageView4);
            imageView4.setSelected(false);
            ImageView imageView5 = this.r;
            v11.b(imageView5);
            imageView5.setSelected(false);
            ImageView imageView6 = this.s;
            v11.b(imageView6);
            imageView6.setSelected(false);
            switch (i) {
                case R.id.nav_chart /* 2131362625 */:
                    ImageView imageView7 = this.o;
                    v11.b(imageView7);
                    imageView7.setSelected(true);
                    break;
                case R.id.nav_chat_dialogs_mt5 /* 2131362632 */:
                    ImageView imageView8 = this.s;
                    v11.b(imageView8);
                    imageView8.setSelected(true);
                    break;
                case R.id.nav_history /* 2131362645 */:
                    ImageView imageView9 = this.q;
                    v11.b(imageView9);
                    imageView9.setSelected(true);
                    break;
                case R.id.nav_news /* 2131362656 */:
                    ImageView imageView10 = this.r;
                    v11.b(imageView10);
                    imageView10.setSelected(true);
                    break;
                case R.id.nav_quotes /* 2131362671 */:
                    ImageView imageView11 = this.n;
                    v11.b(imageView11);
                    imageView11.setSelected(true);
                    break;
                case R.id.nav_trade /* 2131362687 */:
                    ImageView imageView12 = this.p;
                    v11.b(imageView12);
                    imageView12.setSelected(true);
                    break;
            }
        }

        public final void f() {
            if (of1.j()) {
                return;
            }
            Resources resources = MainActivity.this.getResources();
            if (resources != null && resources.getConfiguration().orientation == 2) {
                this.t = false;
                return;
            }
            View view = this.m;
            if (view != null) {
                v11.b(view);
                view.setVisibility(0);
                this.t = false;
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == null) {
                return;
            }
            MainActivity.this.b1().d(R.id.content, a(view.getId()), null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ MainActivity s;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: net.metaquotes.metatrader4.ui.MainActivity$c$a$a, reason: collision with other inner class name */
            static final class C0142a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ MainActivity r;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.MainActivity$c$a$a$a, reason: collision with other inner class name */
                static final class C0143a implements wn0 {
                    final /* synthetic */ MainActivity m;

                    C0143a(MainActivity mainActivity) {
                        this.m = mainActivity;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(a.InterfaceC0144a interfaceC0144a, n70 n70Var) {
                        this.m.M1(interfaceC0144a);
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0142a(MainActivity mainActivity, n70 n70Var) {
                    super(2, n70Var);
                    this.r = mainActivity;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0142a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0142a(this.r, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        re2 o = this.r.H1().o();
                        C0143a c0143a = new C0143a(this.r);
                        this.q = 1;
                        if (o.b(c0143a, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    throw new u41();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainActivity mainActivity, n70 n70Var) {
                super(2, n70Var);
                this.s = mainActivity;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, n70Var);
                aVar.r = obj;
                return aVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                l80 l80Var = (l80) this.r;
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                oh.b(l80Var, null, null, new C0142a(this.s, null), 3, null);
                return qu2.a;
            }
        }

        c(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((c) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return MainActivity.this.new c(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                MainActivity mainActivity = MainActivity.this;
                i.b bVar = i.b.o;
                a aVar = new a(mainActivity, null);
                this.q = 1;
                if (v.a(mainActivity, bVar, aVar, this) == c) {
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
    public static final class d implements sy1 {
        d() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (MainActivity.this.p0 != null) {
                au1 au1Var = MainActivity.this.p0;
                v11.b(au1Var);
                au1Var.d();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e extends z41 implements jr0 {
        final /* synthetic */ ComponentActivity n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.n = componentActivity;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c b() {
            return this.n.i();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f extends z41 implements jr0 {
        final /* synthetic */ ComponentActivity n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.n = componentActivity;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final fy2 b() {
            return this.n.r();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class g extends z41 implements jr0 {
        final /* synthetic */ jr0 n;
        final /* synthetic */ ComponentActivity o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(jr0 jr0Var, ComponentActivity componentActivity) {
            super(0);
            this.n = jr0Var;
            this.o = componentActivity;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z80 b() {
            z80 z80Var;
            jr0 jr0Var = this.n;
            return (jr0Var == null || (z80Var = (z80) jr0Var.b()) == null) ? this.o.j() : z80Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(MainActivity mainActivity, int i, int i2, Object obj) {
        mainActivity.P1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final net.metaquotes.metatrader4.ui.a H1() {
        return (net.metaquotes.metatrader4.ui.a) this.t0.getValue();
    }

    private final void I1() {
        b().h(this, new k90(b1(), this, this.p0));
    }

    private final void K1(int i, int i2, Bundle bundle) {
        if (isDestroyed()) {
            return;
        }
        b1().d(i, i2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(MainActivity mainActivity, int i, int i2, Object obj) {
        if (i == 35) {
            mainActivity.P1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M1(a.InterfaceC0144a interfaceC0144a) {
        if (!(interfaceC0144a instanceof a.InterfaceC0144a.C0145a)) {
            throw new bo1();
        }
        a.InterfaceC0144a.C0145a c0145a = (a.InterfaceC0144a.C0145a) interfaceC0144a;
        K1(c0145a.c(), c0145a.b(), c0145a.a());
    }

    private final void O1() {
        if (of1.j()) {
            return;
        }
        b1().d(R.id.content, R.id.nav_chart, null);
    }

    private final void P1() {
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.d();
        }
        if (this.o0 != null) {
            long a2 = new wu2(E1(), F1()).a();
            if (a2 <= 0) {
                TextView textView = this.o0;
                v11.b(textView);
                textView.setVisibility(8);
            } else {
                TextView textView2 = this.o0;
                v11.b(textView2);
                textView2.setText(String.valueOf(a2));
                TextView textView3 = this.o0;
                v11.b(textView3);
                textView3.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(MainActivity mainActivity, int i, int i2, Object obj) {
        au1 au1Var = mainActivity.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.m();
        }
    }

    @Override // net.metaquotes.metatrader4.ui.selected.SelectedFragment.b
    public void A(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.historyChartSymbol(i);
            r0.b(3000);
        }
        O1();
    }

    public final d2 E1() {
        d2 d2Var = this.r0;
        if (d2Var != null) {
            return d2Var;
        }
        v11.r("mql5Chat");
        return null;
    }

    public final NotificationsBase F1() {
        NotificationsBase notificationsBase = this.q0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        v11.r("notificationsBase");
        return null;
    }

    public final rv2 G1() {
        rv2 rv2Var = this.s0;
        if (rv2Var != null) {
            return rv2Var;
        }
        v11.r("urlManager");
        return null;
    }

    public final boolean N1(Object obj) {
        return b1() != null && b1().g(obj);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity
    protected void W0(int i) {
        super.W0(i);
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.l(i);
        }
    }

    @Override // rq0.a
    public void c(int i, int i2) {
        boolean z = true;
        if (i == R.id.content && xc0.f(i, i2)) {
            J1(true);
        } else {
            boolean g2 = xc0.g(i, i2);
            if (i == R.id.content && !g2) {
                z = false;
            }
            J1(z);
        }
        au1 au1Var = this.p0;
        if (au1Var != null && i == R.id.content) {
            v11.b(au1Var);
            au1Var.b(i2);
            a aVar = this.n0;
            v11.b(aVar);
            aVar.e(i2);
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus == null || inputMethodManager == null) {
            return;
        }
        v11.b(currentFocus);
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        au1 au1Var;
        v11.e(view, "view");
        if (view.getId() != R.id.actionbar_back || (au1Var = this.p0) == null) {
            return;
        }
        v11.b(au1Var);
        au1Var.k();
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        v11.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        a aVar = this.n0;
        v11.b(aVar);
        aVar.d(configuration);
        d2 E1 = E1();
        v11.b(E1);
        E1.g1();
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oe1.a(this);
        I1();
        new u80().b(this);
        r0(1);
        r0(10);
        if (of1.j()) {
            setContentView(R.layout.activity_main_width);
        } else {
            setContentView(R.layout.activity_main);
            this.o0 = (TextView) findViewById(R.id.chat_numeric_indicator);
        }
        wu2 wu2Var = new wu2(E1(), F1());
        if (!of1.j()) {
            DrawerLayout drawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
            ListView listView = (ListView) findViewById(R.id.menu_list);
            v11.b(drawerLayout);
            v11.b(listView);
            rq0 b1 = b1();
            rv2 G1 = G1();
            v11.b(G1);
            au1 au1Var = new au1(drawerLayout, listView, b1, this, wu2Var, G1);
            this.p0 = au1Var;
            v11.b(au1Var);
            au1Var.m();
            a aVar = this.n0;
            v11.b(aVar);
            aVar.c();
        }
        if (!ji2.t()) {
            Intent intent = new Intent(this, (Class<?>) LoadErrorActivity.class);
            intent.putExtra("message", R.string.sdcard_not_mounted);
            startActivity(intent);
            finish();
            return;
        }
        if (U0()) {
            r1();
            finish();
        }
        if (!of1.j()) {
            if (System.currentTimeMillis() - Settings.d("OTP.SyncTime", 0L) > 86400000) {
                t1();
            }
        }
        oh.b(q61.a(this), null, null, new c(null), 3, null);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        v11.e(menu, "menu");
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        H1().p(intent);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        v11.e(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            View currentFocus = getCurrentFocus();
            if (currentFocus != null && inputMethodManager != null) {
                v11.b(currentFocus);
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
            if (N1(null)) {
                return true;
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Publisher.unsubscribe(11, this.u0);
        Publisher.unsubscribe(1008, this.w0);
        Publisher.unsubscribe(200, this.x0);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Publisher.subscribe(11, this.u0);
        Publisher.subscribe(1008, this.w0);
        Publisher.subscribe(200, this.x0);
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.c();
        }
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        b1().w();
        super.onStart();
        H1().p(getIntent());
        setIntent(null);
        E1().P0();
        try {
            c32.h(getPackageManager().getPackageInfo(getPackageName(), 0).versionCode, getPackageManager().getPackageInfo(getPackageName(), 0).lastUpdateTime);
        } catch (PackageManager.NameNotFoundException unused) {
            c32.h(-1, -1L);
        } catch (NullPointerException unused2) {
            c32.h(-1, -1L);
        }
        Publisher.subscribe(1020, this.v0);
        new ug0().d(b1(), net.metaquotes.metatrader4.terminal.b.a.a());
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        E1().Q0();
        E1().a1();
        c32.i();
        Publisher.unsubscribe(1020, this.v0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void t0() {
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.j();
        }
        a aVar = this.n0;
        v11.b(aVar);
        aVar.f();
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void u0() {
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.h();
        }
        a aVar = this.n0;
        v11.b(aVar);
        aVar.b();
    }

    @Override // net.metaquotes.metatrader4.ui.selected.SelectedFragment.b
    public void v(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("symbol_id", i);
        b1().d(R.id.content, R.id.nav_symbol_info, bundle);
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void v0() {
        if (of1.j()) {
            return;
        }
        J1(true);
        au1 au1Var = this.p0;
        if (au1Var != null) {
            v11.b(au1Var);
            au1Var.j();
        }
        a aVar = this.n0;
        if (aVar != null) {
            aVar.b();
        }
    }

    private final void J1(boolean z) {
    }
}
