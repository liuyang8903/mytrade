package com.google.android.material.loadingindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.loadingindicator.c;
import defpackage.gj1;
import defpackage.hr0;
import defpackage.js2;
import defpackage.ks2;
import defpackage.t7;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class a {
    private static final Property i = new b(Float.class, "animationFraction");
    private static final hr0 j = new c("morphFactor");
    private int a;
    private float b;
    private float c;
    private ObjectAnimator d;
    private js2 e;
    LoadingIndicatorSpec f;
    com.google.android.material.loadingindicator.b g;
    c.a h = new c.a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.loadingindicator.a$a, reason: collision with other inner class name */
    class C0076a extends AnimatorListenerAdapter {
        C0076a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            a.this.e.o(a.a(a.this));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(a aVar) {
            return Float.valueOf(aVar.f());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(a aVar, Float f) {
            aVar.l(f.floatValue());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends hr0 {
        c(String str) {
            super(str);
        }

        @Override // defpackage.hr0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(a aVar) {
            return aVar.g();
        }

        @Override // defpackage.hr0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(a aVar, float f) {
            aVar.m(f);
        }
    }

    public a(LoadingIndicatorSpec loadingIndicatorSpec) {
        this.f = loadingIndicatorSpec;
    }

    static /* synthetic */ int a(a aVar) {
        int i2 = aVar.a + 1;
        aVar.a = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float f() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float g() {
        return this.c;
    }

    private void i() {
        if (this.e == null) {
            this.e = (js2) new js2(this, j).s(new ks2().h(200.0f).f(0.6f)).h(0.01f);
        }
        if (this.d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<a, Float>) i, 0.0f, 1.0f);
            this.d = ofFloat;
            ofFloat.setDuration(650L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new C0076a());
        }
    }

    private void o(int i2) {
        float f = this.a - 1;
        float f2 = this.c - f;
        float f3 = i2 / 650.0f;
        if (f3 == 1.0f) {
            f3 = 0.0f;
        }
        this.h.c = (((f * 140.0f) + (f3 * 50.0f)) + (f2 * 90.0f)) % 360.0f;
    }

    private void p() {
        c.a aVar = this.h;
        aVar.b = this.c;
        int i2 = this.a - 1;
        int[] iArr = this.f.e;
        int length = i2 % iArr.length;
        aVar.a = t7.b().evaluate(gj1.a(this.c - (this.a - 1), 0.0f, 1.0f), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[(length + 1) % iArr.length])).intValue();
    }

    void e() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        js2 js2Var = this.e;
        if (js2Var != null) {
            js2Var.t();
        }
    }

    void h() {
        k();
    }

    protected void j(com.google.android.material.loadingindicator.b bVar) {
        this.g = bVar;
    }

    void k() {
        this.a = 1;
        m(0.0f);
        this.h.a = this.f.e[0];
    }

    void l(float f) {
        this.b = f;
        o((int) (f * 650.0f));
        com.google.android.material.loadingindicator.b bVar = this.g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void m(float f) {
        this.c = f;
        p();
        com.google.android.material.loadingindicator.b bVar = this.g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void n() {
        i();
        k();
        this.e.o(this.a);
        this.d.start();
    }
}
