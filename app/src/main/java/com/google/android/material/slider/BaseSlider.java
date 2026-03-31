package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.google.android.material.slider.BaseSlider;
import defpackage.a7;
import defpackage.ab3;
import defpackage.ai0;
import defpackage.ai1;
import defpackage.c1;
import defpackage.d33;
import defpackage.ej1;
import defpackage.gb2;
import defpackage.gj1;
import defpackage.he3;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.nn0;
import defpackage.q5;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.s92;
import defpackage.tb2;
import defpackage.ue0;
import defpackage.vc3;
import defpackage.w91;
import defpackage.xi1;
import defpackage.y92;
import defpackage.yi1;
import defpackage.z03;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okio.Segment;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {
    private static final String h1 = "BaseSlider";
    static final int i1 = lb2.T;
    private static final int j1 = m92.Y;
    private static final int k1 = m92.b0;
    private static final int l1 = m92.f0;
    private static final int m1 = m92.d0;
    private boolean A;
    private float A0;
    private ValueAnimator B;
    private float[] B0;
    private ValueAnimator C;
    private int C0;
    private final int D;
    private int D0;
    private int E;
    private int E0;
    private int F;
    private int F0;
    private int G;
    private boolean G0;
    private int H;
    private boolean H0;
    private int I;
    private boolean I0;
    private int J;
    private ColorStateList J0;
    private int K;
    private ColorStateList K0;
    private int L;
    private ColorStateList L0;
    private int M;
    private ColorStateList M0;
    private int N;
    private ColorStateList N0;
    private int O;
    private final Path O0;
    private int P;
    private final RectF P0;
    private int Q;
    private final RectF Q0;
    private int R;
    private final RectF R0;
    private int S;
    private final RectF S0;
    private int T;
    private final Rect T0;
    private int U;
    private final RectF U0;
    private int V;
    private final Rect V0;
    private int W;
    private final Matrix W0;
    private final yi1 X0;
    private Drawable Y0;
    private List Z0;
    private int a0;
    private float a1;
    private int b0;
    private int b1;
    private int c0;
    private final int c1;
    private boolean d0;
    private final ViewTreeObserver.OnScrollChangedListener d1;
    private Drawable e0;
    private final ViewTreeObserver.OnGlobalLayoutListener e1;
    private boolean f0;
    private final Runnable f1;
    private Drawable g0;
    private boolean g1;
    private boolean h0;
    private ColorStateList i0;
    private Drawable j0;
    private boolean k0;
    private Drawable l0;
    private final Paint m;
    private boolean m0;
    private final Paint n;
    private ColorStateList n0;
    private final Paint o;
    private int o0;
    private final Paint p;
    private int p0;
    private final Paint q;
    private int q0;
    private final Paint r;
    private float r0;
    private final Paint s;
    private float s0;
    private final c t;
    private MotionEvent t0;
    private final AccessibilityManager u;
    private boolean u0;
    private b v;
    private float v0;
    private int w;
    private float w0;
    private final List x;
    private ArrayList x0;
    private final List y;
    private int y0;
    private final List z;
    private int z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        float m;
        float n;
        ArrayList o;
        float p;
        boolean q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.m);
            parcel.writeFloat(this.n);
            parcel.writeList(this.o);
            parcel.writeFloat(this.p);
            parcel.writeBooleanArray(new boolean[]{this.q});
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(Parcel parcel) {
            super(parcel);
            this.m = parcel.readFloat();
            this.n = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.o = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.p = parcel.readFloat();
            this.q = parcel.createBooleanArray()[0];
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOverlay V = BaseSlider.this.V();
            if (V == null) {
                return;
            }
            Iterator it = BaseSlider.this.x.iterator();
            while (it.hasNext()) {
                V.remove((d33) it.next());
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends nn0 {
        private final BaseSlider q;
        final Rect r;

        c(BaseSlider baseSlider) {
            super(baseSlider);
            this.r = new Rect();
            this.q = baseSlider;
        }

        private String Y(int i) {
            return i == this.q.getValues().size() + (-1) ? this.q.getContext().getString(gb2.l) : i == 0 ? this.q.getContext().getString(gb2.m) : "";
        }

        @Override // defpackage.nn0
        protected int B(float f, float f2) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                this.q.S0(i, this.r);
                if (this.r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // defpackage.nn0
        protected void C(List list) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // defpackage.nn0
        protected boolean L(int i, int i2, Bundle bundle) {
            if (!this.q.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.q.Q0(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.q.T0();
                        this.q.postInvalidate();
                        E(i);
                        return true;
                    }
                }
                return false;
            }
            float u = this.q.u(20);
            if (i2 == 8192) {
                u = -u;
            }
            if (this.q.p0()) {
                u = -u;
            }
            if (!this.q.Q0(i, gj1.a(this.q.getValues().get(i).floatValue() + u, this.q.getValueFrom(), this.q.getValueTo()))) {
                return false;
            }
            this.q.setActiveThumbIndex(i);
            this.q.J0();
            this.q.T0();
            this.q.postInvalidate();
            E(i);
            return true;
        }

        @Override // defpackage.nn0
        protected void P(int i, c1 c1Var) {
            c1Var.b(c1.a.L);
            List<Float> values = this.q.getValues();
            Float f = values.get(i);
            float floatValue = f.floatValue();
            float valueFrom = this.q.getValueFrom();
            float valueTo = this.q.getValueTo();
            if (this.q.isEnabled()) {
                if (floatValue > valueFrom) {
                    c1Var.a(Segment.SIZE);
                }
                if (floatValue < valueTo) {
                    c1Var.a(Buffer.SEGMENTING_THRESHOLD);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                valueFrom = numberInstance.parse(numberInstance.format(valueFrom)).floatValue();
                valueTo = numberInstance.parse(numberInstance.format(valueTo)).floatValue();
                floatValue = numberInstance.parse(numberInstance.format(floatValue)).floatValue();
            } catch (ParseException unused) {
                Log.w(BaseSlider.h1, String.format("Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.", f, Float.valueOf(valueFrom), Float.valueOf(valueTo)));
            }
            c1Var.O0(c1.h.a(1, valueFrom, valueTo, floatValue));
            c1Var.u0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.q.getContentDescription() != null) {
                sb.append(this.q.getContentDescription());
                sb.append(",");
            }
            String Q = this.q.Q(floatValue);
            String string = this.q.getContext().getString(gb2.n);
            if (values.size() > 1) {
                string = Y(i);
            }
            CharSequence F = ab3.F(this.q);
            if (TextUtils.isEmpty(F)) {
                sb.append(String.format(Locale.getDefault(), "%s, %s", string, Q));
            } else {
                c1Var.W0(F);
            }
            c1Var.y0(sb.toString());
            this.q.S0(i, this.r);
            c1Var.p0(this.r);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private enum d {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.p0);
    }

    private void A(d33 d33Var) {
        ViewGroup i = vc3.i(this);
        if (i == null) {
            return;
        }
        i.getOverlay().remove(d33Var);
        d33Var.I0(i);
    }

    private boolean A0(int i) {
        if (p0() || s0()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return z0(i);
    }

    private float B(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.Q) / this.F0;
        float f3 = this.v0;
        return (f2 * (f3 - this.w0)) + f3;
    }

    private float B0(float f) {
        float f2 = this.v0;
        float f3 = (f - f2) / (this.w0 - f2);
        return (p0() || s0()) ? 1.0f - f3 : f3;
    }

    private void C(int i) {
        Iterator it = this.y.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            ((Float) this.x0.get(i)).floatValue();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.u;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        I0(i);
    }

    private Boolean C0(int i, KeyEvent keyEvent) {
        if (i == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(z0(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(z0(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    z0(-1);
                    return Boolean.TRUE;
                }
                if (i != 70) {
                    switch (i) {
                        case 21:
                            A0(-1);
                            break;
                        case 22:
                            A0(1);
                            break;
                    }
                    return Boolean.TRUE;
                }
            }
            z0(1);
            return Boolean.TRUE;
        }
        this.y0 = this.z0;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void D() {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            he3.a(it.next());
            Iterator it2 = this.x0.iterator();
            if (it2.hasNext()) {
                ((Float) it2.next()).floatValue();
                throw null;
            }
        }
    }

    private void D0() {
        Iterator it = this.z.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void E(android.graphics.Canvas r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.E(android.graphics.Canvas, int, int):void");
    }

    private void E0() {
        Iterator it = this.z.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    private void F(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, d dVar) {
        if (f2 - f > getTrackCornerSize() - this.U) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        a1(canvas, this.m, rectF, getTrackCornerSize(), dVar);
    }

    private void G(Canvas canvas, int i, int i2) {
        float[] R = R();
        float f = i2;
        int i3 = this.P;
        float f2 = f - (i3 / 2.0f);
        float f3 = f + (i3 / 2.0f);
        float f4 = i;
        F(this.Q - getTrackCornerSize(), (this.Q + (R[0] * f4)) - this.U, f2, f3, canvas, this.Q0, d.LEFT);
        F(this.Q + (R[1] * f4) + this.U, r13 + i + getTrackCornerSize(), f2, f3, canvas, this.R0, d.RIGHT);
    }

    private void G0(d33 d33Var, float f) {
        r(d33Var, f);
        if (s0()) {
            RectF rectF = new RectF(this.T0);
            this.W0.mapRect(rectF);
            rectF.round(this.T0);
        }
        ue0.c(vc3.i(this), this, this.T0);
        d33Var.setBounds(this.T0);
    }

    private void H(Canvas canvas, float f, float f2) {
        ArrayList arrayList = this.x0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float m12 = m1(((Float) obj).floatValue());
            float f3 = this.U + (this.R / 2.0f);
            if (f >= m12 - f3 && f <= m12 + f3) {
                return;
            }
        }
        if (s0()) {
            canvas.drawPoint(f2, f, this.s);
        } else {
            canvas.drawPoint(f, f2, this.s);
        }
    }

    private void H0(Context context, AttributeSet attributeSet, int i) {
        TypedArray i2 = z03.i(context, attributeSet, tb2.P9, i, i1, new int[0]);
        setOrientation(i2.getInt(tb2.R9, 0));
        this.w = i2.getResourceId(tb2.Z9, lb2.W);
        this.v0 = i2.getFloat(tb2.T9, 0.0f);
        this.w0 = i2.getFloat(tb2.U9, 1.0f);
        setValues(Float.valueOf(this.v0));
        setCentered(i2.getBoolean(tb2.V9, false));
        this.A0 = i2.getFloat(tb2.S9, 0.0f);
        this.K = (int) Math.ceil(i2.getDimension(tb2.aa, ai1.e(context)));
        int i3 = tb2.qa;
        boolean hasValue = i2.hasValue(i3);
        int i4 = hasValue ? i3 : tb2.sa;
        if (!hasValue) {
            i3 = tb2.ra;
        }
        ColorStateList a2 = xi1.a(context, i2, i4);
        if (a2 == null) {
            a2 = a7.a(context, s92.j);
        }
        setTrackInactiveTintList(a2);
        ColorStateList a3 = xi1.a(context, i2, i3);
        if (a3 == null) {
            a3 = a7.a(context, s92.g);
        }
        setTrackActiveTintList(a3);
        this.X0.i0(xi1.a(context, i2, tb2.ba));
        int i5 = tb2.fa;
        if (i2.hasValue(i5)) {
            setThumbStrokeColor(xi1.a(context, i2, i5));
        }
        setThumbStrokeWidth(i2.getDimension(tb2.ga, 0.0f));
        ColorStateList a4 = xi1.a(context, i2, tb2.W9);
        if (a4 == null) {
            a4 = a7.a(context, s92.h);
        }
        setHaloTintList(a4);
        int i6 = tb2.oa;
        this.C0 = i2.hasValue(i6) ? i2.getInt(i6, -1) : x(i2.getBoolean(tb2.pa, true));
        int i7 = tb2.ja;
        boolean hasValue2 = i2.hasValue(i7);
        int i8 = hasValue2 ? i7 : tb2.la;
        if (!hasValue2) {
            i7 = tb2.ka;
        }
        ColorStateList a5 = xi1.a(context, i2, i8);
        if (a5 == null) {
            a5 = a7.a(context, s92.i);
        }
        setTickInactiveTintList(a5);
        ColorStateList a6 = xi1.a(context, i2, i7);
        if (a6 == null) {
            a6 = a7.a(context, s92.f);
        }
        setTickActiveTintList(a6);
        setThumbTrackGapSize(i2.getDimensionPixelSize(tb2.ha, 0));
        setTrackStopIndicatorSize(i2.getDimensionPixelSize(tb2.Da, 0));
        setTrackCornerSize(i2.getDimensionPixelSize(tb2.ta, -1));
        setTrackInsideCornerSize(i2.getDimensionPixelSize(tb2.Ca, 0));
        setTrackIconActiveStart(xi1.e(context, i2, tb2.xa));
        setTrackIconActiveEnd(xi1.e(context, i2, tb2.wa));
        setTrackIconActiveColor(xi1.a(context, i2, tb2.va));
        setTrackIconInactiveStart(xi1.e(context, i2, tb2.Aa));
        setTrackIconInactiveEnd(xi1.e(context, i2, tb2.za));
        setTrackIconInactiveColor(xi1.a(context, i2, tb2.ya));
        setTrackIconSize(i2.getDimensionPixelSize(tb2.Ba, 0));
        int dimensionPixelSize = i2.getDimensionPixelSize(tb2.ea, 0) * 2;
        int dimensionPixelSize2 = i2.getDimensionPixelSize(tb2.ia, dimensionPixelSize);
        int dimensionPixelSize3 = i2.getDimensionPixelSize(tb2.da, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(i2.getDimensionPixelSize(tb2.X9, 0));
        setThumbElevation(i2.getDimension(tb2.ca, 0.0f));
        setTrackHeight(i2.getDimensionPixelSize(tb2.ua, 0));
        setTickActiveRadius(i2.getDimensionPixelSize(tb2.ma, this.a0 / 2));
        setTickInactiveRadius(i2.getDimensionPixelSize(tb2.na, this.a0 / 2));
        setLabelBehavior(i2.getInt(tb2.Y9, 0));
        if (!i2.getBoolean(tb2.Q9, true)) {
            setEnabled(false);
        }
        i2.recycle();
    }

    private void I(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        if (s0()) {
            canvas.concat(this.W0);
        }
        canvas.translate((this.Q + ((int) (B0(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private void I0(int i) {
        b bVar = this.v;
        if (bVar == null) {
            this.v = new b(this, null);
        } else {
            removeCallbacks(bVar);
        }
        this.v.a(i);
        postDelayed(this.v, 200L);
    }

    private void J(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        int i3;
        int i4;
        int i5 = 0;
        while (i5 < this.x0.size()) {
            float floatValue = ((Float) this.x0.get(i5)).floatValue();
            Drawable drawable = this.Y0;
            if (drawable != null) {
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                I(canvas2, i3, i4, floatValue, drawable);
            } else {
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                if (i5 < this.Z0.size()) {
                    I(canvas2, i3, i4, floatValue, (Drawable) this.Z0.get(i5));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle(this.Q + (B0(floatValue) * i3), i4, getThumbRadius(), this.o);
                    }
                    I(canvas2, i3, i4, floatValue, this.X0);
                }
            }
            i5++;
            canvas = canvas2;
            i = i3;
            i2 = i4;
        }
    }

    private void K(int i, int i2, Canvas canvas, Paint paint) {
        while (i < i2) {
            float f = s0() ? this.B0[i + 1] : this.B0[i];
            if (!m0(f) && (!g0() || !l0(f))) {
                float[] fArr = this.B0;
                canvas.drawPoint(fArr[i], fArr[i + 1], paint);
            }
            i += 2;
        }
    }

    private void K0(d33 d33Var, float f) {
        d33Var.P0(Q(f));
        G0(d33Var, f);
        ViewOverlay V = V();
        if (V == null) {
            return;
        }
        V.add(d33Var);
    }

    private void L(Canvas canvas, RectF rectF, Drawable drawable) {
        if (s0()) {
            this.W0.mapRect(rectF);
        }
        rectF.round(this.V0);
        drawable.setBounds(this.V0);
        drawable.draw(canvas);
    }

    private void L0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.x0.size() == arrayList.size() && this.x0.equals(arrayList)) {
            return;
        }
        this.x0 = arrayList;
        this.I0 = true;
        this.z0 = 0;
        T0();
        z();
        D();
        postInvalidate();
    }

    private void M(Canvas canvas, RectF rectF, RectF rectF2) {
        if (d0()) {
            if (this.x0.size() > 1) {
                Log.w(h1, "Track icons can only be used when only 1 thumb is present.");
            }
            o(canvas, rectF, this.e0, true);
            o(canvas, rectF2, this.j0, true);
            o(canvas, rectF, this.g0, false);
            o(canvas, rectF2, this.l0, false);
        }
    }

    private boolean M0() {
        return this.O == 3;
    }

    private void N() {
        if (!this.A) {
            this.A = true;
            ValueAnimator y = y(true);
            this.B = y;
            this.C = null;
            y.start();
        }
        Iterator it = this.x.iterator();
        for (int i = 0; i < this.x0.size() && it.hasNext(); i++) {
            if (i != this.z0) {
                K0((d33) it.next(), ((Float) this.x0.get(i)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.x.size()), Integer.valueOf(this.x0.size())));
        }
        K0((d33) it.next(), ((Float) this.x0.get(this.z0)).floatValue());
    }

    private boolean N0() {
        return this.G0 || !(getBackground() instanceof RippleDrawable);
    }

    private void O() {
        if (this.A) {
            this.A = false;
            ValueAnimator y = y(false);
            this.C = y;
            this.B = null;
            y.addListener(new a());
            this.C.start();
        }
    }

    private boolean O0(float f) {
        return Q0(this.y0, f);
    }

    private void P(int i) {
        if (i == 1) {
            z0(Integer.MAX_VALUE);
            return;
        }
        if (i == 2) {
            z0(Integer.MIN_VALUE);
        } else if (i == 17) {
            A0(Integer.MAX_VALUE);
        } else {
            if (i != 66) {
                return;
            }
            A0(Integer.MIN_VALUE);
        }
    }

    private double P0(float f) {
        float f2 = this.A0;
        if (f2 <= 0.0f) {
            return f;
        }
        return Math.round(f * r0) / ((int) ((this.w0 - this.v0) / f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Q(float f) {
        if (c0()) {
            throw null;
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q0(int i, float f) {
        this.z0 = i;
        if (Math.abs(f - ((Float) this.x0.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.x0.set(i, Float.valueOf(T(i, f)));
        C(i);
        return true;
    }

    private float[] R() {
        float floatValue = ((Float) this.x0.get(0)).floatValue();
        ArrayList arrayList = this.x0;
        float floatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (this.x0.size() == 1) {
            floatValue = this.v0;
        }
        float B0 = B0(floatValue);
        float B02 = B0(floatValue2);
        if (g0()) {
            float min = Math.min(0.5f, B02);
            B02 = Math.max(0.5f, B02);
            B0 = min;
        }
        return (g0() || !(p0() || s0())) ? new float[]{B0, B02} : new float[]{B02, B0};
    }

    private boolean R0() {
        return O0(Z());
    }

    private static float S(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    private float T(int i, float f) {
        float minSeparation = getMinSeparation();
        if (this.b1 == 0) {
            minSeparation = B(minSeparation);
        }
        if (p0() || s0()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return gj1.a(f, i3 < 0 ? this.v0 : ((Float) this.x0.get(i3)).floatValue() + minSeparation, i2 >= this.x0.size() ? this.w0 : ((Float) this.x0.get(i2)).floatValue() - minSeparation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        if (N0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float B0 = (B0(((Float) this.x0.get(this.z0)).floatValue()) * this.F0) + this.Q;
            int v = v();
            int i = this.T;
            float[] fArr = {B0 - i, v - i, B0 + i, v + i};
            if (s0()) {
                this.W0.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    private int U(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private void U0() {
        float f;
        boolean s0 = s0();
        boolean p0 = p0();
        float f2 = 0.5f;
        if (s0 && p0) {
            f = 0.5f;
            f2 = -0.2f;
        } else {
            f = 1.2f;
            if (s0) {
                f2 = 1.2f;
                f = 0.5f;
            }
        }
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((d33) it.next()).M0(f2, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewOverlay V() {
        ViewGroup i = vc3.i(this);
        if (i == null) {
            return null;
        }
        return i.getOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        U0();
        int i = this.O;
        if (i == 0 || i == 1) {
            if (this.y0 == -1 || !isEnabled()) {
                O();
                return;
            } else {
                N();
                return;
            }
        }
        if (i == 2) {
            O();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.O);
        }
        if (isEnabled() && q0()) {
            N();
        } else {
            O();
        }
    }

    private float[] W(float f, float f2) {
        return s0() ? new float[]{f, f, f, f, f2, f2, f2, f2} : new float[]{f, f, f2, f2, f2, f2, f, f};
    }

    private void W0() {
        float v = v();
        this.W0.reset();
        this.W0.setRotate(90.0f, v, v);
    }

    private int X() {
        return (int) (((this.w0 - this.v0) / this.A0) + 1.0f);
    }

    private void X0() {
        if (b0()) {
            int i = this.R;
            this.V = i;
            this.W = this.U;
            int round = Math.round(i * 0.5f);
            int i2 = this.R - round;
            setThumbWidth(round);
            setThumbTrackGapSize(this.U - (i2 / 2));
        }
    }

    private int Y() {
        return (this.F0 / this.J) + 1;
    }

    private void Y0() {
        h1();
        int i = 0;
        if (this.A0 <= 0.0f) {
            Z0(0);
            return;
        }
        int i2 = this.C0;
        if (i2 == 0) {
            i = Math.min(X(), Y());
        } else if (i2 == 1) {
            int X = X();
            if (X <= Y()) {
                i = X;
            }
        } else if (i2 != 2) {
            throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.C0);
        }
        Z0(i);
    }

    private float Z() {
        double P0 = P0(this.a1);
        if (p0() || s0()) {
            P0 = 1.0d - P0;
        }
        float f = this.w0;
        return (float) ((P0 * (f - r3)) + this.v0);
    }

    private void Z0(int i) {
        if (i == 0) {
            this.B0 = null;
            return;
        }
        float[] fArr = this.B0;
        if (fArr == null || fArr.length != i * 2) {
            this.B0 = new float[i * 2];
        }
        float f = this.F0 / (i - 1);
        float v = v();
        for (int i2 = 0; i2 < i * 2; i2 += 2) {
            float[] fArr2 = this.B0;
            fArr2[i2] = this.Q + ((i2 / 2.0f) * f);
            fArr2[i2 + 1] = v;
        }
        if (s0()) {
            this.W0.mapPoints(this.B0);
        }
    }

    public static /* synthetic */ void a(BaseSlider baseSlider) {
        baseSlider.setActiveThumbIndex(-1);
        baseSlider.invalidate();
    }

    private float a0() {
        float f = this.a1;
        if (p0() || s0()) {
            f = 1.0f - f;
        }
        float f2 = this.w0;
        float f3 = this.v0;
        return (f * (f2 - f3)) + f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a1(android.graphics.Canvas r7, android.graphics.Paint r8, android.graphics.RectF r9, float r10, com.google.android.material.slider.BaseSlider.d r11) {
        /*
            r6 = this;
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            float r0 = r6.s(r10)
            float r10 = r6.p(r10)
            int r1 = r11.ordinal()
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L26
            if (r1 == r2) goto L22
            r4 = 3
            if (r1 == r4) goto L1d
            goto L29
        L1d:
            int r10 = r6.c0
            float r0 = (float) r10
        L20:
            float r10 = (float) r10
            goto L29
        L22:
            int r0 = r6.c0
            float r0 = (float) r0
            goto L29
        L26:
            int r10 = r6.c0
            goto L20
        L29:
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r8.setStyle(r1)
            android.graphics.Paint$Cap r1 = android.graphics.Paint.Cap.BUTT
            r8.setStrokeCap(r1)
            boolean r1 = r6.b0()
            if (r1 == 0) goto L3c
            r8.setAntiAlias(r3)
        L3c:
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>(r9)
            boolean r4 = r6.s0()
            if (r4 == 0) goto L4c
            android.graphics.Matrix r4 = r6.W0
            r4.mapRect(r1)
        L4c:
            android.graphics.Path r4 = r6.O0
            r4.reset()
            float r4 = r9.width()
            float r5 = r0 + r10
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L6c
            android.graphics.Path r9 = r6.O0
            float[] r10 = r6.W(r0, r10)
            android.graphics.Path$Direction r11 = android.graphics.Path.Direction.CW
            r9.addRoundRect(r1, r10, r11)
            android.graphics.Path r9 = r6.O0
            r7.drawPath(r9, r8)
            return
        L6c:
            float r4 = java.lang.Math.min(r0, r10)
            float r10 = java.lang.Math.max(r0, r10)
            r7.save()
            android.graphics.Path r0 = r6.O0
            android.graphics.Path$Direction r5 = android.graphics.Path.Direction.CW
            r0.addRoundRect(r1, r4, r4, r5)
            android.graphics.Path r0 = r6.O0
            r7.clipPath(r0)
            int r11 = r11.ordinal()
            r0 = 1073741824(0x40000000, float:2.0)
            if (r11 == r3) goto Lb0
            if (r11 == r2) goto La1
            android.graphics.RectF r11 = r6.S0
            float r0 = r9.centerX()
            float r0 = r0 - r10
            float r1 = r9.top
            float r2 = r9.centerX()
            float r2 = r2 + r10
            float r9 = r9.bottom
            r11.set(r0, r1, r2, r9)
            goto Lbd
        La1:
            android.graphics.RectF r11 = r6.S0
            float r1 = r9.right
            float r0 = r0 * r10
            float r0 = r1 - r0
            float r2 = r9.top
            float r9 = r9.bottom
            r11.set(r0, r2, r1, r9)
            goto Lbd
        Lb0:
            android.graphics.RectF r11 = r6.S0
            float r1 = r9.left
            float r2 = r9.top
            float r0 = r0 * r10
            float r0 = r0 + r1
            float r9 = r9.bottom
            r11.set(r1, r2, r0, r9)
        Lbd:
            boolean r9 = r6.s0()
            if (r9 == 0) goto Lca
            android.graphics.Matrix r9 = r6.W0
            android.graphics.RectF r11 = r6.S0
            r9.mapRect(r11)
        Lca:
            android.graphics.RectF r9 = r6.S0
            r7.drawRoundRect(r9, r10, r10, r8)
            r7.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.a1(android.graphics.Canvas, android.graphics.Paint, android.graphics.RectF, float, com.google.android.material.slider.BaseSlider$d):void");
    }

    public static /* synthetic */ void b(BaseSlider baseSlider, ValueAnimator valueAnimator) {
        baseSlider.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator it = baseSlider.x.iterator();
        while (it.hasNext()) {
            ((d33) it.next()).O0(floatValue);
        }
        baseSlider.postInvalidateOnAnimation();
    }

    private boolean b0() {
        return this.U > 0;
    }

    private void b1() {
        Drawable drawable = this.g0;
        if (drawable != null) {
            if (!this.h0 && this.i0 != null) {
                this.g0 = rh0.r(drawable).mutate();
                this.h0 = true;
            }
            if (this.h0) {
                this.g0.setTintList(this.i0);
            }
        }
    }

    private void c1() {
        Drawable drawable = this.e0;
        if (drawable != null) {
            if (!this.f0 && this.i0 != null) {
                this.e0 = rh0.r(drawable).mutate();
                this.f0 = true;
            }
            if (this.f0) {
                this.e0.setTintList(this.i0);
            }
        }
    }

    private boolean d0() {
        return (this.e0 == null && this.g0 == null && this.j0 == null && this.l0 == null) ? false : true;
    }

    private void d1() {
        Drawable drawable = this.l0;
        if (drawable != null) {
            if (!this.m0 && this.n0 != null) {
                this.l0 = rh0.r(drawable).mutate();
                this.m0 = true;
            }
            if (this.m0) {
                this.l0.setTintList(this.n0);
            }
        }
    }

    private Drawable e0(Drawable drawable) {
        Drawable newDrawable = drawable.mutate().getConstantState().newDrawable();
        m(newDrawable);
        return newDrawable;
    }

    private void e1() {
        Drawable drawable = this.j0;
        if (drawable != null) {
            if (!this.k0 && this.n0 != null) {
                this.j0 = rh0.r(drawable).mutate();
                this.k0 = true;
            }
            if (this.k0) {
                this.j0.setTintList(this.n0);
            }
        }
    }

    private void f0() {
        this.m.setStrokeWidth(this.P);
        this.n.setStrokeWidth(this.P);
    }

    private void f1(int i) {
        this.F0 = Math.max(i - (this.Q * 2), 0);
        Y0();
    }

    private void g1(boolean z) {
        boolean y0 = y0();
        boolean x0 = x0();
        if (s0()) {
            W0();
        }
        if (y0 || z) {
            requestLayout();
        } else if (x0) {
            postInvalidate();
        }
    }

    private boolean h0() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void h1() {
        if (this.I0) {
            k1();
            j1();
            i1();
            n1();
            this.I0 = false;
        }
    }

    private boolean i0() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void i1() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f = this.A0;
        if (f <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.b1 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.A0)));
        }
        if (minSeparation < f || !k0(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.A0), Float.valueOf(this.A0)));
        }
    }

    private static boolean j0(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    private void j1() {
        if (this.A0 > 0.0f && !l1(this.w0)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.A0), Float.valueOf(this.v0), Float.valueOf(this.w0)));
        }
    }

    private boolean k0(double d2) {
        double doubleValue = new BigDecimal(Double.toString(d2)).divide(new BigDecimal(Float.toString(this.A0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    private void k1() {
        if (this.v0 >= this.w0) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.v0), Float.valueOf(this.w0)));
        }
        ArrayList arrayList = this.x0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Float f = (Float) obj;
            if (f.floatValue() < this.v0 || f.floatValue() > this.w0) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f, Float.valueOf(this.v0), Float.valueOf(this.w0)));
            }
            if (this.A0 > 0.0f && !l1(f.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f, Float.valueOf(this.v0), Float.valueOf(this.A0), Float.valueOf(this.A0)));
            }
        }
    }

    private boolean l0(float f) {
        float f2 = this.U + (this.R / 2.0f);
        float f3 = (this.F0 + (this.Q * 2)) / 2.0f;
        return f >= f3 - f2 && f <= f3 + f2;
    }

    private boolean l1(float f) {
        return k0(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.v0)), MathContext.DECIMAL64).doubleValue());
    }

    private void m(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.R, this.S);
        } else {
            float max = Math.max(this.R, this.S) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * max), (int) (intrinsicHeight * max));
        }
    }

    private boolean m0(float f) {
        float f2 = this.U + (this.R / 2.0f);
        Iterator it = this.x0.iterator();
        if (it.hasNext()) {
            float m12 = m1(((Float) it.next()).floatValue());
            if (f >= m12 - f2 && f <= m12 + f2) {
                return true;
            }
        }
        return false;
    }

    private float m1(float f) {
        return (B0(f) * this.F0) + this.Q;
    }

    private void n(d33 d33Var) {
        d33Var.N0(vc3.i(this));
    }

    private boolean n0(MotionEvent motionEvent) {
        return !j0(motionEvent) && h0();
    }

    private void n1() {
        float f = this.A0;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(h1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.v0;
        if (((int) f2) != f2) {
            Log.w(h1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.w0;
        if (((int) f3) != f3) {
            Log.w(h1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f3)));
        }
    }

    private void o(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            w(rectF, this.U0, this.o0, this.p0, z);
            if (this.U0.isEmpty()) {
                return;
            }
            L(canvas, this.U0, drawable);
        }
    }

    private boolean o0(MotionEvent motionEvent) {
        return !j0(motionEvent) && i0();
    }

    private float p(float f) {
        if (this.x0.isEmpty() || !b0()) {
            return f;
        }
        float m12 = m1(((Float) this.x0.get((p0() || s0()) ? 0 : this.x0.size() - 1)).floatValue()) - this.Q;
        int i = this.F0;
        return m12 > ((float) i) - f ? Math.max(i - m12, this.c0) : f;
    }

    private Float q(int i) {
        float u = this.H0 ? u(20) : t();
        if (i == 69) {
            return Float.valueOf(-u);
        }
        if (i == 70 || i == 81) {
            return Float.valueOf(u);
        }
        switch (i) {
            case 19:
                if (s0()) {
                    return Float.valueOf(u);
                }
                return null;
            case 20:
                if (s0()) {
                    return Float.valueOf(-u);
                }
                return null;
            case 21:
                if (!p0()) {
                    u = -u;
                }
                return Float.valueOf(u);
            case 22:
                if (p0()) {
                    u = -u;
                }
                return Float.valueOf(u);
            default:
                return null;
        }
    }

    private boolean q0() {
        Rect rect = new Rect();
        vc3.i(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && r0();
    }

    private void r(d33 d33Var, float f) {
        int B0;
        int intrinsicWidth;
        int v;
        int intrinsicHeight;
        int i;
        if (s0()) {
            B0 = (this.Q + ((int) (B0(f) * this.F0))) - (d33Var.getIntrinsicHeight() / 2);
            intrinsicWidth = d33Var.getIntrinsicHeight() + B0;
            if (!p0()) {
                int v2 = v() + this.q0 + (this.S / 2);
                v = d33Var.getIntrinsicWidth() + v2;
                i = v2;
                this.T0.set(B0, i, intrinsicWidth, v);
            }
            v = v() - (this.q0 + (this.S / 2));
            intrinsicHeight = d33Var.getIntrinsicWidth();
        } else {
            B0 = (this.Q + ((int) (B0(f) * this.F0))) - (d33Var.getIntrinsicWidth() / 2);
            intrinsicWidth = d33Var.getIntrinsicWidth() + B0;
            v = v() - (this.q0 + (this.S / 2));
            intrinsicHeight = d33Var.getIntrinsicHeight();
        }
        i = v - intrinsicHeight;
        this.T0.set(B0, i, intrinsicWidth, v);
    }

    private boolean r0() {
        return Build.VERSION.SDK_INT >= 24 ? this.g1 : isShown();
    }

    private float s(float f) {
        if (this.x0.isEmpty() || !b0()) {
            return f;
        }
        float m12 = m1(((Float) this.x0.get((p0() || s0()) ? this.x0.size() - 1 : 0)).floatValue()) - this.Q;
        return m12 < f ? Math.max(m12, this.c0) : f;
    }

    private float t() {
        float f = this.A0;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    private void t0(Resources resources) {
        this.M = resources.getDimensionPixelSize(y92.b1);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(y92.a1);
        this.E = dimensionPixelOffset;
        this.Q = dimensionPixelOffset;
        this.F = resources.getDimensionPixelSize(y92.W0);
        this.G = resources.getDimensionPixelSize(y92.Z0);
        int i = y92.Y0;
        this.H = resources.getDimensionPixelSize(i);
        this.I = resources.getDimensionPixelSize(i);
        this.J = resources.getDimensionPixelSize(y92.X0);
        this.q0 = resources.getDimensionPixelSize(y92.V0);
        this.p0 = resources.getDimensionPixelOffset(y92.W);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float u(int i) {
        float t = t();
        return (this.w0 - this.v0) / t <= i ? t : Math.round(r1 / r4) * t;
    }

    private void u0(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        if (N0()) {
            float[] fArr = {this.Q + (B0(((Float) this.x0.get(this.z0)).floatValue()) * i), i2};
            if (s0()) {
                this.W0.mapPoints(fArr);
            }
            if (Build.VERSION.SDK_INT < 28) {
                float f = fArr[0];
                int i3 = this.T;
                float f2 = fArr[1];
                canvas2 = canvas;
                canvas2.clipRect(f - i3, f2 - i3, f + i3, f2 + i3, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(fArr[0], fArr[1], this.T, this.p);
        }
    }

    private int v() {
        return (this.N / 2) + ((this.O == 1 || M0()) ? ((d33) this.x.get(0)).getIntrinsicHeight() : 0);
    }

    private void v0(Canvas canvas, int i) {
        if (this.a0 <= 0 || this.x0.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.x0;
        float floatValue = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        float f = this.w0;
        if (floatValue < f) {
            H(canvas, m1(f), i);
        }
        if (g0() || (this.x0.size() > 1 && ((Float) this.x0.get(0)).floatValue() > this.v0)) {
            H(canvas, m1(this.v0), i);
        }
    }

    private void w(RectF rectF, RectF rectF2, int i, int i2, boolean z) {
        if (rectF.right - rectF.left < (i2 * 2) + i) {
            rectF2.setEmpty();
            return;
        }
        float f = z ^ (p0() || s0()) ? rectF.left + i2 : (rectF.right - i2) - i;
        float f2 = i;
        float v = v() - (f2 / 2.0f);
        rectF2.set(f, v, f + f2, f2 + v);
    }

    private void w0(Canvas canvas) {
        float[] fArr = this.B0;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] R = R();
        int ceil = (int) Math.ceil(R[0] * ((this.B0.length / 2.0f) - 1.0f));
        int floor = (int) Math.floor(R[1] * ((this.B0.length / 2.0f) - 1.0f));
        if (ceil > 0) {
            K(0, ceil * 2, canvas, this.q);
        }
        if (ceil <= floor) {
            K(ceil * 2, (floor + 1) * 2, canvas, this.r);
        }
        int i = (floor + 1) * 2;
        float[] fArr2 = this.B0;
        if (i < fArr2.length) {
            K(i, fArr2.length, canvas, this.q);
        }
    }

    private int x(boolean z) {
        return z ? 0 : 2;
    }

    private boolean x0() {
        int max = this.E + Math.max(Math.max(Math.max((this.R / 2) - this.F, 0), Math.max((this.P - this.G) / 2, 0)), Math.max(Math.max(this.D0 - this.H, 0), Math.max(this.E0 - this.I, 0)));
        if (this.Q == max) {
            return false;
        }
        this.Q = max;
        if (!isLaidOut()) {
            return true;
        }
        f1(s0() ? getHeight() : getWidth());
        return true;
    }

    private ValueAnimator y(boolean z) {
        int f;
        TimeInterpolator g;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(S(z ? this.C : this.B, z ? 0.0f : 1.0f), z ? 1.0f : 0.0f);
        if (z) {
            f = rm1.f(getContext(), j1, 83);
            g = rm1.g(getContext(), l1, q5.e);
        } else {
            f = rm1.f(getContext(), k1, 117);
            g = rm1.g(getContext(), m1, q5.c);
        }
        ofFloat.setDuration(f);
        ofFloat.setInterpolator(g);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSlider.b(BaseSlider.this, valueAnimator);
            }
        });
        return ofFloat;
    }

    private boolean y0() {
        int paddingTop;
        int paddingBottom;
        if (s0()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i = paddingTop + paddingBottom;
        int max = Math.max(this.M, Math.max(this.P + i, this.S + i));
        if (max == this.N) {
            return false;
        }
        this.N = max;
        return true;
    }

    private void z() {
        if (this.x.size() > this.x0.size()) {
            List<d33> subList = this.x.subList(this.x0.size(), this.x.size());
            for (d33 d33Var : subList) {
                if (isAttachedToWindow()) {
                    A(d33Var);
                }
            }
            subList.clear();
        }
        while (true) {
            if (this.x.size() >= this.x0.size()) {
                break;
            }
            d33 G0 = d33.G0(getContext(), null, 0, this.w);
            this.x.add(G0);
            if (isAttachedToWindow()) {
                n(G0);
            }
        }
        int i = this.x.size() != 1 ? 1 : 0;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((d33) it.next()).v0(i);
        }
    }

    private boolean z0(int i) {
        int i2 = this.z0;
        int c2 = (int) gj1.c(i2 + i, 0L, this.x0.size() - 1);
        this.z0 = c2;
        if (c2 == i2) {
            return false;
        }
        if (this.y0 != -1) {
            this.y0 = c2;
        }
        T0();
        postInvalidate();
        return true;
    }

    protected boolean F0() {
        if (this.y0 != -1) {
            return true;
        }
        float a0 = a0();
        float m12 = m1(a0);
        this.y0 = 0;
        float abs = Math.abs(((Float) this.x0.get(0)).floatValue() - a0);
        for (int i = 1; i < this.x0.size(); i++) {
            float abs2 = Math.abs(((Float) this.x0.get(i)).floatValue() - a0);
            float m13 = m1(((Float) this.x0.get(i)).floatValue());
            if (Float.compare(abs2, abs) > 0) {
                break;
            }
            boolean z = p0() || s0() ? m13 - m12 > 0.0f : m13 - m12 < 0.0f;
            if (Float.compare(abs2, abs) < 0) {
                this.y0 = i;
            } else {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else {
                    if (Math.abs(m13 - m12) < this.D) {
                        this.y0 = -1;
                        return false;
                    }
                    if (z) {
                        this.y0 = i;
                    }
                }
            }
            abs = abs2;
        }
        return this.y0 != -1;
    }

    public void J0() {
        removeCallbacks(this.f1);
        postDelayed(this.f1, this.c1);
    }

    void S0(int i, Rect rect) {
        int B0 = this.Q + ((int) (B0(getValues().get(i).floatValue()) * this.F0));
        int v = v();
        int max = Math.max(this.R / 2, this.K / 2);
        int max2 = Math.max(this.S / 2, this.K / 2);
        RectF rectF = new RectF(B0 - max, v - max2, B0 + max, v + max2);
        if (s0()) {
            this.W0.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public boolean c0() {
        return false;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.t.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.m.setColor(U(this.N0));
        this.n.setColor(U(this.M0));
        this.q.setColor(U(this.L0));
        this.r.setColor(U(this.K0));
        this.s.setColor(U(this.L0));
        for (d33 d33Var : this.x) {
            if (d33Var.isStateful()) {
                d33Var.setState(getDrawableState());
            }
        }
        if (this.X0.isStateful()) {
            this.X0.setState(getDrawableState());
        }
        this.p.setColor(U(this.J0));
        this.p.setAlpha(63);
    }

    public boolean g0() {
        return this.d0;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    final int getAccessibilityFocusedVirtualViewId() {
        return this.t.x();
    }

    public int getActiveThumbIndex() {
        return this.y0;
    }

    public int getFocusedThumbIndex() {
        return this.z0;
    }

    public int getHaloRadius() {
        return this.T;
    }

    public ColorStateList getHaloTintList() {
        return this.J0;
    }

    public int getLabelBehavior() {
        return this.O;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.A0;
    }

    public float getThumbElevation() {
        return this.X0.C();
    }

    public int getThumbHeight() {
        return this.S;
    }

    public int getThumbRadius() {
        return this.R / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.X0.L();
    }

    public float getThumbStrokeWidth() {
        return this.X0.N();
    }

    public ColorStateList getThumbTintList() {
        return this.X0.D();
    }

    public int getThumbTrackGapSize() {
        return this.U;
    }

    public int getThumbWidth() {
        return this.R;
    }

    public int getTickActiveRadius() {
        return this.D0;
    }

    public ColorStateList getTickActiveTintList() {
        return this.K0;
    }

    public int getTickInactiveRadius() {
        return this.E0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.L0;
    }

    public ColorStateList getTickTintList() {
        if (this.L0.equals(this.K0)) {
            return this.K0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public int getTickVisibilityMode() {
        return this.C0;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.M0;
    }

    public int getTrackCornerSize() {
        int i = this.b0;
        return i == -1 ? this.P / 2 : i;
    }

    public int getTrackHeight() {
        return this.P;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.i0;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.g0;
    }

    public Drawable getTrackIconActiveStart() {
        return this.e0;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.n0;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.l0;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.j0;
    }

    public int getTrackIconSize() {
        return this.o0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.N0;
    }

    public int getTrackInsideCornerSize() {
        return this.c0;
    }

    public int getTrackSidePadding() {
        return this.Q;
    }

    public int getTrackStopIndicatorSize() {
        return this.a0;
    }

    public ColorStateList getTrackTintList() {
        if (this.N0.equals(this.M0)) {
            return this.M0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.F0;
    }

    public float getValueFrom() {
        return this.v0;
    }

    public float getValueTo() {
        return this.w0;
    }

    List<Float> getValues() {
        return new ArrayList(this.x0);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g1 = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.d1);
        getViewTreeObserver().addOnGlobalLayoutListener(this.e1);
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            n((d33) it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        b bVar = this.v;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.A = false;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            A((d33) it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.d1);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.e1);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.I0) {
            h1();
            Y0();
        }
        super.onDraw(canvas);
        int v = v();
        G(canvas, this.F0, v);
        E(canvas, this.F0, v);
        if (p0() || s0()) {
            M(canvas, this.P0, this.Q0);
        } else {
            M(canvas, this.P0, this.R0);
        }
        w0(canvas);
        v0(canvas, v);
        if ((this.u0 || isFocused()) && isEnabled()) {
            u0(canvas, this.F0, v);
        }
        V0();
        J(canvas, this.F0, v);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            P(i);
            this.t.V(this.z0);
        } else {
            this.y0 = -1;
            this.t.o(this.z0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.x0.size() == 1) {
            this.y0 = 0;
        }
        if (this.y0 == -1) {
            Boolean C0 = C0(i, keyEvent);
            return C0 != null ? C0.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.H0 |= keyEvent.isLongPress();
        Float q = q(i);
        if (q != null) {
            if (O0(((Float) this.x0.get(this.y0)).floatValue() + q.floatValue())) {
                T0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return z0(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return z0(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.y0 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.H0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.N + ((this.O == 1 || M0()) ? ((d33) this.x.get(0)).getIntrinsicHeight() : 0), 1073741824);
        if (s0()) {
            super.onMeasure(makeMeasureSpec, i2);
        } else {
            super.onMeasure(i, makeMeasureSpec);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.v0 = sliderState.m;
        this.w0 = sliderState.n;
        L0(sliderState.o);
        this.A0 = sliderState.p;
        if (sliderState.q) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.m = this.v0;
        sliderState.n = this.w0;
        sliderState.o = new ArrayList(this.x0);
        sliderState.p = this.A0;
        sliderState.q = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (s0()) {
            i = i2;
        }
        f1(i);
        T0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r3 != 3) goto L78;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.g1 = z;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        ViewOverlay V;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (V = V()) == null) {
            return;
        }
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            V.remove((d33) it.next());
        }
    }

    final boolean p0() {
        return getLayoutDirection() == 1;
    }

    public boolean s0() {
        return this.L == 1;
    }

    protected void setActiveThumbIndex(int i) {
        this.y0 = i;
    }

    public void setCentered(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (z) {
            setValues(Float.valueOf((this.v0 + this.w0) / 2.0f));
        } else {
            setValues(Float.valueOf(this.v0));
        }
        g1(true);
    }

    void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.x0.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.z0 = i;
        this.t.V(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.T) {
            return;
        }
        this.T = i;
        Drawable background = getBackground();
        if (N0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            ai0.m((RippleDrawable) background, this.T);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.J0)) {
            return;
        }
        this.J0 = colorStateList;
        Drawable background = getBackground();
        if (!N0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.p.setColor(U(colorStateList));
        this.p.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.O != i) {
            this.O = i;
            g1(true);
        }
    }

    public void setOrientation(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        g1(true);
    }

    protected void setSeparationUnit(int i) {
        this.b1 = i;
        this.I0 = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f), Float.valueOf(this.v0), Float.valueOf(this.w0)));
        }
        if (this.A0 != f) {
            this.A0 = f;
            this.I0 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.X0.h0(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbHeight(int i) {
        if (i == this.S) {
            return;
        }
        this.S = i;
        this.X0.setBounds(0, 0, this.R, i);
        Drawable drawable = this.Y0;
        if (drawable != null) {
            m(drawable);
        }
        Iterator it = this.Z0.iterator();
        while (it.hasNext()) {
            m((Drawable) it.next());
        }
        g1(false);
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.X0.u0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(a7.a(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.X0.v0(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.X0.D())) {
            return;
        }
        this.X0.i0(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i) {
        if (this.U == i) {
            return;
        }
        this.U = i;
        invalidate();
    }

    public void setThumbWidth(int i) {
        if (i == this.R) {
            return;
        }
        this.R = i;
        this.X0.setShapeAppearanceModel(jp2.a().q(0, this.R / 2.0f).m());
        this.X0.setBounds(0, 0, this.R, this.S);
        Drawable drawable = this.Y0;
        if (drawable != null) {
            m(drawable);
        }
        Iterator it = this.Z0.iterator();
        while (it.hasNext()) {
            m((Drawable) it.next());
        }
        g1(false);
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    public void setTickActiveRadius(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            this.r.setStrokeWidth(i * 2);
            g1(false);
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.K0)) {
            return;
        }
        this.K0 = colorStateList;
        this.r.setColor(U(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i) {
        if (this.E0 != i) {
            this.E0 = i;
            this.q.setStrokeWidth(i * 2);
            g1(false);
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.L0)) {
            return;
        }
        this.L0 = colorStateList;
        this.q.setColor(U(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i) {
        if (this.C0 != i) {
            this.C0 = i;
            postInvalidate();
        }
    }

    public void setTickVisible(boolean z) {
        setTickVisibilityMode(x(z));
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.M0)) {
            return;
        }
        this.M0 = colorStateList;
        this.n.setColor(U(colorStateList));
        invalidate();
    }

    public void setTrackCornerSize(int i) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.P != i) {
            this.P = i;
            f0();
            g1(false);
        }
    }

    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.i0) {
            return;
        }
        this.i0 = colorStateList;
        c1();
        b1();
        invalidate();
    }

    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable == this.g0) {
            return;
        }
        this.g0 = drawable;
        this.h0 = false;
        b1();
        invalidate();
    }

    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable == this.e0) {
            return;
        }
        this.e0 = drawable;
        this.f0 = false;
        c1();
        invalidate();
    }

    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.n0) {
            return;
        }
        this.n0 = colorStateList;
        e1();
        d1();
        invalidate();
    }

    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable == this.l0) {
            return;
        }
        this.l0 = drawable;
        this.m0 = false;
        d1();
        invalidate();
    }

    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable == this.j0) {
            return;
        }
        this.j0 = drawable;
        this.k0 = false;
        e1();
        invalidate();
    }

    public void setTrackIconSize(int i) {
        if (this.o0 == i) {
            return;
        }
        this.o0 = i;
        invalidate();
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.N0)) {
            return;
        }
        this.N0 = colorStateList;
        this.m.setColor(U(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i) {
        if (this.c0 == i) {
            return;
        }
        this.c0 = i;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        if (this.a0 == i) {
            return;
        }
        this.a0 = i;
        this.s.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.v0 = f;
        this.I0 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.w0 = f;
        this.I0 = true;
        postInvalidate();
    }

    void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        L0(arrayList);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b implements Runnable {
        int m;

        private b() {
            this.m = -1;
        }

        void a(int i) {
            this.m = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.t.W(this.m, 4);
        }

        /* synthetic */ b(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i) {
        super(ej1.d(context, attributeSet, i, i1), attributeSet, i);
        int recommendedTimeoutMillis;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = false;
        this.V = -1;
        this.W = -1;
        this.d0 = false;
        this.f0 = false;
        this.h0 = false;
        this.k0 = false;
        this.m0 = false;
        this.u0 = false;
        this.x0 = new ArrayList();
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = 0.0f;
        this.H0 = false;
        this.O0 = new Path();
        this.P0 = new RectF();
        this.Q0 = new RectF();
        this.R0 = new RectF();
        this.S0 = new RectF();
        this.T0 = new Rect();
        this.U0 = new RectF();
        this.V0 = new Rect();
        this.W0 = new Matrix();
        yi1 yi1Var = new yi1();
        this.X0 = yi1Var;
        this.Z0 = Collections.EMPTY_LIST;
        this.b1 = 0;
        this.d1 = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.b
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                BaseSlider.this.V0();
            }
        };
        this.e1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.slider.c
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                BaseSlider.this.V0();
            }
        };
        this.f1 = new Runnable() { // from class: com.google.android.material.slider.d
            @Override // java.lang.Runnable
            public final void run() {
                BaseSlider.a(BaseSlider.this);
            }
        };
        Context context2 = getContext();
        this.g1 = isShown();
        this.m = new Paint();
        this.n = new Paint();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.p = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.q = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.r = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.s = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        t0(context2.getResources());
        H0(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        yi1Var.q0(2);
        this.D = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(this);
        this.t = cVar;
        ab3.j0(this, cVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.u = accessibilityManager;
        if (Build.VERSION.SDK_INT < 29) {
            this.c1 = 120000;
        } else {
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
            this.c1 = recommendedTimeoutMillis;
        }
    }

    void setCustomThumbDrawable(Drawable drawable) {
        this.Y0 = e0(drawable);
        this.Z0.clear();
        postInvalidate();
    }

    void setValues(List<Float> list) {
        L0(new ArrayList(list));
    }

    void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.Y0 = null;
        this.Z0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.Z0.add(e0(drawable));
        }
        postInvalidate();
    }

    public void setTrackIconActiveEnd(int i) {
        setTrackIconActiveEnd(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setTrackIconActiveStart(int i) {
        setTrackIconActiveStart(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setTrackIconInactiveEnd(int i) {
        setTrackIconInactiveEnd(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setTrackIconInactiveStart(int i) {
        setTrackIconInactiveStart(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setLabelFormatter(w91 w91Var) {
    }
}
