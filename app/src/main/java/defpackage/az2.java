package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import defpackage.z03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class az2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements d {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ d d;

        a(boolean z, boolean z2, boolean z3, d dVar) {
            this.a = z;
            this.b = z2;
            this.c = z3;
            this.d = dVar;
        }

        @Override // az2.d
        public z03 a(View view, z03 z03Var, e eVar) {
            if (this.a) {
                eVar.d += z03Var.i();
            }
            boolean o = az2.o(view);
            if (this.b) {
                if (o) {
                    eVar.c += z03Var.j();
                } else {
                    eVar.a += z03Var.j();
                }
            }
            if (this.c) {
                if (o) {
                    eVar.a += z03Var.k();
                } else {
                    eVar.c += z03Var.k();
                }
            }
            eVar.a(view);
            d dVar = this.d;
            return dVar != null ? dVar.a(view, z03Var, eVar) : z03Var;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements aq1 {
        final /* synthetic */ d a;
        final /* synthetic */ e b;

        b(d dVar, e eVar) {
            this.a = dVar;
            this.b = eVar;
        }

        @Override // defpackage.aq1
        public z03 a(View view, z03 z03Var) {
            return this.a.a(view, z03Var, new e(this.b));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface d {
        z03 a(View view, z03 z03Var, e eVar);
    }

    public static Rect b(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i3 = i - iArr2[0];
        int i4 = i2 - iArr2[1];
        return new Rect(i3, i4, view2.getWidth() + i3, view2.getHeight() + i4);
    }

    public static Rect c(View view) {
        return d(view, 0);
    }

    public static Rect d(View view, int i) {
        return new Rect(view.getLeft(), view.getTop() + i, view.getRight(), view.getBottom() + i);
    }

    public static void e(View view, d dVar) {
        ix2.E0(view, new b(dVar, new e(ix2.H(view), view.getPaddingTop(), ix2.G(view), view.getPaddingBottom())));
        q(view);
    }

    public static void f(View view, AttributeSet attributeSet, int i, int i2, d dVar) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, j22.e4, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(j22.f4, false);
        boolean z2 = obtainStyledAttributes.getBoolean(j22.g4, false);
        boolean z3 = obtainStyledAttributes.getBoolean(j22.h4, false);
        obtainStyledAttributes.recycle();
        e(view, new a(z, z2, z3, dVar));
    }

    public static float g(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static Integer h(View view) {
        ColorStateList g = xf0.g(view.getBackground());
        if (g != null) {
            return Integer.valueOf(g.getDefaultColor());
        }
        return null;
    }

    public static ViewGroup i(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static iy2 j(View view) {
        return l(i(view));
    }

    private static InputMethodManager k(View view) {
        return (InputMethodManager) c70.j(view.getContext(), InputMethodManager.class);
    }

    public static iy2 l(View view) {
        if (view == null) {
            return null;
        }
        return new hy2(view);
    }

    public static float m(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += ix2.w((View) parent);
        }
        return f;
    }

    public static void n(View view, boolean z) {
        z13 N;
        if (z && (N = ix2.N(view)) != null) {
            N.a(z03.m.a());
            return;
        }
        InputMethodManager k = k(view);
        if (k != null) {
            k.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean o(View view) {
        return ix2.C(view) == 1;
    }

    public static PorterDuff.Mode p(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void q(View view) {
        if (ix2.U(view)) {
            ix2.n0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void r(final View view, final boolean z) {
        view.requestFocus();
        view.post(new Runnable() { // from class: zy2
            @Override // java.lang.Runnable
            public final void run() {
                az2.s(view, z);
            }
        });
    }

    public static void s(View view, boolean z) {
        z13 N;
        if (!z || (N = ix2.N(view)) == null) {
            k(view).showSoftInput(view, 1);
        } else {
            N.e(z03.m.a());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class e {
        public int a;
        public int b;
        public int c;
        public int d;

        public e(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public void a(View view) {
            ix2.F0(view, this.a, this.b, this.c, this.d);
        }

        public e(e eVar) {
            this.a = eVar.a;
            this.b = eVar.b;
            this.c = eVar.c;
            this.d = eVar.d;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            ix2.n0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
