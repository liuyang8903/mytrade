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
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.d82;
import defpackage.di0;
import defpackage.g22;
import defpackage.ga0;
import defpackage.ge3;
import defpackage.h93;
import defpackage.k61;
import defpackage.k83;
import defpackage.kd2;
import defpackage.l61;
import defpackage.la0;
import defpackage.lk1;
import defpackage.lv0;
import defpackage.mc2;
import defpackage.ml1;
import defpackage.nw2;
import defpackage.or0;
import defpackage.pb1;
import defpackage.pu0;
import defpackage.qc0;
import defpackage.r91;
import defpackage.ra1;
import defpackage.s80;
import defpackage.up2;
import defpackage.w90;
import defpackage.x91;
import defpackage.xa0;
import defpackage.xb3;
import defpackage.xe0;
import defpackage.yv1;
import defpackage.zi0;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.b;
import net.metaquotes.metatrader4.ui.selected.SelectedFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class MainActivity extends Hilt_MainActivity implements di0, SelectedFragment.b, pu0.a, View.OnClickListener {
    public static final b w0 = new b(null);
    private TextView m0;
    private g22 n0;
    public NotificationsBase o0;
    public e2 p0;
    public h93 q0;
    private final a l0 = new a();
    private final ra1 r0 = new e0(kd2.b(net.metaquotes.metatrader4.ui.b.class), new f(this), new e(this), new g(null, this));
    private final d82 s0 = new d();
    private final d82 t0 = new d82() { // from class: gg1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            MainActivity.N1(MainActivity.this, i, i2, obj);
        }
    };
    private final d82 u0 = new d82() { // from class: hg1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            MainActivity.B1(MainActivity.this, i, i2, obj);
        }
    };
    private final d82 v0 = new d82() { // from class: ig1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            MainActivity.A1(MainActivity.this, i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
                case R.id.bottom_bar_chart /* 2131362001 */:
                    return R.id.nav_chart;
                case R.id.bottom_bar_chat /* 2131362002 */:
                    return R.id.nav_chat_dialogs_mt5;
                case R.id.bottom_bar_history /* 2131362003 */:
                    return R.id.nav_history;
                case R.id.bottom_bar_news /* 2131362004 */:
                    return R.id.nav_news;
                case R.id.bottom_bar_quotes /* 2131362005 */:
                    return R.id.nav_quotes;
                case R.id.bottom_bar_trade /* 2131362006 */:
                    return R.id.nav_trade;
                default:
                    throw new IllegalArgumentException("Unsupported BottomBar button click");
            }
        }

        public final void b() {
            View view;
            if (ml1.j() || (view = this.m) == null) {
                return;
            }
            k61.b(view);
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
                k61.b(imageView);
                imageView.setOnClickListener(this);
            }
            ImageView imageView2 = this.o;
            if (imageView2 != null) {
                k61.b(imageView2);
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.p;
            if (imageView3 != null) {
                k61.b(imageView3);
                imageView3.setOnClickListener(this);
            }
            ImageView imageView4 = this.q;
            if (imageView4 != null) {
                k61.b(imageView4);
                imageView4.setOnClickListener(this);
            }
            ImageView imageView5 = this.r;
            if (imageView5 != null) {
                k61.b(imageView5);
                imageView5.setOnClickListener(this);
            }
            ImageView imageView6 = this.s;
            if (imageView6 != null) {
                k61.b(imageView6);
                imageView6.setOnClickListener(this);
            }
        }

        public final void d(Configuration configuration) {
            View view;
            if (ml1.j() || configuration == null || (view = this.m) == null) {
                return;
            }
            int i = configuration.orientation;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                k61.b(view);
                view.setVisibility(8);
                return;
            }
            if (this.t) {
                return;
            }
            k61.b(view);
            view.setVisibility(0);
        }

        public final void e(int i) {
            ImageView imageView = this.n;
            if (imageView == null || this.o == null || this.p == null || this.q == null || this.r == null || this.s == null) {
                return;
            }
            k61.b(imageView);
            imageView.setSelected(false);
            ImageView imageView2 = this.o;
            k61.b(imageView2);
            imageView2.setSelected(false);
            ImageView imageView3 = this.p;
            k61.b(imageView3);
            imageView3.setSelected(false);
            ImageView imageView4 = this.q;
            k61.b(imageView4);
            imageView4.setSelected(false);
            ImageView imageView5 = this.r;
            k61.b(imageView5);
            imageView5.setSelected(false);
            ImageView imageView6 = this.s;
            k61.b(imageView6);
            imageView6.setSelected(false);
            switch (i) {
                case R.id.nav_chart /* 2131362655 */:
                    ImageView imageView7 = this.o;
                    k61.b(imageView7);
                    imageView7.setSelected(true);
                    break;
                case R.id.nav_chat_dialogs_mt5 /* 2131362662 */:
                    ImageView imageView8 = this.s;
                    k61.b(imageView8);
                    imageView8.setSelected(true);
                    break;
                case R.id.nav_history /* 2131362675 */:
                    ImageView imageView9 = this.q;
                    k61.b(imageView9);
                    imageView9.setSelected(true);
                    break;
                case R.id.nav_news /* 2131362686 */:
                    ImageView imageView10 = this.r;
                    k61.b(imageView10);
                    imageView10.setSelected(true);
                    break;
                case R.id.nav_quotes /* 2131362701 */:
                    ImageView imageView11 = this.n;
                    k61.b(imageView11);
                    imageView11.setSelected(true);
                    break;
                case R.id.nav_trade /* 2131362717 */:
                    ImageView imageView12 = this.p;
                    k61.b(imageView12);
                    imageView12.setSelected(true);
                    break;
            }
        }

        public final void f() {
            if (ml1.j()) {
                return;
            }
            Resources resources = MainActivity.this.getResources();
            if (resources != null && resources.getConfiguration().orientation == 2) {
                this.t = false;
                return;
            }
            View view = this.m;
            if (view != null) {
                k61.b(view);
                view.setVisibility(0);
                this.t = false;
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == null) {
                return;
            }
            MainActivity.this.c1().d(R.id.content, a(view.getId()), null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ MainActivity p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: net.metaquotes.metatrader4.ui.MainActivity$c$a$a, reason: collision with other inner class name */
            static final class C0132a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ MainActivity o;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.MainActivity$c$a$a$a, reason: collision with other inner class name */
                static final class C0133a implements or0 {
                    final /* synthetic */ MainActivity m;

                    C0133a(MainActivity mainActivity) {
                        this.m = mainActivity;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(b.a aVar, s80 s80Var) {
                        this.m.O1(aVar);
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0132a(MainActivity mainActivity, s80 s80Var) {
                    super(2, s80Var);
                    this.o = mainActivity;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0132a(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        up2 h = this.o.I1().h();
                        C0133a c0133a = new C0133a(this.o);
                        this.n = 1;
                        if (h.b(c0133a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    throw new r91();
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0132a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainActivity mainActivity, s80 s80Var) {
                super(2, s80Var);
                this.p = mainActivity;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, s80Var);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                w90 w90Var = (w90) this.o;
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                ci.b(w90Var, null, null, new C0132a(this.p, null), 3, null);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return MainActivity.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                MainActivity mainActivity = MainActivity.this;
                i.b bVar = i.b.o;
                a aVar = new a(mainActivity, null);
                this.n = 1;
                if (v.a(mainActivity, bVar, aVar, this) == e) {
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
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements d82 {
        d() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (MainActivity.this.n0 != null) {
                g22 g22Var = MainActivity.this.n0;
                k61.b(g22Var);
                g22Var.d();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e extends x91 implements lv0 {
        final /* synthetic */ ComponentActivity m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.m = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c invoke() {
            return this.m.i();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f extends x91 implements lv0 {
        final /* synthetic */ ComponentActivity m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.m = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xb3 invoke() {
            return this.m.r();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class g extends x91 implements lv0 {
        final /* synthetic */ lv0 m;
        final /* synthetic */ ComponentActivity n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(lv0 lv0Var, ComponentActivity componentActivity) {
            super(0);
            this.m = lv0Var;
            this.n = componentActivity;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final la0 invoke() {
            la0 la0Var;
            lv0 lv0Var = this.m;
            return (lv0Var == null || (la0Var = (la0) lv0Var.invoke()) == null) ? this.n.j() : la0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(MainActivity mainActivity, int i, int i2, Object obj) {
        g22 g22Var = mainActivity.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(MainActivity mainActivity, int i, int i2, Object obj) {
        mainActivity.R1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final net.metaquotes.metatrader4.ui.b I1() {
        return (net.metaquotes.metatrader4.ui.b) this.r0.getValue();
    }

    private final void J1() {
        View findViewById = findViewById(R.id.container);
        View findViewById2 = findViewById(R.id.content);
        View findViewById3 = findViewById(R.id.drawer);
        View findViewById4 = findViewById(R.id.bottom_bar);
        k61.b(findViewById);
        net.metaquotes.metatrader4.ui.a.l(findViewById).d().e().a();
        if (findViewById4 != null) {
            net.metaquotes.metatrader4.ui.a.l(findViewById4).c().b().a();
        }
        if (ml1.j()) {
            k61.b(findViewById2);
            net.metaquotes.metatrader4.ui.a.l(findViewById2).c().b().a();
        }
        if (findViewById3 != null) {
            net.metaquotes.metatrader4.ui.a.l(findViewById3).e().c().a();
        }
        net.metaquotes.metatrader4.ui.a.m(findViewById, true);
    }

    private final void K1() {
        b().h(this, new xa0(c1(), this, this.n0));
    }

    private final void M1(int i, int i2, Bundle bundle) {
        if (isDestroyed()) {
            return;
        }
        c1().d(i, i2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(MainActivity mainActivity, int i, int i2, Object obj) {
        if (i == 35) {
            mainActivity.R1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O1(b.a aVar) {
        if (!(aVar instanceof b.a.C0141a)) {
            throw new yv1();
        }
        b.a.C0141a c0141a = (b.a.C0141a) aVar;
        M1(c0141a.c(), c0141a.b(), c0141a.a());
    }

    private final void Q1() {
        if (ml1.j()) {
            return;
        }
        c1().d(R.id.content, R.id.nav_chart, null);
    }

    private final void R1() {
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.d();
        }
        if (this.m0 != null) {
            long a2 = new k83(F1(), G1()).a();
            if (a2 <= 0) {
                TextView textView = this.m0;
                k61.b(textView);
                textView.setVisibility(8);
            } else {
                TextView textView2 = this.m0;
                k61.b(textView2);
                textView2.setText(String.valueOf(a2));
                TextView textView3 = this.m0;
                k61.b(textView3);
                textView3.setVisibility(0);
            }
        }
    }

    @Override // net.metaquotes.metatrader4.ui.selected.SelectedFragment.b
    public void B(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.historyChartSymbol(i);
            r0.b(3000);
        }
        Q1();
    }

    @Override // defpackage.di0
    public void C() {
        a aVar;
        if (ml1.j() || (aVar = this.l0) == null) {
            return;
        }
        aVar.b();
    }

    public final e2 F1() {
        e2 e2Var = this.p0;
        if (e2Var != null) {
            return e2Var;
        }
        k61.r("mql5Chat");
        return null;
    }

    public final NotificationsBase G1() {
        NotificationsBase notificationsBase = this.o0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        k61.r("notificationsBase");
        return null;
    }

    public final h93 H1() {
        h93 h93Var = this.q0;
        if (h93Var != null) {
            return h93Var;
        }
        k61.r("urlManager");
        return null;
    }

    public final boolean P1(Object obj) {
        return c1() != null && c1().g(obj);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity
    protected void X0(int i) {
        super.X0(i);
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.l(i);
        }
    }

    @Override // pu0.a
    public void c(int i, int i2) {
        boolean z = true;
        if (i == R.id.content && xe0.f(i, i2)) {
            L1(true);
        } else {
            boolean i3 = xe0.i(i, i2);
            if (i == R.id.content && !i3) {
                z = false;
            }
            L1(z);
        }
        g22 g22Var = this.n0;
        if (g22Var != null && i == R.id.content) {
            k61.b(g22Var);
            g22Var.b(i2);
            a aVar = this.l0;
            k61.b(aVar);
            aVar.e(i2);
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus == null || inputMethodManager == null) {
            return;
        }
        k61.b(currentFocus);
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g22 g22Var;
        k61.e(view, "view");
        if (view.getId() != R.id.actionbar_back || (g22Var = this.n0) == null) {
            return;
        }
        k61.b(g22Var);
        g22Var.k();
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        k61.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        a aVar = this.l0;
        k61.b(aVar);
        aVar.d(configuration);
        e2 F1 = F1();
        k61.b(F1);
        F1.g1();
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ge3.a(getWindow());
        lk1.a(this);
        K1();
        new ga0().b(this);
        if (ml1.j()) {
            setContentView(R.layout.activity_main_width);
        } else {
            setContentView(R.layout.activity_main);
            this.m0 = (TextView) findViewById(R.id.chat_numeric_indicator);
        }
        k83 k83Var = new k83(F1(), G1());
        if (!ml1.j()) {
            DrawerLayout drawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
            ListView listView = (ListView) findViewById(R.id.menu_list);
            k61.b(drawerLayout);
            k61.b(listView);
            pu0 c1 = c1();
            h93 H1 = H1();
            k61.b(H1);
            g22 g22Var = new g22(drawerLayout, listView, c1, this, k83Var, H1);
            this.n0 = g22Var;
            k61.b(g22Var);
            g22Var.m();
            a aVar = this.l0;
            k61.b(aVar);
            aVar.c();
        }
        J1();
        if (V0()) {
            s1();
            finish();
        }
        if (!ml1.j()) {
            if (System.currentTimeMillis() - Settings.d("OTP.SyncTime", 0L) > 86400000) {
                u1();
            }
        }
        ci.b(pb1.a(this), null, null, new c(null), 3, null);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        k61.e(menu, "menu");
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        I1().i(intent);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        k61.e(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            View currentFocus = getCurrentFocus();
            if (currentFocus != null && inputMethodManager != null) {
                k61.b(currentFocus);
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
            if (P1(null)) {
                return true;
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Publisher.unsubscribe(11, this.s0);
        Publisher.unsubscribe(1008, this.u0);
        Publisher.unsubscribe(200, this.v0);
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Publisher.subscribe(11, this.s0);
        Publisher.subscribe(1008, this.u0);
        Publisher.subscribe(200, this.v0);
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.c();
        }
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        c1().w();
        super.onStart();
        I1().i(getIntent());
        setIntent(null);
        F1().P0();
        try {
            mc2.h(getPackageManager().getPackageInfo(getPackageName(), 0).versionCode, getPackageManager().getPackageInfo(getPackageName(), 0).lastUpdateTime);
        } catch (PackageManager.NameNotFoundException unused) {
            mc2.h(-1, -1L);
        } catch (NullPointerException unused2) {
            mc2.h(-1, -1L);
        }
        Publisher.subscribe(1020, this.t0);
        new zi0().d(c1(), net.metaquotes.metatrader4.terminal.b.a.a());
    }

    @Override // net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity, net.metaquotes.common.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        F1().Q0();
        F1().a1();
        mc2.i();
        Publisher.unsubscribe(1020, this.t0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // defpackage.di0
    public void t() {
        a aVar;
        if (ml1.j() || (aVar = this.l0) == null) {
            return;
        }
        aVar.f();
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void u0() {
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.j();
        }
        a aVar = this.l0;
        k61.b(aVar);
        aVar.f();
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void v0() {
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.h();
        }
        a aVar = this.l0;
        k61.b(aVar);
        aVar.b();
    }

    @Override // net.metaquotes.metatrader4.ui.selected.SelectedFragment.b
    public void w(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("symbol_id", i);
        c1().d(R.id.content, R.id.nav_symbol_info, bundle);
    }

    @Override // net.metaquotes.common.ui.BaseActivity
    public void w0() {
        if (ml1.j()) {
            return;
        }
        L1(true);
        g22 g22Var = this.n0;
        if (g22Var != null) {
            k61.b(g22Var);
            g22Var.j();
        }
        a aVar = this.l0;
        if (aVar != null) {
            aVar.b();
        }
    }

    private final void L1(boolean z) {
    }
}
