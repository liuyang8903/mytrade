package net.metaquotes.metatrader4.ui.dialogs;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.e62;
import defpackage.f90;
import defpackage.ij1;
import defpackage.il1;
import defpackage.q21;
import defpackage.sk1;
import defpackage.wa1;
import defpackage.xc0;
import defpackage.zk1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.dialogs.JetpackDialog;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class JetpackDialog extends a {
    e62 K0;

    private zk1 H2(il1 il1Var, Integer num) {
        return num.intValue() == R.navigation.mt4 ? wa1.a.a(il1Var) : il1Var.b(num.intValue());
    }

    private Integer I2(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("NAV_START_DESTINATION")) {
            return null;
        }
        return Integer.valueOf(bundle.getInt("NAV_START_DESTINATION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(ij1 ij1Var, sk1 sk1Var, Bundle bundle) {
        x2(new q21(bundle).f());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_jetpack, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        super.T0();
        this.K0.j();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        xc0.h(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        q21 q21Var = new q21(L());
        new f90().a(q2(), (q21Var.d() != null ? q21Var.d().intValue() : 80) / 100.0d, q21Var.a() != null ? q21Var.a().doubleValue() : 0.8d);
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        Bundle Y = NavHostFragment.o2(this).Y();
        if (Y != null) {
            bundle.putBundle("state", Y);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        q21 q21Var = new q21(L());
        x2(q21Var.f());
        xc0.h(q21Var.e());
        NavHostFragment navHostFragment = (NavHostFragment) M().g0(R.id.nav_host);
        if (navHostFragment != null) {
            ij1 q2 = navHostFragment.q2();
            q2.i(new ij1.c() { // from class: p21
                @Override // ij1.c
                public final void a(ij1 ij1Var, sk1 sk1Var, Bundle bundle2) {
                    JetpackDialog.this.J2(ij1Var, sk1Var, bundle2);
                }
            });
            zk1 H2 = H2(q2.z(), q21Var.c());
            if (H2 != null) {
                Integer I2 = I2(L());
                if (I2 != null) {
                    H2.V(I2.intValue());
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
        Window window = s2.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(i0().getColor(R.color.background_dialog)));
        }
        return s2;
    }
}
