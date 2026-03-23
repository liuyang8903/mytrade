package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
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
import defpackage.hi2;
import defpackage.ia0;
import defpackage.jv0;
import defpackage.lv0;
import defpackage.mm1;
import defpackage.mu0;
import defpackage.ng1;
import defpackage.nz2;
import defpackage.o22;
import defpackage.o50;
import defpackage.p50;
import defpackage.tb;
import defpackage.uh2;
import defpackage.un0;
import defpackage.vc0;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements mm1 {
    public static boolean Z0;
    private ArrayList A0;
    private ArrayList B0;
    private int C0;
    private long D0;
    private float E0;
    private int F0;
    private float G0;
    boolean H0;
    protected boolean I0;
    androidx.constraintlayout.motion.widget.i J;
    int J0;
    Interpolator K;
    int K0;
    float L;
    int L0;
    private int M;
    int M0;
    int N;
    int N0;
    private int O;
    int O0;
    private int P;
    float P0;
    private int Q;
    private androidx.constraintlayout.motion.widget.b Q0;
    private boolean R;
    private boolean R0;
    HashMap S;
    private h S0;
    private long T;
    j T0;
    private float U;
    e U0;
    float V;
    private boolean V0;
    float W;
    private RectF W0;
    private View X0;
    ArrayList Y0;
    private long a0;
    float b0;
    private boolean c0;
    boolean d0;
    boolean e0;
    private i f0;
    private float g0;
    private float h0;
    int i0;
    d j0;
    private boolean k0;
    private hi2 l0;
    private c m0;
    private vc0 n0;
    boolean o0;
    int p0;
    int q0;
    int r0;
    int s0;
    boolean t0;
    float u0;
    float v0;
    long w0;
    float x0;
    private boolean y0;
    private ArrayList z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.values().length];
            a = iArr;
            try {
                iArr[j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends ng1 {
        float a = 0.0f;
        float b = 0.0f;
        float c;

        c() {
        }

        @Override // defpackage.ng1
        public float a() {
            return MotionLayout.this.L;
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
                MotionLayout.this.L = f4 - (f5 * f);
                f2 = (f4 * f) - (((f5 * f) * f) / 2.0f);
                f3 = this.b;
            } else {
                float f6 = this.c;
                if ((-f4) / f6 < f) {
                    f = (-f4) / f6;
                }
                MotionLayout.this.L = (f6 * f) + f4;
                f2 = (f4 * f) + (((f6 * f) * f) / 2.0f);
                f3 = this.b;
            }
            return f2 + f3;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class d {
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

        public d() {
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
                if (i2 == 2) {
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
                gVar.d(i / 50, this.j, 0);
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
            View view = gVar.a;
            if (view != null) {
                i3 = view.getWidth();
                i4 = gVar.a.getHeight();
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
                    gVar.j(i7);
                    if (i == 4) {
                        int i8 = this.b[i7];
                        if (i8 == 1) {
                            h(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i8 == 2) {
                            f(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i8 == 3) {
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
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.O) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
            }
            for (androidx.constraintlayout.motion.widget.g gVar : hashMap.values()) {
                int g = gVar.g();
                if (i2 > 0 && g == 0) {
                    g = 1;
                }
                if (g != 0) {
                    this.q = gVar.b(this.c, this.b);
                    if (g >= 1) {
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
                        gVar.c(this.a, i3);
                        b(canvas, g, this.q, gVar);
                        this.e.setColor(-21965);
                        this.f.setColor(-2067046);
                        this.i.setColor(-2067046);
                        this.g.setColor(-13391360);
                        int i5 = this.t;
                        canvas.translate(-i5, -i5);
                        b(canvas, g, this.q, gVar);
                        if (g == 5) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e {
        p50 a = new p50();
        p50 b = new p50();
        androidx.constraintlayout.widget.c c = null;
        androidx.constraintlayout.widget.c d = null;
        int e;
        int f;

        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void i(p50 p50Var, androidx.constraintlayout.widget.c cVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            int i = 0;
            sparseArray.put(0, p50Var);
            sparseArray.put(MotionLayout.this.getId(), p50Var);
            ArrayList L0 = p50Var.L0();
            int size = L0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = L0.get(i2);
                i2++;
                o50 o50Var = (o50) obj;
                sparseArray.put(((View) o50Var.r()).getId(), o50Var);
            }
            ArrayList L02 = p50Var.L0();
            int size2 = L02.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                o50 o50Var2 = (o50) L02.get(i3);
                View view = (View) o50Var2.r();
                cVar.g(view.getId(), layoutParams);
                o50Var2.F0(cVar.u(view.getId()));
                o50Var2.i0(cVar.p(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.e((ConstraintHelper) view, o50Var2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).t();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.c(false, view, o50Var2, layoutParams, sparseArray);
                if (cVar.t(view.getId()) == 1) {
                    o50Var2.E0(view.getVisibility());
                } else {
                    o50Var2.E0(cVar.s(view.getId()));
                }
                i3 = i4;
            }
            ArrayList L03 = p50Var.L0();
            int size3 = L03.size();
            while (i < size3) {
                Object obj2 = L03.get(i);
                i++;
                o50 o50Var3 = (o50) obj2;
                if (o50Var3 instanceof nz2) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) o50Var3.r();
                    jv0 jv0Var = (jv0) o50Var3;
                    constraintHelper.r(p50Var, jv0Var, sparseArray);
                    ((nz2) jv0Var).M0();
                }
            }
        }

        public void a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.S.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.S.put(childAt, new androidx.constraintlayout.motion.widget.g(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) MotionLayout.this.S.get(childAt2);
                if (gVar != null) {
                    if (this.c != null) {
                        o50 c = c(this.a, childAt2);
                        if (c != null) {
                            gVar.r(c, this.c);
                        } else if (MotionLayout.this.i0 != 0) {
                            Log.e("MotionLayout", ia0.a() + "no widget for  " + ia0.c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.d != null) {
                        o50 c2 = c(this.b, childAt2);
                        if (c2 != null) {
                            gVar.o(c2, this.d);
                        } else if (MotionLayout.this.i0 != 0) {
                            Log.e("MotionLayout", ia0.a() + "no widget for  " + ia0.c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        void b(p50 p50Var, p50 p50Var2) {
            ArrayList L0 = p50Var.L0();
            HashMap hashMap = new HashMap();
            hashMap.put(p50Var, p50Var2);
            p50Var2.L0().clear();
            p50Var2.l(p50Var, hashMap);
            int size = L0.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = L0.get(i2);
                i2++;
                o50 o50Var = (o50) obj;
                o50 tbVar = o50Var instanceof tb ? new tb() : o50Var instanceof mu0 ? new mu0() : o50Var instanceof un0 ? new un0() : o50Var instanceof jv0 ? new lv0() : new o50();
                p50Var2.a(tbVar);
                hashMap.put(o50Var, tbVar);
            }
            int size2 = L0.size();
            while (i < size2) {
                Object obj2 = L0.get(i);
                i++;
                o50 o50Var2 = (o50) obj2;
                ((o50) hashMap.get(o50Var2)).l(o50Var2, hashMap);
            }
        }

        o50 c(p50 p50Var, View view) {
            if (p50Var.r() == view) {
                return p50Var;
            }
            ArrayList L0 = p50Var.L0();
            int size = L0.size();
            for (int i = 0; i < size; i++) {
                o50 o50Var = (o50) L0.get(i);
                if (o50Var.r() == view) {
                    return o50Var;
                }
            }
            return null;
        }

        void d(p50 p50Var, androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.c = cVar;
            this.d = cVar2;
            this.a = new p50();
            this.b = new p50();
            this.a.h1(((ConstraintLayout) MotionLayout.this).o.W0());
            this.b.h1(((ConstraintLayout) MotionLayout.this).o.W0());
            this.a.O0();
            this.b.O0();
            b(((ConstraintLayout) MotionLayout.this).o, this.a);
            b(((ConstraintLayout) MotionLayout.this).o, this.b);
            if (MotionLayout.this.W > 0.5d) {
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
            this.a.j1(MotionLayout.this.q());
            this.a.l1();
            this.b.j1(MotionLayout.this.q());
            this.b.l1();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    p50 p50Var2 = this.a;
                    o50.b bVar = o50.b.WRAP_CONTENT;
                    p50Var2.m0(bVar);
                    this.b.m0(bVar);
                }
                if (layoutParams.height == -2) {
                    p50 p50Var3 = this.a;
                    o50.b bVar2 = o50.b.WRAP_CONTENT;
                    p50Var3.B0(bVar2);
                    this.b.B0(bVar2);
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
            motionLayout.N0 = mode;
            motionLayout.O0 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.N == motionLayout2.getStartState()) {
                MotionLayout.this.u(this.b, optimizationLevel, i, i2);
                if (this.c != null) {
                    MotionLayout.this.u(this.a, optimizationLevel, i, i2);
                }
            } else {
                if (this.c != null) {
                    MotionLayout.this.u(this.a, optimizationLevel, i, i2);
                }
                MotionLayout.this.u(this.b, optimizationLevel, i, i2);
            }
            boolean z = true;
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.N0 = mode;
                motionLayout3.O0 = mode2;
                if (motionLayout3.N == motionLayout3.getStartState()) {
                    MotionLayout.this.u(this.b, optimizationLevel, i, i2);
                    if (this.c != null) {
                        MotionLayout.this.u(this.a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.c != null) {
                        MotionLayout.this.u(this.a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.u(this.b, optimizationLevel, i, i2);
                }
                MotionLayout.this.J0 = this.a.Q();
                MotionLayout.this.K0 = this.a.w();
                MotionLayout.this.L0 = this.b.Q();
                MotionLayout.this.M0 = this.b.w();
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.I0 = (motionLayout4.J0 == motionLayout4.L0 && motionLayout4.K0 == motionLayout4.M0) ? false : true;
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            int i3 = motionLayout5.J0;
            int i4 = motionLayout5.K0;
            int i5 = motionLayout5.N0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i3 = (int) (i3 + (motionLayout5.P0 * (motionLayout5.L0 - i3)));
            }
            int i6 = motionLayout5.O0;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                i4 = (int) (i4 + (motionLayout5.P0 * (motionLayout5.M0 - i4)));
            }
            boolean z2 = this.a.d1() || this.b.d1();
            if (!this.a.b1() && !this.b.b1()) {
                z = false;
            }
            MotionLayout.this.t(i, i2, i3, i4, z2, z);
        }

        public void g() {
            f(MotionLayout.this.P, MotionLayout.this.Q);
            MotionLayout.this.q0();
        }

        public void h(int i, int i2) {
            this.e = i;
            this.f = i2;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected interface f {
        void a();

        void b(MotionEvent motionEvent);

        float c();

        float d();

        void e(int i);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class g implements f {
        private static g b = new g();
        VelocityTracker a;

        private g() {
        }

        public static g f() {
            b.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void a() {
            this.a.recycle();
            this.a = null;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float c() {
            return this.a.getYVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float d() {
            return this.a.getXVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void e(int i) {
            this.a.computeCurrentVelocity(i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h {
        float a = Float.NaN;
        float b = Float.NaN;
        int c = -1;
        int d = -1;
        final String e = "motion.progress";
        final String f = "motion.velocity";
        final String g = "motion.StartState";
        final String h = "motion.EndState";

        h() {
        }

        void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                if (i == -1) {
                    MotionLayout.this.u0(this.d);
                } else {
                    int i2 = this.d;
                    if (i2 == -1) {
                        MotionLayout.this.o0(i, -1, -1);
                    } else {
                        MotionLayout.this.p0(i, i2);
                    }
                }
                MotionLayout.this.setState(j.SETUP);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
            } else {
                MotionLayout.this.n0(this.a, this.b);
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
            this.d = MotionLayout.this.O;
            this.c = MotionLayout.this.M;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface i {
        void a(MotionLayout motionLayout, int i, int i2, float f);

        void b(MotionLayout motionLayout, int i, int i2);

        void c(MotionLayout motionLayout, int i);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    enum j {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = 0.0f;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.S = new HashMap();
        this.T = 0L;
        this.U = 1.0f;
        this.V = 0.0f;
        this.W = 0.0f;
        this.b0 = 0.0f;
        this.d0 = false;
        this.e0 = false;
        this.i0 = 0;
        this.k0 = false;
        this.l0 = new hi2();
        this.m0 = new c();
        this.o0 = true;
        this.t0 = false;
        this.y0 = false;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = 0;
        this.D0 = -1L;
        this.E0 = 0.0f;
        this.F0 = 0;
        this.G0 = 0.0f;
        this.H0 = false;
        this.I0 = false;
        this.Q0 = new androidx.constraintlayout.motion.widget.b();
        this.R0 = false;
        this.T0 = j.UNDEFINED;
        this.U0 = new e();
        this.V0 = false;
        this.W0 = new RectF();
        this.X0 = null;
        this.Y0 = new ArrayList();
        h0(attributeSet);
    }

    private void V() {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int x = iVar.x();
        androidx.constraintlayout.motion.widget.i iVar2 = this.J;
        W(x, iVar2.i(iVar2.x()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ArrayList l = this.J.l();
        int size = l.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = l.get(i2);
            i2++;
            i.b bVar = (i.b) obj;
            if (bVar == this.J.c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            X(bVar);
            int A = bVar.A();
            int y = bVar.y();
            String b2 = ia0.b(getContext(), A);
            String b3 = ia0.b(getContext(), y);
            if (sparseIntArray.get(A) == y) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + b2 + "->" + b3);
            }
            if (sparseIntArray2.get(y) == A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + b2 + "->" + b3);
            }
            sparseIntArray.put(A, y);
            sparseIntArray2.put(y, A);
            if (this.J.i(A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + b2);
            }
            if (this.J.i(y) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + b2);
            }
        }
    }

    private void W(int i2, androidx.constraintlayout.widget.c cVar) {
        String b2 = ia0.b(getContext(), i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + b2 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (cVar.o(id) == null) {
                Log.w("MotionLayout", "CHECK: " + b2 + " NO CONSTRAINTS for " + ia0.c(childAt));
            }
        }
        int[] q = cVar.q();
        for (int i4 = 0; i4 < q.length; i4++) {
            int i5 = q[i4];
            String b3 = ia0.b(getContext(), i5);
            if (findViewById(q[i4]) == null) {
                Log.w("MotionLayout", "CHECK: " + b2 + " NO View matches id " + b3);
            }
            if (cVar.p(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + b2 + "(" + b3 + ") no LAYOUT_HEIGHT");
            }
            if (cVar.u(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + b2 + "(" + b3 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    private void X(i.b bVar) {
        Log.v("MotionLayout", "CHECK: transition = " + bVar.u(getContext()));
        Log.v("MotionLayout", "CHECK: transition.setDuration = " + bVar.x());
        if (bVar.A() == bVar.y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    private void Y() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(childAt);
            if (gVar != null) {
                gVar.q(childAt);
            }
        }
    }

    private void a0() {
        boolean z;
        float signum = Math.signum(this.b0 - this.W);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.K;
        float f2 = this.W + (!(interpolator instanceof hi2) ? (((nanoTime - this.a0) * signum) * 1.0E-9f) / this.U : 0.0f);
        if (this.c0) {
            f2 = this.b0;
        }
        if ((signum <= 0.0f || f2 < this.b0) && (signum > 0.0f || f2 > this.b0)) {
            z = false;
        } else {
            f2 = this.b0;
            z = true;
        }
        if (interpolator != null && !z) {
            f2 = this.k0 ? interpolator.getInterpolation((nanoTime - this.T) * 1.0E-9f) : interpolator.getInterpolation(f2);
        }
        if ((signum > 0.0f && f2 >= this.b0) || (signum <= 0.0f && f2 <= this.b0)) {
            f2 = this.b0;
        }
        float f3 = f2;
        this.P0 = f3;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(childAt);
            if (gVar != null) {
                gVar.m(childAt, f3, nanoTime2, this.Q0);
            }
        }
        if (this.I0) {
            requestLayout();
        }
    }

    private void b0() {
        ArrayList arrayList;
        if ((this.f0 == null && ((arrayList = this.B0) == null || arrayList.isEmpty())) || this.G0 == this.V) {
            return;
        }
        int i2 = 0;
        if (this.F0 != -1) {
            i iVar = this.f0;
            if (iVar != null) {
                iVar.b(this, this.M, this.O);
            }
            ArrayList arrayList2 = this.B0;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ((i) obj).b(this, this.M, this.O);
                }
            }
            this.H0 = true;
        }
        this.F0 = -1;
        float f2 = this.V;
        this.G0 = f2;
        i iVar2 = this.f0;
        if (iVar2 != null) {
            iVar2.a(this, this.M, this.O, f2);
        }
        ArrayList arrayList3 = this.B0;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                ((i) obj2).a(this, this.M, this.O, this.V);
            }
        }
        this.H0 = true;
    }

    private boolean g0(float f2, float f3, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (g0(view.getLeft() + f2, view.getTop() + f3, viewGroup.getChildAt(i2), motionEvent)) {
                    return true;
                }
            }
        }
        this.W0.set(view.getLeft() + f2, view.getTop() + f3, f2 + view.getRight(), f3 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.W0.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    private void h0(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.i iVar;
        Z0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.g5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == o22.j5) {
                    this.J = new androidx.constraintlayout.motion.widget.i(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == o22.i5) {
                    this.N = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == o22.l5) {
                    this.b0 = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.d0 = true;
                } else if (index == o22.h5) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == o22.m5) {
                    if (this.i0 == 0) {
                        this.i0 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == o22.k5) {
                    this.i0 = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.J == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.J = null;
            }
        }
        if (this.i0 != 0) {
            V();
        }
        if (this.N != -1 || (iVar = this.J) == null) {
            return;
        }
        this.N = iVar.x();
        this.M = this.J.x();
        this.O = this.J.n();
    }

    private void k0() {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            return;
        }
        if (iVar.f(this, this.N)) {
            requestLayout();
            return;
        }
        int i2 = this.N;
        if (i2 != -1) {
            this.J.e(this, i2);
        }
        if (this.J.Q()) {
            this.J.O();
        }
    }

    private void l0() {
        ArrayList arrayList;
        if (this.f0 == null && ((arrayList = this.B0) == null || arrayList.isEmpty())) {
            return;
        }
        this.H0 = false;
        ArrayList arrayList2 = this.Y0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            Integer num = (Integer) obj;
            i iVar = this.f0;
            if (iVar != null) {
                iVar.c(this, num.intValue());
            }
            ArrayList arrayList3 = this.B0;
            if (arrayList3 != null) {
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ((i) obj2).c(this, num.intValue());
                }
            }
        }
        this.Y0.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        int childCount = getChildCount();
        this.U0.a();
        this.d0 = true;
        int width = getWidth();
        int height = getHeight();
        int h2 = this.J.h();
        int i2 = 0;
        if (h2 != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i3));
                if (gVar != null) {
                    gVar.p(h2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            androidx.constraintlayout.motion.widget.g gVar2 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i4));
            if (gVar2 != null) {
                this.J.q(gVar2);
                gVar2.t(width, height, this.U, getNanoTime());
            }
        }
        float w = this.J.w();
        if (w != 0.0f) {
            boolean z = ((double) w) < 0.0d;
            float abs = Math.abs(w);
            float f2 = -3.4028235E38f;
            float f3 = Float.MAX_VALUE;
            float f4 = Float.MAX_VALUE;
            float f5 = -3.4028235E38f;
            for (int i5 = 0; i5 < childCount; i5++) {
                androidx.constraintlayout.motion.widget.g gVar3 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i5));
                if (!Float.isNaN(gVar3.k)) {
                    for (int i6 = 0; i6 < childCount; i6++) {
                        androidx.constraintlayout.motion.widget.g gVar4 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i6));
                        if (!Float.isNaN(gVar4.k)) {
                            f3 = Math.min(f3, gVar4.k);
                            f2 = Math.max(f2, gVar4.k);
                        }
                    }
                    while (i2 < childCount) {
                        androidx.constraintlayout.motion.widget.g gVar5 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i2));
                        if (!Float.isNaN(gVar5.k)) {
                            gVar5.m = 1.0f / (1.0f - abs);
                            if (z) {
                                gVar5.l = abs - (((f2 - gVar5.k) / (f2 - f3)) * abs);
                            } else {
                                gVar5.l = abs - (((gVar5.k - f3) * abs) / (f2 - f3));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float h3 = gVar3.h();
                float i7 = gVar3.i();
                float f6 = z ? i7 - h3 : i7 + h3;
                f4 = Math.min(f4, f6);
                f5 = Math.max(f5, f6);
            }
            while (i2 < childCount) {
                androidx.constraintlayout.motion.widget.g gVar6 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i2));
                float h4 = gVar6.h();
                float i8 = gVar6.i();
                float f7 = z ? i8 - h4 : i8 + h4;
                gVar6.m = 1.0f / (1.0f - abs);
                gVar6.l = abs - (((f7 - f4) * abs) / (f5 - f4));
                i2++;
            }
        }
    }

    private static boolean w0(float f2, float f3, float f4) {
        if (f2 > 0.0f) {
            float f5 = f2 / f4;
            return f3 + ((f2 * f5) - (((f4 * f5) * f5) / 2.0f)) > 1.0f;
        }
        float f6 = (-f2) / f4;
        return f3 + ((f2 * f6) + (((f4 * f6) * f6) / 2.0f)) < 0.0f;
    }

    void U(float f2) {
        if (this.J == null) {
            return;
        }
        float f3 = this.W;
        float f4 = this.V;
        if (f3 != f4 && this.c0) {
            this.W = f4;
        }
        float f5 = this.W;
        if (f5 == f2) {
            return;
        }
        this.k0 = false;
        this.b0 = f2;
        this.U = r0.m() / 1000.0f;
        setProgress(this.b0);
        this.K = this.J.p();
        this.c0 = false;
        this.T = getNanoTime();
        this.d0 = true;
        this.V = f5;
        this.W = f5;
        invalidate();
    }

    void Z(boolean z) {
        float f2;
        boolean z2;
        int i2;
        float interpolation;
        boolean z3;
        if (this.a0 == -1) {
            this.a0 = getNanoTime();
        }
        float f3 = this.W;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.N = -1;
        }
        boolean z4 = false;
        if (this.y0 || (this.d0 && (z || this.b0 != f3))) {
            float signum = Math.signum(this.b0 - f3);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.K;
            if (interpolator instanceof ng1) {
                f2 = 0.0f;
            } else {
                f2 = (((nanoTime - this.a0) * signum) * 1.0E-9f) / this.U;
                this.L = f2;
            }
            float f4 = this.W + f2;
            if (this.c0) {
                f4 = this.b0;
            }
            if ((signum <= 0.0f || f4 < this.b0) && (signum > 0.0f || f4 > this.b0)) {
                z2 = false;
            } else {
                f4 = this.b0;
                this.d0 = false;
                z2 = true;
            }
            this.W = f4;
            this.V = f4;
            this.a0 = nanoTime;
            if (interpolator != null && !z2) {
                if (this.k0) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.T) * 1.0E-9f);
                    this.W = interpolation;
                    this.a0 = nanoTime;
                    Interpolator interpolator2 = this.K;
                    if (interpolator2 instanceof ng1) {
                        float a2 = ((ng1) interpolator2).a();
                        this.L = a2;
                        if (Math.abs(a2) * this.U <= 1.0E-5f) {
                            this.d0 = false;
                        }
                        if (a2 > 0.0f && interpolation >= 1.0f) {
                            this.W = 1.0f;
                            this.d0 = false;
                            interpolation = 1.0f;
                        }
                        if (a2 < 0.0f && interpolation <= 0.0f) {
                            this.W = 0.0f;
                            this.d0 = false;
                            f4 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f4);
                    Interpolator interpolator3 = this.K;
                    if (interpolator3 instanceof ng1) {
                        this.L = ((ng1) interpolator3).a();
                    } else {
                        this.L = ((interpolator3.getInterpolation(f4 + f2) - interpolation) * signum) / f2;
                    }
                }
                f4 = interpolation;
            }
            if (Math.abs(this.L) > 1.0E-5f) {
                setState(j.MOVING);
            }
            if ((signum > 0.0f && f4 >= this.b0) || (signum <= 0.0f && f4 <= this.b0)) {
                f4 = this.b0;
                this.d0 = false;
            }
            if (f4 >= 1.0f || f4 <= 0.0f) {
                this.d0 = false;
                setState(j.FINISHED);
            }
            int childCount = getChildCount();
            this.y0 = false;
            long nanoTime2 = getNanoTime();
            this.P0 = f4;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(childAt);
                if (gVar != null) {
                    this.y0 |= gVar.m(childAt, f4, nanoTime2, this.Q0);
                }
            }
            boolean z5 = (signum > 0.0f && f4 >= this.b0) || (signum <= 0.0f && f4 <= this.b0);
            if (!this.y0 && !this.d0 && z5) {
                setState(j.FINISHED);
            }
            if (this.I0) {
                requestLayout();
            }
            this.y0 = (!z5) | this.y0;
            if (f4 <= 0.0f && (i2 = this.M) != -1 && this.N != i2) {
                this.N = i2;
                this.J.i(i2).c(this);
                setState(j.FINISHED);
                z4 = true;
            }
            if (f4 >= 1.0d) {
                int i4 = this.N;
                int i5 = this.O;
                if (i4 != i5) {
                    this.N = i5;
                    this.J.i(i5).c(this);
                    setState(j.FINISHED);
                    z4 = true;
                }
            }
            if (this.y0 || this.d0) {
                invalidate();
            } else if ((signum > 0.0f && f4 == 1.0f) || (signum < 0.0f && f4 == 0.0f)) {
                setState(j.FINISHED);
            }
            if ((!this.y0 && this.d0 && signum > 0.0f && f4 == 1.0f) || (signum < 0.0f && f4 == 0.0f)) {
                k0();
            }
        }
        float f5 = this.W;
        if (f5 < 1.0f) {
            if (f5 <= 0.0f) {
                int i6 = this.N;
                int i7 = this.M;
                z3 = i6 == i7 ? z4 : true;
                this.N = i7;
            }
            this.V0 |= z4;
            if (z4 && !this.R0) {
                requestLayout();
            }
            this.V = this.W;
        }
        int i8 = this.N;
        int i9 = this.O;
        z3 = i8 == i9 ? z4 : true;
        this.N = i9;
        z4 = z3;
        this.V0 |= z4;
        if (z4) {
            requestLayout();
        }
        this.V = this.W;
    }

    protected void c0() {
        int i2;
        ArrayList arrayList;
        if ((this.f0 != null || ((arrayList = this.B0) != null && !arrayList.isEmpty())) && this.F0 == -1) {
            this.F0 = this.N;
            if (this.Y0.isEmpty()) {
                i2 = -1;
            } else {
                i2 = ((Integer) this.Y0.get(r0.size() - 1)).intValue();
            }
            int i3 = this.N;
            if (i2 != i3 && i3 != -1) {
                this.Y0.add(Integer.valueOf(i3));
            }
        }
        l0();
    }

    void d0(int i2, float f2, float f3, float f4, float[] fArr) {
        String resourceName;
        HashMap hashMap = this.S;
        View i3 = i(i2);
        androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) hashMap.get(i3);
        if (gVar != null) {
            gVar.f(f2, f3, f4, fArr);
            float y = i3.getY();
            this.g0 = f2;
            this.h0 = y;
            return;
        }
        if (i3 == null) {
            resourceName = "" + i2;
        } else {
            resourceName = i3.getContext().getResources().getResourceName(i2);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Z(false);
        super.dispatchDraw(canvas);
        if (this.J == null) {
            return;
        }
        if ((this.i0 & 1) == 1 && !isInEditMode()) {
            this.C0++;
            long nanoTime = getNanoTime();
            long j2 = this.D0;
            if (j2 != -1) {
                if (nanoTime - j2 > 200000000) {
                    this.E0 = ((int) ((this.C0 / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.C0 = 0;
                    this.D0 = nanoTime;
                }
            } else {
                this.D0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.E0 + " fps " + ia0.d(this, this.M) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(ia0.d(this, this.O));
            sb.append(" (progress: ");
            sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb.append(" ) state=");
            int i2 = this.N;
            sb.append(i2 == -1 ? "undefined" : ia0.d(this, i2));
            String sb2 = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
        }
        if (this.i0 > 1) {
            if (this.j0 == null) {
                this.j0 = new d();
            }
            this.j0.a(canvas, this.S, this.J.m(), this.i0);
        }
    }

    @Override // defpackage.mm1
    public void e(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.t0 || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.t0 = false;
    }

    public i.b e0(int i2) {
        return this.J.y(i2);
    }

    public void f0(View view, float f2, float f3, float[] fArr, int i2) {
        float f4;
        float[] fArr2;
        float f5 = this.L;
        float f6 = this.W;
        if (this.K != null) {
            float signum = Math.signum(this.b0 - f6);
            float interpolation = this.K.getInterpolation(this.W + 1.0E-5f);
            f4 = this.K.getInterpolation(this.W);
            f5 = (signum * ((interpolation - f4) / 1.0E-5f)) / this.U;
        } else {
            f4 = f6;
        }
        Interpolator interpolator = this.K;
        if (interpolator instanceof ng1) {
            f5 = ((ng1) interpolator).a();
        }
        androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(view);
        if ((i2 & 1) == 0) {
            fArr2 = fArr;
            gVar.k(f4, view.getWidth(), view.getHeight(), f2, f3, fArr2);
        } else {
            fArr2 = fArr;
            gVar.f(f4, f2, f3, fArr2);
        }
        if (i2 < 2) {
            fArr2[0] = fArr2[0] * f5;
            fArr2[1] = fArr2[1] * f5;
        }
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            return null;
        }
        return iVar.k();
    }

    public int getCurrentState() {
        return this.N;
    }

    public ArrayList<i.b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            return null;
        }
        return iVar.l();
    }

    public vc0 getDesignTool() {
        if (this.n0 == null) {
            this.n0 = new vc0(this);
        }
        return this.n0;
    }

    public int getEndState() {
        return this.O;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.W;
    }

    public int getStartState() {
        return this.M;
    }

    public float getTargetPosition() {
        return this.b0;
    }

    public Bundle getTransitionState() {
        if (this.S0 == null) {
            this.S0 = new h();
        }
        this.S0.c();
        return this.S0.b();
    }

    public long getTransitionTimeMs() {
        if (this.J != null) {
            this.U = r0.m() / 1000.0f;
        }
        return (long) (this.U * 1000.0f);
    }

    public float getVelocity() {
        return this.L;
    }

    public boolean i0() {
        return this.R;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    protected f j0() {
        return g.f();
    }

    @Override // defpackage.lm1
    public boolean l(View view, View view2, int i2, int i3) {
        i.b bVar;
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        return (iVar == null || (bVar = iVar.c) == null || bVar.B() == null || (this.J.c.B().d() & 2) != 0) ? false : true;
    }

    public void m0() {
        this.U0.g();
        invalidate();
    }

    @Override // defpackage.lm1
    public void n(View view, int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            return;
        }
        float f2 = this.u0;
        float f3 = this.x0;
        iVar.G(f2 / f3, this.v0 / f3);
    }

    public void n0(float f2, float f3) {
        if (isAttachedToWindow()) {
            setProgress(f2);
            setState(j.MOVING);
            this.L = f3;
            U(1.0f);
            return;
        }
        if (this.S0 == null) {
            this.S0 = new h();
        }
        this.S0.e(f2);
        this.S0.h(f3);
    }

    @Override // defpackage.lm1
    public void o(View view, int i2, int i3, int[] iArr, int i4) {
        i.b bVar;
        l B;
        int k;
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null || (bVar = iVar.c) == null || !bVar.C()) {
            return;
        }
        i.b bVar2 = this.J.c;
        if (bVar2 == null || !bVar2.C() || (B = bVar2.B()) == null || (k = B.k()) == -1 || view.getId() == k) {
            androidx.constraintlayout.motion.widget.i iVar2 = this.J;
            if (iVar2 != null && iVar2.t()) {
                float f2 = this.V;
                if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(-1)) {
                    return;
                }
            }
            if (bVar2.B() != null && (this.J.c.B().d() & 1) != 0) {
                float u = this.J.u(i2, i3);
                float f3 = this.W;
                if ((f3 <= 0.0f && u < 0.0f) || (f3 >= 1.0f && u > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f4 = this.V;
            long nanoTime = getNanoTime();
            float f5 = i2;
            this.u0 = f5;
            float f6 = i3;
            this.v0 = f6;
            this.x0 = (float) ((nanoTime - this.w0) * 1.0E-9d);
            this.w0 = nanoTime;
            this.J.F(f5, f6);
            if (f4 != this.V) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            Z(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.t0 = true;
        }
    }

    public void o0(int i2, int i3, int i4) {
        setState(j.SETUP);
        this.N = i2;
        this.M = -1;
        this.O = -1;
        androidx.constraintlayout.widget.b bVar = this.w;
        if (bVar != null) {
            bVar.d(i2, i3, i4);
            return;
        }
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null) {
            iVar.i(i2).d(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int i2;
        super.onAttachedToWindow();
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null && (i2 = this.N) != -1) {
            androidx.constraintlayout.widget.c i3 = iVar.i(i2);
            this.J.J(this);
            if (i3 != null) {
                i3.d(this);
            }
            this.M = this.N;
        }
        k0();
        h hVar = this.S0;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i.b bVar;
        l B;
        int k;
        RectF j2;
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null && this.R && (bVar = iVar.c) != null && bVar.C() && (B = bVar.B()) != null && ((motionEvent.getAction() != 0 || (j2 = B.j(this, new RectF())) == null || j2.contains(motionEvent.getX(), motionEvent.getY())) && (k = B.k()) != -1)) {
            View view = this.X0;
            if (view == null || view.getId() != k) {
                this.X0 = findViewById(k);
            }
            if (this.X0 != null) {
                this.W0.set(r0.getLeft(), this.X0.getTop(), this.X0.getRight(), this.X0.getBottom());
                if (this.W0.contains(motionEvent.getX(), motionEvent.getY()) && !g0(0.0f, 0.0f, this.X0, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        MotionLayout motionLayout;
        this.R0 = true;
        try {
            if (this.J == null) {
                super.onLayout(z, i2, i3, i4, i5);
                this.R0 = false;
                return;
            }
            motionLayout = this;
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            try {
                if (motionLayout.r0 == i6) {
                    if (motionLayout.s0 != i7) {
                    }
                    motionLayout.r0 = i6;
                    motionLayout.s0 = i7;
                    motionLayout.p0 = i6;
                    motionLayout.q0 = i7;
                    motionLayout.R0 = false;
                }
                m0();
                Z(true);
                motionLayout.r0 = i6;
                motionLayout.s0 = i7;
                motionLayout.p0 = i6;
                motionLayout.q0 = i7;
                motionLayout.R0 = false;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                motionLayout.R0 = false;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.J == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z = false;
        boolean z2 = (this.P == i2 && this.Q == i3) ? false : true;
        if (this.V0) {
            this.V0 = false;
            k0();
            l0();
            z2 = true;
        }
        if (this.t) {
            z2 = true;
        }
        this.P = i2;
        this.Q = i3;
        int x = this.J.x();
        int n = this.J.n();
        if ((z2 || this.U0.e(x, n)) && this.M != -1) {
            super.onMeasure(i2, i3);
            this.U0.d(this.o, this.J.i(x), this.J.i(n));
            this.U0.g();
            this.U0.h(x, n);
        } else {
            z = true;
        }
        if (this.I0 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int Q = this.o.Q() + getPaddingLeft() + getPaddingRight();
            int w = this.o.w() + paddingTop;
            int i4 = this.N0;
            if (i4 == Integer.MIN_VALUE || i4 == 0) {
                Q = (int) (this.J0 + (this.P0 * (this.L0 - r7)));
                requestLayout();
            }
            int i5 = this.O0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                w = (int) (this.K0 + (this.P0 * (this.M0 - r7)));
                requestLayout();
            }
            setMeasuredDimension(Q, w);
        }
        a0();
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
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null) {
            iVar.L(q());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null || !this.R || !iVar.Q()) {
            return super.onTouchEvent(motionEvent);
        }
        i.b bVar = this.J.c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.J.H(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.B0 == null) {
                this.B0 = new ArrayList();
            }
            this.B0.add(motionHelper);
            if (motionHelper.v()) {
                if (this.z0 == null) {
                    this.z0 = new ArrayList();
                }
                this.z0.add(motionHelper);
            }
            if (motionHelper.u()) {
                if (this.A0 == null) {
                    this.A0 = new ArrayList();
                }
                this.A0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.z0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.A0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void p0(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.S0 == null) {
                this.S0 = new h();
            }
            this.S0.f(i2);
            this.S0.d(i3);
            return;
        }
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null) {
            this.M = i2;
            this.O = i3;
            iVar.M(i2, i3);
            this.U0.d(this.o, this.J.i(i2), this.J.i(i3));
            m0();
            this.W = 0.0f;
            t0();
        }
    }

    public void r0(int i2, float f2, float f3) {
        if (this.J == null || this.W == f2) {
            return;
        }
        this.k0 = true;
        this.T = getNanoTime();
        float m = this.J.m() / 1000.0f;
        this.U = m;
        this.b0 = f2;
        this.d0 = true;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            float f4 = i2 == 1 ? 0.0f : i2 == 2 ? 1.0f : f2;
            this.l0.c(this.W, f4, f3, m, this.J.r(), this.J.s());
            int i3 = this.N;
            this.b0 = f4;
            this.N = i3;
            this.K = this.l0;
        } else if (i2 == 4) {
            this.m0.b(f3, this.W, this.J.r());
            this.K = this.m0;
        } else if (i2 == 5) {
            if (w0(f3, this.W, this.J.r())) {
                this.m0.b(f3, this.W, this.J.r());
                this.K = this.m0;
            } else {
                this.l0.c(this.W, f2, f3, this.U, this.J.r(), this.J.s());
                this.L = 0.0f;
                int i4 = this.N;
                this.b0 = f2;
                this.N = i4;
                this.K = this.l0;
            }
        }
        this.c0 = false;
        this.T = getNanoTime();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.i iVar;
        i.b bVar;
        if (this.I0 || this.N != -1 || (iVar = this.J) == null || (bVar = iVar.c) == null || bVar.z() != 0) {
            super.requestLayout();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void s(int i2) {
        this.w = null;
    }

    public void s0() {
        U(1.0f);
    }

    public void setDebugMode(int i2) {
        this.i0 = i2;
        invalidate();
    }

    public void setInteractionEnabled(boolean z) {
        this.R = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.J != null) {
            setState(j.MOVING);
            Interpolator p = this.J.p();
            if (p != null) {
                setProgress(p.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.A0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.z0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.z0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2) {
        if (!isAttachedToWindow()) {
            if (this.S0 == null) {
                this.S0 = new h();
            }
            this.S0.e(f2);
            return;
        }
        if (f2 <= 0.0f) {
            this.N = this.M;
            if (this.W == 0.0f) {
                setState(j.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            this.N = this.O;
            if (this.W == 1.0f) {
                setState(j.FINISHED);
            }
        } else {
            this.N = -1;
            setState(j.MOVING);
        }
        if (this.J == null) {
            return;
        }
        this.c0 = true;
        this.b0 = f2;
        this.V = f2;
        this.a0 = -1L;
        this.T = -1L;
        this.K = null;
        this.d0 = true;
        invalidate();
    }

    public void setScene(androidx.constraintlayout.motion.widget.i iVar) {
        this.J = iVar;
        iVar.L(q());
        m0();
    }

    void setState(j jVar) {
        j jVar2 = j.FINISHED;
        if (jVar == jVar2 && this.N == -1) {
            return;
        }
        j jVar3 = this.T0;
        this.T0 = jVar;
        j jVar4 = j.MOVING;
        if (jVar3 == jVar4 && jVar == jVar4) {
            b0();
        }
        int i2 = b.a[jVar3.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && jVar == jVar2) {
                c0();
                return;
            }
            return;
        }
        if (jVar == jVar4) {
            b0();
        }
        if (jVar == jVar2) {
            c0();
        }
    }

    public void setTransition(int i2) {
        if (this.J != null) {
            i.b e0 = e0(i2);
            this.M = e0.A();
            this.O = e0.y();
            if (!isAttachedToWindow()) {
                if (this.S0 == null) {
                    this.S0 = new h();
                }
                this.S0.f(this.M);
                this.S0.d(this.O);
                return;
            }
            int i3 = this.N;
            float f2 = i3 == this.M ? 0.0f : i3 == this.O ? 1.0f : Float.NaN;
            this.J.N(e0);
            this.U0.d(this.o, this.J.i(this.M), this.J.i(this.O));
            m0();
            this.W = Float.isNaN(f2) ? 0.0f : f2;
            if (!Float.isNaN(f2)) {
                setProgress(f2);
                return;
            }
            Log.v("MotionLayout", ia0.a() + " transitionToStart ");
            t0();
        }
    }

    public void setTransitionDuration(int i2) {
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            iVar.K(i2);
        }
    }

    public void setTransitionListener(i iVar) {
        this.f0 = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.S0 == null) {
            this.S0 = new h();
        }
        this.S0.g(bundle);
        if (isAttachedToWindow()) {
            this.S0.a();
        }
    }

    public void t0() {
        U(0.0f);
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return ia0.b(context, this.M) + "->" + ia0.b(context, this.O) + " (pos:" + this.W + " Dpos/Dt:" + this.L;
    }

    public void u0(int i2) {
        if (isAttachedToWindow()) {
            v0(i2, -1, -1);
            return;
        }
        if (this.S0 == null) {
            this.S0 = new h();
        }
        this.S0.d(i2);
    }

    public void v0(int i2, int i3, int i4) {
        uh2 uh2Var;
        int a2;
        androidx.constraintlayout.motion.widget.i iVar = this.J;
        if (iVar != null && (uh2Var = iVar.b) != null && (a2 = uh2Var.a(this.N, i2, i3, i4)) != -1) {
            i2 = a2;
        }
        int i5 = this.N;
        if (i5 == i2) {
            return;
        }
        if (this.M == i2) {
            U(0.0f);
            return;
        }
        if (this.O == i2) {
            U(1.0f);
            return;
        }
        this.O = i2;
        if (i5 != -1) {
            p0(i5, i2);
            U(1.0f);
            this.W = 0.0f;
            s0();
            return;
        }
        this.k0 = false;
        this.b0 = 1.0f;
        this.V = 0.0f;
        this.W = 0.0f;
        this.a0 = getNanoTime();
        this.T = getNanoTime();
        this.c0 = false;
        this.K = null;
        this.U = this.J.m() / 1000.0f;
        this.M = -1;
        this.J.M(-1, this.O);
        this.J.x();
        int childCount = getChildCount();
        this.S.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            this.S.put(childAt, new androidx.constraintlayout.motion.widget.g(childAt));
        }
        this.d0 = true;
        this.U0.d(this.o, null, this.J.i(i2));
        m0();
        this.U0.a();
        Y();
        int width = getWidth();
        int height = getHeight();
        for (int i7 = 0; i7 < childCount; i7++) {
            androidx.constraintlayout.motion.widget.g gVar = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i7));
            this.J.q(gVar);
            gVar.t(width, height, this.U, getNanoTime());
        }
        float w = this.J.w();
        if (w != 0.0f) {
            float f2 = Float.MAX_VALUE;
            float f3 = -3.4028235E38f;
            for (int i8 = 0; i8 < childCount; i8++) {
                androidx.constraintlayout.motion.widget.g gVar2 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i8));
                float i9 = gVar2.i() + gVar2.h();
                f2 = Math.min(f2, i9);
                f3 = Math.max(f3, i9);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                androidx.constraintlayout.motion.widget.g gVar3 = (androidx.constraintlayout.motion.widget.g) this.S.get(getChildAt(i10));
                float h2 = gVar3.h();
                float i11 = gVar3.i();
                gVar3.m = 1.0f / (1.0f - w);
                gVar3.l = w - ((((h2 + i11) - f2) * w) / (f3 - f2));
            }
        }
        this.V = 0.0f;
        this.W = 0.0f;
        this.d0 = true;
        invalidate();
    }

    protected void setTransition(i.b bVar) {
        this.J.N(bVar);
        setState(j.SETUP);
        if (this.N == this.J.n()) {
            this.W = 1.0f;
            this.V = 1.0f;
            this.b0 = 1.0f;
        } else {
            this.W = 0.0f;
            this.V = 0.0f;
            this.b0 = 0.0f;
        }
        this.a0 = bVar.D(1) ? -1L : getNanoTime();
        int x = this.J.x();
        int n = this.J.n();
        if (x == this.M && n == this.O) {
            return;
        }
        this.M = x;
        this.O = n;
        this.J.M(x, n);
        this.U0.d(this.o, this.J.i(this.M), this.J.i(this.O));
        this.U0.h(this.M, this.O);
        this.U0.g();
        m0();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.L = 0.0f;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.S = new HashMap();
        this.T = 0L;
        this.U = 1.0f;
        this.V = 0.0f;
        this.W = 0.0f;
        this.b0 = 0.0f;
        this.d0 = false;
        this.e0 = false;
        this.i0 = 0;
        this.k0 = false;
        this.l0 = new hi2();
        this.m0 = new c();
        this.o0 = true;
        this.t0 = false;
        this.y0 = false;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = 0;
        this.D0 = -1L;
        this.E0 = 0.0f;
        this.F0 = 0;
        this.G0 = 0.0f;
        this.H0 = false;
        this.I0 = false;
        this.Q0 = new androidx.constraintlayout.motion.widget.b();
        this.R0 = false;
        this.T0 = j.UNDEFINED;
        this.U0 = new e();
        this.V0 = false;
        this.W0 = new RectF();
        this.X0 = null;
        this.Y0 = new ArrayList();
        h0(attributeSet);
    }

    @Override // defpackage.lm1
    public void m(View view, View view2, int i2, int i3) {
    }

    @Override // defpackage.lm1
    public void k(View view, int i2, int i3, int i4, int i5, int i6) {
    }
}
