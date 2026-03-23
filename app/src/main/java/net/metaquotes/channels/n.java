package net.metaquotes.channels;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ax0;
import defpackage.be1;
import defpackage.c12;
import defpackage.ce1;
import defpackage.cl;
import defpackage.dx0;
import defpackage.fb;
import defpackage.gm1;
import defpackage.h70;
import defpackage.mm;
import defpackage.qr1;
import defpackage.t92;
import defpackage.tv1;
import net.metaquotes.channels.l2;
import net.metaquotes.channels.n;
import net.metaquotes.channels.r;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n extends h1 {
    gm1 A0;
    ax0 B0;
    private final int C0;
    private Toolbar D0;
    private l2 E0;
    private View.OnCreateContextMenuListener F0;
    private r.c G0;
    private final ce1 H0;
    private final boolean u0;
    private String v0;
    private String w0;
    tv1 x0;
    t92 y0;
    d2 z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnCreateContextMenuListener {
        a() {
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            n.this.y2(contextMenu, view, contextMenuInfo);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements r.c {
        b() {
        }

        @Override // net.metaquotes.channels.r.c
        public boolean a(MenuItem menuItem) {
            return n.this.N0(menuItem);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ce1 {
        c() {
        }

        @Override // defpackage.ce1
        public boolean a(MenuItem menuItem) {
            return n.this.c1(menuItem);
        }

        @Override // defpackage.ce1
        public /* synthetic */ void b(Menu menu) {
            be1.a(this, menu);
        }

        @Override // defpackage.ce1
        public void c(Menu menu, MenuInflater menuInflater) {
            n.this.D2(menu, menuInflater);
        }

        @Override // defpackage.ce1
        public /* synthetic */ void d(Menu menu) {
            be1.b(this, menu);
        }
    }

    public n() {
        this.F0 = new a();
        this.G0 = new b();
        this.H0 = new c();
        this.u0 = false;
        this.C0 = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean B2() {
        this.A0.c(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E2, reason: merged with bridge method [inline-methods] */
    public void C2(ChatDialog chatDialog) {
        this.A0.d(this.y0.a() ? c12.w0 : c12.v0, c12.d0, new cl(chatDialog.id).a());
    }

    private qr1 r2(int i) {
        KeyEvent.Callback findViewById = Q1().findViewById(c12.P0);
        if ((findViewById instanceof qr1) && i == c12.v0) {
            return (qr1) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y2(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu == null || contextMenuInfo == null) {
            return;
        }
        h70 h70Var = new h70(H(), contextMenu);
        onCreateContextMenu(h70Var, view, contextMenuInfo);
        r rVar = new r(N(), this.y0);
        rVar.k(h70Var);
        rVar.l(this.G0);
        if (h70Var.hasVisibleItems() && this.x0.c(rVar)) {
            contextMenu.clear();
        }
    }

    protected boolean A2() {
        FragmentActivity H = H();
        if (H != null && y0()) {
            R0(new PopupMenu(H(), null).getMenu(), H.getMenuInflater());
        }
        return H != null;
    }

    protected final void F2(String str) {
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.s(str, this.u0 ? 17 : 13);
        }
        this.w0 = str;
        String str2 = this.v0;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        H2(this.v0);
    }

    protected void G2(int i) {
        H2(o0(i));
    }

    protected final void H2(String str) {
        if (this.D0 != null) {
            if (!this.u0 || TextUtils.isEmpty(this.w0)) {
                this.D0.t(str, 17);
            } else {
                this.D0.t(str, 13);
            }
        }
        this.v0 = str;
    }

    public void I2(Integer num) {
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.setTitleDrawable(num);
        }
    }

    public void J2(final ChatDialog chatDialog, boolean z) {
        Toolbar toolbar = this.D0;
        if (toolbar == null) {
            return;
        }
        if (!z || chatDialog == null) {
            toolbar.j();
            return;
        }
        fb a2 = mm.a(toolbar.getContext(), this.z0, chatDialog);
        a2.b();
        this.D0.r(a2, new dx0() { // from class: ic
            @Override // defpackage.dx0
            public final void a() {
                n.this.C2(chatDialog);
            }
        });
    }

    protected void K2(int i) {
        L2(o0(i));
    }

    protected void L2(String str) {
        try {
            Toast.makeText(H(), str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void M2(View view) {
        view.setVisibility(0);
    }

    protected void N2(View view, boolean z) {
        if (z) {
            M2(view);
        } else {
            u2(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        Z1(true);
        super.O0(bundle);
    }

    protected void O2(View... viewArr) {
        for (View view : viewArr) {
            M2(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        D2(menu, menuInflater);
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.p(menu, menuInflater);
        }
        menu.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        l2 l2Var = this.E0;
        if (l2Var != null) {
            l2Var.e();
        }
        this.E0 = null;
        this.D0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        H2(null);
        F2(null);
        FragmentActivity H = H();
        if (H != null) {
            if (!this.y0.a()) {
                H.setRequestedOrientation(this.C0);
            }
            this.w0 = null;
        }
        A2();
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        ViewStub viewStub;
        super.n1(view, bundle);
        if (!this.B0.d() && (viewStub = (ViewStub) view.findViewById(c12.q4)) != null) {
            viewStub.inflate();
        }
        Toolbar toolbar = (Toolbar) view.findViewById(c12.o4);
        this.D0 = toolbar;
        if (toolbar != null) {
            toolbar.setPopupManager(this.x0);
            this.D0.setMenuProvider(this.H0);
            this.D0.setScreenManager(this.y0);
            Fragment b0 = b0();
            if (b0 instanceof NavHostFragment) {
                l2 l2Var = new l2(this.D0, b0.W(), NavHostFragment.o2(this), r2(b0.W()));
                this.E0 = l2Var;
                l2Var.g(new l2.a() { // from class: hc
                    @Override // net.metaquotes.channels.l2.a
                    public final boolean a() {
                        boolean B2;
                        B2 = n.this.B2();
                        return B2;
                    }
                });
            }
        }
    }

    protected View s2(int i) {
        return S1().findViewById(i);
    }

    public Toolbar t2() {
        return this.D0;
    }

    protected void u2(View view) {
        view.setVisibility(8);
    }

    protected void v2(View view, boolean z) {
        if (z) {
            u2(view);
        } else {
            M2(view);
        }
    }

    protected void w2(View... viewArr) {
        for (View view : viewArr) {
            u2(view);
        }
    }

    protected void x2() {
        H();
    }

    protected void z2(boolean z) {
        l2 l2Var = this.E0;
        if (l2Var != null) {
            l2Var.c(z);
        }
    }

    public n(int i) {
        this.F0 = new a();
        this.G0 = new b();
        this.H0 = new c();
        this.C0 = i;
        this.u0 = false;
    }

    public void D2(Menu menu, MenuInflater menuInflater) {
    }
}
