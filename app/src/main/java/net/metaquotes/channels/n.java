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
import defpackage.di0;
import defpackage.e42;
import defpackage.en;
import defpackage.jb;
import defpackage.m11;
import defpackage.m80;
import defpackage.ma2;
import defpackage.p11;
import defpackage.pk2;
import defpackage.qz1;
import defpackage.rj1;
import defpackage.sj1;
import defpackage.ss1;
import defpackage.ul;
import net.metaquotes.channels.l2;
import net.metaquotes.channels.n;
import net.metaquotes.channels.r;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class n extends i1 {
    ss1 A0;
    m11 B0;
    private final int C0;
    private Toolbar D0;
    private l2 E0;
    private View.OnCreateContextMenuListener F0;
    private r.c G0;
    private final sj1 H0;
    private final boolean u0;
    private String v0;
    private String w0;
    e42 x0;
    pk2 y0;
    e2 z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnCreateContextMenuListener {
        a() {
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            n.this.z2(contextMenu, view, contextMenuInfo);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements r.c {
        b() {
        }

        @Override // net.metaquotes.channels.r.c
        public boolean a(MenuItem menuItem) {
            return n.this.N0(menuItem);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements sj1 {
        c() {
        }

        @Override // defpackage.sj1
        public boolean a(MenuItem menuItem) {
            return n.this.c1(menuItem);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void b(Menu menu) {
            rj1.a(this, menu);
        }

        @Override // defpackage.sj1
        public void c(Menu menu, MenuInflater menuInflater) {
            n.this.E2(menu, menuInflater);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void d(Menu menu) {
            rj1.b(this, menu);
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
    public /* synthetic */ boolean C2() {
        this.A0.c(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F2, reason: merged with bridge method [inline-methods] */
    public void D2(ChatDialog chatDialog) {
        this.A0.d(this.y0.a() ? ma2.t0 : ma2.s0, ma2.a0, new ul(chatDialog.id).a());
    }

    private qz1 s2(int i) {
        KeyEvent.Callback findViewById = Q1().findViewById(ma2.K0);
        if ((findViewById instanceof qz1) && i == ma2.s0) {
            return (qz1) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z2(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu == null || contextMenuInfo == null) {
            return;
        }
        m80 m80Var = new m80(H(), contextMenu);
        onCreateContextMenu(m80Var, view, contextMenuInfo);
        r rVar = new r(N(), this.y0);
        rVar.k(m80Var);
        rVar.l(this.G0);
        if (m80Var.hasVisibleItems() && this.x0.d(rVar)) {
            contextMenu.clear();
        }
    }

    protected void A2(boolean z) {
        l2 l2Var = this.E0;
        if (l2Var != null) {
            l2Var.c(z);
        }
    }

    protected boolean B2() {
        FragmentActivity H = H();
        if (H != null && y0()) {
            R0(new PopupMenu(H(), null).getMenu(), H.getMenuInflater());
        }
        return H != null;
    }

    protected final void G2(String str) {
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.s(str, this.u0 ? 17 : 13);
        }
        this.w0 = str;
        String str2 = this.v0;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        I2(this.v0);
    }

    protected void H2(int i) {
        I2(o0(i));
    }

    protected final void I2(String str) {
        if (this.D0 != null) {
            if (!this.u0 || TextUtils.isEmpty(this.w0)) {
                this.D0.t(str, 17);
            } else {
                this.D0.t(str, 13);
            }
        }
        this.v0 = str;
    }

    public void J2(Integer num) {
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.setTitleDrawable(num);
        }
    }

    protected void K2() {
        if (H() instanceof di0) {
            ((di0) H()).t();
        }
    }

    public void L2(final ChatDialog chatDialog, boolean z) {
        Toolbar toolbar = this.D0;
        if (toolbar == null) {
            return;
        }
        if (!z || chatDialog == null) {
            toolbar.j();
            return;
        }
        jb a2 = en.a(toolbar.getContext(), this.z0, chatDialog);
        a2.b();
        this.D0.r(a2, new p11() { // from class: nc
            @Override // defpackage.p11
            public final void a() {
                n.this.D2(chatDialog);
            }
        });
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

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        Z1(true);
        super.O0(bundle);
    }

    protected void O2(View view) {
        view.setVisibility(0);
    }

    protected void P2(View view, boolean z) {
        if (z) {
            O2(view);
        } else {
            v2(view);
        }
    }

    protected void Q2(View... viewArr) {
        for (View view : viewArr) {
            O2(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        E2(menu, menuInflater);
        Toolbar toolbar = this.D0;
        if (toolbar != null) {
            toolbar.p(menu, menuInflater);
        }
        menu.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        this.x0.b();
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
        I2(null);
        G2(null);
        y2();
        FragmentActivity H = H();
        if (H != null) {
            if (!this.y0.a()) {
                H.setRequestedOrientation(this.C0);
            }
            this.w0 = null;
        }
        B2();
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        ViewStub viewStub;
        super.n1(view, bundle);
        if (!this.B0.d() && (viewStub = (ViewStub) view.findViewById(ma2.k4)) != null) {
            viewStub.inflate();
        }
        Toolbar toolbar = (Toolbar) view.findViewById(ma2.i4);
        this.D0 = toolbar;
        if (toolbar != null) {
            toolbar.setPopupManager(this.x0);
            this.D0.setMenuProvider(this.H0);
            this.D0.setScreenManager(this.y0);
            Fragment b0 = b0();
            if (b0 instanceof NavHostFragment) {
                l2 l2Var = new l2(this.D0, b0.W(), NavHostFragment.o2(this), s2(b0.W()));
                this.E0 = l2Var;
                l2Var.g(new l2.a() { // from class: mc
                    @Override // net.metaquotes.channels.l2.a
                    public final boolean a() {
                        boolean C2;
                        C2 = n.this.C2();
                        return C2;
                    }
                });
            }
        }
        if (r2()) {
            e1.j(view).c().a();
        }
    }

    protected boolean r2() {
        return !this.y0.a();
    }

    protected View t2(int i) {
        return S1().findViewById(i);
    }

    public Toolbar u2() {
        return this.D0;
    }

    protected void v2(View view) {
        view.setVisibility(8);
    }

    protected void w2(View view, boolean z) {
        if (z) {
            v2(view);
        } else {
            O2(view);
        }
    }

    protected void x2(View... viewArr) {
        for (View view : viewArr) {
            v2(view);
        }
    }

    protected void y2() {
        if (H() instanceof di0) {
            ((di0) H()).C();
        }
    }

    public n(int i) {
        this.F0 = new a();
        this.G0 = new b();
        this.H0 = new c();
        this.C0 = i;
        this.u0 = false;
    }

    public void E2(Menu menu, MenuInflater menuInflater) {
    }
}
