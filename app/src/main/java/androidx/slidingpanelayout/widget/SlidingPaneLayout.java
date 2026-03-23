package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.customview.view.AbsSavedState;
import androidx.slidingpanelayout.widget.a;
import androidx.transition.ChangeBounds;
import androidx.transition.w;
import defpackage.b0;
import defpackage.c11;
import defpackage.c70;
import defpackage.g03;
import defpackage.h03;
import defpackage.ix2;
import defpackage.j1;
import defpackage.mt1;
import defpackage.po0;
import defpackage.qr1;
import defpackage.qx2;
import defpackage.z03;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup implements qr1 {
    private static boolean J;
    final qx2 A;
    boolean B;
    private boolean C;
    private final Rect D;
    final ArrayList E;
    private int F;
    po0 G;
    private a.InterfaceC0044a H;
    private androidx.slidingpanelayout.widget.a I;
    private int m;
    private int n;
    private Drawable o;
    private Drawable p;
    private boolean q;
    View r;
    float s;
    private float t;
    int u;
    boolean v;
    private int w;
    private float x;
    private float y;
    private final List z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean o;
        int p;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o ? 1 : 0);
            parcel.writeInt(this.p);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readInt() != 0;
            this.p = parcel.readInt();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements a.InterfaceC0044a {
        a() {
        }

        @Override // androidx.slidingpanelayout.widget.a.InterfaceC0044a
        public void a(po0 po0Var) {
            SlidingPaneLayout.this.G = po0Var;
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.f0(300L);
            changeBounds.h0(mt1.a(0.2f, 0.0f, 0.0f, 1.0f));
            w.a(SlidingPaneLayout.this, changeBounds);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends b0 {
        private final Rect d = new Rect();

        b() {
        }

        private void n(j1 j1Var, j1 j1Var2) {
            Rect rect = this.d;
            j1Var2.n(rect);
            j1Var.k0(rect);
            j1Var.T0(j1Var2.Z());
            j1Var.E0(j1Var2.z());
            j1Var.o0(j1Var2.q());
            j1Var.s0(j1Var2.t());
            j1Var.u0(j1Var2.O());
            j1Var.p0(j1Var2.M());
            j1Var.w0(j1Var2.P());
            j1Var.x0(j1Var2.Q());
            j1Var.h0(j1Var2.J());
            j1Var.M0(j1Var2.W());
            j1Var.B0(j1Var2.T());
            j1Var.a(j1Var2.k());
            j1Var.D0(j1Var2.x());
        }

        @Override // defpackage.b0
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            j1 b0 = j1.b0(j1Var);
            super.g(view, b0);
            n(j1Var, b0);
            b0.e0();
            j1Var.o0("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            j1Var.O0(view);
            Object I = ix2.I(view);
            if (I instanceof View) {
                j1Var.G0((View) I);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!o(childAt) && childAt.getVisibility() == 0) {
                    ix2.A0(childAt, 1);
                    j1Var.c(childAt);
                }
            }
        }

        @Override // defpackage.b0
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (o(view)) {
                return false;
            }
            return super.i(viewGroup, view, accessibilityEvent);
        }

        public boolean o(View view) {
            return SlidingPaneLayout.this.k(view);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class c extends qx2.c {
        c() {
        }

        private boolean n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.v || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.isOpen() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.isOpen() || SlidingPaneLayout.this.getLockMode() != 2;
        }

        @Override // qx2.c
        public int a(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.r.getLayoutParams();
            if (SlidingPaneLayout.this.l()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.r.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.u);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.u + paddingLeft);
        }

        @Override // qx2.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // qx2.c
        public int d(View view) {
            return SlidingPaneLayout.this.u;
        }

        @Override // qx2.c
        public void f(int i, int i2) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.A.c(slidingPaneLayout.r, i2);
            }
        }

        @Override // qx2.c
        public void h(int i, int i2) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.A.c(slidingPaneLayout.r, i2);
            }
        }

        @Override // qx2.c
        public void i(View view, int i) {
            SlidingPaneLayout.this.s();
        }

        @Override // qx2.c
        public void j(int i) {
            if (SlidingPaneLayout.this.A.B() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.s != 1.0f) {
                    slidingPaneLayout.f(slidingPaneLayout.r);
                    SlidingPaneLayout.this.B = true;
                } else {
                    slidingPaneLayout.v(slidingPaneLayout.r);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.e(slidingPaneLayout2.r);
                    SlidingPaneLayout.this.B = false;
                }
            }
        }

        @Override // qx2.c
        public void k(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.o(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // qx2.c
        public void l(View view, float f, float f2) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.l()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.s > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.u;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.r.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f > 0.0f || (f == 0.0f && SlidingPaneLayout.this.s > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.u;
                }
            }
            SlidingPaneLayout.this.A.P(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // qx2.c
        public boolean m(View view, int i) {
            if (n()) {
                return ((LayoutParams) view.getLayoutParams()).b;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface d {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e extends FrameLayout {
        e(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    static {
        J = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean d(int i) {
        if (!this.q) {
            this.B = false;
        }
        if (!this.C && !t(1.0f, i)) {
            return false;
        }
        this.B = false;
        return true;
    }

    private c11 getSystemGestureInsets() {
        z03 J2;
        if (!J || (J2 = ix2.J(this)) == null) {
            return null;
        }
        return J2.h();
    }

    private static Activity h(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private static Rect i(po0 po0Var, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(po0Var.getBounds());
        boolean intersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !intersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    private static int j(View view) {
        return view instanceof e ? ix2.E(((e) view).getChildAt(0)) : ix2.E(view);
    }

    private static int n(View view, int i, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        return (((ViewGroup.MarginLayoutParams) layoutParams).width != 0 || layoutParams.a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824) : ViewGroup.getChildMeasureSpec(i, i2, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    private boolean q(int i) {
        if (!this.q) {
            this.B = true;
        }
        if (!this.C && !t(0.0f, i)) {
            return false;
        }
        this.B = true;
        return true;
    }

    private void r(float f) {
        boolean l = l();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.r) {
                float f2 = 1.0f - this.t;
                int i2 = this.w;
                this.t = f;
                int i3 = ((int) (f2 * i2)) - ((int) ((1.0f - f) * i2));
                if (l) {
                    i3 = -i3;
                }
                childAt.offsetLeftAndRight(i3);
            }
        }
    }

    private void setFoldingFeatureObserver(androidx.slidingpanelayout.widget.a aVar) {
        this.I = aVar;
        aVar.f(this.H);
    }

    private ArrayList u() {
        Rect i;
        po0 po0Var = this.G;
        if (po0Var == null || !po0Var.a() || this.G.getBounds().left == 0 || this.G.getBounds().top != 0 || (i = i(this.G, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), i.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList(Arrays.asList(rect, new Rect(Math.min(width, i.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    private static boolean w(View view) {
        return view.isOpaque();
    }

    @Override // defpackage.qr1
    public void a() {
        p();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new e(view), i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    public void b(d dVar) {
        this.z.add(dVar);
    }

    public boolean c() {
        return d(0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // defpackage.qr1
    public void close() {
        c();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.A.n(true)) {
            if (this.q) {
                ix2.h0(this);
            } else {
                this.A.a();
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        super.draw(canvas);
        Drawable drawable = l() ? this.p : this.o;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (l()) {
            i2 = childAt.getRight();
            i = intrinsicWidth + i2;
        } else {
            int left = childAt.getLeft();
            int i3 = left - intrinsicWidth;
            i = left;
            i2 = i3;
        }
        drawable.setBounds(i2, top, i, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        if (l() ^ isOpen()) {
            this.A.N(1);
            c11 systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                qx2 qx2Var = this.A;
                qx2Var.M(Math.max(qx2Var.x(), systemGestureInsets.a));
            }
        } else {
            this.A.N(2);
            c11 systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                qx2 qx2Var2 = this.A;
                qx2Var2.M(Math.max(qx2Var2.x(), systemGestureInsets2.c));
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.q && !layoutParams.b && this.r != null) {
            canvas.getClipBounds(this.D);
            if (l()) {
                Rect rect = this.D;
                rect.left = Math.max(rect.left, this.r.getRight());
            } else {
                Rect rect2 = this.D;
                rect2.right = Math.min(rect2.right, this.r.getLeft());
            }
            canvas.clipRect(this.D);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    void e(View view) {
        Iterator it = this.z.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    void f(View view) {
        Iterator it = this.z.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    void g(View view) {
        Iterator it = this.z.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Deprecated
    public int getCoveredFadeColor() {
        return this.n;
    }

    public final int getLockMode() {
        return this.F;
    }

    public int getParallaxDistance() {
        return this.w;
    }

    @Deprecated
    public int getSliderFadeColor() {
        return this.m;
    }

    @Override // defpackage.qr1
    public boolean isOpen() {
        return !this.q || this.s == 0.0f;
    }

    boolean k(View view) {
        if (view == null) {
            return false;
        }
        return this.q && ((LayoutParams) view.getLayoutParams()).c && this.s > 0.0f;
    }

    boolean l() {
        return ix2.C(this) == 1;
    }

    public boolean m() {
        return this.q;
    }

    void o(int i) {
        if (this.r == null) {
            this.s = 0.0f;
            return;
        }
        boolean l = l();
        LayoutParams layoutParams = (LayoutParams) this.r.getLayoutParams();
        int width = this.r.getWidth();
        if (l) {
            i = (getWidth() - i) - width;
        }
        float paddingRight = (i - ((l ? getPaddingRight() : getPaddingLeft()) + (l ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.u;
        this.s = paddingRight;
        if (this.w != 0) {
            r(paddingRight);
        }
        g(this.r);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Activity h;
        super.onAttachedToWindow();
        this.C = true;
        if (this.I == null || (h = h(getContext())) == null) {
            return;
        }
        this.I.e(h);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C = true;
        androidx.slidingpanelayout.widget.a aVar = this.I;
        if (aVar != null) {
            aVar.g();
        }
        if (this.E.size() <= 0) {
            this.E.clear();
        } else {
            g03.a(this.E.get(0));
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.q && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.B = this.A.F(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.q || (this.v && actionMasked != 0)) {
            this.A.b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.A.b();
            return false;
        }
        if (actionMasked == 0) {
            this.v = false;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.x = x;
            this.y = y;
            if (this.A.F(this.r, (int) x, (int) y) && k(this.r)) {
                z = true;
                return !this.A.Q(motionEvent) || z;
            }
        } else if (actionMasked == 2) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float abs = Math.abs(x2 - this.x);
            float abs2 = Math.abs(y2 - this.y);
            if (abs > this.A.A() && abs2 > abs) {
                this.A.b();
                this.v = true;
                return false;
            }
        }
        z = false;
        if (this.A.Q(motionEvent)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
    
        if (((android.view.ViewGroup.MarginLayoutParams) r7).width == 0) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        if (savedState.o) {
            p();
        } else {
            c();
        }
        this.B = savedState.o;
        setLockMode(savedState.p);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o = m() ? isOpen() : this.B;
        savedState.p = this.F;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.C = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.q) {
            return super.onTouchEvent(motionEvent);
        }
        this.A.G(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.x = x;
            this.y = y;
            return true;
        }
        if (actionMasked == 1 && k(this.r)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.x;
            float f2 = y2 - this.y;
            int A = this.A.A();
            if ((f * f) + (f2 * f2) < A * A && this.A.F(this.r, (int) x2, (int) y2)) {
                d(0);
            }
        }
        return true;
    }

    public boolean p() {
        return q(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof e) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.q) {
            return;
        }
        this.B = view == this.r;
    }

    void s() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Deprecated
    public void setCoveredFadeColor(int i) {
        this.n = i;
    }

    public final void setLockMode(int i) {
        this.F = i;
    }

    @Deprecated
    public void setPanelSlideListener(d dVar) {
        if (dVar != null) {
            b(dVar);
        }
    }

    public void setParallaxDistance(int i) {
        this.w = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.o = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.p = drawable;
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawableLeft(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(c70.e(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(c70.e(getContext(), i));
    }

    @Deprecated
    public void setSliderFadeColor(int i) {
        this.m = i;
    }

    boolean t(float f, int i) {
        int paddingLeft;
        if (!this.q) {
            return false;
        }
        boolean l = l();
        LayoutParams layoutParams = (LayoutParams) this.r.getLayoutParams();
        if (l) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f * this.u)) + this.r.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f * this.u));
        }
        qx2 qx2Var = this.A;
        View view = this.r;
        if (!qx2Var.R(view, paddingLeft, view.getTop())) {
            return false;
        }
        s();
        ix2.h0(this);
        return true;
    }

    void v(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        boolean z;
        View view2 = view;
        boolean l = l();
        int width = l ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = l ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !w(view2)) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        } else {
            i = view2.getLeft();
            i2 = view2.getRight();
            i3 = view2.getTop();
            i4 = view2.getBottom();
        }
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount && (childAt = getChildAt(i5)) != view2) {
            if (childAt.getVisibility() == 8) {
                z = l;
            } else {
                z = l;
                childAt.setVisibility((Math.max(l ? paddingLeft : width, childAt.getLeft()) < i || Math.max(paddingTop, childAt.getTop()) < i3 || Math.min(l ? width : paddingLeft, childAt.getRight()) > i2 || Math.min(height, childAt.getBottom()) > i4) ? 0 : 4);
            }
            i5++;
            view2 = view;
            l = z;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] d = {R.attr.layout_weight};
        public float a;
        boolean b;
        boolean c;

        public LayoutParams() {
            super(-1, -1);
            this.a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d);
            this.a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = 0;
        this.s = 1.0f;
        this.z = new CopyOnWriteArrayList();
        this.C = true;
        this.D = new Rect();
        this.E = new ArrayList();
        this.H = new a();
        float f = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ix2.q0(this, new b());
        ix2.A0(this, 1);
        qx2 o = qx2.o(this, 0.5f, new c());
        this.A = o;
        o.O(f * 400.0f);
        setFoldingFeatureObserver(new androidx.slidingpanelayout.widget.a(h03.a(context), c70.h(context)));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
