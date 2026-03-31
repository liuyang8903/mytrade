package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.i;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import defpackage.au2;
import defpackage.gc0;
import defpackage.id3;
import defpackage.k91;
import defpackage.mr0;
import defpackage.om1;
import defpackage.ry0;
import defpackage.tt2;
import defpackage.v60;
import defpackage.ve0;
import defpackage.w60;
import defpackage.wz0;
import defpackage.xb;
import defpackage.yb2;
import defpackage.ys1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements ys1 {
    public static boolean o1;
    private boolean A0;
    private ArrayList B0;
    private ArrayList C0;
    private ArrayList D0;
    private CopyOnWriteArrayList E0;
    private int F0;
    private long G0;
    private float H0;
    private int I0;
    private float J0;
    androidx.constraintlayout.motion.widget.i K;
    boolean K0;
    Interpolator L;
    protected boolean L0;
    Interpolator M;
    int M0;
    float N;
    int N0;
    private int O;
    int O0;
    int P;
    int P0;
    private int Q;
    int Q0;
    private int R;
    int R0;
    private int S;
    float S0;
    private boolean T;
    private k91 T0;
    HashMap U;
    private boolean U0;
    private long V;
    private i V0;
    private float W;
    private Runnable W0;
    private int[] X0;
    int Y0;
    private boolean Z0;
    float a0;
    int a1;
    float b0;
    HashMap b1;
    private long c0;
    private int c1;
    float d0;
    private int d1;
    private boolean e0;
    private int e1;
    boolean f0;
    Rect f1;
    boolean g0;
    private boolean g1;
    private j h0;
    k h1;
    private float i0;
    f i1;
    private float j0;
    private boolean j1;
    int k0;
    private RectF k1;
    e l0;
    private View l1;
    private boolean m0;
    private Matrix m1;
    private au2 n0;
    ArrayList n1;
    private d o0;
    private ve0 p0;
    boolean q0;
    int r0;
    int s0;
    int t0;
    int u0;
    boolean v0;
    float w0;
    float x0;
    long y0;
    float z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ View m;

        a(View view) {
            this.m = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.setNestedScrollingEnabled(true);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.V0.a();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[k.values().length];
            a = iArr;
            try {
                iArr[k.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[k.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[k.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[k.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends om1 {
        float a = 0.0f;
        float b = 0.0f;
        float c;

        d() {
        }

        @Override // defpackage.om1
        public float a() {
            return MotionLayout.this.N;
        }

        public void b(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.a;
            if (f4 > 0.0f) {
                float f5 = this.c;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                MotionLayout.this.N = f4 - (f5 * f);
                f2 = (f4 * f) - (((f5 * f) * f) / 2.0f);
                f3 = this.b;
            } else {
                float f6 = this.c;
                if ((-f4) / f6 < f) {
                    f = (-f4) / f6;
                }
                MotionLayout.this.N = (f6 * f) + f4;
                f2 = (f4 * f) + (((f6 * f) * f) / 2.0f);
                f3 = this.b;
            }
            return f2 + f3;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class e {
        float[] a;
        int[] b;
        float[] c;
        Path d;
        Paint e;
        Paint f;
        Paint g;
        Paint h;
        Paint i;
        private float[] j;
        DashPathEffect p;
        int q;
        int t;
        final int k = -21965;
        final int l = -2067046;
        final int m = -13391360;
        final int n = 1996488704;
        final int o = 10;
        Rect r = new Rect();
        boolean s = false;

        public e() {
            this.t = 1;
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            Paint paint2 = this.e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f = paint3;
            paint3.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(style);
            Paint paint4 = new Paint();
            this.g = paint4;
            paint4.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(style);
            Paint paint5 = new Paint();
            this.h = paint5;
            paint5.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.j = new float[8];
            Paint paint6 = new Paint();
            this.i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.p = dashPathEffect;
            this.g.setPathEffect(dashPathEffect);
            this.c = new float[100];
            this.b = new int[50];
            if (this.s) {
                this.e.setStrokeWidth(8.0f);
                this.i.setStrokeWidth(8.0f);
                this.f.setStrokeWidth(8.0f);
                this.t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.a, this.e);
        }

        private void d(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.q; i++) {
                int i2 = this.b[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                g(canvas);
            }
            if (z2) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.g);
        }

        private void f(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.r.width() / 2)) + min, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
        }

        private void h(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (hypot * hypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            l(str, this.h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            canvas.drawLine(f, f2, f10, f11, this.g);
        }

        private void i(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((f / 2.0f) - (this.r.width() / 2)) + 0.0f, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, 5.0f + f, 0.0f - ((f2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.g);
        }

        private void j(Canvas canvas, androidx.constraintlayout.motion.widget.g gVar) {
            this.d.reset();
            for (int i = 0; i <= 50; i++) {
                gVar.e(i / 50, this.j, 0);
                Path path = this.d;
                float[] fArr = this.j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.d;
                float[] fArr2 = this.j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.d;
                float[] fArr3 = this.j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.d;
                float[] fArr4 = this.j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.d.close();
            }
            this.e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.d, this.e);
            canvas.translate(-2.0f, -2.0f);
            this.e.setColor(-65536);
            canvas.drawPath(this.d, this.e);
        }

        private void k(Canvas canvas, int i, int i2, androidx.constraintlayout.motion.widget.g gVar) {
            int i3;
            int i4;
            View view = gVar.b;
            if (view != null) {
                i3 = view.getWidth();
                i4 = gVar.b.getHeight();
            } else {
                i3 = 0;
                i4 = 0;
            }
            for (int i5 = 1; i5 < i2 - 1; i5++) {
                if (i != 4 || this.b[i5 - 1] != 0) {
                    float[] fArr = this.c;
                    int i6 = i5 * 2;
                    float f = fArr[i6];
                    float f2 = fArr[i6 + 1];
                    this.d.reset();
                    this.d.moveTo(f, f2 + 10.0f);
                    this.d.lineTo(f + 10.0f, f2);
                    this.d.lineTo(f, f2 - 10.0f);
                    this.d.lineTo(f - 10.0f, f2);
                    this.d.close();
                    int i7 = i5 - 1;
                    gVar.q(i7);
                    if (i == 4) {
                        int i8 = this.b[i7];
                        if (i8 == 1) {
                            h(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i8 == 0) {
                            f(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i8 == 2) {
                            i(canvas, f - 0.0f, f2 - 0.0f, i3, i4);
                        }
                        canvas.drawPath(this.d, this.i);
                    }
                    if (i == 2) {
                        h(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 3) {
                        f(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        i(canvas, f - 0.0f, f2 - 0.0f, i3, i4);
                    }
                    canvas.drawPath(this.d, this.i);
                }
            }
            float[] fArr2 = this.a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f);
                float[] fArr3 = this.a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f);
            }
        }

        public void a(Canvas canvas, HashMap hashMap, int i, int i2) {
            if (hashMap == null || hashMap.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.Q) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
            }
            for (androidx.constraintlayout.motion.widget.g gVar : hashMap.values()) {
                int m = gVar.m();
                if (i2 > 0 && m == 0) {
                    m = 1;
                }
                if (m != 0) {
                    this.q = gVar.c(this.c, this.b);
                    if (m >= 1) {
                        int i3 = i / 16;
                        float[] fArr = this.a;
                        if (fArr == null || fArr.length != i3 * 2) {
                            this.a = new float[i3 * 2];
                            this.d = new Path();
                        }
                        int i4 = this.t;
                        canvas.translate(i4, i4);
                        this.e.setColor(1996488704);
                        this.i.setColor(1996488704);
                        this.f.setColor(1996488704);
                        this.g.setColor(1996488704);
                        gVar.d(this.a, i3);
                        b(canvas, m, this.q, gVar);
                        this.e.setColor(-21965);
                        this.f.setColor(-2067046);
                        this.i.setColor(-2067046);
                        this.g.setColor(-13391360);
                        int i5 = this.t;
                        canvas.translate(-i5, -i5);
                        b(canvas, m, this.q, gVar);
                        if (m == 5) {
                            j(canvas, gVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i, int i2, androidx.constraintlayout.motion.widget.g gVar) {
            if (i == 4) {
                d(canvas);
            }
            if (i == 2) {
                g(canvas);
            }
            if (i == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i, i2, gVar);
        }

        void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.r);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f {
        w60 a = new w60();
        w60 b = new w60();
        androidx.constraintlayout.widget.c c = null;
        androidx.constraintlayout.widget.c d = null;
        int e;
        int f;

        f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void i(w60 w60Var, androidx.constraintlayout.widget.c cVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            int i = 0;
            sparseArray.put(0, w60Var);
            sparseArray.put(MotionLayout.this.getId(), w60Var);
            if (cVar != null && cVar.d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.v(this.b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            ArrayList m1 = w60Var.m1();
            int size = m1.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = m1.get(i2);
                i2++;
                v60 v60Var = (v60) obj;
                sparseArray.put(((View) v60Var.t()).getId(), v60Var);
            }
            ArrayList m12 = w60Var.m1();
            int size2 = m12.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                v60 v60Var2 = (v60) m12.get(i3);
                View view = (View) v60Var2.t();
                cVar.l(view.getId(), layoutParams);
                v60Var2.f1(cVar.B(view.getId()));
                v60Var2.G0(cVar.w(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.j((ConstraintHelper) view, v60Var2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).v();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.d(false, view, v60Var2, layoutParams, sparseArray);
                if (cVar.A(view.getId()) == 1) {
                    v60Var2.e1(view.getVisibility());
                } else {
                    v60Var2.e1(cVar.z(view.getId()));
                }
                i3 = i4;
            }
            ArrayList m13 = w60Var.m1();
            int size3 = m13.size();
            while (i < size3) {
                Object obj2 = m13.get(i);
                i++;
                v60 v60Var3 = (v60) obj2;
                if (v60Var3 instanceof id3) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) v60Var3.t();
                    wz0 wz0Var = (wz0) v60Var3;
                    constraintHelper.t(w60Var, wz0Var, sparseArray);
                    ((id3) wz0Var).p1();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0130 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 338
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.f.a():void");
        }

        void b(w60 w60Var, w60 w60Var2) {
            ArrayList m1 = w60Var.m1();
            HashMap hashMap = new HashMap();
            hashMap.put(w60Var, w60Var2);
            w60Var2.m1().clear();
            w60Var2.m(w60Var, hashMap);
            int size = m1.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = m1.get(i2);
                i2++;
                v60 v60Var = (v60) obj;
                v60 xbVar = v60Var instanceof xb ? new xb() : v60Var instanceof ry0 ? new ry0() : v60Var instanceof mr0 ? new mr0() : v60Var instanceof wz0 ? new yz0() : new v60();
                w60Var2.a(xbVar);
                hashMap.put(v60Var, xbVar);
            }
            int size2 = m1.size();
            while (i < size2) {
                Object obj2 = m1.get(i);
                i++;
                v60 v60Var2 = (v60) obj2;
                ((v60) hashMap.get(v60Var2)).m(v60Var2, hashMap);
            }
        }

        v60 c(w60 w60Var, View view) {
            if (w60Var.t() == view) {
                return w60Var;
            }
            ArrayList m1 = w60Var.m1();
            int size = m1.size();
            for (int i = 0; i < size; i++) {
                v60 v60Var = (v60) m1.get(i);
                if (v60Var.t() == view) {
                    return v60Var;
                }
            }
            return null;
        }

        void d(w60 w60Var, androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.c = cVar;
            this.d = cVar2;
            this.a = new w60();
            this.b = new w60();
            this.a.Q1(((ConstraintLayout) MotionLayout.this).o.D1());
            this.b.Q1(((ConstraintLayout) MotionLayout.this).o.D1());
            this.a.p1();
            this.b.p1();
            b(((ConstraintLayout) MotionLayout.this).o, this.a);
            b(((ConstraintLayout) MotionLayout.this).o, this.b);
            if (MotionLayout.this.b0 > 0.5d) {
                if (cVar != null) {
                    i(this.a, cVar);
                }
                i(this.b, cVar2);
            } else {
                i(this.b, cVar2);
                if (cVar != null) {
                    i(this.a, cVar);
                }
            }
            this.a.T1(MotionLayout.this.r());
            this.a.V1();
            this.b.T1(MotionLayout.this.r());
            this.b.V1();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    w60 w60Var2 = this.a;
                    v60.b bVar = v60.b.WRAP_CONTENT;
                    w60Var2.K0(bVar);
                    this.b.K0(bVar);
                }
                if (layoutParams.height == -2) {
                    w60 w60Var3 = this.a;
                    v60.b bVar2 = v60.b.WRAP_CONTENT;
                    w60Var3.b1(bVar2);
                    this.b.b1(bVar2);
                }
            }
        }

        public boolean e(int i, int i2) {
            return (i == this.e && i2 == this.f) ? false : true;
        }

        public void f(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.Q0 = mode;
            motionLayout.R0 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.P == motionLayout2.getStartState()) {
                MotionLayout motionLayout3 = MotionLayout.this;
                w60 w60Var = this.b;
                androidx.constraintlayout.widget.c cVar = this.d;
                motionLayout3.v(w60Var, optimizationLevel, (cVar == null || cVar.d == 0) ? i : i2, (cVar == null || cVar.d == 0) ? i2 : i);
                androidx.constraintlayout.widget.c cVar2 = this.c;
                if (cVar2 != null) {
                    MotionLayout motionLayout4 = MotionLayout.this;
                    w60 w60Var2 = this.a;
                    int i3 = cVar2.d;
                    motionLayout4.v(w60Var2, optimizationLevel, i3 == 0 ? i : i2, i3 == 0 ? i2 : i);
                }
            } else {
                androidx.constraintlayout.widget.c cVar3 = this.c;
                if (cVar3 != null) {
                    MotionLayout motionLayout5 = MotionLayout.this;
                    w60 w60Var3 = this.a;
                    int i4 = cVar3.d;
                    motionLayout5.v(w60Var3, optimizationLevel, i4 == 0 ? i : i2, i4 == 0 ? i2 : i);
                }
                MotionLayout motionLayout6 = MotionLayout.this;
                w60 w60Var4 = this.b;
                androidx.constraintlayout.widget.c cVar4 = this.d;
                motionLayout6.v(w60Var4, optimizationLevel, (cVar4 == null || cVar4.d == 0) ? i : i2, (cVar4 == null || cVar4.d == 0) ? i2 : i);
            }
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                MotionLayout motionLayout7 = MotionLayout.this;
                motionLayout7.Q0 = mode;
                motionLayout7.R0 = mode2;
                if (motionLayout7.P == motionLayout7.getStartState()) {
                    MotionLayout motionLayout8 = MotionLayout.this;
                    w60 w60Var5 = this.b;
                    int i5 = this.d.d;
                    motionLayout8.v(w60Var5, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
                    androidx.constraintlayout.widget.c cVar5 = this.c;
                    if (cVar5 != null) {
                        MotionLayout motionLayout9 = MotionLayout.this;
                        w60 w60Var6 = this.a;
                        int i6 = cVar5.d;
                        motionLayout9.v(w60Var6, optimizationLevel, i6 == 0 ? i : i2, i6 == 0 ? i2 : i);
                    }
                } else {
                    androidx.constraintlayout.widget.c cVar6 = this.c;
                    if (cVar6 != null) {
                        MotionLayout motionLayout10 = MotionLayout.this;
                        w60 w60Var7 = this.a;
                        int i7 = cVar6.d;
                        motionLayout10.v(w60Var7, optimizationLevel, i7 == 0 ? i : i2, i7 == 0 ? i2 : i);
                    }
                    MotionLayout motionLayout11 = MotionLayout.this;
                    w60 w60Var8 = this.b;
                    int i8 = this.d.d;
                    motionLayout11.v(w60Var8, optimizationLevel, i8 == 0 ? i : i2, i8 == 0 ? i2 : i);
                }
                MotionLayout.this.M0 = this.a.U();
                MotionLayout.this.N0 = this.a.y();
                MotionLayout.this.O0 = this.b.U();
                MotionLayout.this.P0 = this.b.y();
                MotionLayout motionLayout12 = MotionLayout.this;
                motionLayout12.L0 = (motionLayout12.M0 == motionLayout12.O0 && motionLayout12.N0 == motionLayout12.P0) ? false : true;
            }
            MotionLayout motionLayout13 = MotionLayout.this;
            int i9 = motionLayout13.M0;
            int i10 = motionLayout13.N0;
            int i11 = motionLayout13.Q0;
            if (i11 == Integer.MIN_VALUE || i11 == 0) {
                i9 = (int) (i9 + (motionLayout13.S0 * (motionLayout13.O0 - i9)));
            }
            int i12 = i9;
            int i13 = motionLayout13.R0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                i10 = (int) (i10 + (motionLayout13.S0 * (motionLayout13.P0 - i10)));
            }
            MotionLayout.this.u(i, i2, i12, i10, this.a.L1() || this.b.L1(), this.a.J1() || this.b.J1());
        }

        public void g() {
            f(MotionLayout.this.R, MotionLayout.this.S);
            MotionLayout.this.D0();
        }

        public void h(int i, int i2) {
            this.e = i;
            this.f = i2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected interface g {
        void a();

        void b(MotionEvent motionEvent);

        float c();

        float d();

        void e(int i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class h implements g {
        private static h b = new h();
        VelocityTracker a;

        private h() {
        }

        public static h f() {
            b.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void a() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public float c() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public float d() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void e(int i) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class i {
        float a = Float.NaN;
        float b = Float.NaN;
        int c = -1;
        int d = -1;
        final String e = "motion.progress";
        final String f = "motion.velocity";
        final String g = "motion.StartState";
        final String h = "motion.EndState";

        i() {
        }

        void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                if (i == -1) {
                    MotionLayout.this.J0(this.d);
                } else {
                    int i2 = this.d;
                    if (i2 == -1) {
                        MotionLayout.this.B0(i, -1, -1);
                    } else {
                        MotionLayout.this.C0(i, i2);
                    }
                }
                MotionLayout.this.setState(k.SETUP);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
            } else {
                MotionLayout.this.A0(this.a, this.b);
                this.a = Float.NaN;
                this.b = Float.NaN;
                this.c = -1;
                this.d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.a);
            bundle.putFloat("motion.velocity", this.b);
            bundle.putInt("motion.StartState", this.c);
            bundle.putInt("motion.EndState", this.d);
            return bundle;
        }

        public void c() {
            this.d = MotionLayout.this.Q;
            this.c = MotionLayout.this.O;
            this.b = MotionLayout.this.getVelocity();
            this.a = MotionLayout.this.getProgress();
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(float f) {
            this.a = f;
        }

        public void f(int i) {
            this.c = i;
        }

        public void g(Bundle bundle) {
            this.a = bundle.getFloat("motion.progress");
            this.b = bundle.getFloat("motion.velocity");
            this.c = bundle.getInt("motion.StartState");
            this.d = bundle.getInt("motion.EndState");
        }

        public void h(float f) {
            this.b = f;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface j {
        void a(MotionLayout motionLayout, int i, int i2, float f);

        void b(MotionLayout motionLayout, int i, int i2);

        void c(MotionLayout motionLayout, int i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    enum k {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = null;
        this.N = 0.0f;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = 0;
        this.S = 0;
        this.T = true;
        this.U = new HashMap();
        this.V = 0L;
        this.W = 1.0f;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = false;
        this.g0 = false;
        this.k0 = 0;
        this.m0 = false;
        this.n0 = new au2();
        this.o0 = new d();
        this.q0 = true;
        this.v0 = false;
        this.A0 = false;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = 0;
        this.G0 = -1L;
        this.H0 = 0.0f;
        this.I0 = 0;
        this.J0 = 0.0f;
        this.K0 = false;
        this.L0 = false;
        this.T0 = new k91();
        this.U0 = false;
        this.W0 = null;
        this.X0 = null;
        this.Y0 = 0;
        this.Z0 = false;
        this.a1 = 0;
        this.b1 = new HashMap();
        this.f1 = new Rect();
        this.g1 = false;
        this.h1 = k.UNDEFINED;
        this.i1 = new f();
        this.j1 = false;
        this.k1 = new RectF();
        this.l1 = null;
        this.m1 = null;
        this.n1 = new ArrayList();
        u0(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        int childCount = getChildCount();
        this.i1.a();
        this.f0 = true;
        SparseArray sparseArray = new SparseArray();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            sparseArray.put(childAt.getId(), (androidx.constraintlayout.motion.widget.g) this.U.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int j2 = this.K.j();
        if (j2 != -1) {
            for (int i4 = 0; i4 < childCount; i4++) {
                androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i4));
                if (gVar != null) {
                    gVar.C(j2);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.U.size()];
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            androidx.constraintlayout.motion.widget.g gVar2 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i6));
            if (gVar2.h() != -1) {
                sparseBooleanArray.put(gVar2.h(), true);
                iArr[i5] = gVar2.h();
                i5++;
            }
        }
        if (this.D0 != null) {
            for (int i7 = 0; i7 < i5; i7++) {
                androidx.constraintlayout.motion.widget.g gVar3 = (androidx.constraintlayout.motion.widget.g) this.U.get(findViewById(iArr[i7]));
                if (gVar3 != null) {
                    this.K.t(gVar3);
                }
            }
            ArrayList arrayList = this.D0;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((MotionHelper) obj).C(this, this.U);
            }
            for (int i9 = 0; i9 < i5; i9++) {
                androidx.constraintlayout.motion.widget.g gVar4 = (androidx.constraintlayout.motion.widget.g) this.U.get(findViewById(iArr[i9]));
                if (gVar4 != null) {
                    gVar4.H(width, height, this.W, getNanoTime());
                }
            }
        } else {
            for (int i10 = 0; i10 < i5; i10++) {
                androidx.constraintlayout.motion.widget.g gVar5 = (androidx.constraintlayout.motion.widget.g) this.U.get(findViewById(iArr[i10]));
                if (gVar5 != null) {
                    this.K.t(gVar5);
                    gVar5.H(width, height, this.W, getNanoTime());
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            androidx.constraintlayout.motion.widget.g gVar6 = (androidx.constraintlayout.motion.widget.g) this.U.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && gVar6 != null) {
                this.K.t(gVar6);
                gVar6.H(width, height, this.W, getNanoTime());
            }
        }
        float E = this.K.E();
        if (E != 0.0f) {
            boolean z = ((double) E) < 0.0d;
            float abs = Math.abs(E);
            float f2 = -3.4028235E38f;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            float f5 = Float.MAX_VALUE;
            for (int i12 = 0; i12 < childCount; i12++) {
                androidx.constraintlayout.motion.widget.g gVar7 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i12));
                if (!Float.isNaN(gVar7.l)) {
                    for (int i13 = 0; i13 < childCount; i13++) {
                        androidx.constraintlayout.motion.widget.g gVar8 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i13));
                        if (!Float.isNaN(gVar8.l)) {
                            f3 = Math.min(f3, gVar8.l);
                            f2 = Math.max(f2, gVar8.l);
                        }
                    }
                    while (i2 < childCount) {
                        androidx.constraintlayout.motion.widget.g gVar9 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i2));
                        if (!Float.isNaN(gVar9.l)) {
                            gVar9.n = 1.0f / (1.0f - abs);
                            if (z) {
                                gVar9.m = abs - (((f2 - gVar9.l) / (f2 - f3)) * abs);
                            } else {
                                gVar9.m = abs - (((gVar9.l - f3) * abs) / (f2 - f3));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float n = gVar7.n();
                float o = gVar7.o();
                float f6 = z ? o - n : o + n;
                f5 = Math.min(f5, f6);
                f4 = Math.max(f4, f6);
            }
            while (i2 < childCount) {
                androidx.constraintlayout.motion.widget.g gVar10 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i2));
                float n2 = gVar10.n();
                float o2 = gVar10.o();
                float f7 = z ? o2 - n2 : o2 + n2;
                gVar10.n = 1.0f / (1.0f - abs);
                gVar10.m = abs - (((f7 - f5) * abs) / (f4 - f5));
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect E0(v60 v60Var) {
        this.f1.top = v60Var.W();
        this.f1.left = v60Var.V();
        Rect rect = this.f1;
        int U = v60Var.U();
        Rect rect2 = this.f1;
        rect.right = U + rect2.left;
        int y = v60Var.y();
        Rect rect3 = this.f1;
        rect2.bottom = y + rect3.top;
        return rect3;
    }

    private static boolean O0(float f2, float f3, float f4) {
        if (f2 > 0.0f) {
            float f5 = f2 / f4;
            return f3 + ((f2 * f5) - (((f4 * f5) * f5) / 2.0f)) > 1.0f;
        }
        float f6 = (-f2) / f4;
        return f3 + ((f2 * f6) + (((f4 * f6) * f6) / 2.0f)) < 0.0f;
    }

    private boolean e0(View view, MotionEvent motionEvent, float f2, float f3) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f2, f3);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f2, -f3);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f2, f3);
        if (this.m1 == null) {
            this.m1 = new Matrix();
        }
        matrix.invert(this.m1);
        obtain.transform(this.m1);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    private void f0() {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int F = iVar.F();
        androidx.constraintlayout.motion.widget.i iVar2 = this.K;
        g0(F, iVar2.l(iVar2.F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ArrayList o = this.K.o();
        int size = o.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = o.get(i2);
            i2++;
            i.b bVar = (i.b) obj;
            if (bVar == this.K.c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            h0(bVar);
            int A = bVar.A();
            int y = bVar.y();
            String c2 = gc0.c(getContext(), A);
            String c3 = gc0.c(getContext(), y);
            if (sparseIntArray.get(A) == y) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + c2 + "->" + c3);
            }
            if (sparseIntArray2.get(y) == A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + c2 + "->" + c3);
            }
            sparseIntArray.put(A, y);
            sparseIntArray2.put(y, A);
            if (this.K.l(A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + c2);
            }
            if (this.K.l(y) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + c2);
            }
        }
    }

    private void g0(int i2, androidx.constraintlayout.widget.c cVar) {
        String c2 = gc0.c(getContext(), i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (cVar.v(id) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO CONSTRAINTS for " + gc0.d(childAt));
            }
        }
        int[] x = cVar.x();
        for (int i4 = 0; i4 < x.length; i4++) {
            int i5 = x[i4];
            String c3 = gc0.c(getContext(), i5);
            if (findViewById(x[i4]) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO View matches id " + c3);
            }
            if (cVar.w(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c3 + ") no LAYOUT_HEIGHT");
            }
            if (cVar.B(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c3 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    private void h0(i.b bVar) {
        if (bVar.A() == bVar.y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    private void i0() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(childAt);
            if (gVar != null) {
                gVar.D(childAt);
            }
        }
    }

    private void l0() {
        boolean z;
        float signum = Math.signum(this.d0 - this.b0);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.L;
        float f2 = this.b0 + (!(interpolator instanceof au2) ? (((nanoTime - this.c0) * signum) * 1.0E-9f) / this.W : 0.0f);
        if (this.e0) {
            f2 = this.d0;
        }
        if ((signum <= 0.0f || f2 < this.d0) && (signum > 0.0f || f2 > this.d0)) {
            z = false;
        } else {
            f2 = this.d0;
            z = true;
        }
        if (interpolator != null && !z) {
            f2 = this.m0 ? interpolator.getInterpolation((nanoTime - this.V) * 1.0E-9f) : interpolator.getInterpolation(f2);
        }
        if ((signum > 0.0f && f2 >= this.d0) || (signum <= 0.0f && f2 <= this.d0)) {
            f2 = this.d0;
        }
        this.S0 = f2;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.M;
        if (interpolator2 != null) {
            f2 = interpolator2.getInterpolation(f2);
        }
        float f3 = f2;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(childAt);
            if (gVar != null) {
                gVar.x(childAt, f3, nanoTime2, this.T0);
            }
        }
        if (this.L0) {
            requestLayout();
        }
    }

    private void m0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.h0 == null && ((copyOnWriteArrayList = this.E0) == null || copyOnWriteArrayList.isEmpty())) || this.J0 == this.a0) {
            return;
        }
        if (this.I0 != -1) {
            j jVar = this.h0;
            if (jVar != null) {
                jVar.b(this, this.O, this.Q);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.E0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).b(this, this.O, this.Q);
                }
            }
            this.K0 = true;
        }
        this.I0 = -1;
        float f2 = this.a0;
        this.J0 = f2;
        j jVar2 = this.h0;
        if (jVar2 != null) {
            jVar2.a(this, this.O, this.Q, f2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.E0;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((j) it2.next()).a(this, this.O, this.Q, this.a0);
            }
        }
        this.K0 = true;
    }

    private boolean t0(float f2, float f3, View view, MotionEvent motionEvent) {
        boolean z;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (t0((r3.getLeft() + f2) - view.getScrollX(), (r3.getTop() + f3) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            this.k1.set(f2, f3, (view.getRight() + f2) - view.getLeft(), (view.getBottom() + f3) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.k1.contains(motionEvent.getX(), motionEvent.getY())) && e0(view, motionEvent, -f2, -f3)) {
                return true;
            }
        }
        return z;
    }

    private void u0(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.i iVar;
        o1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.Y8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == yb2.b9) {
                    this.K = new androidx.constraintlayout.motion.widget.i(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == yb2.a9) {
                    this.P = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == yb2.d9) {
                    this.d0 = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f0 = true;
                } else if (index == yb2.Z8) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == yb2.e9) {
                    if (this.k0 == 0) {
                        this.k0 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == yb2.c9) {
                    this.k0 = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.K == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.K = null;
            }
        }
        if (this.k0 != 0) {
            f0();
        }
        if (this.P != -1 || (iVar = this.K) == null) {
            return;
        }
        this.P = iVar.F();
        this.O = this.K.F();
        this.Q = this.K.q();
    }

    private void y0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.h0 == null && ((copyOnWriteArrayList = this.E0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i2 = 0;
        this.K0 = false;
        ArrayList arrayList = this.n1;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            j jVar = this.h0;
            if (jVar != null) {
                jVar.c(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.E0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).c(this, num.intValue());
                }
            }
        }
        this.n1.clear();
    }

    public void A0(float f2, float f3) {
        if (isAttachedToWindow()) {
            setProgress(f2);
            setState(k.MOVING);
            this.N = f3;
            c0(1.0f);
            return;
        }
        if (this.V0 == null) {
            this.V0 = new i();
        }
        this.V0.e(f2);
        this.V0.h(f3);
    }

    public void B0(int i2, int i3, int i4) {
        setState(k.SETUP);
        this.P = i2;
        this.O = -1;
        this.Q = -1;
        androidx.constraintlayout.widget.b bVar = this.w;
        if (bVar != null) {
            bVar.d(i2, i3, i4);
            return;
        }
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            iVar.l(i2).i(this);
        }
    }

    public void C0(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.V0 == null) {
                this.V0 = new i();
            }
            this.V0.f(i2);
            this.V0.d(i3);
            return;
        }
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            this.O = i2;
            this.Q = i3;
            iVar.X(i2, i3);
            this.i1.d(this.o, this.K.l(i2), this.K.l(i3));
            z0();
            this.b0 = 0.0f;
            I0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (r10 != 7) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F0(int r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.F0(int, float, float):void");
    }

    public void G0() {
        c0(1.0f);
        this.W0 = null;
    }

    public void H0(Runnable runnable) {
        c0(1.0f);
        this.W0 = runnable;
    }

    public void I0() {
        c0(0.0f);
    }

    public void J0(int i2) {
        if (isAttachedToWindow()) {
            K0(i2, -1, -1);
            return;
        }
        if (this.V0 == null) {
            this.V0 = new i();
        }
        this.V0.d(i2);
    }

    public void K0(int i2, int i3, int i4) {
        L0(i2, i3, i4, -1);
    }

    public void L0(int i2, int i3, int i4, int i5) {
        tt2 tt2Var;
        int a2;
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null && (tt2Var = iVar.b) != null && (a2 = tt2Var.a(this.P, i2, i3, i4)) != -1) {
            i2 = a2;
        }
        int i6 = this.P;
        if (i6 == i2) {
            return;
        }
        if (this.O == i2) {
            c0(0.0f);
            if (i5 > 0) {
                this.W = i5 / 1000.0f;
                return;
            }
            return;
        }
        if (this.Q == i2) {
            c0(1.0f);
            if (i5 > 0) {
                this.W = i5 / 1000.0f;
                return;
            }
            return;
        }
        this.Q = i2;
        if (i6 != -1) {
            C0(i6, i2);
            c0(1.0f);
            this.b0 = 0.0f;
            G0();
            if (i5 > 0) {
                this.W = i5 / 1000.0f;
                return;
            }
            return;
        }
        this.m0 = false;
        this.d0 = 1.0f;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.c0 = getNanoTime();
        this.V = getNanoTime();
        this.e0 = false;
        this.L = null;
        if (i5 == -1) {
            this.W = this.K.p() / 1000.0f;
        }
        this.O = -1;
        this.K.X(-1, this.Q);
        SparseArray sparseArray = new SparseArray();
        if (i5 == 0) {
            this.W = this.K.p() / 1000.0f;
        } else if (i5 > 0) {
            this.W = i5 / 1000.0f;
        }
        int childCount = getChildCount();
        this.U.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            this.U.put(childAt, new androidx.constraintlayout.motion.widget.g(childAt));
            sparseArray.put(childAt.getId(), (androidx.constraintlayout.motion.widget.g) this.U.get(childAt));
        }
        this.f0 = true;
        this.i1.d(this.o, null, this.K.l(i2));
        z0();
        this.i1.a();
        i0();
        int width = getWidth();
        int height = getHeight();
        if (this.D0 != null) {
            for (int i8 = 0; i8 < childCount; i8++) {
                androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i8));
                if (gVar != null) {
                    this.K.t(gVar);
                }
            }
            ArrayList arrayList = this.D0;
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                ((MotionHelper) obj).C(this, this.U);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                androidx.constraintlayout.motion.widget.g gVar2 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i10));
                if (gVar2 != null) {
                    gVar2.H(width, height, this.W, getNanoTime());
                }
            }
        } else {
            for (int i11 = 0; i11 < childCount; i11++) {
                androidx.constraintlayout.motion.widget.g gVar3 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i11));
                if (gVar3 != null) {
                    this.K.t(gVar3);
                    gVar3.H(width, height, this.W, getNanoTime());
                }
            }
        }
        float E = this.K.E();
        if (E != 0.0f) {
            float f2 = Float.MAX_VALUE;
            float f3 = -3.4028235E38f;
            for (int i12 = 0; i12 < childCount; i12++) {
                androidx.constraintlayout.motion.widget.g gVar4 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i12));
                float o = gVar4.o() + gVar4.n();
                f2 = Math.min(f2, o);
                f3 = Math.max(f3, o);
            }
            for (int i13 = 0; i13 < childCount; i13++) {
                androidx.constraintlayout.motion.widget.g gVar5 = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i13));
                float n = gVar5.n();
                float o2 = gVar5.o();
                gVar5.n = 1.0f / (1.0f - E);
                gVar5.m = E - ((((n + o2) - f2) * E) / (f3 - f2));
            }
        }
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.f0 = true;
        invalidate();
    }

    public void M0() {
        this.i1.d(this.o, this.K.l(this.O), this.K.l(this.Q));
        z0();
    }

    public void N0(int i2, androidx.constraintlayout.widget.c cVar) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            iVar.U(i2, cVar);
        }
        M0();
        if (this.P == i2) {
            cVar.i(this);
        }
    }

    void c0(float f2) {
        if (this.K == null) {
            return;
        }
        float f3 = this.b0;
        float f4 = this.a0;
        if (f3 != f4 && this.e0) {
            this.b0 = f4;
        }
        float f5 = this.b0;
        if (f5 == f2) {
            return;
        }
        this.m0 = false;
        this.d0 = f2;
        this.W = r0.p() / 1000.0f;
        setProgress(this.d0);
        this.L = null;
        this.M = this.K.s();
        this.e0 = false;
        this.V = getNanoTime();
        this.f0 = true;
        this.a0 = f5;
        this.b0 = f5;
        invalidate();
    }

    public boolean d0(int i2, androidx.constraintlayout.motion.widget.g gVar) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            return iVar.g(i2, gVar);
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        l lVar;
        ArrayList arrayList = this.D0;
        int i2 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((MotionHelper) obj).B(canvas);
            }
        }
        k0(false);
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null && (lVar = iVar.s) != null) {
            lVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.K == null) {
            return;
        }
        if ((this.k0 & 1) == 1 && !isInEditMode()) {
            this.F0++;
            long nanoTime = getNanoTime();
            long j2 = this.G0;
            if (j2 != -1) {
                if (nanoTime - j2 > 200000000) {
                    this.H0 = ((int) ((this.F0 / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.F0 = 0;
                    this.G0 = nanoTime;
                }
            } else {
                this.G0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.H0 + " fps " + gc0.e(this, this.O) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(gc0.e(this, this.Q));
            sb.append(" (progress: ");
            sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb.append(" ) state=");
            int i4 = this.P;
            sb.append(i4 == -1 ? "undefined" : gc0.e(this, i4));
            String sb2 = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
        }
        if (this.k0 > 1) {
            if (this.l0 == null) {
                this.l0 = new e();
            }
            this.l0.a(canvas, this.U, this.K.p(), this.k0);
        }
        ArrayList arrayList2 = this.D0;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((MotionHelper) obj2).A(canvas);
            }
        }
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            return null;
        }
        return iVar.n();
    }

    public int getCurrentState() {
        return this.P;
    }

    public ArrayList<i.b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            return null;
        }
        return iVar.o();
    }

    public ve0 getDesignTool() {
        if (this.p0 == null) {
            this.p0 = new ve0(this);
        }
        return this.p0;
    }

    public int getEndState() {
        return this.Q;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.b0;
    }

    public int getStartState() {
        return this.O;
    }

    public float getTargetPosition() {
        return this.d0;
    }

    public Bundle getTransitionState() {
        if (this.V0 == null) {
            this.V0 = new i();
        }
        this.V0.c();
        return this.V0.b();
    }

    public long getTransitionTimeMs() {
        if (this.K != null) {
            this.W = r0.p() / 1000.0f;
        }
        return (long) (this.W * 1000.0f);
    }

    public float getVelocity() {
        return this.N;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // defpackage.ys1
    public void j(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.v0 || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.v0 = false;
    }

    void j0(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(getChildAt(i2));
            if (gVar != null) {
                gVar.f(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void k0(boolean r21) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.k0(boolean):void");
    }

    @Override // defpackage.xs1
    public boolean l(View view, View view2, int i2, int i3) {
        i.b bVar;
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        return (iVar == null || (bVar = iVar.c) == null || bVar.B() == null || (this.K.c.B().e() & 2) != 0) ? false : true;
    }

    @Override // defpackage.xs1
    public void m(View view, View view2, int i2, int i3) {
        this.y0 = getNanoTime();
        this.z0 = 0.0f;
        this.w0 = 0.0f;
        this.x0 = 0.0f;
    }

    @Override // defpackage.xs1
    public void n(View view, int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            float f2 = this.z0;
            if (f2 == 0.0f) {
                return;
            }
            iVar.Q(this.w0 / f2, this.x0 / f2);
        }
    }

    protected void n0() {
        int i2;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.h0 != null || ((copyOnWriteArrayList = this.E0) != null && !copyOnWriteArrayList.isEmpty())) && this.I0 == -1) {
            this.I0 = this.P;
            if (this.n1.isEmpty()) {
                i2 = -1;
            } else {
                ArrayList arrayList = this.n1;
                i2 = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i3 = this.P;
            if (i2 != i3 && i3 != -1) {
                this.n1.add(Integer.valueOf(i3));
            }
        }
        y0();
        Runnable runnable = this.W0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.X0;
        if (iArr == null || this.Y0 <= 0) {
            return;
        }
        J0(iArr[0]);
        int[] iArr2 = this.X0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.Y0--;
    }

    @Override // defpackage.xs1
    public void o(View view, int i2, int i3, int[] iArr, int i4) {
        i.b bVar;
        androidx.constraintlayout.motion.widget.j B;
        int q;
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null || (bVar = iVar.c) == null || !bVar.C()) {
            return;
        }
        int i5 = -1;
        if (!bVar.C() || (B = bVar.B()) == null || (q = B.q()) == -1 || view.getId() == q) {
            if (iVar.w()) {
                androidx.constraintlayout.motion.widget.j B2 = bVar.B();
                if (B2 != null && (B2.e() & 4) != 0) {
                    i5 = i3;
                }
                float f2 = this.a0;
                if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(i5)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float x = iVar.x(i2, i3);
                float f3 = this.b0;
                if ((f3 <= 0.0f && x < 0.0f) || (f3 >= 1.0f && x > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f4 = this.a0;
            long nanoTime = getNanoTime();
            float f5 = i2;
            this.w0 = f5;
            float f6 = i3;
            this.x0 = f6;
            this.z0 = (float) ((nanoTime - this.y0) * 1.0E-9d);
            this.y0 = nanoTime;
            iVar.P(f5, f6);
            if (f4 != this.a0) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            k0(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.v0 = true;
        }
    }

    void o0(int i2, float f2, float f3, float f4, float[] fArr) {
        String resourceName;
        HashMap hashMap = this.U;
        View i3 = i(i2);
        androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) hashMap.get(i3);
        if (gVar != null) {
            gVar.l(f2, f3, f4, fArr);
            float y = i3.getY();
            this.i0 = f2;
            this.j0 = y;
            return;
        }
        if (i3 == null) {
            resourceName = "" + i2;
        } else {
            resourceName = i3.getContext().getResources().getResourceName(i2);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        i.b bVar;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.e1 = display.getRotation();
        }
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null && (i2 = this.P) != -1) {
            androidx.constraintlayout.widget.c l = iVar.l(i2);
            this.K.T(this);
            ArrayList arrayList = this.D0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((MotionHelper) obj).z(this);
                }
            }
            if (l != null) {
                l.i(this);
            }
            this.O = this.P;
        }
        x0();
        i iVar2 = this.V0;
        if (iVar2 != null) {
            if (this.g1) {
                post(new b());
                return;
            } else {
                iVar2.a();
                return;
            }
        }
        androidx.constraintlayout.motion.widget.i iVar3 = this.K;
        if (iVar3 == null || (bVar = iVar3.c) == null || bVar.x() != 4) {
            return;
        }
        G0();
        setState(k.SETUP);
        setState(k.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.j B;
        int q;
        RectF p;
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null && this.T) {
            l lVar = iVar.s;
            if (lVar != null) {
                lVar.h(motionEvent);
            }
            i.b bVar = this.K.c;
            if (bVar != null && bVar.C() && (B = bVar.B()) != null && ((motionEvent.getAction() != 0 || (p = B.p(this, new RectF())) == null || p.contains(motionEvent.getX(), motionEvent.getY())) && (q = B.q()) != -1)) {
                View view = this.l1;
                if (view == null || view.getId() != q) {
                    this.l1 = findViewById(q);
                }
                if (this.l1 != null) {
                    this.k1.set(r0.getLeft(), this.l1.getTop(), this.l1.getRight(), this.l1.getBottom());
                    if (this.k1.contains(motionEvent.getX(), motionEvent.getY()) && !t0(this.l1.getLeft(), this.l1.getTop(), this.l1, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        MotionLayout motionLayout;
        this.U0 = true;
        try {
            if (this.K == null) {
                super.onLayout(z, i2, i3, i4, i5);
                this.U0 = false;
                return;
            }
            motionLayout = this;
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            try {
                if (motionLayout.t0 == i6) {
                    if (motionLayout.u0 != i7) {
                    }
                    motionLayout.t0 = i6;
                    motionLayout.u0 = i7;
                    motionLayout.r0 = i6;
                    motionLayout.s0 = i7;
                    motionLayout.U0 = false;
                }
                z0();
                k0(true);
                motionLayout.t0 = i6;
                motionLayout.u0 = i7;
                motionLayout.r0 = i6;
                motionLayout.s0 = i7;
                motionLayout.U0 = false;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                motionLayout.U0 = false;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.K == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z = false;
        boolean z2 = (this.R == i2 && this.S == i3) ? false : true;
        if (this.j1) {
            this.j1 = false;
            x0();
            y0();
            z2 = true;
        }
        if (this.t) {
            z2 = true;
        }
        this.R = i2;
        this.S = i3;
        int F = this.K.F();
        int q = this.K.q();
        if ((z2 || this.i1.e(F, q)) && this.O != -1) {
            super.onMeasure(i2, i3);
            this.i1.d(this.o, this.K.l(F), this.K.l(q));
            this.i1.g();
            this.i1.h(F, q);
        } else {
            if (z2) {
                super.onMeasure(i2, i3);
            }
            z = true;
        }
        if (this.L0 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int U = this.o.U() + getPaddingLeft() + getPaddingRight();
            int y = this.o.y() + paddingTop;
            int i4 = this.Q0;
            if (i4 == Integer.MIN_VALUE || i4 == 0) {
                U = (int) (this.M0 + (this.S0 * (this.O0 - r8)));
                requestLayout();
            }
            int i5 = this.R0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                y = (int) (this.N0 + (this.S0 * (this.P0 - r8)));
                requestLayout();
            }
            setMeasuredDimension(U, y);
        }
        l0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar != null) {
            iVar.W(r());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null || !this.T || !iVar.b0()) {
            return super.onTouchEvent(motionEvent);
        }
        i.b bVar = this.K.c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.K.R(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.E0 == null) {
                this.E0 = new CopyOnWriteArrayList();
            }
            this.E0.add(motionHelper);
            if (motionHelper.y()) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                }
                this.B0.add(motionHelper);
            }
            if (motionHelper.x()) {
                if (this.C0 == null) {
                    this.C0 = new ArrayList();
                }
                this.C0.add(motionHelper);
            }
            if (motionHelper.w()) {
                if (this.D0 == null) {
                    this.D0 = new ArrayList();
                }
                this.D0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.B0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.C0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public androidx.constraintlayout.widget.c p0(int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            return null;
        }
        return iVar.l(i2);
    }

    androidx.constraintlayout.motion.widget.g q0(int i2) {
        return (androidx.constraintlayout.motion.widget.g) this.U.get(findViewById(i2));
    }

    public i.b r0(int i2) {
        return this.K.G(i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.i iVar;
        i.b bVar;
        if (this.L0 || this.P != -1 || (iVar = this.K) == null || (bVar = iVar.c) == null || bVar.z() != 0) {
            super.requestLayout();
        }
    }

    public void s0(View view, float f2, float f3, float[] fArr, int i2) {
        float f4;
        float[] fArr2;
        float f5 = this.N;
        float f6 = this.b0;
        if (this.L != null) {
            float signum = Math.signum(this.d0 - f6);
            float interpolation = this.L.getInterpolation(this.b0 + 1.0E-5f);
            f4 = this.L.getInterpolation(this.b0);
            f5 = (signum * ((interpolation - f4) / 1.0E-5f)) / this.W;
        } else {
            f4 = f6;
        }
        Interpolator interpolator = this.L;
        if (interpolator instanceof om1) {
            f5 = ((om1) interpolator).a();
        }
        androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.U.get(view);
        if ((i2 & 1) == 0) {
            fArr2 = fArr;
            gVar.r(f4, view.getWidth(), view.getHeight(), f2, f3, fArr2);
        } else {
            fArr2 = fArr;
            gVar.l(f4, f2, f3, fArr2);
        }
        if (i2 < 2) {
            fArr2[0] = fArr2[0] * f5;
            fArr2[1] = fArr2[1] * f5;
        }
    }

    public void setDebugMode(int i2) {
        this.k0 = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.g1 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.T = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.K != null) {
            setState(k.MOVING);
            Interpolator s = this.K.s();
            if (s != null) {
                setProgress(s.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.C0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.C0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.B0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.B0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.V0 == null) {
                this.V0 = new i();
            }
            this.V0.e(f2);
            return;
        }
        if (f2 <= 0.0f) {
            if (this.b0 == 1.0f && this.P == this.Q) {
                setState(k.MOVING);
            }
            this.P = this.O;
            if (this.b0 == 0.0f) {
                setState(k.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            if (this.b0 == 0.0f && this.P == this.O) {
                setState(k.MOVING);
            }
            this.P = this.Q;
            if (this.b0 == 1.0f) {
                setState(k.FINISHED);
            }
        } else {
            this.P = -1;
            setState(k.MOVING);
        }
        if (this.K == null) {
            return;
        }
        this.e0 = true;
        this.d0 = f2;
        this.a0 = f2;
        this.c0 = -1L;
        this.V = -1L;
        this.L = null;
        this.f0 = true;
        invalidate();
    }

    public void setScene(androidx.constraintlayout.motion.widget.i iVar) {
        this.K = iVar;
        iVar.W(r());
        z0();
    }

    void setStartState(int i2) {
        if (isAttachedToWindow()) {
            this.P = i2;
            return;
        }
        if (this.V0 == null) {
            this.V0 = new i();
        }
        this.V0.f(i2);
        this.V0.d(i2);
    }

    void setState(k kVar) {
        k kVar2 = k.FINISHED;
        if (kVar == kVar2 && this.P == -1) {
            return;
        }
        k kVar3 = this.h1;
        this.h1 = kVar;
        k kVar4 = k.MOVING;
        if (kVar3 == kVar4 && kVar == kVar4) {
            m0();
        }
        int i2 = c.a[kVar3.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && kVar == kVar2) {
                n0();
                return;
            }
            return;
        }
        if (kVar == kVar4) {
            m0();
        }
        if (kVar == kVar2) {
            n0();
        }
    }

    public void setTransition(int i2) {
        if (this.K != null) {
            i.b r0 = r0(i2);
            this.O = r0.A();
            this.Q = r0.y();
            if (!isAttachedToWindow()) {
                if (this.V0 == null) {
                    this.V0 = new i();
                }
                this.V0.f(this.O);
                this.V0.d(this.Q);
                return;
            }
            int i3 = this.P;
            float f2 = i3 == this.O ? 0.0f : i3 == this.Q ? 1.0f : Float.NaN;
            this.K.Y(r0);
            this.i1.d(this.o, this.K.l(this.O), this.K.l(this.Q));
            z0();
            if (this.b0 != f2) {
                if (f2 == 0.0f) {
                    j0(true);
                    this.K.l(this.O).i(this);
                } else if (f2 == 1.0f) {
                    j0(false);
                    this.K.l(this.Q).i(this);
                }
            }
            this.b0 = Float.isNaN(f2) ? 0.0f : f2;
            if (!Float.isNaN(f2)) {
                setProgress(f2);
                return;
            }
            Log.v("MotionLayout", gc0.b() + " transitionToStart ");
            I0();
        }
    }

    public void setTransitionDuration(int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            iVar.V(i2);
        }
    }

    public void setTransitionListener(j jVar) {
        this.h0 = jVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.V0 == null) {
            this.V0 = new i();
        }
        this.V0.g(bundle);
        if (isAttachedToWindow()) {
            this.V0.a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void t(int i2) {
        this.w = null;
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return gc0.c(context, this.O) + "->" + gc0.c(context, this.Q) + " (pos:" + this.b0 + " Dpos/Dt:" + this.N;
    }

    public boolean v0() {
        return this.T;
    }

    protected g w0() {
        return h.f();
    }

    void x0() {
        androidx.constraintlayout.motion.widget.i iVar = this.K;
        if (iVar == null) {
            return;
        }
        if (iVar.h(this, this.P)) {
            requestLayout();
            return;
        }
        int i2 = this.P;
        if (i2 != -1) {
            this.K.f(this, i2);
        }
        if (this.K.b0()) {
            this.K.Z();
        }
    }

    public void z0() {
        this.i1.g();
        invalidate();
    }

    protected void setTransition(i.b bVar) {
        this.K.Y(bVar);
        setState(k.SETUP);
        if (this.P == this.K.q()) {
            this.b0 = 1.0f;
            this.a0 = 1.0f;
            this.d0 = 1.0f;
        } else {
            this.b0 = 0.0f;
            this.a0 = 0.0f;
            this.d0 = 0.0f;
        }
        this.c0 = bVar.D(1) ? -1L : getNanoTime();
        int F = this.K.F();
        int q = this.K.q();
        if (F == this.O && q == this.Q) {
            return;
        }
        this.O = F;
        this.Q = q;
        this.K.X(F, q);
        this.i1.d(this.o, this.K.l(this.O), this.K.l(this.Q));
        this.i1.h(this.O, this.Q);
        this.i1.g();
        z0();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.M = null;
        this.N = 0.0f;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = 0;
        this.S = 0;
        this.T = true;
        this.U = new HashMap();
        this.V = 0L;
        this.W = 1.0f;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = false;
        this.g0 = false;
        this.k0 = 0;
        this.m0 = false;
        this.n0 = new au2();
        this.o0 = new d();
        this.q0 = true;
        this.v0 = false;
        this.A0 = false;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = 0;
        this.G0 = -1L;
        this.H0 = 0.0f;
        this.I0 = 0;
        this.J0 = 0.0f;
        this.K0 = false;
        this.L0 = false;
        this.T0 = new k91();
        this.U0 = false;
        this.W0 = null;
        this.X0 = null;
        this.Y0 = 0;
        this.Z0 = false;
        this.a1 = 0;
        this.b1 = new HashMap();
        this.f1 = new Rect();
        this.g1 = false;
        this.h1 = k.UNDEFINED;
        this.i1 = new f();
        this.j1 = false;
        this.k1 = new RectF();
        this.l1 = null;
        this.m1 = null;
        this.n1 = new ArrayList();
        u0(attributeSet);
    }

    @Override // defpackage.xs1
    public void k(View view, int i2, int i3, int i4, int i5, int i6) {
    }
}
