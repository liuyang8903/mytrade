package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import defpackage.ak2;
import defpackage.d02;
import defpackage.d12;
import defpackage.g03;
import defpackage.i2;
import defpackage.ix2;
import defpackage.m2;
import defpackage.my2;
import defpackage.ny2;
import defpackage.oy2;
import defpackage.py2;
import defpackage.qa0;
import defpackage.qy2;
import defpackage.v22;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class j extends ActionBar implements ActionBarOverlayLayout.d {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();
    Context a;
    private Context b;
    private Activity c;
    ActionBarOverlayLayout d;
    ActionBarContainer e;
    qa0 f;
    ActionBarContextView g;
    View h;
    private boolean k;
    d l;
    m2 m;
    m2.a n;
    private boolean o;
    private boolean q;
    boolean t;
    boolean u;
    private boolean v;
    ny2 x;
    private boolean y;
    boolean z;
    private ArrayList i = new ArrayList();
    private int j = -1;
    private ArrayList p = new ArrayList();
    private int r = 0;
    boolean s = true;
    private boolean w = true;
    final oy2 A = new a();
    final oy2 B = new b();
    final qy2 C = new c();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends py2 {
        a() {
        }

        @Override // defpackage.oy2
        public void b(View view) {
            View view2;
            j jVar = j.this;
            if (jVar.s && (view2 = jVar.h) != null) {
                view2.setTranslationY(0.0f);
                j.this.e.setTranslationY(0.0f);
            }
            j.this.e.setVisibility(8);
            j.this.e.setTransitioning(false);
            j jVar2 = j.this;
            jVar2.x = null;
            jVar2.w();
            ActionBarOverlayLayout actionBarOverlayLayout = j.this.d;
            if (actionBarOverlayLayout != null) {
                ix2.n0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends py2 {
        b() {
        }

        @Override // defpackage.oy2
        public void b(View view) {
            j jVar = j.this;
            jVar.x = null;
            jVar.e.requestLayout();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements qy2 {
        c() {
        }

        @Override // defpackage.qy2
        public void a(View view) {
            ((View) j.this.e.getParent()).invalidate();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class d extends m2 implements e.a {
        private final Context o;
        private final androidx.appcompat.view.menu.e p;
        private m2.a q;
        private WeakReference r;

        public d(Context context, m2.a aVar) {
            this.o = context;
            this.q = aVar;
            androidx.appcompat.view.menu.e X = new androidx.appcompat.view.menu.e(context).X(1);
            this.p = X;
            X.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            m2.a aVar = this.q;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.q == null) {
                return;
            }
            k();
            j.this.g.l();
        }

        @Override // defpackage.m2
        public void c() {
            j jVar = j.this;
            if (jVar.l != this) {
                return;
            }
            if (j.v(jVar.t, jVar.u, false)) {
                this.q.b(this);
            } else {
                j jVar2 = j.this;
                jVar2.m = this;
                jVar2.n = this.q;
            }
            this.q = null;
            j.this.u(false);
            j.this.g.g();
            j jVar3 = j.this;
            jVar3.d.setHideOnContentScrollEnabled(jVar3.z);
            j.this.l = null;
        }

        @Override // defpackage.m2
        public View d() {
            WeakReference weakReference = this.r;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // defpackage.m2
        public Menu e() {
            return this.p;
        }

        @Override // defpackage.m2
        public MenuInflater f() {
            return new ak2(this.o);
        }

        @Override // defpackage.m2
        public CharSequence g() {
            return j.this.g.getSubtitle();
        }

        @Override // defpackage.m2
        public CharSequence i() {
            return j.this.g.getTitle();
        }

        @Override // defpackage.m2
        public void k() {
            if (j.this.l != this) {
                return;
            }
            this.p.i0();
            try {
                this.q.d(this, this.p);
            } finally {
                this.p.h0();
            }
        }

        @Override // defpackage.m2
        public boolean l() {
            return j.this.g.j();
        }

        @Override // defpackage.m2
        public void m(View view) {
            j.this.g.setCustomView(view);
            this.r = new WeakReference(view);
        }

        @Override // defpackage.m2
        public void n(int i) {
            o(j.this.a.getResources().getString(i));
        }

        @Override // defpackage.m2
        public void o(CharSequence charSequence) {
            j.this.g.setSubtitle(charSequence);
        }

        @Override // defpackage.m2
        public void q(int i) {
            r(j.this.a.getResources().getString(i));
        }

        @Override // defpackage.m2
        public void r(CharSequence charSequence) {
            j.this.g.setTitle(charSequence);
        }

        @Override // defpackage.m2
        public void s(boolean z) {
            super.s(z);
            j.this.g.setTitleOptional(z);
        }

        public boolean t() {
            this.p.i0();
            try {
                return this.q.c(this, this.p);
            } finally {
                this.p.h0();
            }
        }
    }

    public j(Activity activity, boolean z) {
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z) {
            return;
        }
        this.h = decorView.findViewById(R.id.content);
    }

    private void B() {
        if (this.v) {
            this.v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    private void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(d12.q);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = z(view.findViewById(d12.a));
        this.g = (ActionBarContextView) view.findViewById(d12.f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(d12.c);
        this.e = actionBarContainer;
        qa0 qa0Var = this.f;
        if (qa0Var == null || this.g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = qa0Var.e();
        boolean z = (this.f.q() & 4) != 0;
        if (z) {
            this.k = true;
        }
        i2 b2 = i2.b(this.a);
        I(b2.a() || z);
        G(b2.e());
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, v22.a, d02.c, 0);
        if (obtainStyledAttributes.getBoolean(v22.k, false)) {
            H(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(v22.i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void G(boolean z) {
        this.q = z;
        if (z) {
            this.e.setTabContainer(null);
            this.f.j(null);
        } else {
            this.f.j(null);
            this.e.setTabContainer(null);
        }
        boolean z2 = false;
        boolean z3 = A() == 2;
        this.f.t(!this.q && z3);
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (!this.q && z3) {
            z2 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z2);
    }

    private boolean J() {
        return this.e.isLaidOut();
    }

    private void K() {
        if (this.v) {
            return;
        }
        this.v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    private void L(boolean z) {
        if (v(this.t, this.u, this.v)) {
            if (this.w) {
                return;
            }
            this.w = true;
            y(z);
            return;
        }
        if (this.w) {
            this.w = false;
            x(z);
        }
    }

    static boolean v(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private qa0 z(View view) {
        if (view instanceof qa0) {
            return (qa0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    public int A() {
        return this.f.n();
    }

    public void D(boolean z) {
        E(z ? 4 : 0, 4);
    }

    public void E(int i, int i2) {
        int q = this.f.q();
        if ((i2 & 4) != 0) {
            this.k = true;
        }
        this.f.l((i & i2) | ((~i2) & q));
    }

    public void F(float f) {
        ix2.y0(this.e, f);
    }

    public void H(boolean z) {
        if (z && !this.d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.z = z;
        this.d.setHideOnContentScrollEnabled(z);
    }

    public void I(boolean z) {
        this.f.p(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.u) {
            this.u = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z) {
        this.s = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.u) {
            return;
        }
        this.u = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        ny2 ny2Var = this.x;
        if (ny2Var != null) {
            ny2Var.a();
            this.x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        qa0 qa0Var = this.f;
        if (qa0Var == null || !qa0Var.k()) {
            return false;
        }
        this.f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z) {
        if (z == this.o) {
            return;
        }
        this.o = z;
        if (this.p.size() <= 0) {
            return;
        }
        g03.a(this.p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f.q();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(d02.e, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(Configuration configuration) {
        G(i2.b(this.a).e());
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean n(int i, KeyEvent keyEvent) {
        Menu e;
        d dVar = this.l;
        if (dVar == null || (e = dVar.e()) == null) {
            return false;
        }
        e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return e.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i) {
        this.r = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q(boolean z) {
        if (this.k) {
            return;
        }
        D(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z) {
        ny2 ny2Var;
        this.y = z;
        if (z || (ny2Var = this.x) == null) {
            return;
        }
        ny2Var.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public m2 t(m2.a aVar) {
        d dVar = this.l;
        if (dVar != null) {
            dVar.c();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        d dVar2 = new d(this.g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.l = dVar2;
        dVar2.k();
        this.g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z) {
        my2 o;
        my2 f;
        if (z) {
            K();
        } else {
            B();
        }
        if (!J()) {
            if (z) {
                this.f.setVisibility(4);
                this.g.setVisibility(0);
                return;
            } else {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
                return;
            }
        }
        if (z) {
            f = this.f.o(4, 100L);
            o = this.g.f(0, 200L);
        } else {
            o = this.f.o(0, 200L);
            f = this.g.f(8, 100L);
        }
        ny2 ny2Var = new ny2();
        ny2Var.d(f, o);
        ny2Var.h();
    }

    void w() {
        m2.a aVar = this.n;
        if (aVar != null) {
            aVar.b(this.m);
            this.m = null;
            this.n = null;
        }
    }

    public void x(boolean z) {
        View view;
        ny2 ny2Var = this.x;
        if (ny2Var != null) {
            ny2Var.a();
        }
        if (this.r != 0 || (!this.y && !z)) {
            this.A.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        ny2 ny2Var2 = new ny2();
        float f = -this.e.getHeight();
        if (z) {
            this.e.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        my2 l = ix2.e(this.e).l(f);
        l.j(this.C);
        ny2Var2.c(l);
        if (this.s && (view = this.h) != null) {
            ny2Var2.c(ix2.e(view).l(f));
        }
        ny2Var2.f(D);
        ny2Var2.e(250L);
        ny2Var2.g(this.A);
        this.x = ny2Var2;
        ny2Var2.h();
    }

    public void y(boolean z) {
        View view;
        View view2;
        ny2 ny2Var = this.x;
        if (ny2Var != null) {
            ny2Var.a();
        }
        this.e.setVisibility(0);
        if (this.r == 0 && (this.y || z)) {
            this.e.setTranslationY(0.0f);
            float f = -this.e.getHeight();
            if (z) {
                this.e.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.e.setTranslationY(f);
            ny2 ny2Var2 = new ny2();
            my2 l = ix2.e(this.e).l(0.0f);
            l.j(this.C);
            ny2Var2.c(l);
            if (this.s && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                ny2Var2.c(ix2.e(this.h).l(0.0f));
            }
            ny2Var2.f(E);
            ny2Var2.e(250L);
            ny2Var2.g(this.B);
            this.x = ny2Var2;
            ny2Var2.h();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if (this.s && (view = this.h) != null) {
                view.setTranslationY(0.0f);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            ix2.n0(actionBarOverlayLayout);
        }
    }

    public j(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
