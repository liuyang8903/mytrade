package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a12;
import defpackage.ix2;
import defpackage.rs2;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChangeTransform extends Transition {
    private static final String[] c0 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    private static final Property d0 = new a(float[].class, "nonTranslations");
    private static final Property e0 = new b(PointF.class, "translations");
    private static final boolean f0 = true;
    boolean Z;
    private boolean a0;
    private Matrix b0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, float[] fArr) {
            eVar.d(fArr);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, PointF pointF) {
            eVar.c(pointF);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends v {
        private View a;
        private androidx.transition.d b;

        c(View view, androidx.transition.d dVar) {
            this.a = view;
            this.b = dVar;
        }

        @Override // androidx.transition.v, androidx.transition.Transition.f
        public void b(Transition transition) {
            this.b.setVisibility(4);
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            transition.a0(this);
            h.b(this.a);
            this.a.setTag(a12.j, null);
            this.a.setTag(a12.c, null);
        }

        @Override // androidx.transition.v, androidx.transition.Transition.f
        public void g(Transition transition) {
            this.b.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends AnimatorListenerAdapter {
        private boolean a;
        private final Matrix b = new Matrix();
        private final boolean c;
        private final boolean d;
        private final View e;
        private final f f;
        private final e g;
        private final Matrix h;

        d(View view, f fVar, e eVar, Matrix matrix, boolean z, boolean z2) {
            this.c = z;
            this.d = z2;
            this.e = view;
            this.f = fVar;
            this.g = eVar;
            this.h = matrix;
        }

        private void a(Matrix matrix) {
            this.b.set(matrix);
            this.e.setTag(a12.j, this.b);
            this.f.a(this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                if (this.c && this.d) {
                    a(this.h);
                } else {
                    this.e.setTag(a12.j, null);
                    this.e.setTag(a12.c, null);
                }
            }
            c0.d(this.e, null);
            this.f.a(this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a(this.g.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.s0(this.e);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e {
        private final Matrix a = new Matrix();
        private final View b;
        private final float[] c;
        private float d;
        private float e;

        e(View view, float[] fArr) {
            this.b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.c = fArr2;
            this.d = fArr2[2];
            this.e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.c;
            fArr[2] = this.d;
            fArr[5] = this.e;
            this.a.setValues(fArr);
            c0.d(this.b, this.a);
        }

        Matrix a() {
            return this.a;
        }

        void c(PointF pointF) {
            this.d = pointF.x;
            this.e = pointF.y;
            b();
        }

        void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.c, 0, fArr.length);
            b();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class f {
        final float a;
        final float b;
        final float c;
        final float d;
        final float e;
        final float f;
        final float g;
        final float h;

        f(View view) {
            this.a = view.getTranslationX();
            this.b = view.getTranslationY();
            this.c = ix2.M(view);
            this.d = view.getScaleX();
            this.e = view.getScaleY();
            this.f = view.getRotationX();
            this.g = view.getRotationY();
            this.h = view.getRotation();
        }

        public void a(View view) {
            ChangeTransform.u0(view, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.a == this.a && fVar.b == this.b && fVar.c == this.c && fVar.d == this.d && fVar.e == this.e && fVar.f == this.f && fVar.g == this.g && fVar.h == this.h;
        }

        public int hashCode() {
            float f = this.a;
            int floatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.b;
            int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.c;
            int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.d;
            int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.e;
            int floatToIntBits5 = (floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f;
            int floatToIntBits6 = (floatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.g;
            int floatToIntBits7 = (floatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.h;
            return floatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z = true;
        this.a0 = true;
        this.b0 = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.Z = rs2.a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.a0 = rs2.a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    private void o0(y yVar) {
        View view = yVar.b;
        if (view.getVisibility() == 8) {
            return;
        }
        yVar.a.put("android:changeTransform:parent", view.getParent());
        yVar.a.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        yVar.a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.a0) {
            Matrix matrix2 = new Matrix();
            c0.h((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            yVar.a.put("android:changeTransform:parentMatrix", matrix2);
            yVar.a.put("android:changeTransform:intermediateMatrix", view.getTag(a12.j));
            yVar.a.put("android:changeTransform:intermediateParentMatrix", view.getTag(a12.c));
        }
    }

    private void p0(ViewGroup viewGroup, y yVar, y yVar2) {
        View view = yVar2.b;
        Matrix matrix = new Matrix((Matrix) yVar2.a.get("android:changeTransform:parentMatrix"));
        c0.i(viewGroup, matrix);
        androidx.transition.d a2 = h.a(view, viewGroup, matrix);
        if (a2 == null) {
            return;
        }
        a2.a((ViewGroup) yVar.a.get("android:changeTransform:parent"), yVar.b);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.D;
            if (transition2 == null) {
                break;
            } else {
                transition = transition2;
            }
        }
        transition.b(new c(view, a2));
        if (f0) {
            View view2 = yVar.b;
            if (view2 != yVar2.b) {
                c0.f(view2, 0.0f);
            }
            c0.f(view, 1.0f);
        }
    }

    private ObjectAnimator q0(y yVar, y yVar2, boolean z) {
        Matrix matrix = (Matrix) yVar.a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) yVar2.a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = j.a;
        }
        if (matrix2 == null) {
            matrix2 = j.a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        f fVar = (f) yVar2.a.get("android:changeTransform:transforms");
        View view = yVar2.b;
        s0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(d0, new androidx.transition.b(new float[9]), fArr, fArr2), l.a(e0, B().a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        d dVar = new d(view, fVar, eVar, matrix3, z, this.Z);
        ofPropertyValuesHolder.addListener(dVar);
        ofPropertyValuesHolder.addPauseListener(dVar);
        return ofPropertyValuesHolder;
    }

    private boolean r0(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!O(viewGroup) || !O(viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        y z = z(viewGroup, true);
        return z != null && viewGroup2 == z.b;
    }

    static void s0(View view) {
        u0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void t0(y yVar, y yVar2) {
        Matrix matrix = (Matrix) yVar2.a.get("android:changeTransform:parentMatrix");
        yVar2.b.setTag(a12.c, matrix);
        Matrix matrix2 = this.b0;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) yVar.a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            yVar.a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) yVar.a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    static void u0(View view, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        ix2.L0(view, f4);
        view.setScaleX(f5);
        view.setScaleY(f6);
        view.setRotationX(f7);
        view.setRotationY(f8);
        view.setRotation(f9);
    }

    @Override // androidx.transition.Transition
    public String[] K() {
        return c0;
    }

    @Override // androidx.transition.Transition
    public void l(y yVar) {
        o0(yVar);
    }

    @Override // androidx.transition.Transition
    public void o(y yVar) {
        o0(yVar);
        if (f0) {
            return;
        }
        ((ViewGroup) yVar.b.getParent()).startViewTransition(yVar.b);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        if (yVar == null || yVar2 == null || !yVar.a.containsKey("android:changeTransform:parent") || !yVar2.a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) yVar.a.get("android:changeTransform:parent");
        boolean z = this.a0 && !r0(viewGroup2, (ViewGroup) yVar2.a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) yVar.a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            yVar.a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) yVar.a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            yVar.a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            t0(yVar, yVar2);
        }
        ObjectAnimator q0 = q0(yVar, yVar2, z);
        if (z && q0 != null && this.Z) {
            p0(viewGroup, yVar, yVar2);
            return q0;
        }
        if (!f0) {
            viewGroup2.endViewTransition(yVar.b);
        }
        return q0;
    }
}
