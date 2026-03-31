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
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.a7;
import defpackage.ai0;
import defpackage.b03;
import defpackage.jd;
import defpackage.lf2;
import defpackage.pi1;
import defpackage.pm1;
import defpackage.rh0;
import defpackage.tb2;
import defpackage.uj;
import defpackage.vc3;
import defpackage.wz2;
import defpackage.xi1;
import defpackage.yi1;
import defpackage.z03;
import defpackage.z20;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a extends yi1 implements Drawable.Callback, b03.b {
    private static final int[] f1 = {R.attr.state_enabled};
    private static final ShapeDrawable g1 = new ShapeDrawable(new OvalShape());
    private float A0;
    private float B0;
    private final Context C0;
    private final Paint D0;
    private final Paint E0;
    private final Paint.FontMetrics F0;
    private final RectF G0;
    private final PointF H0;
    private final Path I0;
    private final b03 J0;
    private int K0;
    private int L0;
    private int M0;
    private int N0;
    private int O0;
    private int P0;
    private boolean Q0;
    private int R0;
    private int S0;
    private ColorFilter T0;
    private PorterDuffColorFilter U0;
    private ColorStateList V;
    private ColorStateList V0;
    private ColorStateList W;
    private PorterDuff.Mode W0;
    private float X;
    private int[] X0;
    private float Y;
    private boolean Y0;
    private ColorStateList Z;
    private ColorStateList Z0;
    private float a0;
    private WeakReference a1;
    private ColorStateList b0;
    private TextUtils.TruncateAt b1;
    private CharSequence c0;
    private boolean c1;
    private boolean d0;
    private int d1;
    private Drawable e0;
    private boolean e1;
    private ColorStateList f0;
    private float g0;
    private boolean h0;
    private boolean i0;
    private Drawable j0;
    private Drawable k0;
    private ColorStateList l0;
    private float m0;
    private CharSequence n0;
    private boolean o0;
    private boolean p0;
    private Drawable q0;
    private ColorStateList r0;
    private pm1 s0;
    private pm1 t0;
    private float u0;
    private float v0;
    private float w0;
    private float x0;
    private float y0;
    private float z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0069a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Y = -1.0f;
        this.D0 = new Paint(1);
        this.F0 = new Paint.FontMetrics();
        this.G0 = new RectF();
        this.H0 = new PointF();
        this.I0 = new Path();
        this.S0 = 255;
        this.W0 = PorterDuff.Mode.SRC_IN;
        this.a1 = new WeakReference(null);
        W(context);
        this.C0 = context;
        b03 b03Var = new b03(this);
        this.J0 = b03Var;
        this.c0 = "";
        b03Var.g().density = context.getResources().getDisplayMetrics().density;
        this.E0 = null;
        int[] iArr = f1;
        setState(iArr);
        E2(iArr);
        this.c1 = true;
        g1.setTint(-1);
    }

    private void C0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        rh0.m(drawable, rh0.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.j0) {
            if (drawable.isStateful()) {
                drawable.setState(o1());
            }
            drawable.setTintList(this.l0);
            return;
        }
        Drawable drawable2 = this.e0;
        if (drawable == drawable2 && this.h0) {
            drawable2.setTintList(this.f0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void D0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (h3() || g3()) {
            float f = this.u0 + this.v0;
            float s1 = s1();
            if (rh0.f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + s1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - s1;
            }
            float r1 = r1();
            float exactCenterY = rect.exactCenterY() - (r1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + r1;
        }
    }

    private ColorFilter D1() {
        ColorFilter colorFilter = this.T0;
        return colorFilter != null ? colorFilter : this.U0;
    }

    private void F0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (i3()) {
            float f = this.B0 + this.A0 + this.m0 + this.z0 + this.y0;
            if (rh0.f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private static boolean F1(int[] iArr, int i) {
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

    private void G0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.B0 + this.A0;
            if (rh0.f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.m0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.m0;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.m0;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    private void H0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.B0 + this.A0 + this.m0 + this.z0 + this.y0;
            if (rh0.f(this) == 0) {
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

    private void J0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.c0 != null) {
            float E0 = this.u0 + E0() + this.x0;
            float I0 = this.B0 + I0() + this.y0;
            if (rh0.f(this) == 0) {
                rectF.left = rect.left + E0;
                rectF.right = rect.right - I0;
            } else {
                rectF.left = rect.left + I0;
                rectF.right = rect.right - E0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean J1(wz2 wz2Var) {
        return (wz2Var == null || wz2Var.j() == null || !wz2Var.j().isStateful()) ? false : true;
    }

    private float K0() {
        this.J0.g().getFontMetrics(this.F0);
        Paint.FontMetrics fontMetrics = this.F0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean K1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean L1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private boolean M0() {
        return this.p0 && this.q0 != null && this.o0;
    }

    private void M1(AttributeSet attributeSet, int i, int i2) {
        TypedArray i3 = z03.i(this.C0, attributeSet, tb2.e1, i, i2, new int[0]);
        this.e1 = i3.hasValue(tb2.P1);
        u2(xi1.a(this.C0, i3, tb2.C1));
        Y1(xi1.a(this.C0, i3, tb2.p1));
        m2(i3.getDimension(tb2.x1, 0.0f));
        int i4 = tb2.q1;
        if (i3.hasValue(i4)) {
            a2(i3.getDimension(i4, 0.0f));
        }
        q2(xi1.a(this.C0, i3, tb2.A1));
        s2(i3.getDimension(tb2.B1, 0.0f));
        R2(xi1.a(this.C0, i3, tb2.O1));
        W2(i3.getText(tb2.j1));
        wz2 h = xi1.h(this.C0, i3, tb2.f1);
        h.o(i3.getDimension(tb2.g1, h.k()));
        X2(h);
        int i5 = i3.getInt(tb2.h1, 0);
        if (i5 == 1) {
            J2(TextUtils.TruncateAt.START);
        } else if (i5 == 2) {
            J2(TextUtils.TruncateAt.MIDDLE);
        } else if (i5 == 3) {
            J2(TextUtils.TruncateAt.END);
        }
        l2(i3.getBoolean(tb2.w1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            l2(i3.getBoolean(tb2.t1, false));
        }
        e2(xi1.e(this.C0, i3, tb2.s1));
        int i6 = tb2.v1;
        if (i3.hasValue(i6)) {
            i2(xi1.a(this.C0, i3, i6));
        }
        g2(i3.getDimension(tb2.u1, -1.0f));
        H2(i3.getBoolean(tb2.J1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            H2(i3.getBoolean(tb2.E1, false));
        }
        v2(xi1.e(this.C0, i3, tb2.D1));
        F2(xi1.a(this.C0, i3, tb2.I1));
        A2(i3.getDimension(tb2.G1, 0.0f));
        Q1(i3.getBoolean(tb2.k1, false));
        X1(i3.getBoolean(tb2.o1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            X1(i3.getBoolean(tb2.m1, false));
        }
        S1(xi1.e(this.C0, i3, tb2.l1));
        int i7 = tb2.n1;
        if (i3.hasValue(i7)) {
            U1(xi1.a(this.C0, i3, i7));
        }
        U2(pm1.c(this.C0, i3, tb2.Q1));
        K2(pm1.c(this.C0, i3, tb2.L1));
        o2(i3.getDimension(tb2.z1, 0.0f));
        O2(i3.getDimension(tb2.N1, 0.0f));
        M2(i3.getDimension(tb2.M1, 0.0f));
        c3(i3.getDimension(tb2.S1, 0.0f));
        Z2(i3.getDimension(tb2.R1, 0.0f));
        C2(i3.getDimension(tb2.H1, 0.0f));
        x2(i3.getDimension(tb2.F1, 0.0f));
        c2(i3.getDimension(tb2.r1, 0.0f));
        Q2(i3.getDimensionPixelSize(tb2.i1, Integer.MAX_VALUE));
        i3.recycle();
    }

    public static a N0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.M1(attributeSet, i, i2);
        return aVar;
    }

    private void O0(Canvas canvas, Rect rect) {
        if (g3()) {
            D0(rect, this.G0);
            RectF rectF = this.G0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.q0.setBounds(0, 0, (int) this.G0.width(), (int) this.G0.height());
            this.q0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private boolean O1(int[] iArr, int[] iArr2) {
        boolean z;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.V;
        int q = q(colorStateList != null ? colorStateList.getColorForState(iArr, this.K0) : 0);
        boolean z2 = true;
        if (this.K0 != q) {
            this.K0 = q;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.W;
        int q2 = q(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.L0) : 0);
        if (this.L0 != q2) {
            this.L0 = q2;
            onStateChange = true;
        }
        int i = pi1.i(q, q2);
        if ((this.M0 != i) | (D() == null)) {
            this.M0 = i;
            i0(ColorStateList.valueOf(i));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.Z;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.N0) : 0;
        if (this.N0 != colorForState) {
            this.N0 = colorForState;
            onStateChange = true;
        }
        int colorForState2 = (this.Z0 == null || !lf2.e(iArr)) ? 0 : this.Z0.getColorForState(iArr, this.O0);
        if (this.O0 != colorForState2) {
            this.O0 = colorForState2;
            if (this.Y0) {
                onStateChange = true;
            }
        }
        int colorForState3 = (this.J0.e() == null || this.J0.e().j() == null) ? 0 : this.J0.e().j().getColorForState(iArr, this.P0);
        if (this.P0 != colorForState3) {
            this.P0 = colorForState3;
            onStateChange = true;
        }
        boolean z3 = F1(getState(), R.attr.state_checked) && this.o0;
        if (this.Q0 == z3 || this.q0 == null) {
            z = false;
        } else {
            float E0 = E0();
            this.Q0 = z3;
            if (E0 != E0()) {
                onStateChange = true;
                z = true;
            } else {
                z = false;
                onStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.V0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.R0) : 0;
        if (this.R0 != colorForState4) {
            this.R0 = colorForState4;
            this.U0 = ai0.o(this, this.V0, this.W0);
        } else {
            z2 = onStateChange;
        }
        if (L1(this.e0)) {
            z2 |= this.e0.setState(iArr);
        }
        if (L1(this.q0)) {
            z2 |= this.q0.setState(iArr);
        }
        if (L1(this.j0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z2 |= this.j0.setState(iArr3);
        }
        if (L1(this.k0)) {
            z2 |= this.k0.setState(iArr2);
        }
        if (z2) {
            invalidateSelf();
        }
        if (z) {
            N1();
        }
        return z2;
    }

    private void P0(Canvas canvas, Rect rect) {
        if (this.e1) {
            return;
        }
        this.D0.setColor(this.L0);
        this.D0.setStyle(Paint.Style.FILL);
        this.D0.setColorFilter(D1());
        this.G0.set(rect);
        canvas.drawRoundRect(this.G0, a1(), a1(), this.D0);
    }

    private void Q0(Canvas canvas, Rect rect) {
        if (h3()) {
            D0(rect, this.G0);
            RectF rectF = this.G0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.e0.setBounds(0, 0, (int) this.G0.width(), (int) this.G0.height());
            this.e0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void R0(Canvas canvas, Rect rect) {
        if (this.a0 <= 0.0f || this.e1) {
            return;
        }
        this.D0.setColor(this.N0);
        this.D0.setStyle(Paint.Style.STROKE);
        if (!this.e1) {
            this.D0.setColorFilter(D1());
        }
        RectF rectF = this.G0;
        float f = rect.left;
        float f2 = this.a0;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.Y - (this.a0 / 2.0f);
        canvas.drawRoundRect(this.G0, f3, f3, this.D0);
    }

    private void S0(Canvas canvas, Rect rect) {
        if (this.e1) {
            return;
        }
        this.D0.setColor(this.K0);
        this.D0.setStyle(Paint.Style.FILL);
        this.G0.set(rect);
        canvas.drawRoundRect(this.G0, a1(), a1(), this.D0);
    }

    private void T0(Canvas canvas, Rect rect) {
        if (i3()) {
            G0(rect, this.G0);
            RectF rectF = this.G0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.j0.setBounds(0, 0, (int) this.G0.width(), (int) this.G0.height());
            this.k0.setBounds(this.j0.getBounds());
            this.k0.jumpToCurrentState();
            this.k0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void U0(Canvas canvas, Rect rect) {
        this.D0.setColor(this.O0);
        this.D0.setStyle(Paint.Style.FILL);
        this.G0.set(rect);
        if (!this.e1) {
            canvas.drawRoundRect(this.G0, a1(), a1(), this.D0);
        } else {
            l(new RectF(rect), this.I0);
            super.v(canvas, this.D0, this.I0, z());
        }
    }

    private void V0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.E0;
        if (paint != null) {
            paint.setColor(z20.k(-16777216, 127));
            canvas.drawRect(rect, this.E0);
            if (h3() || g3()) {
                D0(rect, this.G0);
                canvas.drawRect(this.G0, this.E0);
            }
            if (this.c0 != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.E0);
            } else {
                canvas2 = canvas;
            }
            if (i3()) {
                G0(rect, this.G0);
                canvas2.drawRect(this.G0, this.E0);
            }
            this.E0.setColor(z20.k(-65536, 127));
            F0(rect, this.G0);
            canvas2.drawRect(this.G0, this.E0);
            this.E0.setColor(z20.k(-16711936, 127));
            H0(rect, this.G0);
            canvas2.drawRect(this.G0, this.E0);
        }
    }

    private void W0(Canvas canvas, Rect rect) {
        if (this.c0 != null) {
            Paint.Align L0 = L0(rect, this.H0);
            J0(rect, this.G0);
            if (this.J0.e() != null) {
                this.J0.g().drawableState = getState();
                this.J0.n(this.C0);
            }
            this.J0.g().setTextAlign(L0);
            int i = 0;
            boolean z = Math.round(this.J0.h(z1().toString())) > Math.round(this.G0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.G0);
            }
            CharSequence charSequence = this.c0;
            if (z && this.b1 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.J0.g(), this.G0.width(), this.b1);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.H0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.J0.g());
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    private boolean g3() {
        return this.p0 && this.q0 != null && this.Q0;
    }

    private boolean h3() {
        return this.d0 && this.e0 != null;
    }

    private boolean i3() {
        return this.i0 && this.j0 != null;
    }

    private void j3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void k3() {
        this.Z0 = this.Y0 ? lf2.d(this.b0) : null;
    }

    private void l3() {
        this.k0 = new RippleDrawable(lf2.d(x1()), this.j0, g1);
    }

    private float r1() {
        Drawable drawable = this.Q0 ? this.q0 : this.e0;
        float f = this.g0;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(vc3.g(this.C0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    private float s1() {
        Drawable drawable = this.Q0 ? this.q0 : this.e0;
        float f = this.g0;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    private void u2(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            onStateChange(getState());
        }
    }

    public wz2 A1() {
        return this.J0.e();
    }

    public void A2(float f) {
        if (this.m0 != f) {
            this.m0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public float B1() {
        return this.y0;
    }

    public void B2(int i) {
        A2(this.C0.getResources().getDimension(i));
    }

    public float C1() {
        return this.x0;
    }

    public void C2(float f) {
        if (this.z0 != f) {
            this.z0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public void D2(int i) {
        C2(this.C0.getResources().getDimension(i));
    }

    float E0() {
        if (h3() || g3()) {
            return this.v0 + s1() + this.w0;
        }
        return 0.0f;
    }

    public boolean E1() {
        return this.Y0;
    }

    public boolean E2(int[] iArr) {
        if (Arrays.equals(this.X0, iArr)) {
            return false;
        }
        this.X0 = iArr;
        if (i3()) {
            return O1(getState(), iArr);
        }
        return false;
    }

    public void F2(ColorStateList colorStateList) {
        if (this.l0 != colorStateList) {
            this.l0 = colorStateList;
            if (i3()) {
                this.j0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean G1() {
        return this.o0;
    }

    public void G2(int i) {
        F2(a7.a(this.C0, i));
    }

    public boolean H1() {
        return L1(this.j0);
    }

    public void H2(boolean z) {
        if (this.i0 != z) {
            boolean i3 = i3();
            this.i0 = z;
            boolean i32 = i3();
            if (i3 != i32) {
                if (i32) {
                    C0(this.j0);
                } else {
                    j3(this.j0);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    float I0() {
        if (i3()) {
            return this.z0 + this.m0 + this.A0;
        }
        return 0.0f;
    }

    public boolean I1() {
        return this.i0;
    }

    public void I2(InterfaceC0069a interfaceC0069a) {
        this.a1 = new WeakReference(interfaceC0069a);
    }

    public void J2(TextUtils.TruncateAt truncateAt) {
        this.b1 = truncateAt;
    }

    public void K2(pm1 pm1Var) {
        this.t0 = pm1Var;
    }

    Paint.Align L0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.c0 != null) {
            float E0 = this.u0 + E0() + this.x0;
            if (rh0.f(this) == 0) {
                pointF.x = rect.left + E0;
            } else {
                pointF.x = rect.right - E0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - K0();
        }
        return align;
    }

    public void L2(int i) {
        K2(pm1.d(this.C0, i));
    }

    public void M2(float f) {
        if (this.w0 != f) {
            float E0 = E0();
            this.w0 = f;
            float E02 = E0();
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    protected void N1() {
        InterfaceC0069a interfaceC0069a = (InterfaceC0069a) this.a1.get();
        if (interfaceC0069a != null) {
            interfaceC0069a.a();
        }
    }

    public void N2(int i) {
        M2(this.C0.getResources().getDimension(i));
    }

    public void O2(float f) {
        if (this.v0 != f) {
            float E0 = E0();
            this.v0 = f;
            float E02 = E0();
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    boolean P1(boolean z) {
        if (this.j0 != null) {
            return E2(z ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : f1);
        }
        return false;
    }

    public void P2(int i) {
        O2(this.C0.getResources().getDimension(i));
    }

    public void Q1(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            float E0 = E0();
            if (!z && this.Q0) {
                this.Q0 = false;
            }
            float E02 = E0();
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    public void Q2(int i) {
        this.d1 = i;
    }

    public void R1(int i) {
        Q1(this.C0.getResources().getBoolean(i));
    }

    public void R2(ColorStateList colorStateList) {
        if (this.b0 != colorStateList) {
            this.b0 = colorStateList;
            k3();
            onStateChange(getState());
        }
    }

    public void S1(Drawable drawable) {
        if (this.q0 != drawable) {
            float E0 = E0();
            this.q0 = drawable;
            float E02 = E0();
            j3(this.q0);
            C0(this.q0);
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    public void S2(int i) {
        R2(a7.a(this.C0, i));
    }

    public void T1(int i) {
        S1(a7.b(this.C0, i));
    }

    void T2(boolean z) {
        this.c1 = z;
    }

    public void U1(ColorStateList colorStateList) {
        if (this.r0 != colorStateList) {
            this.r0 = colorStateList;
            if (M0()) {
                this.q0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U2(pm1 pm1Var) {
        this.s0 = pm1Var;
    }

    public void V1(int i) {
        U1(a7.a(this.C0, i));
    }

    public void V2(int i) {
        U2(pm1.d(this.C0, i));
    }

    public void W1(int i) {
        X1(this.C0.getResources().getBoolean(i));
    }

    public void W2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.c0, charSequence)) {
            return;
        }
        this.c0 = charSequence;
        this.J0.m(true);
        invalidateSelf();
        N1();
    }

    public Drawable X0() {
        return this.q0;
    }

    public void X1(boolean z) {
        if (this.p0 != z) {
            boolean g3 = g3();
            this.p0 = z;
            boolean g32 = g3();
            if (g3 != g32) {
                if (g32) {
                    C0(this.q0);
                } else {
                    j3(this.q0);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public void X2(wz2 wz2Var) {
        this.J0.k(wz2Var, this.C0);
    }

    public ColorStateList Y0() {
        return this.r0;
    }

    public void Y1(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            onStateChange(getState());
        }
    }

    public void Y2(int i) {
        X2(new wz2(this.C0, i));
    }

    public ColorStateList Z0() {
        return this.W;
    }

    public void Z1(int i) {
        Y1(a7.a(this.C0, i));
    }

    public void Z2(float f) {
        if (this.y0 != f) {
            this.y0 = f;
            invalidateSelf();
            N1();
        }
    }

    @Override // b03.b
    public void a() {
        N1();
        invalidateSelf();
    }

    public float a1() {
        return this.e1 ? P() : this.Y;
    }

    public void a2(float f) {
        if (this.Y != f) {
            this.Y = f;
            setShapeAppearanceModel(K().x(f));
        }
    }

    public void a3(int i) {
        Z2(this.C0.getResources().getDimension(i));
    }

    public float b1() {
        return this.B0;
    }

    public void b2(int i) {
        a2(this.C0.getResources().getDimension(i));
    }

    public void b3(float f) {
        wz2 A1 = A1();
        if (A1 != null) {
            A1.o(f);
            this.J0.g().setTextSize(f);
            a();
        }
    }

    public Drawable c1() {
        Drawable drawable = this.e0;
        if (drawable != null) {
            return rh0.q(drawable);
        }
        return null;
    }

    public void c2(float f) {
        if (this.B0 != f) {
            this.B0 = f;
            invalidateSelf();
            N1();
        }
    }

    public void c3(float f) {
        if (this.x0 != f) {
            this.x0 = f;
            invalidateSelf();
            N1();
        }
    }

    public float d1() {
        return this.g0;
    }

    public void d2(int i) {
        c2(this.C0.getResources().getDimension(i));
    }

    public void d3(int i) {
        c3(this.C0.getResources().getDimension(i));
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int i;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i2 = this.S0;
        if (i2 < 255) {
            canvas2 = canvas;
            i = uj.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        } else {
            canvas2 = canvas;
            i = 0;
        }
        S0(canvas2, bounds);
        P0(canvas2, bounds);
        if (this.e1) {
            super.draw(canvas2);
        }
        R0(canvas2, bounds);
        U0(canvas2, bounds);
        Q0(canvas2, bounds);
        O0(canvas2, bounds);
        if (this.c1) {
            W0(canvas2, bounds);
        }
        T0(canvas2, bounds);
        V0(canvas2, bounds);
        if (this.S0 < 255) {
            canvas2.restoreToCount(i);
        }
    }

    public ColorStateList e1() {
        return this.f0;
    }

    public void e2(Drawable drawable) {
        Drawable c1 = c1();
        if (c1 != drawable) {
            float E0 = E0();
            this.e0 = drawable != null ? rh0.r(drawable).mutate() : null;
            float E02 = E0();
            j3(c1);
            if (h3()) {
                C0(this.e0);
            }
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    public void e3(boolean z) {
        if (this.Y0 != z) {
            this.Y0 = z;
            k3();
            onStateChange(getState());
        }
    }

    public float f1() {
        return this.X;
    }

    public void f2(int i) {
        e2(a7.b(this.C0, i));
    }

    boolean f3() {
        return this.c1;
    }

    public float g1() {
        return this.u0;
    }

    public void g2(float f) {
        if (this.g0 != f) {
            float E0 = E0();
            this.g0 = f;
            float E02 = E0();
            invalidateSelf();
            if (E0 != E02) {
                N1();
            }
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.S0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.T0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.X;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.u0 + E0() + this.x0 + this.J0.h(z1().toString()) + this.y0 + I0() + this.B0), this.d1);
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.e1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.Y);
        } else {
            outline.setRoundRect(bounds, this.Y);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public ColorStateList h1() {
        return this.Z;
    }

    public void h2(int i) {
        g2(this.C0.getResources().getDimension(i));
    }

    public float i1() {
        return this.a0;
    }

    public void i2(ColorStateList colorStateList) {
        this.h0 = true;
        if (this.f0 != colorStateList) {
            this.f0 = colorStateList;
            if (h3()) {
                this.e0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (K1(this.V) || K1(this.W) || K1(this.Z)) {
            return true;
        }
        return (this.Y0 && K1(this.Z0)) || J1(this.J0.e()) || M0() || L1(this.e0) || L1(this.q0) || K1(this.V0);
    }

    public Drawable j1() {
        Drawable drawable = this.j0;
        if (drawable != null) {
            return rh0.q(drawable);
        }
        return null;
    }

    public void j2(int i) {
        i2(a7.a(this.C0, i));
    }

    public CharSequence k1() {
        return this.n0;
    }

    public void k2(int i) {
        l2(this.C0.getResources().getBoolean(i));
    }

    public float l1() {
        return this.A0;
    }

    public void l2(boolean z) {
        if (this.d0 != z) {
            boolean h3 = h3();
            this.d0 = z;
            boolean h32 = h3();
            if (h3 != h32) {
                if (h32) {
                    C0(this.e0);
                } else {
                    j3(this.e0);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public float m1() {
        return this.m0;
    }

    public void m2(float f) {
        if (this.X != f) {
            this.X = f;
            invalidateSelf();
            N1();
        }
    }

    public float n1() {
        return this.z0;
    }

    public void n2(int i) {
        m2(this.C0.getResources().getDimension(i));
    }

    public int[] o1() {
        return this.X0;
    }

    public void o2(float f) {
        if (this.u0 != f) {
            this.u0 = f;
            invalidateSelf();
            N1();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (h3()) {
            onLayoutDirectionChanged |= rh0.m(this.e0, i);
        }
        if (g3()) {
            onLayoutDirectionChanged |= rh0.m(this.q0, i);
        }
        if (i3()) {
            onLayoutDirectionChanged |= rh0.m(this.j0, i);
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
        if (h3()) {
            onLevelChange |= this.e0.setLevel(i);
        }
        if (g3()) {
            onLevelChange |= this.q0.setLevel(i);
        }
        if (i3()) {
            onLevelChange |= this.j0.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable, b03.b
    public boolean onStateChange(int[] iArr) {
        if (this.e1) {
            super.onStateChange(iArr);
        }
        return O1(iArr, o1());
    }

    public ColorStateList p1() {
        return this.l0;
    }

    public void p2(int i) {
        o2(this.C0.getResources().getDimension(i));
    }

    public void q1(RectF rectF) {
        H0(getBounds(), rectF);
    }

    public void q2(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (this.e1) {
                u0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void r2(int i) {
        q2(a7.a(this.C0, i));
    }

    public void s2(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            this.D0.setStrokeWidth(f);
            if (this.e1) {
                super.v0(f);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.S0 != i) {
            this.S0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.T0 != colorFilter) {
            this.T0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.V0 != colorStateList) {
            this.V0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.W0 != mode) {
            this.W0 = mode;
            this.U0 = ai0.o(this, this.V0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (h3()) {
            visible |= this.e0.setVisible(z, z2);
        }
        if (g3()) {
            visible |= this.q0.setVisible(z, z2);
        }
        if (i3()) {
            visible |= this.j0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public TextUtils.TruncateAt t1() {
        return this.b1;
    }

    public void t2(int i) {
        s2(this.C0.getResources().getDimension(i));
    }

    public pm1 u1() {
        return this.t0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v1() {
        return this.w0;
    }

    public void v2(Drawable drawable) {
        Drawable j1 = j1();
        if (j1 != drawable) {
            float I0 = I0();
            this.j0 = drawable != null ? rh0.r(drawable).mutate() : null;
            l3();
            float I02 = I0();
            j3(j1);
            if (i3()) {
                C0(this.j0);
            }
            invalidateSelf();
            if (I0 != I02) {
                N1();
            }
        }
    }

    public float w1() {
        return this.v0;
    }

    public void w2(CharSequence charSequence) {
        if (this.n0 != charSequence) {
            this.n0 = jd.c().h(charSequence);
            invalidateSelf();
        }
    }

    public ColorStateList x1() {
        return this.b0;
    }

    public void x2(float f) {
        if (this.A0 != f) {
            this.A0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public pm1 y1() {
        return this.s0;
    }

    public void y2(int i) {
        x2(this.C0.getResources().getDimension(i));
    }

    public CharSequence z1() {
        return this.c0;
    }

    public void z2(int i) {
        v2(a7.b(this.C0, i));
    }
}
