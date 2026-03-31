package net.metaquotes.channels;

import android.view.View;
import android.view.ViewGroup;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.k61;
import defpackage.n51;
import net.metaquotes.channels.e1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e1 {
    public static final e1 a = new e1();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private final View a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;

        public a(View view) {
            k61.e(view, "view");
            this.a = view;
        }

        public final void a() {
            if (this.h) {
                e1.h(this.a, this.b, this.c, this.d, this.e, this.f);
            } else if (this.g) {
                e1.d(this.a, this.b, this.c, this.d, this.e, this.f);
            } else {
                e1.f(this.a, this.b, this.c, this.d, this.e, this.f);
            }
        }

        public final a b() {
            this.h = true;
            return this;
        }

        public final a c() {
            this.c = true;
            return this;
        }
    }

    private e1() {
    }

    public static final void d(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: dj0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 e;
                e = e1.e(z, z2, z3, z4, z5, view2, bf3Var);
                return e;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bf3 e(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, View view, bf3 bf3Var) {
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

    public static final void f(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: fj0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 g;
                g = e1.g(z, z2, z3, z4, z5, view2, bf3Var);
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
        view.setPadding(z3 ? f.a : view.getPaddingLeft(), z ? f.b : view.getPaddingTop(), z4 ? f.c : view.getPaddingRight(), z2 ? f.d : view.getPaddingBottom());
        return z5 ? bf3.b : bf3Var;
    }

    public static final void h(View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        k61.e(view, "target");
        ab3.t0(view, new by1() { // from class: hj0
            @Override // defpackage.by1
            public final bf3 a(View view2, bf3 bf3Var) {
                bf3 i;
                i = e1.i(z5, z, z2, z3, z4, view2, bf3Var);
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

    public static final a j(View view) {
        k61.e(view, "view");
        return new a(view);
    }
}
