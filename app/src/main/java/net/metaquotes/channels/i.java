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
import defpackage.be1;
import defpackage.c12;
import defpackage.c21;
import defpackage.ce1;
import defpackage.gm1;
import defpackage.qr1;
import defpackage.t92;
import defpackage.tv1;
import net.metaquotes.channels.i;
import net.metaquotes.channels.l2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class i extends f1 {
    t92 K0;
    tv1 L0;
    gm1 M0;
    private Toolbar N0;
    private l2 O0;
    private final ce1 P0 = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ce1 {
        a() {
        }

        @Override // defpackage.ce1
        public boolean a(MenuItem menuItem) {
            return i.this.c1(menuItem);
        }

        @Override // defpackage.ce1
        public /* synthetic */ void b(Menu menu) {
            be1.a(this, menu);
        }

        @Override // defpackage.ce1
        public void c(Menu menu, MenuInflater menuInflater) {
            i.this.J2(menu, menuInflater);
        }

        @Override // defpackage.ce1
        public /* synthetic */ void d(Menu menu) {
            be1.b(this, menu);
        }
    }

    private qr1 H2(int i) {
        KeyEvent.Callback findViewById = Q1().findViewById(c12.P0);
        if ((findViewById instanceof qr1) && i == c12.v0) {
            return (qr1) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I2() {
        this.M0.c(this);
        return true;
    }

    protected final void K2(int i) {
        O2(this.N0, o0(i));
    }

    protected final void L2(String str) {
        O2(this.N0, str);
    }

    protected void M2(int i) {
        N2(o0(i));
    }

    protected void N2(String str) {
        try {
            Toast.makeText(H(), str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        Z1(true);
    }

    protected void O2(Toolbar toolbar, String str) {
        if (toolbar != null) {
            toolbar.t(str, 17);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        J2(menu, menuInflater);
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
        new c21().a(H(), this);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(c12.o4);
        this.N0 = toolbar;
        if (toolbar != null) {
            toolbar.setPopupManager(this.L0);
            this.N0.setMenuProvider(this.P0);
            Fragment b0 = b0();
            if (b0 instanceof NavHostFragment) {
                l2 l2Var = new l2(this.N0, b0.W(), NavHostFragment.o2(this), H2(b0.W()));
                this.O0 = l2Var;
                l2Var.g(new l2.a() { // from class: xb
                    @Override // net.metaquotes.channels.l2.a
                    public final boolean a() {
                        boolean I2;
                        I2 = i.this.I2();
                        return I2;
                    }
                });
            }
        }
    }

    public void J2(Menu menu, MenuInflater menuInflater) {
    }
}
