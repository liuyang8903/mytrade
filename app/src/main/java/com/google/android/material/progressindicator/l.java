package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.progressindicator.h;
import defpackage.c5;
import defpackage.lo0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class l extends i {
    private static final Property i = new b(Float.class, "animationFraction");
    private ObjectAnimator c;
    private lo0 d;
    private final com.google.android.material.progressindicator.b e;
    private int f;
    private boolean g;
    private float h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            l lVar = l.this;
            lVar.f = (lVar.f + 1) % l.this.e.e.length;
            l.this.g = true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(l lVar) {
            return Float.valueOf(lVar.n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(l lVar, Float f) {
            lVar.r(f.floatValue());
        }
    }

    public l(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f = 1;
        this.e = linearProgressIndicatorSpec;
        this.d = new lo0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.h;
    }

    private void o() {
        if (this.c == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<l, Float>) i, 0.0f, 1.0f);
            this.c = ofFloat;
            ofFloat.setDuration((long) (this.e.n * 333.0f));
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new a());
        }
    }

    private void p() {
        if (!this.g || ((h.a) this.b.get(1)).b >= 1.0f) {
            return;
        }
        ((h.a) this.b.get(2)).c = ((h.a) this.b.get(1)).c;
        ((h.a) this.b.get(1)).c = ((h.a) this.b.get(0)).c;
        ((h.a) this.b.get(0)).c = this.e.e[this.f];
        this.g = false;
    }

    private void s() {
        o();
        this.c.setDuration((long) (this.e.n * 333.0f));
    }

    private void t(int i2) {
        ((h.a) this.b.get(0)).a = 0.0f;
        float b2 = b(i2, 0, 667);
        h.a aVar = (h.a) this.b.get(0);
        h.a aVar2 = (h.a) this.b.get(1);
        float interpolation = this.d.getInterpolation(b2);
        aVar2.a = interpolation;
        aVar.b = interpolation;
        h.a aVar3 = (h.a) this.b.get(1);
        h.a aVar4 = (h.a) this.b.get(2);
        float interpolation2 = this.d.getInterpolation(b2 + 0.49925038f);
        aVar4.a = interpolation2;
        aVar3.b = interpolation2;
        ((h.a) this.b.get(2)).b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.i
    public void a() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.i
    public void c() {
        s();
        q();
    }

    @Override // com.google.android.material.progressindicator.i
    public void g() {
        o();
        q();
        this.c.start();
    }

    void q() {
        this.g = true;
        this.f = 1;
        for (h.a aVar : this.b) {
            com.google.android.material.progressindicator.b bVar = this.e;
            aVar.c = bVar.e[0];
            aVar.d = bVar.i / 2;
        }
    }

    void r(float f) {
        this.h = f;
        t((int) (f * 333.0f));
        p();
        this.a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.i
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.i
    public void h() {
    }

    @Override // com.google.android.material.progressindicator.i
    public void d(c5 c5Var) {
    }
}
