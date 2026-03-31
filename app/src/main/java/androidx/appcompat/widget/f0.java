package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.j;
import defpackage.a7;
import defpackage.ab3;
import defpackage.c2;
import defpackage.dc3;
import defpackage.fa2;
import defpackage.fc2;
import defpackage.gc3;
import defpackage.ib2;
import defpackage.n92;
import defpackage.na2;
import defpackage.oc0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f0 implements oc0 {
    Toolbar a;
    private int b;
    private View c;
    private View d;
    private Drawable e;
    private Drawable f;
    private Drawable g;
    private boolean h;
    CharSequence i;
    private CharSequence j;
    private CharSequence k;
    Window.Callback l;
    boolean m;
    private ActionMenuPresenter n;
    private int o;
    private int p;
    private Drawable q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        final c2 m;

        a() {
            this.m = new c2(f0.this.a.getContext(), 0, R.id.home, 0, 0, f0.this.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f0 f0Var = f0.this;
            Window.Callback callback = f0Var.l;
            if (callback == null || !f0Var.m) {
                return;
            }
            callback.onMenuItemSelected(0, this.m);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends gc3 {
        private boolean a = false;
        final /* synthetic */ int b;

        b(int i) {
            this.b = i;
        }

        @Override // defpackage.gc3, defpackage.fc3
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.fc3
        public void b(View view) {
            if (this.a) {
                return;
            }
            f0.this.a.setVisibility(this.b);
        }

        @Override // defpackage.gc3, defpackage.fc3
        public void c(View view) {
            f0.this.a.setVisibility(0);
        }
    }

    public f0(Toolbar toolbar, boolean z) {
        this(toolbar, z, ib2.a, fa2.n);
    }

    private void C(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.h) {
                ab3.l0(this.a.getRootView(), charSequence);
            }
        }
    }

    private void D() {
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.a.setNavigationContentDescription(this.p);
            } else {
                this.a.setNavigationContentDescription(this.k);
            }
        }
    }

    private void E() {
        if ((this.b & 4) == 0) {
            this.a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.a;
        Drawable drawable = this.g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void F() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f;
            if (drawable == null) {
                drawable = this.e;
            }
        } else {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    private int t() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.a.getNavigationIcon();
        return 15;
    }

    public void A(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    public void B(CharSequence charSequence) {
        this.h = true;
        C(charSequence);
    }

    @Override // defpackage.oc0
    public void a(Menu menu, j.a aVar) {
        if (this.n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.n = actionMenuPresenter;
            actionMenuPresenter.s(na2.g);
        }
        this.n.g(aVar);
        this.a.M((androidx.appcompat.view.menu.e) menu, this.n);
    }

    @Override // defpackage.oc0
    public boolean b() {
        return this.a.D();
    }

    @Override // defpackage.oc0
    public void c() {
        this.m = true;
    }

    @Override // defpackage.oc0
    public void collapseActionView() {
        this.a.e();
    }

    @Override // defpackage.oc0
    public boolean d() {
        return this.a.d();
    }

    @Override // defpackage.oc0
    public boolean e() {
        return this.a.C();
    }

    @Override // defpackage.oc0
    public boolean f() {
        return this.a.x();
    }

    @Override // defpackage.oc0
    public boolean g() {
        return this.a.R();
    }

    @Override // defpackage.oc0
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.oc0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.oc0
    public void h() {
        this.a.g();
    }

    @Override // defpackage.oc0
    public void i(y yVar) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = yVar;
    }

    @Override // defpackage.oc0
    public boolean j() {
        return this.a.w();
    }

    @Override // defpackage.oc0
    public void k(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    D();
                }
                E();
            }
            if ((i2 & 3) != 0) {
                F();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.setTitle(this.i);
                    this.a.setSubtitle(this.j);
                } else {
                    this.a.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.a.addView(view);
            } else {
                this.a.removeView(view);
            }
        }
    }

    @Override // defpackage.oc0
    public void l(int i) {
        w(i != 0 ? a7.b(getContext(), i) : null);
    }

    @Override // defpackage.oc0
    public int m() {
        return this.o;
    }

    @Override // defpackage.oc0
    public dc3 n(int i, long j) {
        return ab3.e(this.a).b(i == 0 ? 1.0f : 0.0f).e(j).g(new b(i));
    }

    @Override // defpackage.oc0
    public int p() {
        return this.b;
    }

    @Override // defpackage.oc0
    public void q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.oc0
    public void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.oc0
    public void s(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override // defpackage.oc0
    public void setIcon(int i) {
        setIcon(i != 0 ? a7.b(getContext(), i) : null);
    }

    @Override // defpackage.oc0
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.oc0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // defpackage.oc0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        C(charSequence);
    }

    public void u(View view) {
        View view2 = this.d;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.d = view;
        if (view == null || (this.b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    public void v(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            x(this.p);
        }
    }

    public void w(Drawable drawable) {
        this.f = drawable;
        F();
    }

    public void x(int i) {
        y(i == 0 ? null : getContext().getString(i));
    }

    public void y(CharSequence charSequence) {
        this.k = charSequence;
        D();
    }

    public void z(Drawable drawable) {
        this.g = drawable;
        E();
    }

    public f0(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        e0 v = e0.v(toolbar.getContext(), null, fc2.a, n92.c, 0);
        this.q = v.g(fc2.l);
        if (z) {
            CharSequence p = v.p(fc2.r);
            if (!TextUtils.isEmpty(p)) {
                B(p);
            }
            CharSequence p2 = v.p(fc2.p);
            if (!TextUtils.isEmpty(p2)) {
                A(p2);
            }
            Drawable g = v.g(fc2.n);
            if (g != null) {
                w(g);
            }
            Drawable g2 = v.g(fc2.m);
            if (g2 != null) {
                setIcon(g2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                z(drawable);
            }
            k(v.k(fc2.h, 0));
            int n = v.n(fc2.g, 0);
            if (n != 0) {
                u(LayoutInflater.from(this.a.getContext()).inflate(n, (ViewGroup) this.a, false));
                k(this.b | 16);
            }
            int m = v.m(fc2.j, 0);
            if (m > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = m;
                this.a.setLayoutParams(layoutParams);
            }
            int e = v.e(fc2.f, -1);
            int e2 = v.e(fc2.e, -1);
            if (e >= 0 || e2 >= 0) {
                this.a.L(Math.max(e, 0), Math.max(e2, 0));
            }
            int n2 = v.n(fc2.s, 0);
            if (n2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.O(toolbar2.getContext(), n2);
            }
            int n3 = v.n(fc2.q, 0);
            if (n3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.N(toolbar3.getContext(), n3);
            }
            int n4 = v.n(fc2.o, 0);
            if (n4 != 0) {
                this.a.setPopupTheme(n4);
            }
        } else {
            this.b = t();
        }
        v.x();
        v(i);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    @Override // defpackage.oc0
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        F();
    }

    @Override // defpackage.oc0
    public void o(boolean z) {
    }
}
