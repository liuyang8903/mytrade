package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import defpackage.dd2;
import defpackage.eo0;
import defpackage.fi0;
import defpackage.fo0;
import defpackage.if2;
import defpackage.kb;
import defpackage.q5;
import defpackage.rh0;
import defpackage.vc3;
import defpackage.wi1;
import defpackage.y23;
import defpackage.zn1;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class l {
    private final SearchView a;
    private final View b;
    private final ClippableRoundedCornerLayout c;
    private final FrameLayout d;
    private final FrameLayout e;
    private final Toolbar f;
    private final Toolbar g;
    private final LinearLayout h;
    private final TextView i;
    private final EditText j;
    private final ImageButton k;
    private final View l;
    private final TouchObserverFrameLayout m;
    private final wi1 n;
    private AnimatorSet o;
    private SearchBar p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!l.this.a.s()) {
                l.this.a.z();
            }
            l.this.a.setTransitionState(SearchView.b.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.c.setVisibility(0);
            l.this.p.m0();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.c.setVisibility(8);
            if (!l.this.a.s()) {
                l.this.a.p();
            }
            l.this.a.setTransitionState(SearchView.b.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.a.setTransitionState(SearchView.b.HIDING);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!l.this.a.s()) {
                l.this.a.z();
            }
            l.this.a.setTransitionState(SearchView.b.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.c.setVisibility(0);
            l.this.a.setTransitionState(SearchView.b.SHOWING);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.c.setVisibility(8);
            if (!l.this.a.s()) {
                l.this.a.p();
            }
            l.this.a.setTransitionState(SearchView.b.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.a.setTransitionState(SearchView.b.HIDING);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;

        e(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.d0(this.a ? 1.0f : 0.0f);
            l.this.j.setAlpha(1.0f);
            if (l.this.p != null) {
                l.this.p.getTextView().setAlpha(1.0f);
            }
            l.this.j.setClipBounds(null);
            l.this.c.a();
            if (this.a) {
                return;
            }
            l.this.n.j();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.d0(this.a ? 0.0f : 1.0f);
        }
    }

    l(SearchView searchView) {
        this.a = searchView;
        this.b = searchView.m;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.n;
        this.c = clippableRoundedCornerLayout;
        this.d = searchView.q;
        this.e = searchView.r;
        this.f = searchView.s;
        this.g = searchView.t;
        this.i = searchView.u;
        this.j = searchView.w;
        this.k = searchView.x;
        this.l = searchView.y;
        this.m = searchView.z;
        this.h = searchView.v;
        this.n = new wi1(clippableRoundedCornerLayout);
    }

    private AnimatorSet A(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        q(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(if2.a(z, q5.b));
        return animatorSet;
    }

    private AnimatorSet B(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        r(animatorSet);
        o(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(if2.a(z, q5.b));
        return animatorSet;
    }

    private Animator C(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 50L : 42L);
        ofFloat.setStartDelay(z ? 250L : 0L);
        ofFloat.setInterpolator(if2.a(z, q5.a));
        ofFloat.addUpdateListener(zn1.e(this.k));
        return ofFloat;
    }

    private Animator D(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 150L : 83L);
        ofFloat.setStartDelay(z ? 75L : 0L);
        ofFloat.setInterpolator(if2.a(z, q5.a));
        ofFloat.addUpdateListener(zn1.e(this.l, this.m));
        return ofFloat;
    }

    private Animator E(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(D(z), G(z), F(z));
        return animatorSet;
    }

    private Animator F(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(if2.a(z, q5.b));
        ofFloat.addUpdateListener(zn1.f(this.m));
        return ofFloat;
    }

    private Animator G(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((this.m.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(if2.a(z, q5.b));
        ofFloat.addUpdateListener(zn1.l(this.l));
        return ofFloat;
    }

    private Animator H(boolean z) {
        Toolbar toolbar = this.g;
        return S(z, toolbar, K(toolbar), L());
    }

    private Animator I(boolean z) {
        return T(z, this.j);
    }

    private AnimatorSet J(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.o == null) {
            animatorSet.playTogether(A(z), B(z));
        }
        animatorSet.playTogether(O(z), N(z), C(z), E(z), M(z), H(z), y(z), I(z), P(z), Q(z));
        animatorSet.addListener(new e(z));
        return animatorSet;
    }

    private int K(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int W = W(this.p);
        return vc3.m(this.p) ? W - marginEnd : ((W + this.p.getWidth()) + marginEnd) - this.a.getWidth();
    }

    private int L() {
        return (X(this.p) + (this.p.getHeight() / 2)) - (this.e.getTop() + (this.e.getHeight() / 2));
    }

    private Animator M(boolean z) {
        FrameLayout frameLayout = this.d;
        return S(z, frameLayout, K(frameLayout), L());
    }

    private Animator N(boolean z) {
        Rect p = this.n.p();
        Rect o = this.n.o();
        if (p == null) {
            p = vc3.c(this.a);
        }
        if (o == null) {
            o = vc3.b(this.c, this.p);
        }
        final Rect rect = new Rect(o);
        final float cornerSize = this.p.getCornerSize();
        final float[] a0 = a0(this.c.getCornerRadii(), this.n.n());
        ValueAnimator ofObject = ValueAnimator.ofObject(new dd2(rect), o, p);
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                l.g(l.this, cornerSize, a0, rect, valueAnimator);
            }
        });
        ofObject.setDuration(z ? 300L : 250L);
        ofObject.setInterpolator(if2.a(z, q5.b));
        return ofObject;
    }

    private Animator O(boolean z) {
        TimeInterpolator timeInterpolator = z ? q5.a : q5.b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setStartDelay(z ? 100L : 0L);
        ofFloat.setInterpolator(if2.a(z, timeInterpolator));
        ofFloat.addUpdateListener(zn1.e(this.b));
        return ofFloat;
    }

    private Animator P(boolean z) {
        return T(z, this.i);
    }

    private AnimatorSet Q(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        v(animatorSet);
        t(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(if2.a(z, q5.a));
        return animatorSet;
    }

    private AnimatorSet R(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(V());
        q(animatorSet);
        animatorSet.setInterpolator(if2.a(z, q5.b));
        animatorSet.setDuration(z ? 350L : 300L);
        return animatorSet;
    }

    private Animator S(boolean z, View view, int i, int i2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(i, 0.0f);
        ofFloat.addUpdateListener(zn1.k(view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(i2, 0.0f);
        ofFloat2.addUpdateListener(zn1.l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(if2.a(z, q5.b));
        return animatorSet;
    }

    private Animator T(boolean z, View view) {
        TextView placeholderTextView = this.p.getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z) {
            placeholderTextView = this.p.getTextView();
        }
        return S(z, view, W(placeholderTextView) - (view.getLeft() + this.h.getLeft()), L());
    }

    private int U(View view, View view2) {
        if (view != null) {
            return W(view) - W(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.p.getPaddingStart();
        int W = W(this.p);
        return vc3.m(this.p) ? (((W + this.p.getWidth()) + marginStart) - paddingStart) - this.a.getRight() : (W - marginStart) + paddingStart;
    }

    private Animator V() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c.getHeight(), 0.0f);
        ofFloat.addUpdateListener(zn1.l(this.c));
        return ofFloat;
    }

    private int W(View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.a.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    private int X(View view) {
        int top = view.getTop();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.a.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return top;
    }

    private static float[] Z(float f, float[] fArr, float f2) {
        return new float[]{q5.a(f, fArr[0], f2), q5.a(f, fArr[1], f2), q5.a(f, fArr[2], f2), q5.a(f, fArr[3], f2), q5.a(f, fArr[4], f2), q5.a(f, fArr[5], f2), q5.a(f, fArr[6], f2), q5.a(f, fArr[7], f2)};
    }

    public static /* synthetic */ void a(l lVar) {
        lVar.c.setTranslationY(r0.getHeight());
        AnimatorSet R = lVar.R(true);
        R.addListener(lVar.new c());
        R.start();
    }

    private static float[] a0(float[] fArr, float[] fArr2) {
        return new float[]{Math.max(fArr[0], fArr2[0]), Math.max(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3]), Math.max(fArr[4], fArr2[4]), Math.max(fArr[5], fArr2[5]), Math.max(fArr[6], fArr2[6]), Math.max(fArr[7], fArr2[7])};
    }

    public static /* synthetic */ void b(l lVar, ValueAnimator valueAnimator) {
        lVar.j.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        lVar.p.getTextView().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void c(l lVar, Rect rect, ValueAnimator valueAnimator) {
        lVar.getClass();
        rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        lVar.j.setClipBounds(rect);
    }

    private void c0(float f) {
        ActionMenuView a2;
        if (!this.a.v() || (a2 = y23.a(this.f)) == null) {
            return;
        }
        a2.setAlpha(f);
    }

    public static /* synthetic */ void d(l lVar) {
        AnimatorSet J = lVar.J(true);
        J.addListener(lVar.new a());
        J.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(float f) {
        this.k.setAlpha(f);
        this.l.setAlpha(f);
        this.m.setAlpha(f);
        c0(f);
    }

    private void e0(Drawable drawable) {
        if (drawable instanceof fi0) {
            ((fi0) drawable).setProgress(1.0f);
        }
        if (drawable instanceof eo0) {
            ((eo0) drawable).a(1.0f);
        }
    }

    private void f0(Toolbar toolbar) {
        ActionMenuView a2 = y23.a(toolbar);
        if (a2 != null) {
            for (int i = 0; i < a2.getChildCount(); i++) {
                View childAt = a2.getChildAt(i);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public static /* synthetic */ void g(l lVar, float f, float[] fArr, Rect rect, ValueAnimator valueAnimator) {
        lVar.getClass();
        lVar.c.c(rect, Z(f, fArr, valueAnimator.getAnimatedFraction()));
    }

    private void h0() {
        Menu menu = this.g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.p.getMenuResId() == -1 || !this.a.v()) {
            this.g.setVisibility(8);
            return;
        }
        this.g.z(this.p.getMenuResId());
        f0(this.g);
        this.g.setVisibility(0);
    }

    private AnimatorSet k0() {
        if (this.a.s()) {
            this.a.p();
        }
        AnimatorSet J = J(false);
        J.addListener(new b());
        J.start();
        return J;
    }

    private AnimatorSet l0() {
        if (this.a.s()) {
            this.a.p();
        }
        AnimatorSet R = R(false);
        R.addListener(new d());
        R.start();
        return R;
    }

    private void m0() {
        if (this.a.s()) {
            this.a.z();
        }
        this.a.setTransitionState(SearchView.b.SHOWING);
        h0();
        this.j.setText(this.p.getText());
        EditText editText = this.j;
        editText.setSelection(editText.getText().length());
        this.c.setVisibility(4);
        this.c.post(new Runnable() { // from class: com.google.android.material.search.e
            @Override // java.lang.Runnable
            public final void run() {
                l.d(l.this);
            }
        });
    }

    private void n0() {
        if (this.a.s()) {
            final SearchView searchView = this.a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.f
                @Override // java.lang.Runnable
                public final void run() {
                    SearchView.this.z();
                }
            }, 150L);
        }
        this.c.setVisibility(4);
        this.c.post(new Runnable() { // from class: com.google.android.material.search.g
            @Override // java.lang.Runnable
            public final void run() {
                l.a(l.this);
            }
        });
    }

    private void o(AnimatorSet animatorSet) {
        ActionMenuView a2 = y23.a(this.f);
        if (a2 == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(U(y23.a(this.p), a2), 0.0f);
        ofFloat.addUpdateListener(zn1.k(a2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        ofFloat2.addUpdateListener(zn1.l(a2));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private void p(AnimatorSet animatorSet, final ImageButton imageButton) {
        SearchBar searchBar = this.p;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                imageButton.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        animatorSet.playTogether(ofFloat);
    }

    private void q(AnimatorSet animatorSet) {
        ImageButton d2 = y23.d(this.f);
        if (d2 == null) {
            return;
        }
        Drawable q = rh0.q(d2.getDrawable());
        if (!this.a.t()) {
            e0(q);
            return;
        }
        s(animatorSet, q);
        u(animatorSet, q);
        p(animatorSet, d2);
    }

    private void r(AnimatorSet animatorSet) {
        ImageButton d2 = y23.d(this.f);
        if (d2 == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(U(y23.d(this.p), d2), 0.0f);
        ofFloat.addUpdateListener(zn1.k(d2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        ofFloat2.addUpdateListener(zn1.l(d2));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private void s(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof fi0) {
            final fi0 fi0Var = (fi0) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.j
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    fi0.this.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    private void t(AnimatorSet animatorSet) {
        if (this.p == null || !TextUtils.equals(this.j.getText(), this.p.getText())) {
            return;
        }
        final Rect rect = new Rect(0, 0, this.j.getWidth(), this.j.getHeight());
        ValueAnimator ofInt = ValueAnimator.ofInt(this.p.getTextView().getWidth(), this.j.getWidth());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                l.c(l.this, rect, valueAnimator);
            }
        });
        animatorSet.playTogether(ofInt);
    }

    private void u(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof eo0) {
            final eo0 eo0Var = (eo0) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.k
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    eo0.this.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    private void v(AnimatorSet animatorSet) {
        if (this.p == null || TextUtils.equals(this.j.getText(), this.p.getText())) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                l.b(l.this, valueAnimator);
            }
        });
        animatorSet.playTogether(ofFloat);
    }

    private Animator y(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(if2.a(z, q5.b));
        if (this.a.v()) {
            ofFloat.addUpdateListener(new fo0(y23.a(this.g), y23.a(this.f)));
        }
        return ofFloat;
    }

    AnimatorSet Y() {
        return this.p != null ? k0() : l0();
    }

    public kb b0() {
        return this.n.c();
    }

    void g0(SearchBar searchBar) {
        this.p = searchBar;
    }

    void i0() {
        if (this.p != null) {
            m0();
        } else {
            n0();
        }
    }

    void j0(kb kbVar) {
        this.n.v(kbVar, this.p);
    }

    public void o0(kb kbVar) {
        if (kbVar.a() <= 0.0f) {
            return;
        }
        wi1 wi1Var = this.n;
        SearchBar searchBar = this.p;
        wi1Var.x(kbVar, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.o;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (kbVar.a() * this.o.getDuration()));
            return;
        }
        if (this.a.s()) {
            this.a.p();
        }
        if (this.a.t()) {
            AnimatorSet A = A(false);
            this.o = A;
            A.start();
            this.o.pause();
        }
    }

    public void w() {
        this.n.i(this.p);
        AnimatorSet animatorSet = this.o;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.o = null;
    }

    public void x() {
        long totalDuration;
        totalDuration = Y().getTotalDuration();
        this.n.m(totalDuration, this.p);
        if (this.o != null) {
            B(false).start();
            this.o.resume();
        }
        this.o = null;
    }

    wi1 z() {
        return this.n;
    }
}
