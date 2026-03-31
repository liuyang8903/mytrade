package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.b52;
import defpackage.hj1;
import defpackage.i80;
import defpackage.ip2;
import defpackage.jp2;
import defpackage.lf2;
import defpackage.m92;
import defpackage.mp2;
import defpackage.n21;
import defpackage.pm1;
import defpackage.q5;
import defpackage.rm1;
import defpackage.s92;
import defpackage.u5;
import defpackage.xa2;
import defpackage.yi1;
import defpackage.zi1;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class e {
    static final TimeInterpolator C = q5.c;
    private static final int D = m92.V;
    private static final int E = m92.f0;
    private static final int F = m92.W;
    private static final int G = m92.d0;
    static final int[] H = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] I = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] J = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] K = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] L = {R.attr.state_enabled};
    static final int[] M = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;
    jp2 a;
    yi1 b;
    Drawable c;
    com.google.android.material.floatingactionbutton.c d;
    Drawable e;
    boolean f;
    float h;
    float i;
    float j;
    int k;
    private StateListAnimator l;
    private Animator m;
    private pm1 n;
    private pm1 o;
    private int q;
    private ArrayList s;
    private ArrayList t;
    private ArrayList u;
    final FloatingActionButton v;
    final ip2 w;
    boolean g = true;
    private float p = 1.0f;
    private int r = 0;
    private final Rect x = new Rect();
    private final RectF y = new RectF();
    private final RectF z = new RectF();
    private final Matrix A = new Matrix();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        private boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ g c;

        a(boolean z, g gVar) {
            this.b = z;
            this.c = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.r = 0;
            e.this.m = null;
            if (this.a) {
                return;
            }
            FloatingActionButton floatingActionButton = e.this.v;
            boolean z = this.b;
            floatingActionButton.b(z ? 8 : 4, z);
            g gVar = this.c;
            if (gVar != null) {
                gVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.v.b(0, this.b);
            e.this.r = 1;
            e.this.m = animator;
            this.a = false;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ g b;

        b(boolean z, g gVar) {
            this.a = z;
            this.b = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.r = 0;
            e.this.m = null;
            g gVar = this.b;
            if (gVar != null) {
                gVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.v.b(0, this.a);
            e.this.r = 2;
            e.this.m = animator;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends hj1 {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            e.this.p = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements TypeEvaluator {
        final FloatEvaluator a = new FloatEvaluator();

        d() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f, Float f2, Float f3) {
            float floatValue = this.a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    static class C0073e extends yi1 {
        C0073e(jp2 jp2Var) {
            super(jp2Var);
        }

        @Override // defpackage.yi1, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface f {
        void a();

        void b();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface g {
        void a();

        void b();
    }

    e(FloatingActionButton floatingActionButton, ip2 ip2Var) {
        this.v = floatingActionButton;
        this.w = ip2Var;
    }

    private boolean Z() {
        return this.v.isLaidOut() && !this.v.isInEditMode();
    }

    public static /* synthetic */ void a(e eVar, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Matrix matrix, ValueAnimator valueAnimator) {
        eVar.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eVar.v.setAlpha(q5.b(f2, f3, 0.0f, 0.2f, floatValue));
        eVar.v.setScaleX(q5.a(f4, f5, floatValue));
        eVar.v.setScaleY(q5.a(f6, f5, floatValue));
        eVar.p = q5.a(f7, f8, floatValue);
        eVar.h(q5.a(f7, f8, floatValue), matrix);
        eVar.v.setImageMatrix(matrix);
    }

    private void e0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new d());
    }

    private void h(float f2, Matrix matrix) {
        matrix.reset();
        if (this.v.getDrawable() == null || this.q == 0) {
            return;
        }
        RectF rectF = this.y;
        RectF rectF2 = this.z;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i = this.q;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.q;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    private AnimatorSet i(pm1 pm1Var, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        pm1Var.h("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        pm1Var.h("scale").a(ofFloat2);
        e0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        pm1Var.h("scale").a(ofFloat3);
        e0(ofFloat3);
        arrayList.add(ofFloat3);
        h(f4, this.A);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.v, new n21(), new c(), new Matrix(this.A));
        pm1Var.h("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        u5.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet k(final float f2, final float f3, final float f4, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.v.getAlpha();
        final float scaleX = this.v.getScaleX();
        final float scaleY = this.v.getScaleY();
        final float f5 = this.p;
        final Matrix matrix = new Matrix(this.A);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(e.this, alpha, f2, scaleX, f3, scaleY, f5, f4, matrix, valueAnimator);
            }
        });
        arrayList.add(ofFloat);
        u5.a(animatorSet, arrayList);
        animatorSet.setDuration(rm1.f(this.v.getContext(), i, this.v.getContext().getResources().getInteger(xa2.b)));
        animatorSet.setInterpolator(rm1.g(this.v.getContext(), i2, q5.b));
        return animatorSet;
    }

    private StateListAnimator l(float f2, float f3, float f4) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(H, m(f2, f4));
        stateListAnimator.addState(I, m(f2, f3));
        stateListAnimator.addState(J, m(f2, f3));
        stateListAnimator.addState(K, m(f2, f3));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.v, "elevation", f2).setDuration(0L));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.v;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(L, animatorSet);
        stateListAnimator.addState(M, m(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator m(float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.v, "elevation", f2).setDuration(0L)).with(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f3).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        yi1 n = n();
        this.b = n;
        n.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.W(this.v.getContext());
        if (i > 0) {
            this.d = j(i, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) b52.g(this.d), (Drawable) b52.g(this.b)});
        } else {
            this.d = null;
            drawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(lf2.d(colorStateList2), drawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    boolean B() {
        return this.v.getVisibility() == 0 ? this.r == 1 : this.r != 2;
    }

    boolean C() {
        return this.v.getVisibility() != 0 ? this.r == 2 : this.r != 1;
    }

    void D() {
        yi1 yi1Var = this.b;
        if (yi1Var != null) {
            zi1.f(this.v, yi1Var);
        }
    }

    void E() {
        c0();
    }

    void F() {
        ViewTreeObserver viewTreeObserver = this.v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void G(float f2, float f3, float f4) {
        if (this.v.getStateListAnimator() == this.l) {
            StateListAnimator l = l(f2, f3, f4);
            this.l = l;
            this.v.setStateListAnimator(l);
        }
        if (Y()) {
            c0();
        }
    }

    void H(Rect rect) {
        b52.h(this.e, "Didn't initialize content background");
        if (!Y()) {
            this.w.b(this.e);
        } else {
            this.w.b(new InsetDrawable(this.e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void I() {
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((f) obj).b();
            }
        }
    }

    void J() {
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((f) obj).a();
            }
        }
    }

    void K(ColorStateList colorStateList) {
        yi1 yi1Var = this.b;
        if (yi1Var != null) {
            yi1Var.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.d;
        if (cVar != null) {
            cVar.c(colorStateList);
        }
    }

    void L(PorterDuff.Mode mode) {
        yi1 yi1Var = this.b;
        if (yi1Var != null) {
            yi1Var.setTintMode(mode);
        }
    }

    final void M(float f2) {
        if (this.h != f2) {
            this.h = f2;
            G(f2, this.i, this.j);
        }
    }

    void N(boolean z) {
        this.f = z;
    }

    final void O(pm1 pm1Var) {
        this.o = pm1Var;
    }

    final void P(float f2) {
        if (this.i != f2) {
            this.i = f2;
            G(this.h, f2, this.j);
        }
    }

    final void Q(float f2) {
        this.p = f2;
        Matrix matrix = this.A;
        h(f2, matrix);
        this.v.setImageMatrix(matrix);
    }

    final void R(int i) {
        if (this.q != i) {
            this.q = i;
            b0();
        }
    }

    void S(int i) {
        this.k = i;
    }

    final void T(float f2) {
        if (this.j != f2) {
            this.j = f2;
            G(this.h, this.i, f2);
        }
    }

    void U(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(lf2.d(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(lf2.d(colorStateList));
        }
    }

    void V(boolean z) {
        this.g = z;
        c0();
    }

    final void W(jp2 jp2Var) {
        this.a = jp2Var;
        yi1 yi1Var = this.b;
        if (yi1Var != null) {
            yi1Var.setShapeAppearanceModel(jp2Var);
        }
        Object obj = this.c;
        if (obj instanceof mp2) {
            ((mp2) obj).setShapeAppearanceModel(jp2Var);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.d;
        if (cVar != null) {
            cVar.f(jp2Var);
        }
    }

    final void X(pm1 pm1Var) {
        this.n = pm1Var;
    }

    boolean Y() {
        return this.w.c() || z();
    }

    void a0(g gVar, boolean z) {
        e eVar;
        AnimatorSet k;
        if (C()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        int i = 0;
        boolean z2 = this.n == null;
        if (!Z()) {
            this.v.b(0, z);
            this.v.setAlpha(1.0f);
            this.v.setScaleY(1.0f);
            this.v.setScaleX(1.0f);
            Q(1.0f);
            if (gVar != null) {
                gVar.a();
                return;
            }
            return;
        }
        if (this.v.getVisibility() != 0) {
            this.v.setAlpha(0.0f);
            this.v.setScaleY(z2 ? 0.4f : 0.0f);
            this.v.setScaleX(z2 ? 0.4f : 0.0f);
            Q(z2 ? 0.4f : 0.0f);
        }
        pm1 pm1Var = this.n;
        if (pm1Var != null) {
            k = i(pm1Var, 1.0f, 1.0f, 1.0f);
            eVar = this;
        } else {
            eVar = this;
            k = eVar.k(1.0f, 1.0f, 1.0f, D, E);
        }
        k.addListener(new b(z, gVar));
        ArrayList arrayList = eVar.s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k.addListener((Animator.AnimatorListener) obj);
            }
        }
        k.start();
    }

    final void b0() {
        Q(this.p);
    }

    final void c0() {
        Rect rect = this.x;
        t(rect);
        H(rect);
        this.w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d0(float f2) {
        yi1 yi1Var = this.b;
        if (yi1Var != null) {
            yi1Var.h0(f2);
        }
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(animatorListener);
    }

    void f(Animator.AnimatorListener animatorListener) {
        if (this.s == null) {
            this.s = new ArrayList();
        }
        this.s.add(animatorListener);
    }

    void g(f fVar) {
        if (this.u == null) {
            this.u = new ArrayList();
        }
        this.u.add(fVar);
    }

    com.google.android.material.floatingactionbutton.c j(int i, ColorStateList colorStateList) {
        Context context = this.v.getContext();
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c((jp2) b52.g(this.a));
        cVar.e(i80.c(context, s92.e), i80.c(context, s92.d), i80.c(context, s92.b), i80.c(context, s92.c));
        cVar.d(i);
        cVar.c(colorStateList);
        return cVar;
    }

    yi1 n() {
        return new C0073e((jp2) b52.g(this.a));
    }

    final Drawable o() {
        return this.e;
    }

    float p() {
        return this.v.getElevation();
    }

    boolean q() {
        return this.f;
    }

    final pm1 r() {
        return this.o;
    }

    float s() {
        return this.i;
    }

    void t(Rect rect) {
        if (this.w.c()) {
            int x = x();
            int max = Math.max(x, (int) Math.ceil(this.g ? p() + this.j : 0.0f));
            int max2 = Math.max(x, (int) Math.ceil(r1 * 1.5f));
            rect.set(max, max2, max, max2);
            return;
        }
        if (!z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.k - this.v.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    float u() {
        return this.j;
    }

    final jp2 v() {
        return this.a;
    }

    final pm1 w() {
        return this.n;
    }

    int x() {
        if (this.f) {
            return Math.max((this.k - this.v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    void y(g gVar, boolean z) {
        e eVar;
        AnimatorSet k;
        if (B()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.v.b(z ? 8 : 4, z);
            if (gVar != null) {
                gVar.b();
                return;
            }
            return;
        }
        pm1 pm1Var = this.o;
        if (pm1Var != null) {
            k = i(pm1Var, 0.0f, 0.0f, 0.0f);
            eVar = this;
        } else {
            eVar = this;
            k = eVar.k(0.0f, 0.4f, 0.4f, F, G);
        }
        k.addListener(new a(z, gVar));
        ArrayList arrayList = eVar.t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k.addListener((Animator.AnimatorListener) obj);
            }
        }
        k.start();
    }

    final boolean z() {
        return this.f && this.v.getSizeDimension() < this.k;
    }
}
