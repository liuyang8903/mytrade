package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import defpackage.az2;
import defpackage.bg0;
import defpackage.bi1;
import defpackage.gb;
import defpackage.ix2;
import defpackage.jc1;
import defpackage.kd1;
import defpackage.kl0;
import defpackage.lf0;
import defpackage.ll0;
import defpackage.m32;
import defpackage.mq2;
import defpackage.n52;
import defpackage.p5;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class i {
    private final SearchView a;
    private final View b;
    private final ClippableRoundedCornerLayout c;
    private final FrameLayout d;
    private final FrameLayout e;
    private final Toolbar f;
    private final Toolbar g;
    private final TextView h;
    private final EditText i;
    private final ImageButton j;
    private final View k;
    private final TouchObserverFrameLayout l;
    private final kd1 m;
    private AnimatorSet n;
    private SearchBar o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i.this.c.setVisibility(8);
            if (!i.this.a.s()) {
                i.this.a.p();
            }
            i.this.a.setTransitionState(SearchView.b.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i.this.a.setTransitionState(SearchView.b.HIDING);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i.this.c.setVisibility(8);
            if (!i.this.a.s()) {
                i.this.a.p();
            }
            i.this.a.setTransitionState(SearchView.b.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i.this.a.setTransitionState(SearchView.b.HIDING);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;

        c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i.this.P(this.a ? 1.0f : 0.0f);
            i.this.c.a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i.this.P(this.a ? 0.0f : 1.0f);
        }
    }

    i(SearchView searchView) {
        this.a = searchView;
        this.b = searchView.m;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.n;
        this.c = clippableRoundedCornerLayout;
        this.d = searchView.q;
        this.e = searchView.r;
        this.f = searchView.s;
        this.g = searchView.t;
        this.h = searchView.u;
        this.i = searchView.v;
        this.j = searchView.w;
        this.k = searchView.x;
        this.l = searchView.y;
        this.m = new kd1(clippableRoundedCornerLayout);
    }

    private Animator A(boolean z) {
        return K(z, true, this.i);
    }

    private AnimatorSet B(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.n == null) {
            animatorSet.playTogether(s(z), t(z));
        }
        animatorSet.playTogether(H(z), G(z), u(z), w(z), F(z), z(z), q(z), A(z), I(z));
        animatorSet.addListener(new c(z));
        return animatorSet;
    }

    private int C(View view) {
        int a2 = jc1.a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return az2.o(this.o) ? this.o.getLeft() - a2 : (this.o.getRight() - this.a.getWidth()) + a2;
    }

    private int D(View view) {
        int b2 = jc1.b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int H = ix2.H(this.o);
        return az2.o(this.o) ? ((this.o.getWidth() - this.o.getRight()) + b2) - H : (this.o.getLeft() - b2) + H;
    }

    private int E() {
        return ((this.o.getTop() + this.o.getBottom()) / 2) - ((this.e.getTop() + this.e.getBottom()) / 2);
    }

    private Animator F(boolean z) {
        return K(z, false, this.d);
    }

    private Animator G(boolean z) {
        Rect m = this.m.m();
        Rect l = this.m.l();
        if (m == null) {
            m = az2.c(this.a);
        }
        if (l == null) {
            l = az2.b(this.c, this.o);
        }
        final Rect rect = new Rect(l);
        final float cornerSize = this.o.getCornerSize();
        final float max = Math.max(this.c.getCornerRadius(), this.m.k());
        ValueAnimator ofObject = ValueAnimator.ofObject(new m32(rect), l, m);
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                i.b(i.this, cornerSize, max, rect, valueAnimator);
            }
        });
        ofObject.setDuration(z ? 300L : 250L);
        ofObject.setInterpolator(n52.a(z, p5.b));
        return ofObject;
    }

    private Animator H(boolean z) {
        TimeInterpolator timeInterpolator = z ? p5.a : p5.b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(n52.a(z, timeInterpolator));
        ofFloat.addUpdateListener(bi1.e(this.b));
        return ofFloat;
    }

    private Animator I(boolean z) {
        return K(z, true, this.h);
    }

    private AnimatorSet J(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(L());
        k(animatorSet);
        animatorSet.setInterpolator(n52.a(z, p5.b));
        animatorSet.setDuration(z ? 350L : 300L);
        return animatorSet;
    }

    private Animator K(boolean z, boolean z2, View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z2 ? D(view) : C(view), 0.0f);
        ofFloat.addUpdateListener(bi1.k(view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(E(), 0.0f);
        ofFloat2.addUpdateListener(bi1.l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(n52.a(z, p5.b));
        return animatorSet;
    }

    private Animator L() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c.getHeight(), 0.0f);
        ofFloat.addUpdateListener(bi1.l(this.c));
        return ofFloat;
    }

    private void O(float f) {
        ActionMenuView a2;
        if (!this.a.v() || (a2 = mq2.a(this.f)) == null) {
            return;
        }
        a2.setAlpha(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(float f) {
        this.j.setAlpha(f);
        this.k.setAlpha(f);
        this.l.setAlpha(f);
        O(f);
    }

    private void Q(Drawable drawable) {
        if (drawable instanceof bg0) {
            ((bg0) drawable).setProgress(1.0f);
        }
        if (drawable instanceof kl0) {
            ((kl0) drawable).a(1.0f);
        }
    }

    private void R(Toolbar toolbar) {
        ActionMenuView a2 = mq2.a(toolbar);
        if (a2 != null) {
            for (int i = 0; i < a2.getChildCount(); i++) {
                View childAt = a2.getChildAt(i);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    private void T() {
        Menu menu = this.g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.o.getMenuResId() == -1 || !this.a.v()) {
            this.g.setVisibility(8);
            return;
        }
        this.g.z(this.o.getMenuResId());
        R(this.g);
        this.g.setVisibility(0);
    }

    private AnimatorSet W() {
        if (this.a.s()) {
            this.a.p();
        }
        AnimatorSet B = B(false);
        B.addListener(new a());
        B.start();
        return B;
    }

    private AnimatorSet X() {
        if (this.a.s()) {
            this.a.p();
        }
        AnimatorSet J = J(false);
        J.addListener(new b());
        J.start();
        return J;
    }

    private void Y() {
        if (this.a.s()) {
            this.a.z();
        }
        this.a.setTransitionState(SearchView.b.SHOWING);
        T();
        this.i.setText(this.o.getText());
        EditText editText = this.i;
        editText.setSelection(editText.getText().length());
        this.c.setVisibility(4);
        this.c.post(new Runnable() { // from class: com.google.android.material.search.d
            @Override // java.lang.Runnable
            public final void run() {
                i.d(i.this);
            }
        });
    }

    private void Z() {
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
                i.a(i.this);
            }
        });
    }

    public static /* synthetic */ void a(i iVar) {
        iVar.c.setTranslationY(r0.getHeight());
        AnimatorSet J = iVar.J(true);
        J.addListener(new j(iVar));
        J.start();
    }

    public static /* synthetic */ void b(i iVar, float f, float f2, Rect rect, ValueAnimator valueAnimator) {
        iVar.getClass();
        iVar.c.c(rect, p5.a(f, f2, valueAnimator.getAnimatedFraction()));
    }

    public static /* synthetic */ void d(i iVar) {
        AnimatorSet B = iVar.B(true);
        B.addListener(new h(iVar));
        B.start();
    }

    private void j(AnimatorSet animatorSet) {
        ActionMenuView a2 = mq2.a(this.f);
        if (a2 == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(C(a2), 0.0f);
        ofFloat.addUpdateListener(bi1.k(a2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(E(), 0.0f);
        ofFloat2.addUpdateListener(bi1.l(a2));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private void k(AnimatorSet animatorSet) {
        ImageButton d = mq2.d(this.f);
        if (d == null) {
            return;
        }
        Drawable q = lf0.q(d.getDrawable());
        if (!this.a.t()) {
            Q(q);
        } else {
            m(animatorSet, q);
            n(animatorSet, q);
        }
    }

    private void l(AnimatorSet animatorSet) {
        ImageButton d = mq2.d(this.f);
        if (d == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(D(d), 0.0f);
        ofFloat.addUpdateListener(bi1.k(d));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(E(), 0.0f);
        ofFloat2.addUpdateListener(bi1.l(d));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private void m(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof bg0) {
            final bg0 bg0Var = (bg0) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    bg0.this.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    private void n(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof kl0) {
            final kl0 kl0Var = (kl0) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.e
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    kl0.this.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    private Animator q(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(n52.a(z, p5.b));
        if (this.a.v()) {
            ofFloat.addUpdateListener(new ll0(mq2.a(this.g), mq2.a(this.f)));
        }
        return ofFloat;
    }

    private AnimatorSet s(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        k(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(n52.a(z, p5.b));
        return animatorSet;
    }

    private AnimatorSet t(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        l(animatorSet);
        j(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(n52.a(z, p5.b));
        return animatorSet;
    }

    private Animator u(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 50L : 42L);
        ofFloat.setStartDelay(z ? 250L : 0L);
        ofFloat.setInterpolator(n52.a(z, p5.a));
        ofFloat.addUpdateListener(bi1.e(this.j));
        return ofFloat;
    }

    private Animator v(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z ? 150L : 83L);
        ofFloat.setStartDelay(z ? 75L : 0L);
        ofFloat.setInterpolator(n52.a(z, p5.a));
        ofFloat.addUpdateListener(bi1.e(this.k, this.l));
        return ofFloat;
    }

    private Animator w(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(v(z), y(z), x(z));
        return animatorSet;
    }

    private Animator x(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(n52.a(z, p5.b));
        ofFloat.addUpdateListener(bi1.f(this.l));
        return ofFloat;
    }

    private Animator y(boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((this.l.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        ofFloat.setDuration(z ? 300L : 250L);
        ofFloat.setInterpolator(n52.a(z, p5.b));
        ofFloat.addUpdateListener(bi1.l(this.k));
        return ofFloat;
    }

    private Animator z(boolean z) {
        return K(z, false, this.g);
    }

    AnimatorSet M() {
        return this.o != null ? W() : X();
    }

    public gb N() {
        return this.m.c();
    }

    void S(SearchBar searchBar) {
        this.o = searchBar;
    }

    void U() {
        if (this.o != null) {
            Y();
        } else {
            Z();
        }
    }

    void V(gb gbVar) {
        this.m.s(gbVar, this.o);
    }

    public void a0(gb gbVar) {
        if (gbVar.a() <= 0.0f) {
            return;
        }
        kd1 kd1Var = this.m;
        SearchBar searchBar = this.o;
        kd1Var.u(gbVar, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (gbVar.a() * this.n.getDuration()));
            return;
        }
        if (this.a.s()) {
            this.a.p();
        }
        if (this.a.t()) {
            AnimatorSet s = s(false);
            this.n = s;
            s.start();
            this.n.pause();
        }
    }

    public void o() {
        this.m.g(this.o);
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.n = null;
    }

    public void p() {
        long totalDuration;
        totalDuration = M().getTotalDuration();
        this.m.j(totalDuration, this.o);
        if (this.n != null) {
            t(false).start();
            this.n.resume();
        }
        this.n = null;
    }

    kd1 r() {
        return this.m;
    }
}
