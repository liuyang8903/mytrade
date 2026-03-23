package net.metaquotes.metatrader4.ui.charts;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import defpackage.e62;
import defpackage.lp2;
import defpackage.of1;
import defpackage.pu0;
import defpackage.qu0;
import defpackage.rd2;
import defpackage.rv2;
import defpackage.sh1;
import defpackage.sm2;
import defpackage.sy1;
import defpackage.tl;
import defpackage.uf;
import defpackage.v11;
import defpackage.vk0;
import defpackage.wu2;
import defpackage.xl1;
import defpackage.yf;
import defpackage.yl1;
import java.util.UUID;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.d2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.ui.charts.TabletChartsFragment;
import net.metaquotes.metatrader4.ui.common.TabBar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class TabletChartsFragment extends f {
    private xl1 A0;
    private yl1 B0;
    private vk0 C0;
    private final sy1 D0 = new sy1() { // from class: mm2
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            TabletChartsFragment.y2(TabletChartsFragment.this, i, i2, obj);
        }
    };
    public e62 u0;
    public sh1 v0;
    public NotificationsBase w0;
    public d2 x0;
    public rv2 y0;
    private yf z0;

    private final yl1 r2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        Fragment g03 = M().g0(R.id.content_bottom);
        if (g0 == null || g02 == null || g03 == null) {
            return null;
        }
        lp2 lp2Var = new lp2(g0, g02, g03, new tl());
        lp2.c(lp2Var, null, null, null, 7, null);
        return lp2Var;
    }

    private final UUID u2() {
        UUID fromString = UUID.fromString("6F3C7E4C-E199-4D64-927B-3286B5462855");
        v11.d(fromString, "fromString(...)");
        return fromString;
    }

    private final void w2(final View view, final qu0 qu0Var) {
        if (view != null) {
            view.post(new Runnable() { // from class: nm2
                @Override // java.lang.Runnable
                public final void run() {
                    TabletChartsFragment.x2(view, qu0Var, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(View view, qu0 qu0Var, TabletChartsFragment tabletChartsFragment) {
        float b = of1.b(56.0f) / view.getMeasuredWidth();
        if (qu0Var instanceof qu0.b) {
            vk0 vk0Var = tabletChartsFragment.C0;
            if (vk0Var != null) {
                vk0Var.h((b / 2) + 0.5f);
            }
        } else {
            vk0 vk0Var2 = tabletChartsFragment.C0;
            if (vk0Var2 != null) {
                rd2.b(vk0Var2, qu0Var, 0.0f, 2, null);
            }
        }
        vk0 vk0Var3 = tabletChartsFragment.C0;
        if (vk0Var3 != null) {
            vk0Var3.k(b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(TabletChartsFragment tabletChartsFragment, int i, int i2, Object obj) {
        vk0 vk0Var;
        if (i != R.id.nav_tablet_quotes || (vk0Var = tabletChartsFragment.C0) == null) {
            return;
        }
        vk0Var.p();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.tablet_chart, viewGroup, false);
        v11.d(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Publisher.unsubscribe(12000, this.D0);
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        t2().k(this.B0);
        qu0 a = new pu0().a(u2());
        vk0 vk0Var = this.C0;
        if (vk0Var != null) {
            rd2.b(vk0Var, a, 0.0f, 2, null);
        }
        w2(s0(), a);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        t2().h(this.B0);
        yf yfVar = this.z0;
        if (yfVar != null) {
            yfVar.d();
        }
        vk0 vk0Var = this.C0;
        qu0 b = vk0Var != null ? vk0Var.b() : null;
        if (b != null) {
            new pu0().c(u2(), b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        yl1 r2 = r2();
        if (r2 == null) {
            return;
        }
        this.B0 = r2;
        TabBar tabBar = (TabBar) view.findViewById(R.id.bottom_tabbar);
        v11.b(tabBar);
        tabBar.setOnItemSelected(new uf(tabBar, t2()));
        wu2 wu2Var = new wu2(q2(), s2());
        Guideline guideline = (Guideline) view.findViewById(R.id.guideline);
        View findViewById = view.findViewById(R.id.drag_indicator);
        v11.b(guideline);
        vk0 vk0Var = new vk0(guideline, view, false);
        this.C0 = vk0Var;
        vk0Var.k(0.1f);
        vk0 vk0Var2 = this.C0;
        if (vk0Var2 != null) {
            vk0Var2.j(0.9f);
        }
        findViewById.setOnTouchListener(this.C0);
        View findViewById2 = view.findViewById(R.id.menu_list);
        v11.d(findViewById2, "findViewById(...)");
        e62 t2 = t2();
        Context R1 = R1();
        v11.d(R1, "requireContext(...)");
        sm2 sm2Var = new sm2((ListView) findViewById2, t2, R1, v2(), wu2Var);
        this.A0 = sm2Var;
        sm2Var.b(R.id.nav_tablet_quotes);
        View findViewById3 = view.findViewById(R.id.bottom_header);
        if (findViewById3 != null) {
            yf yfVar = new yf((Guideline) view.findViewById(R.id.bottom_guideline), view, findViewById3);
            this.z0 = yfVar;
            yfVar.e(48);
            yf yfVar2 = this.z0;
            if (yfVar2 != null) {
                yfVar2.c();
            }
            findViewById3.setOnTouchListener(this.z0);
        }
        Publisher.subscribe(12000, this.D0);
        t2().d(R.id.content_right, R.id.nav_chart, null);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        v11.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        w2(s0(), new pu0().a(u2()));
    }

    public final d2 q2() {
        d2 d2Var = this.x0;
        if (d2Var != null) {
            return d2Var;
        }
        v11.r("mql5Chat");
        return null;
    }

    public final NotificationsBase s2() {
        NotificationsBase notificationsBase = this.w0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        v11.r("notificationsBase");
        return null;
    }

    public final e62 t2() {
        e62 e62Var = this.u0;
        if (e62Var != null) {
            return e62Var;
        }
        v11.r("router");
        return null;
    }

    public final rv2 v2() {
        rv2 rv2Var = this.y0;
        if (rv2Var != null) {
            return rv2Var;
        }
        v11.r("urlManager");
        return null;
    }
}
