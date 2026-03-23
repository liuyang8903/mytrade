package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import defpackage.og1;
import defpackage.ow1;
import defpackage.p5;
import defpackage.t5;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class b implements f {
    private final Context a;
    private final ExtendedFloatingActionButton b;
    private final ArrayList c = new ArrayList();
    private final com.google.android.material.floatingactionbutton.a d;
    private og1 e;
    private og1 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(p5.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.T.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.b.T.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.T.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.b.T.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (p5.a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.C(extendedFloatingActionButton.T);
            } else {
                extendedFloatingActionButton.C(valueOf);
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
    public og1 d() {
        return this.f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void f() {
        this.d.b();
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
    public final void j(og1 og1Var) {
        this.f = og1Var;
    }

    AnimatorSet l(og1 og1Var) {
        ArrayList arrayList = new ArrayList();
        if (og1Var.j("opacity")) {
            arrayList.add(og1Var.f("opacity", this.b, View.ALPHA));
        }
        if (og1Var.j("scale")) {
            arrayList.add(og1Var.f("scale", this.b, View.SCALE_Y));
            arrayList.add(og1Var.f("scale", this.b, View.SCALE_X));
        }
        if (og1Var.j("width")) {
            arrayList.add(og1Var.f("width", this.b, ExtendedFloatingActionButton.b0));
        }
        if (og1Var.j("height")) {
            arrayList.add(og1Var.f("height", this.b, ExtendedFloatingActionButton.c0));
        }
        if (og1Var.j("paddingStart")) {
            arrayList.add(og1Var.f("paddingStart", this.b, ExtendedFloatingActionButton.d0));
        }
        if (og1Var.j("paddingEnd")) {
            arrayList.add(og1Var.f("paddingEnd", this.b, ExtendedFloatingActionButton.e0));
        }
        if (og1Var.j("labelOpacity")) {
            arrayList.add(og1Var.f("labelOpacity", this.b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        t5.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final og1 m() {
        og1 og1Var = this.f;
        if (og1Var != null) {
            return og1Var;
        }
        if (this.e == null) {
            this.e = og1.d(this.a, b());
        }
        return (og1) ow1.g(this.e);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void onAnimationStart(Animator animator) {
        this.d.c(animator);
    }
}
