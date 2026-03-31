package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.gj1;
import defpackage.la2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.pi1;
import defpackage.pj0;
import defpackage.rh0;
import defpackage.sx1;
import defpackage.tb2;
import defpackage.ue0;
import defpackage.vt2;
import defpackage.y92;
import defpackage.z10;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int a0 = lb2.k;
    private boolean A;
    private boolean B;
    private final int C;
    private Drawable D;
    Drawable E;
    private int F;
    private boolean G;
    private ValueAnimator H;
    private long I;
    private final TimeInterpolator J;
    private final TimeInterpolator K;
    private int L;
    private AppBarLayout.f M;
    int N;
    private int O;
    private int P;
    bf3 Q;
    private int R;
    private boolean S;
    private int T;
    private int U;
    private boolean V;
    private int W;
    private boolean m;
    private int n;
    private ViewGroup o;
    private View p;
    private View q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private final Rect w;
    final z10 x;
    final z10 y;
    final pj0 z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements by1 {
        a() {
        }

        @Override // defpackage.by1
        public bf3 a(View view, bf3 bf3Var) {
            return CollapsingToolbarLayout.this.p(bf3Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c implements AppBarLayout.f {
        c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.N = i;
            bf3 bf3Var = collapsingToolbarLayout.Q;
            int m = bf3Var != null ? bf3Var.m() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                com.google.android.material.appbar.a l = CollapsingToolbarLayout.l(childAt);
                int i3 = layoutParams.a;
                if (i3 == 1) {
                    l.f(gj1.b(-i, 0, CollapsingToolbarLayout.this.i(childAt)));
                } else if (i3 == 2) {
                    l.f(Math.round((-i) * layoutParams.b));
                }
            }
            CollapsingToolbarLayout.this.w();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.E != null && m > 0) {
                collapsingToolbarLayout2.postInvalidateOnAnimation();
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int minimumHeight = (height - CollapsingToolbarLayout.this.getMinimumHeight()) - m;
            int scrimVisibleHeightTrigger = height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger();
            int i4 = CollapsingToolbarLayout.this.N + minimumHeight;
            float f = minimumHeight;
            float abs = Math.abs(i) / f;
            float f2 = scrimVisibleHeightTrigger / f;
            CollapsingToolbarLayout.this.x.F0(Math.min(1.0f, f2));
            CollapsingToolbarLayout.this.x.q0(i4);
            CollapsingToolbarLayout.this.x.D0(abs);
            CollapsingToolbarLayout.this.y.F0(Math.min(1.0f, f2));
            CollapsingToolbarLayout.this.y.q0(i4);
            CollapsingToolbarLayout.this.y.D0(abs);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface d extends vt2 {
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.k);
    }

    private void a(int i) {
        d();
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.H = valueAnimator2;
            valueAnimator2.setInterpolator(i > this.F ? this.J : this.K);
            this.H.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.H.cancel();
        }
        this.H.setDuration(this.I);
        this.H.setIntValues(this.F, i);
        this.H.start();
    }

    private TextUtils.TruncateAt b(int i) {
        return i != 0 ? i != 1 ? i != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    private void c(AppBarLayout appBarLayout) {
        if (m()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    private void d() {
        if (this.m) {
            ViewGroup viewGroup = null;
            this.o = null;
            this.p = null;
            int i = this.n;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.o = viewGroup2;
                if (viewGroup2 != null) {
                    this.p = e(viewGroup2);
                }
            }
            if (this.o == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if (n(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i2++;
                }
                this.o = viewGroup;
            }
            v();
            this.m = false;
        }
    }

    private View e(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList g = pi1.g(getContext(), m92.q);
        if (g != null) {
            return g.getDefaultColor();
        }
        return this.z.d(getResources().getDimension(y92.c));
    }

    private static int h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static CharSequence j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getSubtitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getSubtitle();
        }
        return null;
    }

    private static CharSequence k(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    static com.google.android.material.appbar.a l(View view) {
        int i = la2.A0;
        com.google.android.material.appbar.a aVar = (com.google.android.material.appbar.a) view.getTag(i);
        if (aVar != null) {
            return aVar;
        }
        com.google.android.material.appbar.a aVar2 = new com.google.android.material.appbar.a(view);
        view.setTag(i, aVar2);
        return aVar2;
    }

    private boolean m() {
        return this.P == 1;
    }

    private static boolean n(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean o(View view) {
        View view2 = this.p;
        return (view2 == null || view2 == this) ? view == this.o : view == view2;
    }

    private void r(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        View view = this.p;
        if (view == null) {
            view = this.o;
        }
        int i5 = i(view);
        ue0.a(this, this.q, this.w);
        ViewGroup viewGroup = this.o;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            i = toolbar.getTitleMarginStart();
            i3 = toolbar.getTitleMarginEnd();
            i4 = toolbar.getTitleMarginTop();
            i2 = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            i = toolbar2.getTitleMarginStart();
            i3 = toolbar2.getTitleMarginEnd();
            i4 = toolbar2.getTitleMarginTop();
            i2 = toolbar2.getTitleMarginBottom();
        }
        Rect rect = this.w;
        int i6 = rect.left + (z ? i3 : i);
        int i7 = rect.right - (z ? i : i3);
        int i8 = rect.top + i5 + i4;
        int i9 = (rect.bottom + i5) - i2;
        int m = (int) (i9 - this.y.m());
        int m2 = (int) (i8 + this.x.m());
        if (TextUtils.isEmpty(this.y.P())) {
            this.x.f0(i6, i8, i7, i9);
        } else {
            this.x.f0(i6, i8, i7, m);
            this.y.f0(i6, m2, i7, i9);
        }
        if (this.C == 0) {
            ue0.a(this, this, this.w);
            Rect rect2 = this.w;
            int i10 = rect2.left + (z ? i3 : i);
            int i11 = rect2.right;
            if (!z) {
                i = i3;
            }
            int i12 = i11 - i;
            if (TextUtils.isEmpty(this.y.P())) {
                this.x.h0(i10, i8, i12, i9);
            } else {
                this.x.h0(i10, i8, i12, m);
                this.y.h0(i10, m2, i12, i9);
            }
        }
    }

    private void s() {
        setContentDescription(getTitle());
    }

    private void t(Drawable drawable, int i, int i2) {
        u(drawable, this.o, i, i2);
    }

    private void u(Drawable drawable, View view, int i, int i2) {
        if (m() && view != null && this.A) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    private void v() {
        View view;
        if (!this.A && (view = this.q) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.q);
            }
        }
        if (!this.A || this.o == null) {
            return;
        }
        if (this.q == null) {
            this.q = new View(getContext());
        }
        if (this.q.getParent() == null) {
            this.o.addView(this.q, -1, -1);
        }
    }

    private void x(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (!this.A || (view = this.q) == null) {
            return;
        }
        boolean z2 = view.isAttachedToWindow() && this.q.getVisibility() == 0;
        this.B = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            r(z3);
            int i5 = z3 ? this.t : this.r;
            int i6 = this.w.top + this.s;
            int i7 = (i3 - i) - (z3 ? this.r : this.t);
            int i8 = (i4 - i2) - this.u;
            if (TextUtils.isEmpty(this.y.P())) {
                this.x.r0(i5, i6, i7, i8);
                this.x.c0(z);
            } else {
                this.x.s0(i5, i6, i7, (int) ((i8 - (this.y.B() + this.U)) - this.v), false);
                this.y.s0(i5, (int) (i6 + this.x.B() + this.T + this.v), i7, i8, false);
                this.x.c0(z);
                this.y.c0(z);
            }
        }
    }

    private void y() {
        ViewGroup viewGroup = this.o;
        if (viewGroup == null || !this.A) {
            return;
        }
        CharSequence k = k(viewGroup);
        if (TextUtils.isEmpty(this.x.P()) && !TextUtils.isEmpty(k)) {
            setTitle(k);
        }
        CharSequence j = j(this.o);
        if (!TextUtils.isEmpty(this.y.P()) || TextUtils.isEmpty(j)) {
            return;
        }
        setSubtitle(j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        d();
        if (this.o == null && (drawable = this.D) != null && this.F > 0) {
            drawable.mutate().setAlpha(this.F);
            this.D.draw(canvas);
        }
        if (this.A && this.B) {
            if (this.o == null || this.D == null || this.F <= 0 || !m() || this.x.H() >= this.x.I()) {
                this.x.k(canvas);
                this.y.k(canvas);
            } else {
                int save = canvas.save();
                canvas.clipRect(this.D.getBounds(), Region.Op.DIFFERENCE);
                this.x.k(canvas);
                this.y.k(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.E == null || this.F <= 0) {
            return;
        }
        bf3 bf3Var = this.Q;
        int m = bf3Var != null ? bf3Var.m() : 0;
        if (m > 0) {
            this.E.setBounds(0, -this.N, getWidth(), m - this.N);
            this.E.mutate().setAlpha(this.F);
            this.E.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.D == null || this.F <= 0 || !o(view)) {
            z = false;
        } else {
            u(this.D, view, getWidth(), getHeight());
            this.D.mutate().setAlpha(this.F);
            this.D.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.E;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.D;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        z10 z10Var = this.x;
        if (z10Var != null) {
            state |= z10Var.M0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public float getCollapsedSubtitleTextSize() {
        return this.y.u();
    }

    public Typeface getCollapsedSubtitleTypeface() {
        return this.y.v();
    }

    public int getCollapsedTitleGravity() {
        return this.x.q();
    }

    public float getCollapsedTitleTextSize() {
        return this.x.u();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.x.v();
    }

    public Drawable getContentScrim() {
        return this.D;
    }

    public float getExpandedSubtitleTextSize() {
        return this.y.F();
    }

    public Typeface getExpandedSubtitleTypeface() {
        return this.y.G();
    }

    public int getExpandedTitleGravity() {
        return this.x.C();
    }

    public int getExpandedTitleMarginBottom() {
        return this.u;
    }

    public int getExpandedTitleMarginEnd() {
        return this.t;
    }

    public int getExpandedTitleMarginStart() {
        return this.r;
    }

    public int getExpandedTitleMarginTop() {
        return this.s;
    }

    public int getExpandedTitleSpacing() {
        return this.v;
    }

    public float getExpandedTitleTextSize() {
        return this.x.F();
    }

    public Typeface getExpandedTitleTypeface() {
        return this.x.G();
    }

    public int getHyphenationFrequency() {
        return this.x.J();
    }

    public int getLineCount() {
        return this.x.K();
    }

    public float getLineSpacingAdd() {
        return this.x.L();
    }

    public float getLineSpacingMultiplier() {
        return this.x.M();
    }

    public int getMaxLines() {
        return this.x.A();
    }

    int getScrimAlpha() {
        return this.F;
    }

    public long getScrimAnimationDuration() {
        return this.I;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.L;
        if (i >= 0) {
            return i + this.R + this.T + this.U + this.W;
        }
        bf3 bf3Var = this.Q;
        int m = bf3Var != null ? bf3Var.m() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + m, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.E;
    }

    public CharSequence getSubtitle() {
        if (this.A) {
            return this.y.P();
        }
        return null;
    }

    public CharSequence getTitle() {
        if (this.A) {
            return this.x.P();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.P;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.x.O();
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.x.S();
    }

    final int i(View view) {
        return ((getHeight() - l(view).b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c(appBarLayout);
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.M == null) {
                this.M = new c();
            }
            appBarLayout.e(this.M);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.x.Z(configuration);
        if (this.O != configuration.orientation && this.V && this.x.H() == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.getPendingAction() == 0) {
                    appBarLayout.setPendingAction(2);
                }
            }
        }
        this.O = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.f fVar = this.M;
        if (fVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).A(fVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bf3 bf3Var = this.Q;
        if (bf3Var != null) {
            int m = bf3Var.m();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < m) {
                    ab3.U(childAt, m);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            l(getChildAt(i6)).d();
        }
        x(i, i2, i3, i4, false);
        y();
        w();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            l(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        d();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        bf3 bf3Var = this.Q;
        int m = bf3Var != null ? bf3Var.m() : 0;
        if ((mode == 0 || this.S) && m > 0) {
            this.R = m;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + m, 1073741824));
        }
        y();
        if (!this.A || TextUtils.isEmpty(this.x.P())) {
            collapsingToolbarLayout = this;
        } else {
            int measuredHeight = getMeasuredHeight();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.x(0, 0, getMeasuredWidth(), measuredHeight, true);
            int B = (int) (collapsingToolbarLayout.R + collapsingToolbarLayout.s + collapsingToolbarLayout.x.B() + (TextUtils.isEmpty(collapsingToolbarLayout.y.P()) ? 0.0f : collapsingToolbarLayout.v + collapsingToolbarLayout.y.B()) + collapsingToolbarLayout.u);
            if (B > measuredHeight) {
                collapsingToolbarLayout.W = B - measuredHeight;
            } else {
                collapsingToolbarLayout.W = 0;
            }
            if (collapsingToolbarLayout.V) {
                if (collapsingToolbarLayout.x.A() > 1) {
                    int z = collapsingToolbarLayout.x.z();
                    if (z > 1) {
                        collapsingToolbarLayout.T = Math.round(collapsingToolbarLayout.x.B()) * (z - 1);
                    } else {
                        collapsingToolbarLayout.T = 0;
                    }
                }
                if (collapsingToolbarLayout.y.A() > 1) {
                    int z2 = collapsingToolbarLayout.y.z();
                    if (z2 > 1) {
                        collapsingToolbarLayout.U = Math.round(collapsingToolbarLayout.y.B()) * (z2 - 1);
                    } else {
                        collapsingToolbarLayout.U = 0;
                    }
                }
            }
            int i3 = collapsingToolbarLayout.W;
            int i4 = collapsingToolbarLayout.T;
            int i5 = collapsingToolbarLayout.U;
            if (i3 + i4 + i5 > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight + i3 + i4 + i5, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.o;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.p;
            if (view == null || view == collapsingToolbarLayout) {
                setMinimumHeight(h(viewGroup));
            } else {
                setMinimumHeight(h(view));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.D;
        if (drawable != null) {
            t(drawable, i, i2);
        }
    }

    bf3 p(bf3 bf3Var) {
        bf3 bf3Var2 = getFitsSystemWindows() ? bf3Var : null;
        if (!sx1.a(this.Q, bf3Var2)) {
            this.Q = bf3Var2;
            requestLayout();
        }
        return bf3Var.c();
    }

    public void q(boolean z, boolean z2) {
        if (this.G != z) {
            if (z2) {
                a(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.G = z;
        }
    }

    public void setCollapsedSubtitleTextAppearance(int i) {
        this.y.j0(i);
    }

    public void setCollapsedSubtitleTextColor(int i) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedSubtitleTextSize(float f) {
        this.y.n0(f);
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        this.y.o0(typeface);
    }

    public void setCollapsedTitleGravity(int i) {
        this.x.m0(i);
        this.y.m0(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.x.j0(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextSize(float f) {
        this.x.n0(f);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.x.o0(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.D;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.D = mutate;
            if (mutate != null) {
                t(mutate, getWidth(), getHeight());
                this.D.setCallback(this);
                this.D.setAlpha(this.F);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    public void setExpandedSubtitleColor(int i) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedSubtitleTextAppearance(int i) {
        this.y.w0(i);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        this.y.y0(colorStateList);
    }

    public void setExpandedSubtitleTextSize(float f) {
        this.y.A0(f);
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        this.y.B0(typeface);
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.x.z0(i);
        this.y.z0(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.u = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.t = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.r = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.s = i;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i) {
        this.v = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.x.w0(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.x.y0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f) {
        this.x.A0(f);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.x.B0(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.V = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.S = z;
    }

    public void setHyphenationFrequency(int i) {
        this.x.G0(i);
    }

    public void setLineSpacingAdd(float f) {
        this.x.I0(f);
    }

    public void setLineSpacingMultiplier(float f) {
        this.x.J0(f);
    }

    public void setMaxLines(int i) {
        this.x.v0(i);
        this.y.v0(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.x.L0(z);
    }

    void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.F) {
            if (this.D != null && (viewGroup = this.o) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.F = i;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.I = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.L != i) {
            this.L = i;
            w();
        }
    }

    public void setScrimsShown(boolean z) {
        q(z, isLaidOut() && !isInEditMode());
    }

    public void setStaticLayoutBuilderConfigurer(d dVar) {
        this.x.N0(dVar);
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.E;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.E = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.E.setState(getDrawableState());
                }
                rh0.m(this.E, getLayoutDirection());
                this.E.setVisible(getVisibility() == 0, false);
                this.E.setCallback(this);
                this.E.setAlpha(this.F);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.y.O0(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.x.O0(charSequence);
        s();
    }

    public void setTitleCollapseMode(int i) {
        this.P = i;
        boolean m = m();
        this.x.E0(m);
        this.y.E0(m);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            c((AppBarLayout) parent);
        }
        if (m && this.D == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        this.x.Q0(truncateAt);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.A) {
            this.A = z;
            s();
            v();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.x.K0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.E;
        if (drawable != null && drawable.isVisible() != z) {
            this.E.setVisible(z, false);
        }
        Drawable drawable2 = this.D;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.D.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.D || drawable == this.E;
    }

    final void w() {
        if (this.D == null && this.E == null) {
            return;
        }
        setScrimsShown(getHeight() + this.N < getScrimVisibleHeightTrigger());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CollapsingToolbarLayout(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.y.l0(colorStateList);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.x.l0(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class LayoutParams extends FrameLayout.LayoutParams {
        int a;
        float b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tb2.W2);
            this.a = obtainStyledAttributes.getInt(tb2.X2, 0);
            a(obtainStyledAttributes.getFloat(tb2.Y2, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public void a(float f) {
            this.b = f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
            this.b = 0.5f;
        }
    }
}
