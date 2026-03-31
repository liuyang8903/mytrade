package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import com.google.android.material.progressindicator.h;
import defpackage.c5;
import defpackage.fj1;
import defpackage.m92;
import defpackage.q5;
import defpackage.rm1;
import defpackage.t7;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e extends i {
    private static final TimeInterpolator k = q5.b;
    private static final int[] l = {0, 1500, 3000, 4500};
    private static final float[] m = {0.1f, 0.87f};
    private static final Property n = new c(Float.class, "animationFraction");
    private static final Property o = new d(Float.class, "completeEndFraction");
    private ObjectAnimator c;
    private ObjectAnimator d;
    private final TimeInterpolator e;
    private final com.google.android.material.progressindicator.b f;
    private int g;
    private float h;
    private float i;
    c5 j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            e eVar = e.this;
            eVar.g = (eVar.g + e.l.length) % e.this.f.e.length;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.this.a();
            e eVar = e.this;
            c5 c5Var = eVar.j;
            if (c5Var != null) {
                c5Var.b(eVar.a);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.p());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f) {
            eVar.u(f.floatValue());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.q());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f) {
            eVar.v(f.floatValue());
        }
    }

    public e(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.g = 0;
        this.j = null;
        this.f = circularProgressIndicatorSpec;
        this.e = rm1.g(context, m92.i0, k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.i;
    }

    private void r() {
        if (this.c == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<e, Float>) n, 0.0f, 1.0f);
            this.c = ofFloat;
            ofFloat.setDuration((long) (this.f.n * 6000.0f));
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new a());
        }
        if (this.d == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, (Property<e, Float>) o, 0.0f, 1.0f);
            this.d = ofFloat2;
            ofFloat2.setDuration((long) (this.f.n * 500.0f));
            this.d.addListener(new b());
        }
    }

    private void s(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = l;
            if (i2 >= iArr.length) {
                return;
            }
            float b2 = b(i, iArr[i2], 100);
            if (b2 >= 0.0f && b2 <= 1.0f) {
                int i3 = i2 + this.g;
                int[] iArr2 = this.f.e;
                int length = i3 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i4 = iArr2[length];
                int i5 = iArr2[length2];
                ((h.a) this.b.get(0)).c = t7.b().evaluate(this.e.getInterpolation(b2), Integer.valueOf(i4), Integer.valueOf(i5)).intValue();
                return;
            }
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f) {
        this.i = f;
    }

    private void w() {
        r();
        this.c.setDuration((long) (this.f.n * 6000.0f));
        this.d.setDuration((long) (this.f.n * 500.0f));
    }

    private void x(int i) {
        h.a aVar = (h.a) this.b.get(0);
        float f = this.h * 1080.0f;
        float f2 = 0.0f;
        for (int i2 : l) {
            f2 += this.e.getInterpolation(b(i, i2, 500)) * 90.0f;
        }
        aVar.g = f + f2;
        float interpolation = this.e.getInterpolation(b(i, 0, 3000)) - this.e.getInterpolation(b(i, 3000, 3000));
        aVar.a = 0.0f;
        float[] fArr = m;
        float f3 = fj1.f(fArr[0], fArr[1], interpolation);
        aVar.b = f3;
        float f4 = this.i;
        if (f4 > 0.0f) {
            aVar.b = f3 * (1.0f - f4);
        }
    }

    @Override // com.google.android.material.progressindicator.i
    void a() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.i
    public void c() {
        w();
        t();
    }

    @Override // com.google.android.material.progressindicator.i
    public void d(c5 c5Var) {
        this.j = c5Var;
    }

    @Override // com.google.android.material.progressindicator.i
    void f() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.a.isVisible()) {
            this.d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.i
    void g() {
        r();
        t();
        this.c.start();
    }

    @Override // com.google.android.material.progressindicator.i
    public void h() {
        this.j = null;
    }

    void t() {
        this.g = 0;
        ((h.a) this.b.get(0)).c = this.f.e[0];
        this.i = 0.0f;
    }

    void u(float f) {
        this.h = f;
        int i = (int) (f * 6000.0f);
        x(i);
        s(i);
        this.a.invalidateSelf();
    }
}
