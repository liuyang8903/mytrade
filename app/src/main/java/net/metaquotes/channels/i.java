package net.metaquotes.channels;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.e42;
import defpackage.ma2;
import defpackage.pk2;
import defpackage.qz1;
import defpackage.rj1;
import defpackage.s61;
import defpackage.sj1;
import defpackage.ss1;
import net.metaquotes.channels.i;
import net.metaquotes.channels.l2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i extends g1 {
    pk2 K0;
    e42 L0;
    ss1 M0;
    private Toolbar N0;
    private l2 O0;
    private final sj1 P0 = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements sj1 {
        a() {
        }

        @Override // defpackage.sj1
        public boolean a(MenuItem menuItem) {
            return i.this.c1(menuItem);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void b(Menu menu) {
            rj1.a(this, menu);
        }

        @Override // defpackage.sj1
        public void c(Menu menu, MenuInflater menuInflater) {
            i.this.I2(menu, menuInflater);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void d(Menu menu) {
            rj1.b(this, menu);
        }
    }

    private qz1 G2(int i) {
        KeyEvent.Callback findViewById = Q1().findViewById(ma2.K0);
        if ((findViewById instanceof qz1) && i == ma2.s0) {
            return (qz1) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H2() {
        this.M0.c(this);
        return true;
    }

    protected final void J2(int i) {
        N2(this.N0, o0(i));
    }

    protected final void K2(String str) {
        N2(this.N0, str);
    }

    protected void L2(int i) {
        M2(o0(i));
    }

    protected void M2(String str) {
        try {
            Toast.makeText(H(), str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void N2(Toolbar toolbar, String str) {
        if (toolbar != null) {
            toolbar.t(str, 17);
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        Z1(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        I2(menu, menuInflater);
        Toolbar toolbar = this.N0;
        if (toolbar != null) {
            toolbar.p(menu, menuInflater);
        }
        menu.clear();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        l2 l2Var = this.O0;
        if (l2Var != null) {
            l2Var.e();
        }
        this.O0 = null;
        this.N0 = null;
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        new s61().a(H(), this);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(ma2.i4);
        this.N0 = toolbar;
        if (toolbar != null) {
            toolbar.setPopupManager(this.L0);
            this.N0.setMenuProvider(this.P0);
            Fragment b0 = b0();
            if (b0 instanceof NavHostFragment) {
                l2 l2Var = new l2(this.N0, b0.W(), NavHostFragment.o2(this), G2(b0.W()));
                this.O0 = l2Var;
                l2Var.g(new l2.a() { // from class: bc
                    @Override // net.metaquotes.channels.l2.a
                    public final boolean a() {
                        boolean H2;
                        H2 = i.this.H2();
                        return H2;
                    }
                });
            }
        }
    }

    public void I2(Menu menu, MenuInflater menuInflater) {
    }
}
