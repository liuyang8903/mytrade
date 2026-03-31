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
import defpackage.vy0;
import java.util.UUID;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class az2 extends q01 {
    private jn0 A0;
    private is1 B0;
    private final d82 C0 = new d82() { // from class: zy2
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            az2.C2(az2.this, i, i2, obj);
        }
    };
    public jg2 u0;
    public tn1 v0;
    public NotificationsBase w0;
    public e2 x0;
    public h93 y0;
    private js1 z0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(View view, az2 az2Var, vy0 vy0Var) {
        float b = ml1.b(56.0f) / view.getMeasuredWidth();
        jn0 jn0Var = az2Var.A0;
        if (jn0Var != null) {
            jn0Var.k(b);
        }
        if (vy0Var instanceof vy0.b) {
            jn0 jn0Var2 = az2Var.A0;
            if (jn0Var2 != null) {
                jn0Var2.h((b / 2) + 0.5f);
                return;
            }
            return;
        }
        jn0 jn0Var3 = az2Var.A0;
        if (jn0Var3 != null) {
            to2.b(jn0Var3, vy0Var, 0.0f, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(az2 az2Var, int i, int i2, Object obj) {
        az2Var.B2(i);
    }

    private final void z2(final View view, final vy0 vy0Var) {
        if (view != null) {
            view.post(new Runnable() { // from class: yy2
                @Override // java.lang.Runnable
                public final void run() {
                    az2.A2(view, this, vy0Var);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.tablet_two_panels, viewGroup, false);
        k61.d(inflate, "inflate(...)");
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
        uy0 uy0Var = new uy0();
        vy0 a = uy0Var.a(x2());
        jn0 jn0Var = this.A0;
        if (jn0Var != null) {
            jn0Var.k(uy0Var.b(x2()));
        }
        jn0 jn0Var2 = this.A0;
        if (jn0Var2 != null) {
            to2.b(jn0Var2, a, 0.0f, 2, null);
        }
        z2(s0(), a);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        w2().h(this.z0);
        uy0 uy0Var = new uy0();
        jn0 jn0Var = this.A0;
        vy0 b = jn0Var != null ? jn0Var.b() : null;
        if (b != null) {
            uy0Var.e(x2(), b);
        }
        jn0 jn0Var2 = this.A0;
        Float valueOf = jn0Var2 != null ? Float.valueOf(jn0Var2.e()) : null;
        if (valueOf != null) {
            uy0Var.f(x2(), valueOf.floatValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        js1 u2 = u2();
        if (u2 == null) {
            return;
        }
        this.z0 = u2;
        Guideline guideline = (Guideline) view.findViewById(R.id.guideline);
        View findViewById = view.findViewById(R.id.drag_indicator);
        k61.b(guideline);
        jn0 jn0Var = new jn0(guideline, view, false);
        this.A0 = jn0Var;
        jn0Var.k(0.1f);
        jn0 jn0Var2 = this.A0;
        if (jn0Var2 != null) {
            jn0Var2.j(0.9f);
        }
        findViewById.setOnTouchListener(this.A0);
        k83 k83Var = new k83(t2(), v2());
        View findViewById2 = view.findViewById(R.id.menu_list);
        k61.d(findViewById2, "findViewById(...)");
        jg2 w2 = w2();
        Context R1 = R1();
        k61.d(R1, "requireContext(...)");
        this.B0 = new xy2((ListView) findViewById2, w2, R1, y2(), k83Var);
        Publisher.subscribe(12000, this.C0);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        k61.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        z2(s0(), new uy0().a(x2()));
    }

    protected final is1 q2() {
        return this.B0;
    }

    public abstract ir1 r2();

    protected final jn0 s2() {
        return this.A0;
    }

    public final e2 t2() {
        e2 e2Var = this.x0;
        if (e2Var != null) {
            return e2Var;
        }
        k61.r("mql5Chat");
        return null;
    }

    public js1 u2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        if (g0 == null || g02 == null) {
            return null;
        }
        i53 i53Var = new i53(g0, g02, r2());
        i53.c(i53Var, null, null, 3, null);
        return i53Var;
    }

    public final NotificationsBase v2() {
        NotificationsBase notificationsBase = this.w0;
        if (notificationsBase != null) {
            return notificationsBase;
        }
        k61.r("notificationsBase");
        return null;
    }

    public final jg2 w2() {
        jg2 jg2Var = this.u0;
        if (jg2Var != null) {
            return jg2Var;
        }
        k61.r("router");
        return null;
    }

    protected abstract UUID x2();

    public final h93 y2() {
        h93 h93Var = this.y0;
        if (h93Var != null) {
            return h93Var;
        }
        k61.r("urlManager");
        return null;
    }

    protected void B2(int i) {
    }
}
