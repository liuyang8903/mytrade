package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.a7;
import defpackage.az2;
import defpackage.bd;
import defpackage.dj;
import defpackage.j22;
import defpackage.lf0;
import defpackage.md1;
import defpackage.nd1;
import defpackage.og1;
import defpackage.r52;
import defpackage.sn2;
import defpackage.up2;
import defpackage.xf0;
import defpackage.xn2;
import defpackage.xo2;
import defpackage.z10;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a extends nd1 implements up2, Drawable.Callback, xn2.b {
    private static final int[] V0 = {R.attr.state_enabled};
    private static final ShapeDrawable W0 = new ShapeDrawable(new OvalShape());
    private int A0;
    private int B0;
    private int C0;
    private int D0;
    private int E0;
    private int F0;
    private boolean G0;
    private int H0;
    private int I0;
    private ColorFilter J0;
    private PorterDuffColorFilter K0;
    private ColorStateList L;
    private ColorStateList L0;
    private ColorStateList M;
    private PorterDuff.Mode M0;
    private float N;
    private int[] N0;
    private float O;
    private boolean O0;
    private ColorStateList P;
    private ColorStateList P0;
    private float Q;
    private WeakReference Q0;
    private ColorStateList R;
    private TextUtils.TruncateAt R0;
    private CharSequence S;
    private boolean S0;
    private boolean T;
    private int T0;
    private Drawable U;
    private boolean U0;
    private ColorStateList V;
    private float W;
    private boolean X;
    private boolean Y;
    private Drawable Z;
    private Drawable a0;
    private ColorStateList b0;
    private float c0;
    private CharSequence d0;
    private boolean e0;
    private boolean f0;
    private Drawable g0;
    private ColorStateList h0;
    private og1 i0;
    private og1 j0;
    private float k0;
    private float l0;
    private float m0;
    private float n0;
    private float o0;
    private float p0;
    private float q0;
    private float r0;
    private final Context s0;
    private final Paint t0;
    private final Paint u0;
    private final Paint.FontMetrics v0;
    private final RectF w0;
    private final PointF x0;
    private final Path y0;
    private final xn2 z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0075a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.O = -1.0f;
        this.t0 = new Paint(1);
        this.v0 = new Paint.FontMetrics();
        this.w0 = new RectF();
        this.x0 = new PointF();
        this.y0 = new Path();
        this.I0 = 255;
        this.M0 = PorterDuff.Mode.SRC_IN;
        this.Q0 = new WeakReference(null);
        Q(context);
        this.s0 = context;
        xn2 xn2Var = new xn2(this);
        this.z0 = xn2Var;
        this.S = "";
        xn2Var.g().density = context.getResources().getDisplayMetrics().density;
        this.u0 = null;
        int[] iArr = V0;
        setState(iArr);
        r2(iArr);
        this.S0 = true;
        if (r52.a) {
            W0.setTint(-1);
        }
    }

    private boolean A0() {
        return this.f0 && this.g0 != null && this.e0;
    }

    private void A1(AttributeSet attributeSet, int i, int i2) {
        TypedArray i3 = xo2.i(this.s0, attributeSet, j22.s1, i, i2, new int[0]);
        this.U0 = i3.hasValue(j22.e2);
        h2(md1.a(this.s0, i3, j22.R1));
        L1(md1.a(this.s0, i3, j22.E1));
        Z1(i3.getDimension(j22.M1, 0.0f));
        int i4 = j22.F1;
        if (i3.hasValue(i4)) {
            N1(i3.getDimension(i4, 0.0f));
        }
        d2(md1.a(this.s0, i3, j22.P1));
        f2(i3.getDimension(j22.Q1, 0.0f));
        E2(md1.a(this.s0, i3, j22.d2));
        J2(i3.getText(j22.y1));
        sn2 h = md1.h(this.s0, i3, j22.t1);
        h.l(i3.getDimension(j22.u1, h.j()));
        if (Build.VERSION.SDK_INT < 23) {
            h.k(md1.a(this.s0, i3, j22.v1));
        }
        K2(h);
        int i5 = i3.getInt(j22.w1, 0);
        if (i5 == 1) {
            w2(TextUtils.TruncateAt.START);
        } else if (i5 == 2) {
            w2(TextUtils.TruncateAt.MIDDLE);
        } else if (i5 == 3) {
            w2(TextUtils.TruncateAt.END);
        }
        Y1(i3.getBoolean(j22.L1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            Y1(i3.getBoolean(j22.I1, false));
        }
        R1(md1.e(this.s0, i3, j22.H1));
        int i6 = j22.K1;
        if (i3.hasValue(i6)) {
            V1(md1.a(this.s0, i3, i6));
        }
        T1(i3.getDimension(j22.J1, -1.0f));
        u2(i3.getBoolean(j22.Y1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            u2(i3.getBoolean(j22.T1, false));
        }
        i2(md1.e(this.s0, i3, j22.S1));
        s2(md1.a(this.s0, i3, j22.X1));
        n2(i3.getDimension(j22.V1, 0.0f));
        D1(i3.getBoolean(j22.z1, false));
        K1(i3.getBoolean(j22.D1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            K1(i3.getBoolean(j22.B1, false));
        }
        F1(md1.e(this.s0, i3, j22.A1));
        int i7 = j22.C1;
        if (i3.hasValue(i7)) {
            H1(md1.a(this.s0, i3, i7));
        }
        H2(og1.c(this.s0, i3, j22.f2));
        x2(og1.c(this.s0, i3, j22.a2));
        b2(i3.getDimension(j22.O1, 0.0f));
        B2(i3.getDimension(j22.c2, 0.0f));
        z2(i3.getDimension(j22.b2, 0.0f));
        P2(i3.getDimension(j22.h2, 0.0f));
        M2(i3.getDimension(j22.g2, 0.0f));
        p2(i3.getDimension(j22.W1, 0.0f));
        k2(i3.getDimension(j22.U1, 0.0f));
        P1(i3.getDimension(j22.G1, 0.0f));
        D2(i3.getDimensionPixelSize(j22.x1, Integer.MAX_VALUE));
        i3.recycle();
    }

    public static a B0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.A1(attributeSet, i, i2);
        return aVar;
    }

    private void C0(Canvas canvas, Rect rect) {
        if (T2()) {
            r0(rect, this.w0);
            RectF rectF = this.w0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.g0.setBounds(0, 0, (int) this.w0.width(), (int) this.w0.height());
            this.g0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean C1(int[] r7, int[] r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.C1(int[], int[]):boolean");
    }

    private void D0(Canvas canvas, Rect rect) {
        if (this.U0) {
            return;
        }
        this.t0.setColor(this.B0);
        this.t0.setStyle(Paint.Style.FILL);
        this.t0.setColorFilter(r1());
        this.w0.set(rect);
        canvas.drawRoundRect(this.w0, O0(), O0(), this.t0);
    }

    private void E0(Canvas canvas, Rect rect) {
        if (U2()) {
            r0(rect, this.w0);
            RectF rectF = this.w0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.U.setBounds(0, 0, (int) this.w0.width(), (int) this.w0.height());
            this.U.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void F0(Canvas canvas, Rect rect) {
        if (this.Q <= 0.0f || this.U0) {
            return;
        }
        this.t0.setColor(this.D0);
        this.t0.setStyle(Paint.Style.STROKE);
        if (!this.U0) {
            this.t0.setColorFilter(r1());
        }
        RectF rectF = this.w0;
        float f = rect.left;
        float f2 = this.Q;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.O - (this.Q / 2.0f);
        canvas.drawRoundRect(this.w0, f3, f3, this.t0);
    }

    private void G0(Canvas canvas, Rect rect) {
        if (this.U0) {
            return;
        }
        this.t0.setColor(this.A0);
        this.t0.setStyle(Paint.Style.FILL);
        this.w0.set(rect);
        canvas.drawRoundRect(this.w0, O0(), O0(), this.t0);
    }

    private void H0(Canvas canvas, Rect rect) {
        if (V2()) {
            u0(rect, this.w0);
            RectF rectF = this.w0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.Z.setBounds(0, 0, (int) this.w0.width(), (int) this.w0.height());
            if (r52.a) {
                this.a0.setBounds(this.Z.getBounds());
                this.a0.jumpToCurrentState();
                this.a0.draw(canvas);
            } else {
                this.Z.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    private void I0(Canvas canvas, Rect rect) {
        this.t0.setColor(this.E0);
        this.t0.setStyle(Paint.Style.FILL);
        this.w0.set(rect);
        if (!this.U0) {
            canvas.drawRoundRect(this.w0, O0(), O0(), this.t0);
        } else {
            h(new RectF(rect), this.y0);
            super.q(canvas, this.t0, this.y0, u());
        }
    }

    private void J0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.u0;
        if (paint != null) {
            paint.setColor(z10.k(-16777216, 127));
            canvas.drawRect(rect, this.u0);
            if (U2() || T2()) {
                r0(rect, this.w0);
                canvas.drawRect(this.w0, this.u0);
            }
            if (this.S != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.u0);
            } else {
                canvas2 = canvas;
            }
            if (V2()) {
                u0(rect, this.w0);
                canvas2.drawRect(this.w0, this.u0);
            }
            this.u0.setColor(z10.k(-65536, 127));
            t0(rect, this.w0);
            canvas2.drawRect(this.w0, this.u0);
            this.u0.setColor(z10.k(-16711936, 127));
            v0(rect, this.w0);
            canvas2.drawRect(this.w0, this.u0);
        }
    }

    private void K0(Canvas canvas, Rect rect) {
        if (this.S != null) {
            Paint.Align z0 = z0(rect, this.x0);
            x0(rect, this.w0);
            if (this.z0.e() != null) {
                this.z0.g().drawableState = getState();
                this.z0.n(this.s0);
            }
            this.z0.g().setTextAlign(z0);
            int i = 0;
            boolean z = Math.round(this.z0.h(n1().toString())) > Math.round(this.w0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.w0);
            }
            CharSequence charSequence = this.S;
            if (z && this.R0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.z0.g(), this.w0.width(), this.R0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.x0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.z0.g());
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    private boolean T2() {
        return this.f0 && this.g0 != null && this.G0;
    }

    private boolean U2() {
        return this.T && this.U != null;
    }

    private boolean V2() {
        return this.Y && this.Z != null;
    }

    private void W2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void X2() {
        this.P0 = this.O0 ? r52.e(this.R) : null;
    }

    private void Y2() {
        this.a0 = new RippleDrawable(r52.e(l1()), this.Z, W0);
    }

    private float f1() {
        Drawable drawable = this.G0 ? this.g0 : this.U;
        float f = this.W;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(az2.g(this.s0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    private float g1() {
        Drawable drawable = this.G0 ? this.g0 : this.U;
        float f = this.W;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    private void h2(ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            onStateChange(getState());
        }
    }

    private void q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        lf0.m(drawable, lf0.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.Z) {
            if (drawable.isStateful()) {
                drawable.setState(c1());
            }
            lf0.o(drawable, this.b0);
            return;
        }
        Drawable drawable2 = this.U;
        if (drawable == drawable2 && this.X) {
            lf0.o(drawable2, this.V);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (U2() || T2()) {
            float f = this.k0 + this.l0;
            float g1 = g1();
            if (lf0.f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + g1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - g1;
            }
            float f1 = f1();
            float exactCenterY = rect.exactCenterY() - (f1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f1;
        }
    }

    private ColorFilter r1() {
        ColorFilter colorFilter = this.J0;
        return colorFilter != null ? colorFilter : this.K0;
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (V2()) {
            float f = this.r0 + this.q0 + this.c0 + this.p0 + this.o0;
            if (lf0.f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private static boolean t1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (V2()) {
            float f = this.r0 + this.q0;
            if (lf0.f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.c0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.c0;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.c0;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    private void v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (V2()) {
            float f = this.r0 + this.q0 + this.c0 + this.p0 + this.o0;
            if (lf0.f(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.S != null) {
            float s0 = this.k0 + s0() + this.n0;
            float w0 = this.r0 + w0() + this.o0;
            if (lf0.f(this) == 0) {
                rectF.left = rect.left + s0;
                rectF.right = rect.right - w0;
            } else {
                rectF.left = rect.left + w0;
                rectF.right = rect.right - s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean x1(sn2 sn2Var) {
        return (sn2Var == null || sn2Var.i() == null || !sn2Var.i().isStateful()) ? false : true;
    }

    private float y0() {
        this.z0.g().getFontMetrics(this.v0);
        Paint.FontMetrics fontMetrics = this.v0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean y1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean z1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public void A2(int i) {
        z2(this.s0.getResources().getDimension(i));
    }

    protected void B1() {
        InterfaceC0075a interfaceC0075a = (InterfaceC0075a) this.Q0.get();
        if (interfaceC0075a != null) {
            interfaceC0075a.a();
        }
    }

    public void B2(float f) {
        if (this.l0 != f) {
            float s0 = s0();
            this.l0 = f;
            float s02 = s0();
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }

    public void C2(int i) {
        B2(this.s0.getResources().getDimension(i));
    }

    public void D1(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            float s0 = s0();
            if (!z && this.G0) {
                this.G0 = false;
            }
            float s02 = s0();
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }

    public void D2(int i) {
        this.T0 = i;
    }

    public void E1(int i) {
        D1(this.s0.getResources().getBoolean(i));
    }

    public void E2(ColorStateList colorStateList) {
        if (this.R != colorStateList) {
            this.R = colorStateList;
            X2();
            onStateChange(getState());
        }
    }

    public void F1(Drawable drawable) {
        if (this.g0 != drawable) {
            float s0 = s0();
            this.g0 = drawable;
            float s02 = s0();
            W2(this.g0);
            q0(this.g0);
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }

    public void F2(int i) {
        E2(a7.a(this.s0, i));
    }

    public void G1(int i) {
        F1(a7.b(this.s0, i));
    }

    void G2(boolean z) {
        this.S0 = z;
    }

    public void H1(ColorStateList colorStateList) {
        if (this.h0 != colorStateList) {
            this.h0 = colorStateList;
            if (A0()) {
                lf0.o(this.g0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void H2(og1 og1Var) {
        this.i0 = og1Var;
    }

    public void I1(int i) {
        H1(a7.a(this.s0, i));
    }

    public void I2(int i) {
        H2(og1.d(this.s0, i));
    }

    public void J1(int i) {
        K1(this.s0.getResources().getBoolean(i));
    }

    public void J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.S, charSequence)) {
            return;
        }
        this.S = charSequence;
        this.z0.m(true);
        invalidateSelf();
        B1();
    }

    public void K1(boolean z) {
        if (this.f0 != z) {
            boolean T2 = T2();
            this.f0 = z;
            boolean T22 = T2();
            if (T2 != T22) {
                if (T22) {
                    q0(this.g0);
                } else {
                    W2(this.g0);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    public void K2(sn2 sn2Var) {
        this.z0.k(sn2Var, this.s0);
    }

    public Drawable L0() {
        return this.g0;
    }

    public void L1(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            onStateChange(getState());
        }
    }

    public void L2(int i) {
        K2(new sn2(this.s0, i));
    }

    public ColorStateList M0() {
        return this.h0;
    }

    public void M1(int i) {
        L1(a7.a(this.s0, i));
    }

    public void M2(float f) {
        if (this.o0 != f) {
            this.o0 = f;
            invalidateSelf();
            B1();
        }
    }

    public ColorStateList N0() {
        return this.M;
    }

    public void N1(float f) {
        if (this.O != f) {
            this.O = f;
            setShapeAppearanceModel(E().w(f));
        }
    }

    public void N2(int i) {
        M2(this.s0.getResources().getDimension(i));
    }

    public float O0() {
        return this.U0 ? J() : this.O;
    }

    public void O1(int i) {
        N1(this.s0.getResources().getDimension(i));
    }

    public void O2(float f) {
        sn2 o1 = o1();
        if (o1 != null) {
            o1.l(f);
            this.z0.g().setTextSize(f);
            a();
        }
    }

    public float P0() {
        return this.r0;
    }

    public void P1(float f) {
        if (this.r0 != f) {
            this.r0 = f;
            invalidateSelf();
            B1();
        }
    }

    public void P2(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidateSelf();
            B1();
        }
    }

    public Drawable Q0() {
        Drawable drawable = this.U;
        if (drawable != null) {
            return lf0.q(drawable);
        }
        return null;
    }

    public void Q1(int i) {
        P1(this.s0.getResources().getDimension(i));
    }

    public void Q2(int i) {
        P2(this.s0.getResources().getDimension(i));
    }

    public float R0() {
        return this.W;
    }

    public void R1(Drawable drawable) {
        Drawable Q0 = Q0();
        if (Q0 != drawable) {
            float s0 = s0();
            this.U = drawable != null ? lf0.r(drawable).mutate() : null;
            float s02 = s0();
            W2(Q0);
            if (U2()) {
                q0(this.U);
            }
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }

    public void R2(boolean z) {
        if (this.O0 != z) {
            this.O0 = z;
            X2();
            onStateChange(getState());
        }
    }

    public ColorStateList S0() {
        return this.V;
    }

    public void S1(int i) {
        R1(a7.b(this.s0, i));
    }

    boolean S2() {
        return this.S0;
    }

    public float T0() {
        return this.N;
    }

    public void T1(float f) {
        if (this.W != f) {
            float s0 = s0();
            this.W = f;
            float s02 = s0();
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }

    public float U0() {
        return this.k0;
    }

    public void U1(int i) {
        T1(this.s0.getResources().getDimension(i));
    }

    public ColorStateList V0() {
        return this.P;
    }

    public void V1(ColorStateList colorStateList) {
        this.X = true;
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (U2()) {
                lf0.o(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float W0() {
        return this.Q;
    }

    public void W1(int i) {
        V1(a7.a(this.s0, i));
    }

    public Drawable X0() {
        Drawable drawable = this.Z;
        if (drawable != null) {
            return lf0.q(drawable);
        }
        return null;
    }

    public void X1(int i) {
        Y1(this.s0.getResources().getBoolean(i));
    }

    public CharSequence Y0() {
        return this.d0;
    }

    public void Y1(boolean z) {
        if (this.T != z) {
            boolean U2 = U2();
            this.T = z;
            boolean U22 = U2();
            if (U2 != U22) {
                if (U22) {
                    q0(this.U);
                } else {
                    W2(this.U);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    public float Z0() {
        return this.q0;
    }

    public void Z1(float f) {
        if (this.N != f) {
            this.N = f;
            invalidateSelf();
            B1();
        }
    }

    @Override // xn2.b
    public void a() {
        B1();
        invalidateSelf();
    }

    public float a1() {
        return this.c0;
    }

    public void a2(int i) {
        Z1(this.s0.getResources().getDimension(i));
    }

    public float b1() {
        return this.p0;
    }

    public void b2(float f) {
        if (this.k0 != f) {
            this.k0 = f;
            invalidateSelf();
            B1();
        }
    }

    public int[] c1() {
        return this.N0;
    }

    public void c2(int i) {
        b2(this.s0.getResources().getDimension(i));
    }

    public ColorStateList d1() {
        return this.b0;
    }

    public void d2(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            if (this.U0) {
                l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int i;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i2 = this.I0;
        if (i2 < 255) {
            canvas2 = canvas;
            i = dj.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        } else {
            canvas2 = canvas;
            i = 0;
        }
        G0(canvas2, bounds);
        D0(canvas2, bounds);
        if (this.U0) {
            super.draw(canvas2);
        }
        F0(canvas2, bounds);
        I0(canvas2, bounds);
        E0(canvas2, bounds);
        C0(canvas2, bounds);
        if (this.S0) {
            K0(canvas2, bounds);
        }
        H0(canvas2, bounds);
        J0(canvas2, bounds);
        if (this.I0 < 255) {
            canvas2.restoreToCount(i);
        }
    }

    public void e1(RectF rectF) {
        v0(getBounds(), rectF);
    }

    public void e2(int i) {
        d2(a7.a(this.s0, i));
    }

    public void f2(float f) {
        if (this.Q != f) {
            this.Q = f;
            this.t0.setStrokeWidth(f);
            if (this.U0) {
                super.m0(f);
            }
            invalidateSelf();
        }
    }

    public void g2(int i) {
        f2(this.s0.getResources().getDimension(i));
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.I0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.J0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.N;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.k0 + s0() + this.n0 + this.z0.h(n1().toString()) + this.o0 + w0() + this.r0), this.T0);
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.U0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.O);
        } else {
            outline.setRoundRect(bounds, this.O);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public TextUtils.TruncateAt h1() {
        return this.R0;
    }

    public og1 i1() {
        return this.j0;
    }

    public void i2(Drawable drawable) {
        Drawable X0 = X0();
        if (X0 != drawable) {
            float w0 = w0();
            this.Z = drawable != null ? lf0.r(drawable).mutate() : null;
            if (r52.a) {
                Y2();
            }
            float w02 = w0();
            W2(X0);
            if (V2()) {
                q0(this.Z);
            }
            invalidateSelf();
            if (w0 != w02) {
                B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (y1(this.L) || y1(this.M) || y1(this.P)) {
            return true;
        }
        return (this.O0 && y1(this.P0)) || x1(this.z0.e()) || A0() || z1(this.U) || z1(this.g0) || y1(this.L0);
    }

    public float j1() {
        return this.m0;
    }

    public void j2(CharSequence charSequence) {
        if (this.d0 != charSequence) {
            this.d0 = bd.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float k1() {
        return this.l0;
    }

    public void k2(float f) {
        if (this.q0 != f) {
            this.q0 = f;
            invalidateSelf();
            if (V2()) {
                B1();
            }
        }
    }

    public ColorStateList l1() {
        return this.R;
    }

    public void l2(int i) {
        k2(this.s0.getResources().getDimension(i));
    }

    public og1 m1() {
        return this.i0;
    }

    public void m2(int i) {
        i2(a7.b(this.s0, i));
    }

    public CharSequence n1() {
        return this.S;
    }

    public void n2(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            if (V2()) {
                B1();
            }
        }
    }

    public sn2 o1() {
        return this.z0.e();
    }

    public void o2(int i) {
        n2(this.s0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (U2()) {
            onLayoutDirectionChanged |= lf0.m(this.U, i);
        }
        if (T2()) {
            onLayoutDirectionChanged |= lf0.m(this.g0, i);
        }
        if (V2()) {
            onLayoutDirectionChanged |= lf0.m(this.Z, i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (U2()) {
            onLevelChange |= this.U.setLevel(i);
        }
        if (T2()) {
            onLevelChange |= this.g0.setLevel(i);
        }
        if (V2()) {
            onLevelChange |= this.Z.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable, xn2.b
    public boolean onStateChange(int[] iArr) {
        if (this.U0) {
            super.onStateChange(iArr);
        }
        return C1(iArr, c1());
    }

    public float p1() {
        return this.o0;
    }

    public void p2(float f) {
        if (this.p0 != f) {
            this.p0 = f;
            invalidateSelf();
            if (V2()) {
                B1();
            }
        }
    }

    public float q1() {
        return this.n0;
    }

    public void q2(int i) {
        p2(this.s0.getResources().getDimension(i));
    }

    public boolean r2(int[] iArr) {
        if (Arrays.equals(this.N0, iArr)) {
            return false;
        }
        this.N0 = iArr;
        if (V2()) {
            return C1(getState(), iArr);
        }
        return false;
    }

    float s0() {
        if (U2() || T2()) {
            return this.l0 + g1() + this.m0;
        }
        return 0.0f;
    }

    public boolean s1() {
        return this.O0;
    }

    public void s2(ColorStateList colorStateList) {
        if (this.b0 != colorStateList) {
            this.b0 = colorStateList;
            if (V2()) {
                lf0.o(this.Z, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.J0 != colorFilter) {
            this.J0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.L0 != colorStateList) {
            this.L0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.M0 != mode) {
            this.M0 = mode;
            this.K0 = xf0.o(this, this.L0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (U2()) {
            visible |= this.U.setVisible(z, z2);
        }
        if (T2()) {
            visible |= this.g0.setVisible(z, z2);
        }
        if (V2()) {
            visible |= this.Z.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(int i) {
        s2(a7.a(this.s0, i));
    }

    public boolean u1() {
        return this.e0;
    }

    public void u2(boolean z) {
        if (this.Y != z) {
            boolean V2 = V2();
            this.Y = z;
            boolean V22 = V2();
            if (V2 != V22) {
                if (V22) {
                    q0(this.Z);
                } else {
                    W2(this.Z);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public boolean v1() {
        return z1(this.Z);
    }

    public void v2(InterfaceC0075a interfaceC0075a) {
        this.Q0 = new WeakReference(interfaceC0075a);
    }

    float w0() {
        if (V2()) {
            return this.p0 + this.c0 + this.q0;
        }
        return 0.0f;
    }

    public boolean w1() {
        return this.Y;
    }

    public void w2(TextUtils.TruncateAt truncateAt) {
        this.R0 = truncateAt;
    }

    public void x2(og1 og1Var) {
        this.j0 = og1Var;
    }

    public void y2(int i) {
        x2(og1.d(this.s0, i));
    }

    Paint.Align z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.S != null) {
            float s0 = this.k0 + s0() + this.n0;
            if (lf0.f(this) == 0) {
                pointF.x = rect.left + s0;
            } else {
                pointF.x = rect.right - s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - y0();
        }
        return align;
    }

    public void z2(float f) {
        if (this.m0 != f) {
            float s0 = s0();
            this.m0 = f;
            float s02 = s0();
            invalidateSelf();
            if (s0 != s02) {
                B1();
            }
        }
    }
}
