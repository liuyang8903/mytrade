package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.bf3;
import defpackage.x23;
import net.metaquotes.common.ui.BaseActivity;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.MainActivity;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class oc extends i01 {
    private static int E0 = -1;
    private static int F0 = -1;
    private x23 A0;
    d42 B0;
    private final x23.a C0;
    private final sj1 D0;
    private final boolean u0;
    private String v0;
    private String w0;
    private final int x0;
    protected jg2 y0;
    private Toolbar z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements sj1 {
        a() {
        }

        @Override // defpackage.sj1
        public boolean a(MenuItem menuItem) {
            return oc.this.c1(menuItem);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void b(Menu menu) {
            rj1.a(this, menu);
        }

        @Override // defpackage.sj1
        public void c(Menu menu, MenuInflater menuInflater) {
            oc.this.x2(menu, menuInflater);
        }

        @Override // defpackage.sj1
        public /* synthetic */ void d(Menu menu) {
            rj1.b(this, menu);
        }
    }

    public oc() {
        this.C0 = new x23.a() { // from class: lc
            @Override // x23.a
            public final boolean a() {
                boolean w2;
                w2 = oc.this.w2();
                return w2;
            }
        };
        this.D0 = new a();
        this.u0 = false;
        this.x0 = 1;
    }

    private BaseActivity q2() {
        FragmentActivity H = H();
        if (H instanceof BaseActivity) {
            return (BaseActivity) H;
        }
        return null;
    }

    private qz1 s2(int i) {
        KeyEvent.Callback findViewById = Q1().findViewById(R.id.drawer_layout);
        if ((findViewById instanceof qz1) && i == R.id.content) {
            return (qz1) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w2() {
        this.y0.c(this);
        return true;
    }

    private void y2(Activity activity, int i) {
        try {
            activity.setRequestedOrientation(i);
        } catch (IllegalStateException unused) {
        }
    }

    protected void A2(int i) {
        B2(o0(i));
    }

    protected final void B2(String str) {
        if (this.z0 != null) {
            if (!this.u0 || TextUtils.isEmpty(this.w0)) {
                this.z0.n(str, 17);
            } else {
                this.z0.n(str, 13);
            }
        }
        this.v0 = str;
    }

    protected void C2() {
        BaseActivity q2 = q2();
        if (q2 != null) {
            q2.u0();
        }
    }

    protected void D2() {
        BaseActivity q2 = q2();
        if (q2 != null) {
            q2.v0();
        }
    }

    protected void E2() {
        BaseActivity q2 = q2();
        if (q2 != null) {
            q2.w0();
        }
    }

    public void F2(PopupWindow popupWindow, View view) {
        G2(popupWindow, view, 0, 0);
    }

    public void G2(PopupWindow popupWindow, View view, int i, int i2) {
        BaseActivity q2 = q2();
        if (q2 == null) {
            return;
        }
        if (view == null) {
            view = s0();
        }
        if (view != null) {
            q2.y0(popupWindow, view, i, i2);
        }
    }

    protected void H2() {
        Window window = Q1().getWindow();
        if (window == null) {
            return;
        }
        window.clearFlags(Segment.SHARE_MINIMUM);
        new dg3(window, window.getDecorView()).e(bf3.p.e());
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        Z1(true);
        super.O0(bundle);
        if (E0 == -1 || F0 == -1) {
            E0 = (int) ml1.c(13.0f, i0());
            F0 = (int) ml1.c(17.0f, i0());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        x2(menu, menuInflater);
        Toolbar toolbar = this.z0;
        if (toolbar != null) {
            toolbar.k(menu, menuInflater);
        }
        menu.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        x23 x23Var = this.A0;
        if (x23Var != null) {
            x23Var.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        B2(null);
        z2(null);
        FragmentActivity H = H();
        if (H != null) {
            if (!ml1.j()) {
                y2(H, this.x0);
            }
            this.w0 = null;
        }
        v2();
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        this.z0 = toolbar;
        if (toolbar != null) {
            toolbar.setPopupManager(this.B0);
            this.z0.setMenuProvider(this.D0);
            Fragment b0 = b0();
            if (b0 instanceof NavHostFragment) {
                x23 x23Var = new x23(this.z0, b0.W(), NavHostFragment.o2(this), s2(b0.W()));
                this.A0 = x23Var;
                x23Var.i(this.C0);
            }
            if (p2()) {
                net.metaquotes.metatrader4.ui.a.l(view).c().a();
            }
        }
    }

    protected boolean p2() {
        return !ml1.j();
    }

    protected MainActivity r2() {
        FragmentActivity H = H();
        if (H instanceof MainActivity) {
            return (MainActivity) H;
        }
        return null;
    }

    public Toolbar t2() {
        return this.z0;
    }

    protected void u2() {
        Window window = Q1().getWindow();
        if (window == null) {
            return;
        }
        window.addFlags(Segment.SHARE_MINIMUM);
        new dg3(window, window.getDecorView()).a(bf3.p.e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean v2() {
        FragmentActivity H = H();
        if (H != null && y0()) {
            R0(new PopupMenu(H(), null).getMenu(), H.getMenuInflater());
        }
        return H != null;
    }

    protected final void z2(String str) {
        Toolbar toolbar = this.z0;
        if (toolbar != null) {
            toolbar.m(str, this.u0 ? 17 : 13);
        }
        this.w0 = str;
        String str2 = this.v0;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        B2(this.v0);
    }

    public oc(boolean z) {
        this.C0 = new x23.a() { // from class: lc
            @Override // x23.a
            public final boolean a() {
                boolean w2;
                w2 = oc.this.w2();
                return w2;
            }
        };
        this.D0 = new a();
        this.u0 = z;
        this.x0 = 1;
    }

    public oc(int i) {
        this.C0 = new x23.a() { // from class: lc
            @Override // x23.a
            public final boolean a() {
                boolean w2;
                w2 = oc.this.w2();
                return w2;
            }
        };
        this.D0 = new a();
        this.x0 = i;
        this.u0 = false;
    }

    public oc(int i, boolean z) {
        this.C0 = new x23.a() { // from class: lc
            @Override // x23.a
            public final boolean a() {
                boolean w2;
                w2 = oc.this.w2();
                return w2;
            }
        };
        this.D0 = new a();
        this.x0 = i;
        this.u0 = z;
    }

    public void x2(Menu menu, MenuInflater menuInflater) {
    }
}
