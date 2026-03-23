package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import defpackage.qu0;
import java.util.UUID;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.d2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vm2 extends dw0 {
    private vk0 A0;
    private xl1 B0;
    private final sy1 C0 = new sy1() { // from class: um2
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            vm2.C2(vm2.this, i, i2, obj);
        }
    };
    public e62 u0;
    public sh1 v0;
    public NotificationsBase w0;
    public d2 x0;
    public rv2 y0;
    private yl1 z0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(View view, qu0 qu0Var, vm2 vm2Var) {
        float b = of1.b(56.0f) / view.getMeasuredWidth();
        if (qu0Var instanceof qu0.b) {
            vk0 vk0Var = vm2Var.A0;
            if (vk0Var != null) {
                vk0Var.h((b / 2) + 0.5f);
            }
        } else {
            vk0 vk0Var2 = vm2Var.A0;
            if (vk0Var2 != null) {
                rd2.b(vk0Var2, qu0Var, 0.0f, 2, null);
            }
        }
        vk0 vk0Var3 = vm2Var.A0;
        if (vk0Var3 != null) {
            vk0Var3.k(b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(vm2 vm2Var, int i, int i2, Object obj) {
        vm2Var.B2(i);
    }

    private final void z2(final View view, final qu0 qu0Var) {
        if (view != null) {
            view.post(new Runnable() { // from class: tm2
                @Override // java.lang.Runnable
                public final void run() {
                    vm2.A2(view, qu0Var, this);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.tablet_two_panels, viewGroup, false);
        v11.d(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Publisher.unsubscribe(12000, this.C0);
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        w2().k(this.z0);
        qu0 a = new pu0().a(x2());
        vk0 vk0Var = this.A0;
        if (vk0Var != null) {
            rd2.b(vk0Var, a, 0.0f, 2, null);
        }
        z2(s0(), a);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        w2().h(this.z0);
        vk0 vk0Var = this.A0;
        qu0 b = vk0Var != null ? vk0Var.b() : null;
        if (b != null) {
            new pu0().c(x2(), b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        yl1 u2 = u2();
        if (u2 == null) {
            return;
        }
        this.z0 = u2;
        Guideline guideline = (Guideline) view.findViewById(R.id.guideline);
        View findViewById = view.findViewById(R.id.drag_indicator);
        v11.b(guideline);
        vk0 vk0Var = new vk0(guideline, view, false);
        this.A0 = vk0Var;
        vk0Var.k(0.1f);
        vk0 vk0Var2 = this.A0;
        if (vk0Var2 != null) {
            vk0Var2.j(0.9f);
        }
        findViewById.setOnTouchListener(this.A0);
        wu2 wu2Var = new wu2(t2(), v2());
        View findViewById2 = view.findViewById(R.id.menu_list);
        v11.d(findViewById2, "findViewById(...)");
        e62 w2 = w2();
        Context R1 = R1();
        v11.d(R1, "requireContext(...)");
        this.B0 = new sm2((ListView) findViewById2, w2, R1, y2(), wu2Var);
        Publisher.subscribe(12000, this.C0);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        v11.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        z2(s0(), new pu0().a(x2()));
    }

    protected final xl1 q2() {
        return this.B0;
    }

    public abstract al1 r2();

    protected final vk0 s2() {
        return this.A0;
    }

    public final d2 t2() {
        d2 d2Var = this.x0;
        if (d2Var != null) {
            return d2Var;
        }
        v11.r("mql5Chat");
        return null;
    }

    public yl1 u2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        if (g0 == null || g02 == null) {
            return null;
        }
        ps2 ps2Var = new ps2(g0, g02, r2());
        ps2.c(ps2Var, null, null, 3, null);
        return ps2Var;
    }

    public final NotificationsBase v2() {
        NotificationsBase notificationsBase = this.w0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        v11.r("notificationsBase");
        return null;
    }

    public final e62 w2() {
        e62 e62Var = this.u0;
        if (e62Var != null) {
            return e62Var;
        }
        v11.r("router");
        return null;
    }

    protected abstract UUID x2();

    public final rv2 y2() {
        rv2 rv2Var = this.y0;
        if (rv2Var != null) {
            return rv2Var;
        }
        v11.r("urlManager");
        return null;
    }

    protected void B2(int i) {
    }
}
