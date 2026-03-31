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
import defpackage.d82;
import defpackage.dg;
import defpackage.h93;
import defpackage.hg;
import defpackage.is1;
import defpackage.jg2;
import defpackage.jn0;
import defpackage.js1;
import defpackage.k61;
import defpackage.k83;
import defpackage.lm;
import defpackage.ml1;
import defpackage.tn1;
import defpackage.to2;
import defpackage.u13;
import defpackage.uy0;
import defpackage.vy0;
import defpackage.xy2;
import java.util.UUID;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.ui.charts.TabletChartsFragment;
import net.metaquotes.metatrader4.ui.common.TabBar;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class TabletChartsFragment extends f {
    private is1 A0;
    private js1 B0;
    private jn0 C0;
    private final d82 D0 = new d82() { // from class: ry2
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            TabletChartsFragment.y2(TabletChartsFragment.this, i, i2, obj);
        }
    };
    public jg2 u0;
    public tn1 v0;
    public NotificationsBase w0;
    public e2 x0;
    public h93 y0;
    private hg z0;

    private final js1 r2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        Fragment g03 = M().g0(R.id.content_bottom);
        if (g0 == null || g02 == null || g03 == null) {
            return null;
        }
        u13 u13Var = new u13(g0, g02, g03, new lm());
        u13.c(u13Var, null, null, null, 7, null);
        return u13Var;
    }

    private final UUID u2() {
        UUID fromString = UUID.fromString("6F3C7E4C-E199-4D64-927B-3286B5462855");
        k61.d(fromString, "fromString(...)");
        return fromString;
    }

    private final void w2(final View view, final vy0 vy0Var) {
        if (view != null) {
            view.post(new Runnable() { // from class: sy2
                @Override // java.lang.Runnable
                public final void run() {
                    TabletChartsFragment.x2(view, this, vy0Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(View view, TabletChartsFragment tabletChartsFragment, vy0 vy0Var) {
        float b = ml1.b(56.0f) / view.getMeasuredWidth();
        jn0 jn0Var = tabletChartsFragment.C0;
        if (jn0Var != null) {
            jn0Var.k(b);
        }
        if (vy0Var instanceof vy0.b) {
            jn0 jn0Var2 = tabletChartsFragment.C0;
            if (jn0Var2 != null) {
                jn0Var2.h((b / 2) + 0.5f);
                return;
            }
            return;
        }
        jn0 jn0Var3 = tabletChartsFragment.C0;
        if (jn0Var3 != null) {
            to2.b(jn0Var3, vy0Var, 0.0f, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(TabletChartsFragment tabletChartsFragment, int i, int i2, Object obj) {
        jn0 jn0Var;
        if (i != R.id.nav_tablet_quotes || (jn0Var = tabletChartsFragment.C0) == null) {
            return;
        }
        jn0Var.p();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.tablet_chart, viewGroup, false);
        k61.d(inflate, "inflate(...)");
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
        uy0 uy0Var = new uy0();
        vy0 a = uy0Var.a(u2());
        jn0 jn0Var = this.C0;
        if (jn0Var != null) {
            jn0Var.k(uy0Var.b(u2()));
        }
        jn0 jn0Var2 = this.C0;
        if (jn0Var2 != null) {
            to2.b(jn0Var2, a, 0.0f, 2, null);
        }
        w2(s0(), a);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        t2().h(this.B0);
        hg hgVar = this.z0;
        if (hgVar != null) {
            hgVar.d();
        }
        uy0 uy0Var = new uy0();
        jn0 jn0Var = this.C0;
        vy0 b = jn0Var != null ? jn0Var.b() : null;
        if (b != null) {
            uy0Var.e(u2(), b);
        }
        jn0 jn0Var2 = this.C0;
        Float valueOf = jn0Var2 != null ? Float.valueOf(jn0Var2.e()) : null;
        if (valueOf != null) {
            uy0Var.f(u2(), valueOf.floatValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        js1 r2 = r2();
        if (r2 == null) {
            return;
        }
        this.B0 = r2;
        TabBar tabBar = (TabBar) view.findViewById(R.id.bottom_tabbar);
        k61.b(tabBar);
        tabBar.setOnItemSelected(new dg(tabBar, t2()));
        k83 k83Var = new k83(q2(), s2());
        Guideline guideline = (Guideline) view.findViewById(R.id.guideline);
        View findViewById = view.findViewById(R.id.drag_indicator);
        k61.b(guideline);
        jn0 jn0Var = new jn0(guideline, view, false);
        this.C0 = jn0Var;
        jn0Var.k(0.1f);
        jn0 jn0Var2 = this.C0;
        if (jn0Var2 != null) {
            jn0Var2.j(0.9f);
        }
        findViewById.setOnTouchListener(this.C0);
        View findViewById2 = view.findViewById(R.id.menu_list);
        k61.d(findViewById2, "findViewById(...)");
        jg2 t2 = t2();
        Context R1 = R1();
        k61.d(R1, "requireContext(...)");
        xy2 xy2Var = new xy2((ListView) findViewById2, t2, R1, v2(), k83Var);
        this.A0 = xy2Var;
        xy2Var.b(R.id.nav_tablet_quotes);
        View findViewById3 = view.findViewById(R.id.bottom_header);
        if (findViewById3 != null) {
            hg hgVar = new hg((Guideline) view.findViewById(R.id.bottom_guideline), view, findViewById3);
            this.z0 = hgVar;
            hgVar.e(48);
            hg hgVar2 = this.z0;
            if (hgVar2 != null) {
                hgVar2.c();
            }
            findViewById3.setOnTouchListener(this.z0);
        }
        Publisher.subscribe(12000, this.D0);
        t2().d(R.id.content_right, R.id.nav_chart, null);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        k61.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        w2(s0(), new uy0().a(u2()));
    }

    public final e2 q2() {
        e2 e2Var = this.x0;
        if (e2Var != null) {
            return e2Var;
        }
        k61.r("mql5Chat");
        return null;
    }

    public final NotificationsBase s2() {
        NotificationsBase notificationsBase = this.w0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        k61.r("notificationsBase");
        return null;
    }

    public final jg2 t2() {
        jg2 jg2Var = this.u0;
        if (jg2Var != null) {
            return jg2Var;
        }
        k61.r("router");
        return null;
    }

    public final h93 v2() {
        h93 h93Var = this.y0;
        if (h93Var != null) {
            return h93Var;
        }
        k61.r("urlManager");
        return null;
    }
}
