package net.metaquotes.metatrader4.ui.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ab3;
import defpackage.ar1;
import defpackage.bf3;
import defpackage.by1;
import defpackage.ge3;
import defpackage.hr1;
import defpackage.jg2;
import defpackage.m71;
import defpackage.qp1;
import defpackage.qr1;
import defpackage.sa0;
import defpackage.xe0;
import defpackage.yf1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.dialogs.JetpackDialog;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class JetpackDialog extends a {
    jg2 K0;

    public static /* synthetic */ bf3 F2(View view, bf3 bf3Var) {
        view.setPadding(0, 0, 0, bf3Var.f(bf3.p.b()).d);
        return bf3Var;
    }

    private hr1 H2(qr1 qr1Var, Integer num) {
        return num.intValue() == R.navigation.mt4 ? yf1.a.a(qr1Var) : qr1Var.b(num.intValue());
    }

    private Integer I2(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("NAV_START_DESTINATION")) {
            return null;
        }
        return Integer.valueOf(bundle.getInt("NAV_START_DESTINATION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(qp1 qp1Var, ar1 ar1Var, Bundle bundle) {
        x2(new m71(bundle).f());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_jetpack, viewGroup, false);
        ab3.t0(inflate, new by1() { // from class: l71
            @Override // defpackage.by1
            public final bf3 a(View view, bf3 bf3Var) {
                return JetpackDialog.F2(view, bf3Var);
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        super.T0();
        this.K0.j();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        xe0.j(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        m71 m71Var = new m71(L());
        new sa0().a(q2(), (m71Var.d() != null ? m71Var.d().intValue() : 80) / 100.0d, m71Var.a() != null ? m71Var.a().doubleValue() : 0.8d);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        Bundle Y = NavHostFragment.o2(this).Y();
        if (Y != null) {
            bundle.putBundle("state", Y);
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        Window window;
        super.l1();
        Dialog q2 = q2();
        if (q2 == null || (window = q2.getWindow()) == null) {
            return;
        }
        ge3.a(window);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        m71 m71Var = new m71(L());
        x2(m71Var.f());
        xe0.j(m71Var.e());
        NavHostFragment navHostFragment = (NavHostFragment) M().g0(R.id.nav_host);
        if (navHostFragment != null) {
            qp1 q2 = navHostFragment.q2();
            q2.i(new qp1.c() { // from class: k71
                @Override // qp1.c
                public final void a(qp1 qp1Var, ar1 ar1Var, Bundle bundle2) {
                    JetpackDialog.this.J2(qp1Var, ar1Var, bundle2);
                }
            });
            hr1 H2 = H2(q2.z(), m71Var.c());
            if (H2 != null) {
                Integer I2 = I2(L());
                if (I2 != null) {
                    H2.W(I2.intValue());
                }
                q2.c0(H2, L());
            }
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void o1(Bundle bundle) {
        Bundle bundle2;
        super.o1(bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("state")) == null) {
            return;
        }
        NavHostFragment.o2(this).X(bundle2);
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        s2.requestWindowFeature(1);
        return s2;
    }
}
