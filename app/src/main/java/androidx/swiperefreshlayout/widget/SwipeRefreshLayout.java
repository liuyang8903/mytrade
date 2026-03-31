package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import defpackage.ab3;
import defpackage.i80;
import defpackage.v00;
import defpackage.vs1;
import defpackage.ws1;
import defpackage.xs1;
import defpackage.ys1;
import defpackage.zs1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements ys1, xs1, vs1 {
    private static final String e0 = "SwipeRefreshLayout";
    private static final int[] f0 = {R.attr.enabled};
    private float A;
    private float B;
    private boolean C;
    private int D;
    boolean E;
    private boolean F;
    private final DecelerateInterpolator G;
    androidx.swiperefreshlayout.widget.a H;
    private int I;
    protected int J;
    float K;
    protected int L;
    int M;
    int N;
    v00 O;
    private Animation P;
    private Animation Q;
    private Animation R;
    private Animation S;
    private Animation T;
    boolean U;
    private int V;
    boolean W;
    private boolean a0;
    private Animation.AnimationListener b0;
    private final Animation c0;
    private final Animation d0;
    private View m;
    j n;
    boolean o;
    private int p;
    private float q;
    private float r;
    private final zs1 s;
    private final ws1 t;
    private final int[] u;
    private final int[] v;
    private final int[] w;
    private boolean x;
    private int y;
    int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends Animation {
        final /* synthetic */ int m;
        final /* synthetic */ int n;

        d(int i, int i2) {
            this.m = i;
            this.n = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.O.setAlpha((int) (this.m + ((this.n - r0) * f)));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.W ? swipeRefreshLayout.M - Math.abs(swipeRefreshLayout.L) : swipeRefreshLayout.M;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.J + ((int) ((abs - r1) * f))) - swipeRefreshLayout2.H.getTop());
            SwipeRefreshLayout.this.O.e(1.0f - f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.q(f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.K;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.q(f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface i {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface j {
        void a();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = false;
        this.q = -1.0f;
        this.u = new int[2];
        this.v = new int[2];
        this.w = new int[2];
        this.D = -1;
        this.I = -1;
        this.b0 = new a();
        this.c0 = new f();
        this.d0 = new g();
        this.p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.y = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.G = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.V = (int) (displayMetrics.density * 40.0f);
        e();
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.M = i2;
        this.q = i2;
        this.s = new zs1(this);
        this.t = new ws1(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.V;
        this.z = i3;
        this.L = i3;
        q(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f0);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void A(int i2, Animation.AnimationListener animationListener) {
        this.J = i2;
        this.K = this.H.getScaleX();
        h hVar = new h();
        this.T = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.H.b(animationListener);
        }
        this.H.clearAnimation();
        this.H.startAnimation(this.T);
    }

    private void B(Animation.AnimationListener animationListener) {
        this.H.setVisibility(0);
        this.O.setAlpha(255);
        b bVar = new b();
        this.P = bVar;
        bVar.setDuration(this.y);
        if (animationListener != null) {
            this.H.b(animationListener);
        }
        this.H.clearAnimation();
        this.H.startAnimation(this.P);
    }

    private void b(int i2, Animation.AnimationListener animationListener) {
        this.J = i2;
        this.c0.reset();
        this.c0.setDuration(200L);
        this.c0.setInterpolator(this.G);
        if (animationListener != null) {
            this.H.b(animationListener);
        }
        this.H.clearAnimation();
        this.H.startAnimation(this.c0);
    }

    private void c(int i2, Animation.AnimationListener animationListener) {
        if (this.E) {
            A(i2, animationListener);
            return;
        }
        this.J = i2;
        this.d0.reset();
        this.d0.setDuration(200L);
        this.d0.setInterpolator(this.G);
        if (animationListener != null) {
            this.H.b(animationListener);
        }
        this.H.clearAnimation();
        this.H.startAnimation(this.d0);
    }

    private void e() {
        this.H = new androidx.swiperefreshlayout.widget.a(getContext());
        v00 v00Var = new v00(getContext());
        this.O = v00Var;
        v00Var.l(1);
        this.H.setImageDrawable(this.O);
        this.H.setVisibility(8);
        addView(this.H);
    }

    private void g() {
        if (this.m == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.H)) {
                    this.m = childAt;
                    return;
                }
            }
        }
    }

    private void h(float f2) {
        if (f2 > this.q) {
            t(true, true);
            return;
        }
        this.o = false;
        this.O.j(0.0f, 0.0f);
        c(this.z, !this.E ? new e() : null);
        this.O.d(false);
    }

    private boolean i(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void p(float f2) {
        this.O.d(true);
        float min = Math.min(1.0f, Math.abs(f2 / this.q));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f2) - this.q;
        int i2 = this.N;
        if (i2 <= 0) {
            i2 = this.W ? this.M - this.L : this.M;
        }
        float f3 = i2;
        double max2 = Math.max(0.0f, Math.min(abs, f3 * 2.0f) / f3) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i3 = this.L + ((int) ((f3 * min) + (f3 * pow * 2.0f)));
        if (this.H.getVisibility() != 0) {
            this.H.setVisibility(0);
        }
        if (!this.E) {
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
        }
        if (this.E) {
            setAnimationProgress(Math.min(1.0f, f2 / this.q));
        }
        if (f2 < this.q) {
            if (this.O.getAlpha() > 76 && !i(this.R)) {
                y();
            }
        } else if (this.O.getAlpha() < 255 && !i(this.S)) {
            x();
        }
        this.O.j(0.0f, Math.min(0.8f, max * 0.8f));
        this.O.e(Math.min(1.0f, max));
        this.O.g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i3 - this.z);
    }

    private void r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.D) {
            this.D = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i2) {
        this.H.getBackground().setAlpha(i2);
        this.O.setAlpha(i2);
    }

    private void t(boolean z, boolean z2) {
        if (this.o != z) {
            this.U = z2;
            g();
            this.o = z;
            if (z) {
                b(this.z, this.b0);
            } else {
                z(this.b0);
            }
        }
    }

    private void u(boolean z, boolean z2) {
        if (!z || this.o == z) {
            t(z, false);
            return;
        }
        this.o = z;
        setTargetOffsetTopAndBottom((!this.W ? this.M + this.L : this.M) - this.z);
        this.U = z2;
        B(this.b0);
    }

    private Animation v(int i2, int i3) {
        d dVar = new d(i2, i3);
        dVar.setDuration(300L);
        this.H.b(null);
        this.H.clearAnimation();
        this.H.startAnimation(dVar);
        return dVar;
    }

    private void w(float f2) {
        float f3 = this.B;
        float f4 = f2 - f3;
        int i2 = this.p;
        if (f4 <= i2 || this.C) {
            return;
        }
        this.A = f3 + i2;
        this.C = true;
        this.O.setAlpha(76);
    }

    private void x() {
        this.S = v(this.O.getAlpha(), 255);
    }

    private void y() {
        this.R = v(this.O.getAlpha(), 76);
    }

    public boolean d() {
        View view = this.m;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 285) {
            return super.dispatchKeyEvent(keyEvent);
        }
        u(true, true);
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.t.a(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return this.t.b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.t.c(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.t.f(i2, i3, i4, i5, iArr);
    }

    public void f(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        if (i6 == 0) {
            this.t.e(i2, i3, i4, i5, iArr, i6, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.I;
        return i4 < 0 ? i3 : i3 == i2 + (-1) ? i4 : i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.s.a();
    }

    public int getProgressCircleDiameter() {
        return this.V;
    }

    public int getProgressViewEndOffset() {
        return this.M;
    }

    public int getProgressViewStartOffset() {
        return this.L;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.t.j();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.t.l();
    }

    @Override // defpackage.ys1
    public void j(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (i6 != 0) {
            return;
        }
        int i7 = iArr[1];
        f(i2, i3, i4, i5, this.v, i6, iArr);
        int i8 = i5 - (iArr[1] - i7);
        if ((i8 == 0 ? i5 + this.v[1] : i8) >= 0 || d()) {
            return;
        }
        float abs = this.r + Math.abs(r14);
        this.r = abs;
        p(abs);
        iArr[1] = iArr[1] + i8;
    }

    @Override // defpackage.xs1
    public void k(View view, int i2, int i3, int i4, int i5, int i6) {
        j(view, i2, i3, i4, i5, i6, this.w);
    }

    @Override // defpackage.xs1
    public boolean l(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            return onStartNestedScroll(view, view2, i2);
        }
        return false;
    }

    @Override // defpackage.xs1
    public void m(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    @Override // defpackage.xs1
    public void n(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.xs1
    public void o(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g();
        int actionMasked = motionEvent.getActionMasked();
        if (this.F && actionMasked == 0) {
            this.F = false;
        }
        if (!isEnabled() || this.F || d() || this.o || this.x) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i2 = this.D;
                    if (i2 == -1) {
                        Log.e(e0, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i2);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    w(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        r(motionEvent);
                    }
                }
            }
            this.C = false;
            this.D = -1;
        } else {
            setTargetOffsetTopAndBottom(this.L - this.H.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.D = pointerId;
            this.C = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.B = motionEvent.getY(findPointerIndex2);
        }
        return this.C;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.m == null) {
            g();
        }
        View view = this.m;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.H.getMeasuredWidth();
        int measuredHeight2 = this.H.getMeasuredHeight();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = this.z;
        this.H.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.m == null) {
            g();
        }
        View view = this.m;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.H.measure(View.MeasureSpec.makeMeasureSpec(this.V, 1073741824), View.MeasureSpec.makeMeasureSpec(this.V, 1073741824));
        this.I = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.H) {
                this.I = i4;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f2 = this.r;
            if (f2 > 0.0f) {
                float f3 = i3;
                if (f3 > f2) {
                    iArr[1] = (int) f2;
                    this.r = 0.0f;
                } else {
                    this.r = f2 - f3;
                    iArr[1] = i3;
                }
                p(this.r);
            }
        }
        if (this.W && i3 > 0 && this.r == 0.0f && Math.abs(i3 - iArr[1]) > 0) {
            this.H.setVisibility(8);
        }
        int[] iArr2 = this.u;
        if (dispatchNestedPreScroll(i2 - iArr[0], i3 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        j(view, i2, i3, i4, i5, 0, this.w);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.s.b(view, view2, i2);
        startNestedScroll(i2 & 2);
        this.r = 0.0f;
        this.x = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.m);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.o);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.F || this.o || (i2 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.s.d(view);
        this.x = false;
        float f2 = this.r;
        if (f2 > 0.0f) {
            h(f2);
            this.r = 0.0f;
        } else {
            post(new Runnable() { // from class: rw2
                @Override // java.lang.Runnable
                public final void run() {
                    SwipeRefreshLayout.this.s();
                }
            });
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.F && actionMasked == 0) {
            this.F = false;
        }
        if (!isEnabled() || this.F || d() || this.o || this.x) {
            return false;
        }
        if (actionMasked == 0) {
            this.D = motionEvent.getPointerId(0);
            this.C = false;
        } else {
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.D);
                if (findPointerIndex < 0) {
                    Log.e(e0, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.C) {
                    float y = (motionEvent.getY(findPointerIndex) - this.A) * 0.5f;
                    this.C = false;
                    h(y);
                }
                this.D = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.D);
                if (findPointerIndex2 < 0) {
                    Log.e(e0, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(findPointerIndex2);
                w(y2);
                if (this.C) {
                    float f2 = (y2 - this.A) * 0.5f;
                    if (f2 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    p(f2);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(e0, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.D = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    r(motionEvent);
                }
            }
        }
        return true;
    }

    void q(float f2) {
        setTargetOffsetTopAndBottom((this.J + ((int) ((this.L - r0) * f2))) - this.H.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View view;
        if (!this.a0 || (view = this.m) == null || ab3.Q(view)) {
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        this.H.clearAnimation();
        this.O.stop();
        this.H.setVisibility(8);
        setColorViewAlpha(255);
        if (this.E) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.L - this.z);
        }
        this.z = this.H.getTop();
    }

    void setAnimationProgress(float f2) {
        this.H.setScaleX(f2);
        this.H.setScaleY(f2);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        g();
        this.O.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = i80.c(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.q = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        s();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.a0 = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.t.m(z);
    }

    public void setOnRefreshListener(j jVar) {
        this.n = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(int i2) {
        this.H.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(int i2) {
        setProgressBackgroundColorSchemeColor(i80.c(getContext(), i2));
    }

    public void setRefreshing(boolean z) {
        u(z, false);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.V = (int) (displayMetrics.density * 56.0f);
            } else {
                this.V = (int) (displayMetrics.density * 40.0f);
            }
            this.H.setImageDrawable(null);
            this.O.l(i2);
            this.H.setImageDrawable(this.O);
        }
    }

    public void setSlingshotDistance(int i2) {
        this.N = i2;
    }

    void setTargetOffsetTopAndBottom(int i2) {
        this.H.bringToFront();
        ab3.U(this.H, i2);
        this.z = this.H.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return this.t.o(i2);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.t.q();
    }

    void z(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.Q = cVar;
        cVar.setDuration(150L);
        this.H.b(animationListener);
        this.H.clearAnimation();
        this.H.startAnimation(this.Q);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final boolean m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcelable parcelable, boolean z) {
            super(parcelable);
            this.m = z;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.m = parcel.readByte() != 0;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.o) {
                swipeRefreshLayout.s();
                return;
            }
            swipeRefreshLayout.O.setAlpha(255);
            SwipeRefreshLayout.this.O.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.U && (jVar = swipeRefreshLayout2.n) != null) {
                jVar.a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.z = swipeRefreshLayout3.H.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.E) {
                return;
            }
            swipeRefreshLayout.z(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }
}
