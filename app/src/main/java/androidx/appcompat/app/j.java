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
import defpackage.ab3;
import defpackage.b2;
import defpackage.dc3;
import defpackage.ec3;
import defpackage.f2;
import defpackage.fc2;
import defpackage.fc3;
import defpackage.gc3;
import defpackage.hc3;
import defpackage.he3;
import defpackage.n92;
import defpackage.na2;
import defpackage.oc0;
import defpackage.zv2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class j extends ActionBar implements ActionBarOverlayLayout.d {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();
    Context a;
    private Context b;
    private Activity c;
    ActionBarOverlayLayout d;
    ActionBarContainer e;
    oc0 f;
    ActionBarContextView g;
    View h;
    private boolean k;
    d l;
    f2 m;
    f2.a n;
    private boolean o;
    private boolean q;
    boolean t;
    boolean u;
    private boolean v;
    ec3 x;
    private boolean y;
    boolean z;
    private ArrayList i = new ArrayList();
    private int j = -1;
    private ArrayList p = new ArrayList();
    private int r = 0;
    boolean s = true;
    private boolean w = true;
    final fc3 A = new a();
    final fc3 B = new b();
    final hc3 C = new c();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends gc3 {
        a() {
        }

        @Override // defpackage.fc3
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
                ab3.g0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends gc3 {
        b() {
        }

        @Override // defpackage.fc3
        public void b(View view) {
            j jVar = j.this;
            jVar.x = null;
            jVar.e.requestLayout();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements hc3 {
        c() {
        }

        @Override // defpackage.hc3
        public void a(View view) {
            ((View) j.this.e.getParent()).invalidate();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class d extends f2 implements e.a {
        private final Context o;
        private final androidx.appcompat.view.menu.e p;
        private f2.a q;
        private WeakReference r;

        public d(Context context, f2.a aVar) {
            this.o = context;
            this.q = aVar;
            androidx.appcompat.view.menu.e X = new androidx.appcompat.view.menu.e(context).X(1);
            this.p = X;
            X.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            f2.a aVar = this.q;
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

        @Override // defpackage.f2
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

        @Override // defpackage.f2
        public View d() {
            WeakReference weakReference = this.r;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // defpackage.f2
        public Menu e() {
            return this.p;
        }

        @Override // defpackage.f2
        public MenuInflater f() {
            return new zv2(this.o);
        }

        @Override // defpackage.f2
        public CharSequence g() {
            return j.this.g.getSubtitle();
        }

        @Override // defpackage.f2
        public CharSequence i() {
            return j.this.g.getTitle();
        }

        @Override // defpackage.f2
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

        @Override // defpackage.f2
        public boolean l() {
            return j.this.g.j();
        }

        @Override // defpackage.f2
        public void m(View view) {
            j.this.g.setCustomView(view);
            this.r = new WeakReference(view);
        }

        @Override // defpackage.f2
        public void n(int i) {
            o(j.this.a.getResources().getString(i));
        }

        @Override // defpackage.f2
        public void o(CharSequence charSequence) {
            j.this.g.setSubtitle(charSequence);
        }

        @Override // defpackage.f2
        public void q(int i) {
            r(j.this.a.getResources().getString(i));
        }

        @Override // defpackage.f2
        public void r(CharSequence charSequence) {
            j.this.g.setTitle(charSequence);
        }

        @Override // defpackage.f2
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
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(na2.q);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = z(view.findViewById(na2.a));
        this.g = (ActionBarContextView) view.findViewById(na2.f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(na2.c);
        this.e = actionBarContainer;
        oc0 oc0Var = this.f;
        if (oc0Var == null || this.g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = oc0Var.getContext();
        boolean z = (this.f.p() & 4) != 0;
        if (z) {
            this.k = true;
        }
        b2 b2 = b2.b(this.a);
        I(b2.a() || z);
        G(b2.e());
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, fc2.a, n92.c, 0);
        if (obtainStyledAttributes.getBoolean(fc2.k, false)) {
            H(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(fc2.i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void G(boolean z) {
        this.q = z;
        if (z) {
            this.e.setTabContainer(null);
            this.f.i(null);
        } else {
            this.f.i(null);
            this.e.setTabContainer(null);
        }
        boolean z2 = false;
        boolean z3 = A() == 2;
        this.f.s(!this.q && z3);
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
    private oc0 z(View view) {
        if (view instanceof oc0) {
            return (oc0) view;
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
        return this.f.m();
    }

    public void D(boolean z) {
        E(z ? 4 : 0, 4);
    }

    public void E(int i, int i2) {
        int p = this.f.p();
        if ((i2 & 4) != 0) {
            this.k = true;
        }
        this.f.k((i & i2) | ((~i2) & p));
    }

    public void F(float f) {
        ab3.p0(this.e, f);
    }

    public void H(boolean z) {
        if (z && !this.d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.z = z;
        this.d.setHideOnContentScrollEnabled(z);
    }

    public void I(boolean z) {
        this.f.o(z);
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
        ec3 ec3Var = this.x;
        if (ec3Var != null) {
            ec3Var.a();
            this.x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        oc0 oc0Var = this.f;
        if (oc0Var == null || !oc0Var.j()) {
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
        he3.a(this.p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f.p();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(n92.e, typedValue, true);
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
        G(b2.b(this.a).e());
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
        ec3 ec3Var;
        this.y = z;
        if (z || (ec3Var = this.x) == null) {
            return;
        }
        ec3Var.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public f2 t(f2.a aVar) {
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
        dc3 n;
        dc3 f;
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
            f = this.f.n(4, 100L);
            n = this.g.f(0, 200L);
        } else {
            n = this.f.n(0, 200L);
            f = this.g.f(8, 100L);
        }
        ec3 ec3Var = new ec3();
        ec3Var.d(f, n);
        ec3Var.h();
    }

    void w() {
        f2.a aVar = this.n;
        if (aVar != null) {
            aVar.b(this.m);
            this.m = null;
            this.n = null;
        }
    }

    public void x(boolean z) {
        View view;
        ec3 ec3Var = this.x;
        if (ec3Var != null) {
            ec3Var.a();
        }
        if (this.r != 0 || (!this.y && !z)) {
            this.A.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        ec3 ec3Var2 = new ec3();
        float f = -this.e.getHeight();
        if (z) {
            this.e.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        dc3 l = ab3.e(this.e).l(f);
        l.j(this.C);
        ec3Var2.c(l);
        if (this.s && (view = this.h) != null) {
            ec3Var2.c(ab3.e(view).l(f));
        }
        ec3Var2.f(D);
        ec3Var2.e(250L);
        ec3Var2.g(this.A);
        this.x = ec3Var2;
        ec3Var2.h();
    }

    public void y(boolean z) {
        View view;
        View view2;
        ec3 ec3Var = this.x;
        if (ec3Var != null) {
            ec3Var.a();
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
            ec3 ec3Var2 = new ec3();
            dc3 l = ab3.e(this.e).l(0.0f);
            l.j(this.C);
            ec3Var2.c(l);
            if (this.s && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                ec3Var2.c(ab3.e(this.h).l(0.0f));
            }
            ec3Var2.f(E);
            ec3Var2.e(250L);
            ec3Var2.g(this.B);
            this.x = ec3Var2;
            ec3Var2.h();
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
            ab3.g0(actionBarOverlayLayout);
        }
    }

    public j(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
