package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.fj1;
import defpackage.h42;
import defpackage.la2;
import defpackage.ph0;
import defpackage.pm1;
import defpackage.q00;
import defpackage.q5;
import defpackage.qm1;
import defpackage.t7;
import defpackage.u5;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    private final Rect o;
    private final RectF p;
    private final RectF q;
    private final int[] r;
    private float s;
    private float t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ View c;

        a(boolean z, View view, View view2) {
            this.a = z;
            this.b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            this.b.setVisibility(4);
            this.c.setAlpha(1.0f);
            this.c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a) {
                this.b.setVisibility(0);
                this.c.setAlpha(0.0f);
                this.c.setVisibility(4);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        b(View view) {
            this.a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.invalidate();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ com.google.android.material.circularreveal.c a;
        final /* synthetic */ Drawable b;

        c(com.google.android.material.circularreveal.c cVar, Drawable drawable) {
            this.a = cVar;
            this.b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(this.b);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends AnimatorListenerAdapter {
        final /* synthetic */ com.google.android.material.circularreveal.c a;

        d(com.google.android.material.circularreveal.c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.e revealInfo = this.a.getRevealInfo();
            revealInfo.c = Float.MAX_VALUE;
            this.a.setRevealInfo(revealInfo);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class e {
        public pm1 a;
        public h42 b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.o = new Rect();
        this.p = new RectF();
        this.q = new RectF();
        this.r = new int[2];
    }

    private ViewGroup O(View view) {
        View findViewById = view.findViewById(la2.E);
        return findViewById != null ? j0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? j0(((ViewGroup) view).getChildAt(0)) : j0(view);
    }

    private void P(View view, e eVar, qm1 qm1Var, qm1 qm1Var2, float f, float f2, float f3, float f4, RectF rectF) {
        float W = W(eVar, qm1Var, f, f3);
        float W2 = W(eVar, qm1Var2, f2, f4);
        Rect rect = this.o;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.p;
        rectF2.set(rect);
        RectF rectF3 = this.q;
        X(view, rectF3);
        rectF3.offset(W, W2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void Q(View view, RectF rectF) {
        X(view, rectF);
        rectF.offset(this.s, this.t);
    }

    private Pair R(float f, float f2, boolean z, e eVar) {
        qm1 h;
        qm1 h2;
        if (f == 0.0f || f2 == 0.0f) {
            h = eVar.a.h("translationXLinear");
            h2 = eVar.a.h("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            h = eVar.a.h("translationXCurveDownwards");
            h2 = eVar.a.h("translationYCurveDownwards");
        } else {
            h = eVar.a.h("translationXCurveUpwards");
            h2 = eVar.a.h("translationYCurveUpwards");
        }
        return new Pair(h, h2);
    }

    private float S(View view, View view2, h42 h42Var) {
        RectF rectF = this.p;
        RectF rectF2 = this.q;
        Q(view, rectF);
        X(view2, rectF2);
        rectF2.offset(-U(view, view2, h42Var), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float T(View view, View view2, h42 h42Var) {
        RectF rectF = this.p;
        RectF rectF2 = this.q;
        Q(view, rectF);
        X(view2, rectF2);
        rectF2.offset(0.0f, -V(view, view2, h42Var));
        return rectF.centerY() - rectF2.top;
    }

    private float U(View view, View view2, h42 h42Var) {
        float centerX;
        float centerX2;
        float f;
        RectF rectF = this.p;
        RectF rectF2 = this.q;
        Q(view, rectF);
        X(view2, rectF2);
        int i = h42Var.a & 7;
        if (i == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else {
            if (i != 5) {
                f = 0.0f;
                return f + h42Var.b;
            }
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f = centerX - centerX2;
        return f + h42Var.b;
    }

    private float V(View view, View view2, h42 h42Var) {
        float centerY;
        float centerY2;
        float f;
        RectF rectF = this.p;
        RectF rectF2 = this.q;
        Q(view, rectF);
        X(view2, rectF2);
        int i = h42Var.a & 112;
        if (i == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else {
            if (i != 80) {
                f = 0.0f;
                return f + h42Var.c;
            }
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f = centerY - centerY2;
        return f + h42Var.c;
    }

    private float W(e eVar, qm1 qm1Var, float f, float f2) {
        long c2 = qm1Var.c();
        long d2 = qm1Var.d();
        qm1 h = eVar.a.h("expansion");
        return q5.a(f, f2, qm1Var.e().getInterpolation((((h.c() + h.d()) + 17) - c2) / d2));
    }

    private void X(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.r);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void Y(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ViewGroup O;
        ObjectAnimator ofFloat;
        if ((view2 instanceof ViewGroup) && (O = O(view2)) != null) {
            if (z) {
                if (!z2) {
                    q00.a.set(O, Float.valueOf(0.0f));
                }
                ofFloat = ObjectAnimator.ofFloat(O, (Property<ViewGroup, Float>) q00.a, 1.0f);
            } else {
                ofFloat = ObjectAnimator.ofFloat(O, (Property<ViewGroup, Float>) q00.a, 0.0f);
            }
            eVar.a.h("contentFade").a(ofFloat);
            list.add(ofFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            int h0 = h0(view);
            int i = 16777215 & h0;
            if (z) {
                if (!z2) {
                    cVar.setCircularRevealScrimColor(h0);
                }
                ofInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.a, i);
            } else {
                ofInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.a, h0);
            }
            ofInt.setEvaluator(t7.b());
            eVar.a.h("color").a(ofInt);
            list.add(ofInt);
        }
    }

    private void a0(View view, View view2, boolean z, e eVar, List list) {
        float U = U(view, view2, eVar.b);
        float V = V(view, view2, eVar.b);
        Pair R = R(U, V, z, eVar);
        qm1 qm1Var = (qm1) R.first;
        qm1 qm1Var2 = (qm1) R.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            U = this.s;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, U);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            V = this.t;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, V);
        qm1Var.a(ofFloat);
        qm1Var2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private void b0(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofFloat;
        float elevation = view2.getElevation() - view.getElevation();
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        eVar.a.h("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c0(View view, View view2, boolean z, boolean z2, e eVar, float f, float f2, List list, List list2) {
        Animator animator;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            float S = S(view, view2, eVar.b);
            float T = T(view, view2, eVar.b);
            ((FloatingActionButton) view).h(this.o);
            float width = this.o.width() / 2.0f;
            qm1 h = eVar.a.h("expansion");
            if (z) {
                if (!z2) {
                    cVar.setRevealInfo(new c.e(S, T, width));
                }
                if (z2) {
                    width = cVar.getRevealInfo().c;
                }
                animator = com.google.android.material.circularreveal.a.a(cVar, S, T, fj1.c(S, T, 0.0f, 0.0f, f, f2));
                animator.addListener(new d(cVar));
                f0(view2, h.c(), (int) S, (int) T, width, list);
            } else {
                float f3 = cVar.getRevealInfo().c;
                Animator a2 = com.google.android.material.circularreveal.a.a(cVar, S, T, width);
                int i = (int) S;
                int i2 = (int) T;
                f0(view2, h.c(), i, i2, f3, list);
                e0(view2, h.c(), h.d(), eVar.a.i(), i, i2, width, list);
                animator = a2;
            }
            h.a(animator);
            list.add(animator);
            list2.add(com.google.android.material.circularreveal.a.b(cVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d0(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof com.google.android.material.circularreveal.c) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z) {
                if (!z2) {
                    drawable.setAlpha(255);
                }
                ofInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) ph0.a, 0);
            } else {
                ofInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) ph0.a, 255);
            }
            ofInt.addUpdateListener(new b(view2));
            eVar.a.h("iconFade").a(ofInt);
            list.add(ofInt);
            list2.add(new c(cVar, drawable));
        }
    }

    private void e0(View view, long j, long j2, long j3, int i, int i2, float f, List list) {
        long j4 = j + j2;
        if (j4 < j3) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(j4);
            createCircularReveal.setDuration(j3 - j4);
            list.add(createCircularReveal);
        }
    }

    private void f0(View view, long j, int i, int i2, float f, List list) {
        if (j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    private void g0(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2, RectF rectF) {
        qm1 qm1Var;
        qm1 qm1Var2;
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float U = U(view, view2, eVar.b);
        float V = V(view, view2, eVar.b);
        Pair R = R(U, V, z, eVar);
        qm1 qm1Var3 = (qm1) R.first;
        qm1 qm1Var4 = (qm1) R.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-U);
                view2.setTranslationY(-V);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            qm1Var = qm1Var4;
            qm1Var2 = qm1Var3;
            P(view2, eVar, qm1Var2, qm1Var, -U, -V, 0.0f, 0.0f, rectF);
        } else {
            qm1Var = qm1Var4;
            qm1Var2 = qm1Var3;
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -U);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -V);
        }
        qm1Var2.a(ofFloat);
        qm1Var.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private int h0(View view) {
        ColorStateList backgroundTintList = view.getBackgroundTintList();
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup j0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet N(View view, View view2, boolean z, boolean z2) {
        e i0 = i0(view2.getContext(), z);
        if (z) {
            this.s = view.getTranslationX();
            this.t = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        b0(view, view2, z, z2, i0, arrayList, arrayList2);
        RectF rectF = this.p;
        g0(view, view2, z, z2, i0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        a0(view, view2, z, i0, arrayList);
        d0(view, view2, z, z2, i0, arrayList, arrayList2);
        c0(view, view2, z, z2, i0, width, height, arrayList, arrayList2);
        Z(view, view2, z, z2, i0, arrayList, arrayList2);
        Y(view, view2, z, z2, i0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        u5.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    protected abstract e i0(Context context, boolean z);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void k(CoordinatorLayout.e eVar) {
        if (eVar.h == 0) {
            eVar.h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = new Rect();
        this.p = new RectF();
        this.q = new RectF();
        this.r = new int[2];
    }
}
