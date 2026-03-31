package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.customview.view.AbsSavedState;
import defpackage.ab3;
import defpackage.bc2;
import defpackage.bf3;
import defpackage.c1;
import defpackage.e0;
import defpackage.f1;
import defpackage.hb3;
import defpackage.i80;
import defpackage.k92;
import defpackage.my0;
import defpackage.n51;
import defpackage.qz1;
import defpackage.rh0;
import defpackage.w92;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements qz1 {
    private static final int[] a0 = {R.attr.colorPrimaryDark};
    static final int[] b0 = {R.attr.layout_gravity};
    static final boolean c0;
    private static final boolean d0;
    private static boolean e0;
    private int A;
    private int B;
    private int C;
    private boolean D;
    private e E;
    private List F;
    private float G;
    private float H;
    private Drawable I;
    private Drawable J;
    private Drawable K;
    private CharSequence L;
    private CharSequence M;
    private Object N;
    private boolean O;
    private Drawable P;
    private Drawable Q;
    private Drawable R;
    private Drawable S;
    private final ArrayList T;
    private Rect U;
    private Matrix V;
    private final f1 W;
    private final d m;
    private float n;
    private int o;
    private int p;
    private float q;
    private Paint r;
    private final hb3 s;
    private final hb3 t;
    private final g u;
    private final g v;
    private int w;
    private boolean x;
    private boolean y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements f1 {
        a() {
        }

        @Override // defpackage.f1
        public boolean a(View view, f1.a aVar) {
            if (!DrawerLayout.this.E(view) || DrawerLayout.this.s(view) == 2) {
                return false;
            }
            DrawerLayout.this.g(view);
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).S(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends e0 {
        private final Rect d = new Rect();

        c() {
        }

        private void n(c1 c1Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.B(childAt)) {
                    c1Var.c(childAt);
                }
            }
        }

        private void o(c1 c1Var, c1 c1Var2) {
            Rect rect = this.d;
            c1Var2.n(rect);
            c1Var.q0(rect);
            c1Var.Z0(c1Var2.f0());
            c1Var.K0(c1Var2.D());
            c1Var.u0(c1Var2.s());
            c1Var.y0(c1Var2.v());
            c1Var.A0(c1Var2.T());
            c1Var.D0(c1Var2.W());
            c1Var.n0(c1Var2.O());
            c1Var.S0(c1Var2.c0());
            c1Var.a(c1Var2.k());
        }

        @Override // defpackage.e0
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View q = DrawerLayout.this.q();
            if (q == null) {
                return true;
            }
            CharSequence t = DrawerLayout.this.t(DrawerLayout.this.u(q));
            if (t == null) {
                return true;
            }
            text.add(t);
            return true;
        }

        @Override // defpackage.e0
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            if (DrawerLayout.c0) {
                super.g(view, c1Var);
            } else {
                c1 h0 = c1.h0(c1Var);
                super.g(view, h0);
                c1Var.U0(view);
                Object D = ab3.D(view);
                if (D instanceof View) {
                    c1Var.M0((View) D);
                }
                o(c1Var, h0);
                h0.k0();
                n(c1Var, (ViewGroup) view);
            }
            c1Var.u0("androidx.drawerlayout.widget.DrawerLayout");
            c1Var.C0(false);
            c1Var.D0(false);
            c1Var.l0(c1.a.e);
            c1Var.l0(c1.a.f);
        }

        @Override // defpackage.e0
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.c0 || DrawerLayout.B(view)) {
                return super.i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends e0 {
        d() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            if (DrawerLayout.B(view)) {
                return;
            }
            c1Var.M0(null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface e {
        void a(View view);

        void b(View view);

        void c(int i);

        void d(View view, float f);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class g extends hb3.c {
        private final int a;
        private hb3 b;
        private final Runnable c = new a();

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.o();
            }
        }

        g(int i) {
            this.a = i;
        }

        private void n() {
            View o = DrawerLayout.this.o(this.a == 3 ? 5 : 3);
            if (o != null) {
                DrawerLayout.this.g(o);
            }
        }

        @Override // hb3.c
        public int a(View view, int i, int i2) {
            if (DrawerLayout.this.d(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // hb3.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // hb3.c
        public int d(View view) {
            if (DrawerLayout.this.F(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // hb3.c
        public void f(int i, int i2) {
            View o = (i & 1) == 1 ? DrawerLayout.this.o(3) : DrawerLayout.this.o(5);
            if (o == null || DrawerLayout.this.s(o) != 0) {
                return;
            }
            this.b.c(o, i2);
        }

        @Override // hb3.c
        public boolean g(int i) {
            return false;
        }

        @Override // hb3.c
        public void h(int i, int i2) {
            DrawerLayout.this.postDelayed(this.c, 160L);
        }

        @Override // hb3.c
        public void i(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).c = false;
            n();
        }

        @Override // hb3.c
        public void j(int i) {
            DrawerLayout.this.X(i, this.b.w());
        }

        @Override // hb3.c
        public void k(View view, int i, int i2, int i3, int i4) {
            float width = (DrawerLayout.this.d(view, 3) ? i + r3 : DrawerLayout.this.getWidth() - i) / view.getWidth();
            DrawerLayout.this.U(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // hb3.c
        public void l(View view, float f, float f2) {
            int i;
            float v = DrawerLayout.this.v(view);
            int width = view.getWidth();
            if (DrawerLayout.this.d(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && v > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && v > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.b.P(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // hb3.c
        public boolean m(View view, int i) {
            return DrawerLayout.this.F(view) && DrawerLayout.this.d(view, this.a) && DrawerLayout.this.s(view) == 0;
        }

        void o() {
            View o;
            int width;
            int y = this.b.y();
            boolean z = this.a == 3;
            if (z) {
                o = DrawerLayout.this.o(3);
                width = (o != null ? -o.getWidth() : 0) + y;
            } else {
                o = DrawerLayout.this.o(5);
                width = DrawerLayout.this.getWidth() - y;
            }
            if (o != null) {
                if (((!z || o.getLeft() >= width) && (z || o.getLeft() <= width)) || DrawerLayout.this.s(o) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) o.getLayoutParams();
                this.b.R(o, width, o.getTop());
                layoutParams.c = true;
                DrawerLayout.this.invalidate();
                n();
                DrawerLayout.this.c();
            }
        }

        public void p() {
            DrawerLayout.this.removeCallbacks(this.c);
        }

        public void q(hb3 hb3Var) {
            this.b = hb3Var;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        c0 = true;
        d0 = true;
        e0 = i >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k92.a);
    }

    private boolean A() {
        return q() != null;
    }

    static boolean B(View view) {
        return (ab3.x(view) == 4 || ab3.x(view) == 2) ? false : true;
    }

    private boolean H(float f2, float f3, View view) {
        if (this.U == null) {
            this.U = new Rect();
        }
        view.getHitRect(this.U);
        return this.U.contains((int) f2, (int) f3);
    }

    private void I(Drawable drawable, int i) {
        if (drawable == null || !rh0.h(drawable)) {
            return;
        }
        rh0.m(drawable, i);
    }

    private Drawable P() {
        int z = ab3.z(this);
        if (z == 0) {
            Drawable drawable = this.P;
            if (drawable != null) {
                I(drawable, z);
                return this.P;
            }
        } else {
            Drawable drawable2 = this.Q;
            if (drawable2 != null) {
                I(drawable2, z);
                return this.Q;
            }
        }
        return this.R;
    }

    private Drawable Q() {
        int z = ab3.z(this);
        if (z == 0) {
            Drawable drawable = this.Q;
            if (drawable != null) {
                I(drawable, z);
                return this.Q;
            }
        } else {
            Drawable drawable2 = this.P;
            if (drawable2 != null) {
                I(drawable2, z);
                return this.P;
            }
        }
        return this.S;
    }

    private void R() {
        if (d0) {
            return;
        }
        this.J = P();
        this.K = Q();
    }

    private void V(View view) {
        c1.a aVar = c1.a.y;
        ab3.d0(view, aVar.b());
        if (!E(view) || s(view) == 2) {
            return;
        }
        ab3.f0(view, aVar, null, this.W);
    }

    private void W(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || F(childAt)) && !(z && childAt == view)) {
                ab3.q0(childAt, 4);
            } else {
                ab3.q0(childAt, 1);
            }
        }
    }

    private boolean n(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent w = w(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(w);
            w.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    private MotionEvent w(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.V == null) {
                this.V = new Matrix();
            }
            matrix.invert(this.V);
            obtain.transform(this.V);
        }
        return obtain;
    }

    static String x(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    private static boolean y(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean z() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).c) {
                return true;
            }
        }
        return false;
    }

    boolean C(View view) {
        return ((LayoutParams) view.getLayoutParams()).a == 0;
    }

    public boolean D(int i) {
        View o = o(i);
        if (o != null) {
            return E(o);
        }
        return false;
    }

    public boolean E(View view) {
        if (F(view)) {
            return (((LayoutParams) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean F(View view) {
        int b2 = my0.b(((LayoutParams) view.getLayoutParams()).a, ab3.z(view));
        return ((b2 & 3) == 0 && (b2 & 5) == 0) ? false : true;
    }

    public boolean G(View view) {
        if (F(view)) {
            return ((LayoutParams) view.getLayoutParams()).b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void J(View view, float f2) {
        float v = v(view);
        float width = view.getWidth();
        int i = ((int) (width * f2)) - ((int) (v * width));
        if (!d(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        U(view, f2);
    }

    public void K(int i) {
        L(i, true);
    }

    public void L(int i, boolean z) {
        View o = o(i);
        if (o != null) {
            N(o, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + x(i));
    }

    public void M(View view) {
        N(view, true);
    }

    public void N(View view, boolean z) {
        if (!F(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.y) {
            layoutParams.b = 1.0f;
            layoutParams.d = 1;
            W(view, true);
            V(view);
        } else if (z) {
            layoutParams.d |= 2;
            if (d(view, 3)) {
                this.s.R(view, 0, view.getTop());
            } else {
                this.t.R(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            J(view, 1.0f);
            X(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void O(e eVar) {
        List list;
        if (eVar == null || (list = this.F) == null) {
            return;
        }
        list.remove(eVar);
    }

    public void S(Object obj, boolean z) {
        this.N = obj;
        this.O = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void T(int i, int i2) {
        View o;
        int b2 = my0.b(i2, ab3.z(this));
        if (i2 == 3) {
            this.z = i;
        } else if (i2 == 5) {
            this.A = i;
        } else if (i2 == 8388611) {
            this.B = i;
        } else if (i2 == 8388613) {
            this.C = i;
        }
        if (i != 0) {
            (b2 == 3 ? this.s : this.t).b();
        }
        if (i != 1) {
            if (i == 2 && (o = o(b2)) != null) {
                M(o);
                return;
            }
            return;
        }
        View o2 = o(b2);
        if (o2 != null) {
            g(o2);
        }
    }

    void U(View view, float f2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f2 == layoutParams.b) {
            return;
        }
        layoutParams.b = f2;
        m(view, f2);
    }

    void X(int i, View view) {
        int i2;
        int B = this.s.B();
        int B2 = this.t.B();
        if (B == 1 || B2 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (B != 2 && B2 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f2 = ((LayoutParams) view.getLayoutParams()).b;
            if (f2 == 0.0f) {
                k(view);
            } else if (f2 == 1.0f) {
                l(view);
            }
        }
        if (i2 != this.w) {
            this.w = i2;
            List list = this.F;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.F.get(size)).c(i2);
                }
            }
        }
    }

    @Override // defpackage.qz1
    public void a() {
        K(8388611);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!F(childAt)) {
                this.T.add(childAt);
            } else if (E(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.T.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) this.T.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.T.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (p() != null || F(view)) {
            ab3.q0(view, 4);
        } else {
            ab3.q0(view, 1);
        }
        if (c0) {
            return;
        }
        ab3.j0(view, this.m);
    }

    public void b(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.F == null) {
            this.F = new ArrayList();
        }
        this.F.add(eVar);
    }

    void c() {
        if (this.D) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(obtain);
        }
        obtain.recycle();
        this.D = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // defpackage.qz1
    public void close() {
        e(8388611);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f2 = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f2 = Math.max(f2, ((LayoutParams) getChildAt(i).getLayoutParams()).b);
        }
        this.q = f2;
        boolean n = this.s.n(true);
        boolean n2 = this.t.n(true);
        if (n || n2) {
            ab3.a0(this);
        }
    }

    boolean d(View view, int i) {
        return (u(view) & i) == i;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.q <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (H(x, y, childAt) && !C(childAt) && n(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean C = C(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (C) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && y(childAt) && F(childAt) && childAt.getHeight() >= height) {
                    if (d(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f2 = this.q;
        if (f2 > 0.0f && C) {
            this.r.setColor((this.p & 16777215) | (((int) ((((-16777216) & r14) >>> 24) * f2)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.r);
            return drawChild;
        }
        if (this.J != null && d(view, 3)) {
            int intrinsicWidth = this.J.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.s.y(), 1.0f));
            this.J.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.J.setAlpha((int) (max * 255.0f));
            this.J.draw(canvas);
            return drawChild;
        }
        if (this.K != null && d(view, 5)) {
            int intrinsicWidth2 = this.K.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.t.y(), 1.0f));
            this.K.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.K.setAlpha((int) (max2 * 255.0f));
            this.K.draw(canvas);
        }
        return drawChild;
    }

    public void e(int i) {
        f(i, true);
    }

    public void f(int i, boolean z) {
        View o = o(i);
        if (o != null) {
            h(o, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + x(i));
    }

    public void g(View view) {
        h(view, true);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (d0) {
            return this.n;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.I;
    }

    public void h(View view, boolean z) {
        if (!F(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.y) {
            layoutParams.b = 0.0f;
            layoutParams.d = 0;
        } else if (z) {
            layoutParams.d |= 4;
            if (d(view, 3)) {
                this.s.R(view, -view.getWidth(), view.getTop());
            } else {
                this.t.R(view, getWidth(), view.getTop());
            }
        } else {
            J(view, 0.0f);
            X(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void i() {
        j(false);
    }

    @Override // defpackage.qz1
    public boolean isOpen() {
        return D(8388611);
    }

    void j(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (F(childAt) && (!z || layoutParams.c)) {
                z2 |= d(childAt, 3) ? this.s.R(childAt, -childAt.getWidth(), childAt.getTop()) : this.t.R(childAt, getWidth(), childAt.getTop());
                layoutParams.c = false;
            }
        }
        this.u.p();
        this.v.p();
        if (z2) {
            invalidate();
        }
    }

    void k(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.d & 1) == 1) {
            layoutParams.d = 0;
            List list = this.F;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.F.get(size)).b(view);
                }
            }
            W(view, false);
            V(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void l(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.d & 1) == 0) {
            layoutParams.d = 1;
            List list = this.F;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.F.get(size)).a(view);
                }
            }
            W(view, true);
            V(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void m(View view, float f2) {
        List list = this.F;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((e) this.F.get(size)).d(view, f2);
            }
        }
    }

    View o(int i) {
        int b2 = my0.b(i, ab3.z(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((u(childAt) & 7) == b2) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.O || this.I == null) {
            return;
        }
        Object obj = this.N;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.I.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.I.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 != 3) goto L13;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            hb3 r1 = r6.s
            boolean r1 = r1.Q(r7)
            hb3 r2 = r6.t
            boolean r2 = r2.Q(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            hb3 r7 = r6.s
            boolean r7 = r7.e(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$g r7 = r6.u
            r7.p()
            androidx.drawerlayout.widget.DrawerLayout$g r7 = r6.v
            r7.p()
            goto L36
        L31:
            r6.j(r2)
            r6.D = r3
        L36:
            r7 = r3
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.G = r0
            r6.H = r7
            float r4 = r6.q
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            hb3 r4 = r6.s
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.u(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.C(r7)
            if (r7 == 0) goto L5d
            r7 = r2
            goto L5e
        L5d:
            r7 = r3
        L5e:
            r6.D = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.z()
            if (r7 != 0) goto L70
            boolean r7 = r6.D
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !A()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View q = q();
        if (q != null && s(q) == 0) {
            i();
        }
        return q != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f2;
        int i5;
        boolean z2 = true;
        this.x = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (C(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (d(childAt, 3)) {
                        float f3 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.b * f3));
                        f2 = (measuredWidth + i5) / f3;
                    } else {
                        float f4 = measuredWidth;
                        f2 = (i6 - r11) / f4;
                        i5 = i6 - ((int) (layoutParams.b * f4));
                    }
                    boolean z3 = f2 != layoutParams.b ? z2 : false;
                    int i9 = layoutParams.a & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i13 > i10 - i14) {
                                i11 = (i10 - i14) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z3) {
                        U(childAt, f2);
                    }
                    int i17 = layoutParams.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (e0 && (rootWindowInsets = getRootWindowInsets()) != null) {
            n51 i18 = bf3.z(rootWindowInsets).i();
            hb3 hb3Var = this.s;
            hb3Var.M(Math.max(hb3Var.x(), i18.a));
            hb3 hb3Var2 = this.t;
            hb3Var2.M(Math.max(hb3Var2.x(), i18.c));
        }
        this.x = false;
        this.y = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.N != null && ab3.w(this);
        int z2 = ab3.z(this);
        int childCount = getChildCount();
        boolean z3 = false;
        boolean z4 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int b2 = my0.b(layoutParams.a, z2);
                    if (ab3.w(childAt)) {
                        WindowInsets windowInsets = (WindowInsets) this.N;
                        if (b2 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (b2 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        WindowInsets windowInsets2 = (WindowInsets) this.N;
                        if (b2 == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                        } else if (b2 == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (C(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!F(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (d0) {
                        float u = ab3.u(childAt);
                        float f2 = this.n;
                        if (u != f2) {
                            ab3.p0(childAt, f2);
                        }
                    }
                    int u2 = u(childAt) & 7;
                    boolean z5 = u2 == 3;
                    if ((z5 && z3) || (!z5 && z4)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + x(u2) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z5) {
                        z3 = true;
                    } else {
                        z4 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.o + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View o;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        int i = savedState.o;
        if (i != 0 && (o = o(i)) != null) {
            M(o);
        }
        int i2 = savedState.p;
        if (i2 != 3) {
            T(i2, 3);
        }
        int i3 = savedState.q;
        if (i3 != 3) {
            T(i3, 5);
        }
        int i4 = savedState.r;
        if (i4 != 3) {
            T(i4, 8388611);
        }
        int i5 = savedState.s;
        if (i5 != 3) {
            T(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        R();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int i2 = layoutParams.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                savedState.o = layoutParams.a;
                break;
            }
        }
        savedState.p = this.z;
        savedState.q = this.A;
        savedState.r = this.B;
        savedState.s = this.C;
        return savedState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (s(r7) != 2) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            hb3 r0 = r6.s
            r0.G(r7)
            hb3 r0 = r6.t
            r0.G(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6d
        L1a:
            r6.j(r2)
            r6.D = r1
            goto L6d
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            hb3 r3 = r6.s
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.u(r4, r5)
            if (r3 == 0) goto L5a
            boolean r3 = r6.C(r3)
            if (r3 == 0) goto L5a
            float r3 = r6.G
            float r0 = r0 - r3
            float r3 = r6.H
            float r7 = r7 - r3
            hb3 r3 = r6.s
            int r3 = r3.A()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5a
            android.view.View r7 = r6.p()
            if (r7 == 0) goto L5a
            int r7 = r6.s(r7)
            r0 = 2
            if (r7 != r0) goto L5b
        L5a:
            r1 = r2
        L5b:
            r6.j(r1)
            goto L6d
        L5f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.G = r0
            r6.H = r7
            r6.D = r1
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    View p() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    View q() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (F(childAt) && G(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int r(int i) {
        int z = ab3.z(this);
        if (i == 3) {
            int i2 = this.z;
            if (i2 != 3) {
                return i2;
            }
            int i3 = z == 0 ? this.B : this.C;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.A;
            if (i4 != 3) {
                return i4;
            }
            int i5 = z == 0 ? this.C : this.B;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.B;
            if (i6 != 3) {
                return i6;
            }
            int i7 = z == 0 ? this.z : this.A;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.C;
        if (i8 != 3) {
            return i8;
        }
        int i9 = z == 0 ? this.A : this.z;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            j(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.x) {
            return;
        }
        super.requestLayout();
    }

    public int s(View view) {
        if (F(view)) {
            return r(((LayoutParams) view.getLayoutParams()).a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerElevation(float f2) {
        this.n = f2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (F(childAt)) {
                ab3.p0(childAt, this.n);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.E;
        if (eVar2 != null) {
            O(eVar2);
        }
        if (eVar != null) {
            b(eVar);
        }
        this.E = eVar;
    }

    public void setDrawerLockMode(int i) {
        T(i, 3);
        T(i, 5);
    }

    public void setScrimColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.I = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.I = new ColorDrawable(i);
        invalidate();
    }

    public CharSequence t(int i) {
        int b2 = my0.b(i, ab3.z(this));
        if (b2 == 3) {
            return this.L;
        }
        if (b2 == 5) {
            return this.M;
        }
        return null;
    }

    int u(View view) {
        return my0.b(((LayoutParams) view.getLayoutParams()).a, ab3.z(this));
    }

    float v(View view) {
        return ((LayoutParams) view.getLayoutParams()).b;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new d();
        this.p = -1728053248;
        this.r = new Paint();
        this.y = true;
        this.z = 3;
        this.A = 3;
        this.B = 3;
        this.C = 3;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.W = new a();
        setDescendantFocusability(262144);
        float f2 = getResources().getDisplayMetrics().density;
        this.o = (int) ((64.0f * f2) + 0.5f);
        float f3 = f2 * 400.0f;
        g gVar = new g(3);
        this.u = gVar;
        g gVar2 = new g(5);
        this.v = gVar2;
        hb3 o = hb3.o(this, 1.0f, gVar);
        this.s = o;
        o.N(1);
        o.O(f3);
        gVar.q(o);
        hb3 o2 = hb3.o(this, 1.0f, gVar2);
        this.t = o2;
        o2.N(2);
        o2.O(f3);
        gVar2.q(o2);
        setFocusableInTouchMode(true);
        ab3.q0(this, 1);
        ab3.j0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (ab3.w(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a0);
            try {
                this.I = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, bc2.b, i, 0);
        try {
            int i2 = bc2.c;
            if (obtainStyledAttributes2.hasValue(i2)) {
                this.n = obtainStyledAttributes2.getDimension(i2, 0.0f);
            } else {
                this.n = getResources().getDimension(w92.a);
            }
            obtainStyledAttributes2.recycle();
            this.T = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setStatusBarBackground(int i) {
        this.I = i != 0 ? i80.e(getContext(), i) : null;
        invalidate();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        float b;
        boolean c;
        int d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.b0);
            this.a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.a = 0;
            this.a = layoutParams.a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o;
        int p;
        int q;
        int r;
        int s;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = 0;
            this.o = parcel.readInt();
            this.p = parcel.readInt();
            this.q = parcel.readInt();
            this.r = parcel.readInt();
            this.s = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o);
            parcel.writeInt(this.p);
            parcel.writeInt(this.q);
            parcel.writeInt(this.r);
            parcel.writeInt(this.s);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.o = 0;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class f implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void d(View view, float f) {
        }
    }
}
