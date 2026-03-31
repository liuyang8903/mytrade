package net.metaquotes.metatrader4.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.ed2;
import defpackage.k61;
import defpackage.n51;
import defpackage.ne3;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.ui.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.ui.a$a, reason: collision with other inner class name */
    public static final class C0134a {
        private final View a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;

        public C0134a(View view) {
            k61.e(view, "view");
            this.a = view;
        }

        public final void a() {
            if (this.h) {
                a.j(this.a, this.b, this.c, this.d, this.e, this.f);
            } else if (this.g) {
                a.f(this.a, this.b, this.c, this.d, this.e, this.f);
            } else {
                a.h(this.a, this.b, this.c, this.d, this.e, this.f);
            }
        }

        public final C0134a b() {
            this.h = true;
            return this;
        }

        public final C0134a c() {
            this.c = true;
            return this;
        }

        public final C0134a d() {
            this.d = true;
            this.e = true;
            return this;
        }

        public final C0134a e() {
            this.b = true;
            return this;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends ne3.b {
        private int c;
        private int d;
        final /* synthetic */ ed2 e;
        final /* synthetic */ View f;
        final /* synthetic */ boolean g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ed2 ed2Var, View view, boolean z) {
            super(0);
            this.e = ed2Var;
            this.f = view;
            this.g = z;
        }

        @Override // ne3.b
        public void b(ne3 ne3Var) {
            k61.e(ne3Var, "animation");
            super.b(ne3Var);
            int i = 0;
            this.e.m = false;
            bf3 E = ab3.E(this.f);
            if (E != null) {
                boolean z = this.g;
                View view = this.f;
                n51 f = E.f(bf3.p.e());
                k61.d(f, "getInsets(...)");
                n51 f2 = E.f(bf3.p.b());
                k61.d(f2, "getInsets(...)");
                boolean r = E.r(bf3.p.b());
                if (r && z) {
                    i = f2.d - f.d;
                } else if (r) {
                    i = f2.d;
                }
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
            }
        }

        @Override // ne3.b
        public void c(ne3 ne3Var) {
            k61.e(ne3Var, "animation");
            super.c(ne3Var);
            this.e.m = true;
            this.c = this.f.getPaddingBottom();
        }

        @Override // ne3.b
        public bf3 d(bf3 bf3Var, List list) {
            Object obj;
            k61.e(bf3Var, "windowInsets");
            k61.e(list, "runningAnimations");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ne3 ne3Var = (ne3) obj;
                if (((ne3Var != null ? ne3Var.d() : 0) & bf3.p.b()) != 0) {
                    break;
                }
            }
            ne3 ne3Var2 = (ne3) obj;
            float c = ne3Var2 != null ? ne3Var2.c() : 1.0f;
            int i = (int) (this.c + ((this.d - r0) * c));
            View view = this.f;
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
            return bf3Var;
        }

        @Override // ne3.b
        public ne3.a e(ne3 ne3Var, ne3.a aVar) {
            k61.e(ne3Var, "animation");
            k61.e(aVar, "bounds");
            bf3 E = ab3.E(this.f);
            if (E != null) {
                boolean z = this.g;
                n51 f = E.f(bf3.p.e());
                k61.d(f, "getInsets(...)");
                n51 f2 = E.f(bf3.p.b());
                k61.d(f2, "getInsets(...)");
                this.d = (z && E.r(bf3.p.b())) ? f2.d - f.d : f2.d;
            }
            return aVar;
        }
    }

    private a() {
    }

    public static final void f(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: gj0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 g;
                g = a.g(z, z2, z3, z4, z5, view2, bf3Var);
                return g;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bf3 g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, View view, bf3 bf3Var) {
        k61.e(view, "v");
        k61.e(bf3Var, "windowInsets");
        n51 f = bf3Var.f(bf3.p.e() | bf3.p.a());
        k61.d(f, "getInsets(...)");
        n51 f2 = bf3Var.f(bf3.p.b());
        k61.d(f2, "getInsets(...)");
        int i = f2.d;
        if (i <= 0) {
            i = f.d;
        }
        int paddingTop = z ? f.b : view.getPaddingTop();
        if (!z2) {
            i = view.getPaddingBottom();
        }
        view.setPadding(z3 ? f.a : view.getPaddingLeft(), paddingTop, z4 ? f.c : view.getPaddingRight(), i);
        return z5 ? bf3.b : bf3Var;
    }

    public static final void h(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: ij0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 i;
                i = a.i(z, z2, z3, z4, z5, view2, bf3Var);
                return i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bf3 i(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, View view, bf3 bf3Var) {
        k61.e(view, "v");
        k61.e(bf3Var, "windowInsets");
        n51 f = bf3Var.f(bf3.p.e() | bf3.p.a());
        k61.d(f, "getInsets(...)");
        view.setPadding(z3 ? f.a : view.getPaddingLeft(), z ? f.b : view.getPaddingTop(), z4 ? f.c : view.getPaddingRight(), z2 ? f.d : view.getPaddingBottom());
        return z5 ? bf3.b : bf3Var;
    }

    public static final void j(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: ej0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 k;
                k = a.k(z5, z, z2, z3, z4, view2, bf3Var);
                return k;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bf3 k(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, View view, bf3 bf3Var) {
        k61.e(view, "v");
        k61.e(bf3Var, "windowInsets");
        n51 f = bf3Var.f(bf3.p.e() | bf3.p.a());
        k61.d(f, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = z2 ? f.b : marginLayoutParams.topMargin;
            marginLayoutParams.bottomMargin = z3 ? f.d : marginLayoutParams.bottomMargin;
            marginLayoutParams.leftMargin = z4 ? f.a : marginLayoutParams.leftMargin;
            marginLayoutParams.rightMargin = z5 ? f.c : marginLayoutParams.rightMargin;
            view.setLayoutParams(marginLayoutParams);
        }
        return z ? bf3.b : bf3Var;
    }

    public static final C0134a l(View view) {
        k61.e(view, "view");
        return new C0134a(view);
    }

    public static final void m(final View view, final boolean z) {
        k61.e(view, "target");
        final ed2 ed2Var = new ed2();
        ab3.A0(view, new b(ed2Var, view, z));
        view.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: cj0
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z2) {
                a.n(view, ed2Var, z, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(final View view, final ed2 ed2Var, final boolean z, boolean z2) {
        view.post(new Runnable() { // from class: jj0
            @Override // java.lang.Runnable
            public final void run() {
                a.o(ed2.this, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ed2 ed2Var, View view, boolean z) {
        bf3 E;
        if (ed2Var.m || (E = ab3.E(view)) == null) {
            return;
        }
        n51 f = E.f(bf3.p.e());
        k61.d(f, "getInsets(...)");
        n51 f2 = E.f(bf3.p.b());
        k61.d(f2, "getInsets(...)");
        boolean r = E.r(bf3.p.b());
        int i = (r && z) ? f2.d - f.d : r ? f2.d : 0;
        if (i < view.getPaddingBottom()) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
        }
    }
}
