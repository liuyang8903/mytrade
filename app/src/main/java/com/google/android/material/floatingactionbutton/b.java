package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import defpackage.b52;
import defpackage.pm1;
import defpackage.q5;
import defpackage.u5;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class b implements f {
    private final Context a;
    private final ExtendedFloatingActionButton b;
    private final ArrayList c = new ArrayList();
    private final com.google.android.material.floatingactionbutton.a d;
    private pm1 e;
    private pm1 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(q5.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.n0.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.b.n0.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.n0.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.b.n0.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (q5.a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.N(extendedFloatingActionButton.n0);
            } else {
                extendedFloatingActionButton.N(valueOf);
            }
        }
    }

    b(ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.a aVar) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void a() {
        this.d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void b() {
        this.d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public pm1 e() {
        return this.f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public AnimatorSet g() {
        return l(m());
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final List h() {
        return this.c;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void j(pm1 pm1Var) {
        this.f = pm1Var;
    }

    AnimatorSet l(pm1 pm1Var) {
        ArrayList arrayList = new ArrayList();
        if (pm1Var.j("opacity")) {
            arrayList.add(pm1Var.f("opacity", this.b, View.ALPHA));
        }
        if (pm1Var.j("scale")) {
            arrayList.add(pm1Var.f("scale", this.b, View.SCALE_Y));
            arrayList.add(pm1Var.f("scale", this.b, View.SCALE_X));
        }
        if (pm1Var.j("width")) {
            arrayList.add(pm1Var.f("width", this.b, ExtendedFloatingActionButton.s0));
        }
        if (pm1Var.j("height")) {
            arrayList.add(pm1Var.f("height", this.b, ExtendedFloatingActionButton.t0));
        }
        if (pm1Var.j("paddingStart")) {
            arrayList.add(pm1Var.f("paddingStart", this.b, ExtendedFloatingActionButton.u0));
        }
        if (pm1Var.j("paddingEnd")) {
            arrayList.add(pm1Var.f("paddingEnd", this.b, ExtendedFloatingActionButton.v0));
        }
        if (pm1Var.j("labelOpacity")) {
            arrayList.add(pm1Var.f("labelOpacity", this.b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        u5.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final pm1 m() {
        pm1 pm1Var = this.f;
        if (pm1Var != null) {
            return pm1Var;
        }
        if (this.e == null) {
            this.e = pm1.d(this.a, c());
        }
        return (pm1) b52.g(this.e);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void onAnimationStart(Animator animator) {
        this.d.c(animator);
    }
}
