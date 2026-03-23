package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.widget.NestedScrollView;
import defpackage.ia0;
import defpackage.o22;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class l {
    private static final float[][] v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    private float m;
    private float n;
    private final MotionLayout o;
    private int a = 0;
    private int b = 0;
    private int c = 0;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private float g = 0.5f;
    private float h = 0.5f;
    private float i = 0.0f;
    private float j = 1.0f;
    private boolean k = false;
    private float[] l = new float[2];
    private float p = 4.0f;
    private float q = 1.2f;
    private boolean r = true;
    private float s = 1.0f;
    private int t = 0;
    private float u = 10.0f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    l(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.o = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == o22.H5) {
                this.d = typedArray.getResourceId(index, this.d);
            } else if (index == o22.I5) {
                int i2 = typedArray.getInt(index, this.a);
                this.a = i2;
                float[] fArr = v[i2];
                this.h = fArr[0];
                this.g = fArr[1];
            } else if (index == o22.y5) {
                int i3 = typedArray.getInt(index, this.b);
                this.b = i3;
                float[] fArr2 = w[i3];
                this.i = fArr2[0];
                this.j = fArr2[1];
            } else if (index == o22.D5) {
                this.p = typedArray.getFloat(index, this.p);
            } else if (index == o22.C5) {
                this.q = typedArray.getFloat(index, this.q);
            } else if (index == o22.E5) {
                this.r = typedArray.getBoolean(index, this.r);
            } else if (index == o22.z5) {
                this.s = typedArray.getFloat(index, this.s);
            } else if (index == o22.A5) {
                this.u = typedArray.getFloat(index, this.u);
            } else if (index == o22.J5) {
                this.e = typedArray.getResourceId(index, this.e);
            } else if (index == o22.G5) {
                this.c = typedArray.getInt(index, this.c);
            } else if (index == o22.F5) {
                this.t = typedArray.getInteger(index, 0);
            } else if (index == o22.B5) {
                this.f = typedArray.getResourceId(index, 0);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o22.x5);
        b(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    float a(float f, float f2) {
        return (f * this.i) + (f2 * this.j);
    }

    public int d() {
        return this.t;
    }

    RectF e(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    float f() {
        return this.q;
    }

    public float g() {
        return this.p;
    }

    boolean h() {
        return this.r;
    }

    float i(float f, float f2) {
        this.o.d0(this.d, this.o.getProgress(), this.h, this.g, this.l);
        float f3 = this.i;
        if (f3 != 0.0f) {
            float[] fArr = this.l;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * f3) / fArr[0];
        }
        float[] fArr2 = this.l;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.j) / fArr2[1];
    }

    RectF j(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.e;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    int k() {
        return this.e;
    }

    void l(MotionEvent motionEvent, MotionLayout.f fVar, int i, i iVar) {
        int i2;
        fVar.b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = motionEvent.getRawX();
            this.n = motionEvent.getRawY();
            this.k = false;
            return;
        }
        if (action == 1) {
            this.k = false;
            fVar.e(1000);
            float d = fVar.d();
            float c = fVar.c();
            float progress = this.o.getProgress();
            int i3 = this.d;
            if (i3 != -1) {
                this.o.d0(i3, progress, this.h, this.g, this.l);
            } else {
                float min = Math.min(this.o.getWidth(), this.o.getHeight());
                float[] fArr = this.l;
                fArr[1] = this.j * min;
                fArr[0] = min * this.i;
            }
            float f = this.i;
            float[] fArr2 = this.l;
            float f2 = f != 0.0f ? d / fArr2[0] : c / fArr2[1];
            float f3 = !Float.isNaN(f2) ? (f2 / 3.0f) + progress : progress;
            if (f3 == 0.0f || f3 == 1.0f || (i2 = this.c) == 3) {
                if (0.0f >= f3 || 1.0f <= f3) {
                    this.o.setState(MotionLayout.j.FINISHED);
                    return;
                }
                return;
            }
            this.o.r0(i2, ((double) f3) < 0.5d ? 0.0f : 1.0f, f2);
            if (0.0f >= progress || 1.0f <= progress) {
                this.o.setState(MotionLayout.j.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.n;
        float rawX = motionEvent.getRawX() - this.m;
        if (Math.abs((this.i * rawX) + (this.j * rawY)) > this.u || this.k) {
            float progress2 = this.o.getProgress();
            if (!this.k) {
                this.k = true;
                this.o.setProgress(progress2);
            }
            int i4 = this.d;
            if (i4 != -1) {
                this.o.d0(i4, progress2, this.h, this.g, this.l);
            } else {
                float min2 = Math.min(this.o.getWidth(), this.o.getHeight());
                float[] fArr3 = this.l;
                fArr3[1] = this.j * min2;
                fArr3[0] = min2 * this.i;
            }
            float f4 = this.i;
            float[] fArr4 = this.l;
            if (Math.abs(((f4 * fArr4[0]) + (this.j * fArr4[1])) * this.s) < 0.01d) {
                float[] fArr5 = this.l;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float max = Math.max(Math.min(progress2 + (this.i != 0.0f ? rawX / this.l[0] : rawY / this.l[1]), 1.0f), 0.0f);
            if (max != this.o.getProgress()) {
                this.o.setProgress(max);
                fVar.e(1000);
                this.o.L = this.i != 0.0f ? fVar.d() / this.l[0] : fVar.c() / this.l[1];
            } else {
                this.o.L = 0.0f;
            }
            this.m = motionEvent.getRawX();
            this.n = motionEvent.getRawY();
        }
    }

    void m(float f, float f2) {
        float progress = this.o.getProgress();
        if (!this.k) {
            this.k = true;
            this.o.setProgress(progress);
        }
        this.o.d0(this.d, progress, this.h, this.g, this.l);
        float f3 = this.i;
        float[] fArr = this.l;
        if (Math.abs((f3 * fArr[0]) + (this.j * fArr[1])) < 0.01d) {
            float[] fArr2 = this.l;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f4 = this.i;
        float max = Math.max(Math.min(progress + (f4 != 0.0f ? (f * f4) / this.l[0] : (f2 * this.j) / this.l[1]), 1.0f), 0.0f);
        if (max != this.o.getProgress()) {
            this.o.setProgress(max);
        }
    }

    void n(float f, float f2) {
        this.k = false;
        float progress = this.o.getProgress();
        this.o.d0(this.d, progress, this.h, this.g, this.l);
        float f3 = this.i;
        float[] fArr = this.l;
        float f4 = f3 != 0.0f ? (f * f3) / fArr[0] : (f2 * this.j) / fArr[1];
        if (!Float.isNaN(f4)) {
            progress += f4 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z = progress != 1.0f;
            int i = this.c;
            if ((i != 3) && z) {
                this.o.r0(i, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f4);
            }
        }
    }

    void o(float f, float f2) {
        this.m = f;
        this.n = f2;
    }

    public void p(boolean z) {
        if (z) {
            float[][] fArr = w;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = v;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = w;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = v;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = v[this.a];
        this.h = fArr5[0];
        this.g = fArr5[1];
        float[] fArr6 = w[this.b];
        this.i = fArr6[0];
        this.j = fArr6[1];
    }

    void q(float f, float f2) {
        this.m = f;
        this.n = f2;
        this.k = false;
    }

    void r() {
        View view;
        int i = this.d;
        if (i != -1) {
            view = this.o.findViewById(i);
            if (view == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + ia0.b(this.o.getContext(), this.d));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    public String toString() {
        return this.i + " , " + this.j;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements NestedScrollView.d {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.d
        public void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        }
    }
}
