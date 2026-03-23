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
import defpackage.d02;
import defpackage.d12;
import defpackage.ix2;
import defpackage.j2;
import defpackage.my2;
import defpackage.py2;
import defpackage.qa0;
import defpackage.v02;
import defpackage.v22;
import defpackage.y12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f0 implements qa0 {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnClickListener {
        final j2 m;

        a() {
            this.m = new j2(f0.this.a.getContext(), 0, R.id.home, 0, 0, f0.this.i);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends py2 {
        private boolean a = false;
        final /* synthetic */ int b;

        b(int i) {
            this.b = i;
        }

        @Override // defpackage.py2, defpackage.oy2
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.oy2
        public void b(View view) {
            if (this.a) {
                return;
            }
            f0.this.a.setVisibility(this.b);
        }

        @Override // defpackage.py2, defpackage.oy2
        public void c(View view) {
            f0.this.a.setVisibility(0);
        }
    }

    public f0(Toolbar toolbar, boolean z) {
        this(toolbar, z, y12.a, v02.n);
    }

    private void D(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.h) {
                ix2.t0(this.a.getRootView(), charSequence);
            }
        }
    }

    private void E() {
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.a.setNavigationContentDescription(this.p);
            } else {
                this.a.setNavigationContentDescription(this.k);
            }
        }
    }

    private void F() {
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

    private void G() {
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

    private int u() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.h = true;
        D(charSequence);
    }

    @Override // defpackage.qa0
    public void a(Menu menu, j.a aVar) {
        if (this.n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.n = actionMenuPresenter;
            actionMenuPresenter.s(d12.g);
        }
        this.n.g(aVar);
        this.a.M((androidx.appcompat.view.menu.e) menu, this.n);
    }

    @Override // defpackage.qa0
    public boolean b() {
        return this.a.D();
    }

    @Override // defpackage.qa0
    public void c() {
        this.m = true;
    }

    @Override // defpackage.qa0
    public void collapseActionView() {
        this.a.e();
    }

    @Override // defpackage.qa0
    public boolean d() {
        return this.a.d();
    }

    @Override // defpackage.qa0
    public Context e() {
        return this.a.getContext();
    }

    @Override // defpackage.qa0
    public boolean f() {
        return this.a.C();
    }

    @Override // defpackage.qa0
    public boolean g() {
        return this.a.y();
    }

    @Override // defpackage.qa0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.qa0
    public boolean h() {
        return this.a.R();
    }

    @Override // defpackage.qa0
    public void i() {
        this.a.g();
    }

    @Override // defpackage.qa0
    public void j(y yVar) {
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

    @Override // defpackage.qa0
    public boolean k() {
        return this.a.w();
    }

    @Override // defpackage.qa0
    public void l(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    E();
                }
                F();
            }
            if ((i2 & 3) != 0) {
                G();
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

    @Override // defpackage.qa0
    public void m(int i) {
        x(i != 0 ? a7.b(e(), i) : null);
    }

    @Override // defpackage.qa0
    public int n() {
        return this.o;
    }

    @Override // defpackage.qa0
    public my2 o(int i, long j) {
        return ix2.e(this.a).b(i == 0 ? 1.0f : 0.0f).e(j).g(new b(i));
    }

    @Override // defpackage.qa0
    public int q() {
        return this.b;
    }

    @Override // defpackage.qa0
    public void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.qa0
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.qa0
    public void setIcon(int i) {
        setIcon(i != 0 ? a7.b(e(), i) : null);
    }

    @Override // defpackage.qa0
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.qa0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // defpackage.qa0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        D(charSequence);
    }

    @Override // defpackage.qa0
    public void t(boolean z) {
        this.a.setCollapsible(z);
    }

    public void v(View view) {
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

    public void w(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            y(this.p);
        }
    }

    public void x(Drawable drawable) {
        this.f = drawable;
        G();
    }

    public void y(int i) {
        z(i == 0 ? null : e().getString(i));
    }

    public void z(CharSequence charSequence) {
        this.k = charSequence;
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
        e0 v = e0.v(toolbar.getContext(), null, v22.a, d02.c, 0);
        this.q = v.g(v22.l);
        if (z) {
            CharSequence p = v.p(v22.r);
            if (!TextUtils.isEmpty(p)) {
                C(p);
            }
            CharSequence p2 = v.p(v22.p);
            if (!TextUtils.isEmpty(p2)) {
                B(p2);
            }
            Drawable g = v.g(v22.n);
            if (g != null) {
                x(g);
            }
            Drawable g2 = v.g(v22.m);
            if (g2 != null) {
                setIcon(g2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                A(drawable);
            }
            l(v.k(v22.h, 0));
            int n = v.n(v22.g, 0);
            if (n != 0) {
                v(LayoutInflater.from(this.a.getContext()).inflate(n, (ViewGroup) this.a, false));
                l(this.b | 16);
            }
            int m = v.m(v22.j, 0);
            if (m > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = m;
                this.a.setLayoutParams(layoutParams);
            }
            int e = v.e(v22.f, -1);
            int e2 = v.e(v22.e, -1);
            if (e >= 0 || e2 >= 0) {
                this.a.L(Math.max(e, 0), Math.max(e2, 0));
            }
            int n2 = v.n(v22.s, 0);
            if (n2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.O(toolbar2.getContext(), n2);
            }
            int n3 = v.n(v22.q, 0);
            if (n3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.N(toolbar3.getContext(), n3);
            }
            int n4 = v.n(v22.o, 0);
            if (n4 != 0) {
                this.a.setPopupTheme(n4);
            }
        } else {
            this.b = u();
        }
        v.x();
        w(i);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    @Override // defpackage.qa0
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        G();
    }

    @Override // defpackage.qa0
    public void p(boolean z) {
    }
}
