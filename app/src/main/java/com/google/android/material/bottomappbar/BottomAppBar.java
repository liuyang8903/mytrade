package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.bf3;
import defpackage.f43;
import defpackage.f92;
import defpackage.he3;
import defpackage.lb2;
import defpackage.m92;
import defpackage.q5;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.vc3;
import defpackage.y92;
import defpackage.yi1;
import defpackage.zi1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final int I0 = lb2.C;
    private static final int J0 = m92.V;
    private static final int K0 = m92.f0;
    private boolean A0;
    private boolean B0;
    private Behavior C0;
    private int D0;
    private int E0;
    private int F0;
    AnimatorListenerAdapter G0;
    f43 H0;
    private Integer i0;
    private final yi1 j0;
    private Animator k0;
    private Animator l0;
    private int m0;
    private int n0;
    private int o0;
    private final int p0;
    private int q0;
    private int r0;
    private final boolean s0;
    private boolean t0;
    private final boolean u0;
    private final boolean v0;
    private final boolean w0;
    private int x0;
    private ArrayList y0;
    private int z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o;
        boolean p;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o);
            parcel.writeInt(this.p ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readInt();
            this.p = parcel.readInt() != 0;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.A0) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.Q0(bottomAppBar.m0, BottomAppBar.this.B0);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements f43 {
        b() {
        }

        @Override // defpackage.f43
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.j0.j0((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.o0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // defpackage.f43
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.o0 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().m() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().s(translationX);
                BottomAppBar.this.j0.invalidateSelf();
            }
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().f() != max) {
                BottomAppBar.this.getTopEdgeTreatment().n(max);
                BottomAppBar.this.j0.invalidateSelf();
            }
            BottomAppBar.this.j0.j0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements vc3.d {
        c() {
        }

        @Override // vc3.d
        public bf3 a(View view, bf3 bf3Var, vc3.e eVar) {
            boolean z;
            if (BottomAppBar.this.u0) {
                BottomAppBar.this.D0 = bf3Var.j();
            }
            boolean z2 = false;
            if (BottomAppBar.this.v0) {
                z = BottomAppBar.this.F0 != bf3Var.k();
                BottomAppBar.this.F0 = bf3Var.k();
            } else {
                z = false;
            }
            if (BottomAppBar.this.w0) {
                boolean z3 = BottomAppBar.this.E0 != bf3Var.l();
                BottomAppBar.this.E0 = bf3Var.l();
                z2 = z3;
            }
            if (!z && !z2) {
                return bf3Var;
            }
            BottomAppBar.this.F0();
            BottomAppBar.this.V0();
            BottomAppBar.this.U0();
            return bf3Var;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.J0();
            BottomAppBar.this.k0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.K0();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends FloatingActionButton.b {
        final /* synthetic */ int a;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.J0();
            }
        }

        e(int i) {
            this.a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.O0(this.a));
            floatingActionButton.q(new a());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.J0();
            BottomAppBar.this.A0 = false;
            BottomAppBar.this.l0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.K0();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g extends AnimatorListenerAdapter {
        public boolean a;
        final /* synthetic */ ActionMenuView b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        g(ActionMenuView actionMenuView, int i, boolean z) {
            this.b = actionMenuView;
            this.c = i;
            this.d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            boolean z = BottomAppBar.this.z0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.T0(bottomAppBar.z0);
            BottomAppBar.this.Z0(this.b, this.c, this.d, z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class h implements Runnable {
        final /* synthetic */ ActionMenuView m;
        final /* synthetic */ int n;
        final /* synthetic */ boolean o;

        h(ActionMenuView actionMenuView, int i, boolean z) {
            this.m = actionMenuView;
            this.n = i;
            this.o = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.setTranslationX(BottomAppBar.this.N0(r0, this.n, this.o));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.G0.onAnimationStart(animator);
            FloatingActionButton L0 = BottomAppBar.this.L0();
            if (L0 != null) {
                L0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.G0);
        floatingActionButton.f(new i());
        floatingActionButton.g(this.H0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        Animator animator = this.l0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.k0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void H0(int i2, List list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(L0(), "translationX", O0(i2));
        ofFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(ofFloat);
    }

    private void I0(int i2, boolean z, List list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        ofFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - N0(actionMenuView, i2, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            ofFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            ofFloat2.addListener(new g(actionMenuView, i2, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(ofFloat2, ofFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        ArrayList arrayList;
        int i2 = this.x0 - 1;
        this.x0 = i2;
        if (i2 != 0 || (arrayList = this.y0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        ArrayList arrayList;
        int i2 = this.x0;
        this.x0 = i2 + 1;
        if (i2 != 0 || (arrayList = this.y0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton L0() {
        View M0 = M0();
        if (M0 instanceof FloatingActionButton) {
            return (FloatingActionButton) M0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View M0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).w(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float O0(int i2) {
        boolean m = vc3.m(this);
        if (i2 != 1) {
            return 0.0f;
        }
        return ((getMeasuredWidth() / 2) - ((m ? this.F0 : this.E0) + ((this.q0 == -1 || M0() == null) ? this.p0 : (r6.getMeasuredWidth() / 2) + this.q0))) * (m ? -1 : 1);
    }

    private boolean P0() {
        FloatingActionButton L0 = L0();
        return L0 != null && L0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0(int i2, boolean z) {
        if (!isLaidOut()) {
            this.A0 = false;
            T0(this.z0);
            return;
        }
        Animator animator = this.l0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!P0()) {
            i2 = 0;
            z = false;
        }
        I0(i2, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.l0 = animatorSet;
        animatorSet.addListener(new f());
        this.l0.start();
    }

    private void R0(int i2) {
        if (this.m0 == i2 || !isLaidOut()) {
            return;
        }
        Animator animator = this.k0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.n0 == 1) {
            H0(i2, arrayList);
        } else {
            G0(i2, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(rm1.g(getContext(), K0, q5.a));
        this.k0 = animatorSet;
        animatorSet.addListener(new d());
        this.k0.start();
    }

    private Drawable S0(Drawable drawable) {
        if (drawable == null || this.i0 == null) {
            return drawable;
        }
        Drawable r = rh0.r(drawable.mutate());
        r.setTint(this.i0.intValue());
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.l0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (P0()) {
            Y0(actionMenuView, this.m0, this.B0);
        } else {
            Y0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        getTopEdgeTreatment().s(getFabTranslationX());
        this.j0.j0((this.B0 && P0() && this.o0 == 1) ? 1.0f : 0.0f);
        View M0 = M0();
        if (M0 != null) {
            M0.setTranslationY(getFabTranslationY());
            M0.setTranslationX(getFabTranslationX());
        }
    }

    private void Y0(ActionMenuView actionMenuView, int i2, boolean z) {
        Z0(actionMenuView, i2, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0(ActionMenuView actionMenuView, int i2, boolean z, boolean z2) {
        h hVar = new h(actionMenuView, i2, z);
        if (z2) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a1(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
        eVar.d = 17;
        int i2 = bottomAppBar.o0;
        if (i2 == 1) {
            eVar.d = 17 | 48;
        }
        if (i2 == 0) {
            eVar.d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.D0;
    }

    private int getFabAlignmentAnimationDuration() {
        return rm1.f(getContext(), J0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return O0(this.m0);
    }

    private float getFabTranslationY() {
        if (this.o0 == 1) {
            return -getTopEdgeTreatment().f();
        }
        return M0() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.E0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.bottomappbar.a getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.a) this.j0.K().p();
    }

    protected void G0(int i2, List list) {
        FloatingActionButton L0 = L0();
        if (L0 == null || L0.m()) {
            return;
        }
        K0();
        L0.k(new e(i2));
    }

    protected int N0(ActionMenuView actionMenuView, int i2, boolean z) {
        int i3 = 0;
        if (this.r0 != 1 && (i2 != 1 || !z)) {
            return 0;
        }
        boolean m = vc3.m(this);
        int measuredWidth = m ? getMeasuredWidth() : 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).a & 8388615) == 8388611) {
                measuredWidth = m ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = m ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i5 = m ? this.E0 : -this.F0;
        if (getNavigationIcon() == null) {
            i3 = getResources().getDimensionPixelOffset(y92.C);
            if (!m) {
                i3 = -i3;
            }
        }
        return measuredWidth - ((right + i5) + i3);
    }

    public void T0(int i2) {
        if (i2 != 0) {
            this.z0 = 0;
            getMenu().clear();
            z(i2);
        }
    }

    public void W0(int i2, int i3) {
        this.z0 = i3;
        this.A0 = true;
        Q0(i2, this.B0);
        R0(i2);
        this.m0 = i2;
    }

    boolean X0(int i2) {
        float f2 = i2;
        if (f2 == getTopEdgeTreatment().k()) {
            return false;
        }
        getTopEdgeTreatment().r(f2);
        this.j0.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.j0.O();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f();
    }

    public int getFabAlignmentMode() {
        return this.m0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.q0;
    }

    public int getFabAnchorMode() {
        return this.o0;
    }

    public int getFabAnimationMode() {
        return this.n0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().h();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().i();
    }

    public boolean getHideOnScroll() {
        return this.t0;
    }

    public int getMenuAlignmentMode() {
        return this.r0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zi1.f(this, this.j0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            F0();
            V0();
            final View M0 = M0();
            if (M0 != null && M0.isLaidOut()) {
                M0.post(new Runnable() { // from class: cg
                    @Override // java.lang.Runnable
                    public final void run() {
                        M0.requestLayout();
                    }
                });
            }
        }
        U0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.m0 = savedState.o;
        this.B0 = savedState.p;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o = this.m0;
        savedState.p = this.B0;
        return savedState;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.j0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().n(f2);
            this.j0.invalidateSelf();
            V0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        this.j0.h0(f2);
        getBehavior().R(this, this.j0.J() - this.j0.I());
    }

    public void setFabAlignmentMode(int i2) {
        W0(i2, 0);
    }

    public void setFabAlignmentModeEndMargin(int i2) {
        if (this.q0 != i2) {
            this.q0 = i2;
            V0();
        }
    }

    public void setFabAnchorMode(int i2) {
        this.o0 = i2;
        V0();
        View M0 = M0();
        if (M0 != null) {
            a1(this, M0);
            M0.requestLayout();
            this.j0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i2) {
        this.n0 = i2;
    }

    void setFabCornerSize(float f2) {
        if (f2 != getTopEdgeTreatment().g()) {
            getTopEdgeTreatment().o(f2);
            this.j0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().p(f2);
            this.j0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().q(f2);
            this.j0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.t0 = z;
    }

    public void setMenuAlignmentMode(int i2) {
        if (this.r0 != i2) {
            this.r0 = i2;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                Y0(actionMenuView, this.m0, P0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(S0(drawable));
    }

    public void setNavigationIconTint(int i2) {
        this.i0 = Integer.valueOf(i2);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BottomAppBar(android.content.Context r13, android.util.AttributeSet r14, int r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.C0 == null) {
            this.C0 = new Behavior();
        }
        return this.C0;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        private final Rect B;
        private WeakReference C;
        private int D;
        private final View.OnLayoutChangeListener E;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.C.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.h(Behavior.this.B);
                    int height2 = Behavior.this.B.height();
                    bottomAppBar.X0(height2);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.B)));
                    height = height2;
                }
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
                if (Behavior.this.D == 0) {
                    if (bottomAppBar.o0 == 1) {
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(y92.w0) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) eVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) eVar).rightMargin = bottomAppBar.getRightInset();
                    if (vc3.m(view)) {
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin += bottomAppBar.p0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin += bottomAppBar.p0;
                    }
                }
                bottomAppBar.V0();
            }
        }

        public Behavior() {
            this.E = new a();
            this.B = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean p(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.C = new WeakReference(bottomAppBar);
            View M0 = bottomAppBar.M0();
            if (M0 != null && !M0.isLaidOut()) {
                BottomAppBar.a1(bottomAppBar, M0);
                this.D = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.e) M0.getLayoutParams())).bottomMargin;
                if (M0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) M0;
                    if (bottomAppBar.o0 == 0 && bottomAppBar.s0) {
                        floatingActionButton.setElevation(0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(f92.f);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(f92.e);
                    }
                    bottomAppBar.E0(floatingActionButton);
                }
                M0.addOnLayoutChangeListener(this.E);
                bottomAppBar.V0();
            }
            coordinatorLayout.M(bottomAppBar, i);
            return super.p(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b0, reason: merged with bridge method [inline-methods] */
        public boolean E(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.E(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.E = new a();
            this.B = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
