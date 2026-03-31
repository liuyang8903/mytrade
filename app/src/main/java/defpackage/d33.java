package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import defpackage.b03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d33 extends yi1 implements b03.b {
    private static final int n0 = lb2.W;
    private static final int o0 = m92.E0;
    private CharSequence V;
    private final Context W;
    private final Paint.FontMetrics X;
    private final b03 Y;
    private final View.OnLayoutChangeListener Z;
    private final Rect a0;
    private int b0;
    private int c0;
    private int d0;
    private int e0;
    private boolean f0;
    private int g0;
    private int h0;
    private float i0;
    private float j0;
    private float k0;
    private float l0;
    private float m0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            d33.this.R0(view);
        }
    }

    private d33(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.X = new Paint.FontMetrics();
        b03 b03Var = new b03(this);
        this.Y = b03Var;
        this.Z = new a();
        this.a0 = new Rect();
        this.i0 = 1.0f;
        this.j0 = 1.0f;
        this.k0 = 0.5f;
        this.l0 = 0.5f;
        this.m0 = 1.0f;
        this.W = context;
        b03Var.g().density = context.getResources().getDisplayMetrics().density;
        b03Var.g().setTextAlign(Paint.Align.CENTER);
    }

    private float D0() {
        int i;
        if (((this.a0.right - getBounds().right) - this.h0) - this.e0 < 0) {
            i = ((this.a0.right - getBounds().right) - this.h0) - this.e0;
        } else {
            if (((this.a0.left - getBounds().left) - this.h0) + this.e0 <= 0) {
                return 0.0f;
            }
            i = ((this.a0.left - getBounds().left) - this.h0) + this.e0;
        }
        return i;
    }

    private float E0() {
        this.Y.g().getFontMetrics(this.X);
        Paint.FontMetrics fontMetrics = this.X;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float F0(Rect rect) {
        return rect.centerY() - E0();
    }

    public static d33 G0(Context context, AttributeSet attributeSet, int i, int i2) {
        d33 d33Var = new d33(context, attributeSet, i, i2);
        d33Var.L0(attributeSet, i, i2);
        return d33Var;
    }

    private lj0 H0() {
        float f = -D0();
        float width = (float) ((getBounds().width() - (this.g0 * Math.sqrt(2.0d))) / 2.0d);
        return new ay1(new rh1(this.g0), Math.min(Math.max(f, -width), width));
    }

    private void J0(Canvas canvas) {
        if (this.V == null) {
            return;
        }
        int F0 = (int) F0(getBounds());
        if (this.Y.e() != null) {
            this.Y.g().drawableState = getState();
            this.Y.n(this.W);
            this.Y.g().setAlpha((int) (this.m0 * 255.0f));
        }
        CharSequence charSequence = this.V;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), F0, this.Y.g());
    }

    private float K0() {
        CharSequence charSequence = this.V;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.Y.h(charSequence.toString());
    }

    private void L0(AttributeSet attributeSet, int i, int i2) {
        TypedArray i3 = z03.i(this.W, attributeSet, tb2.cd, i, i2, new int[0]);
        this.g0 = this.W.getResources().getDimensionPixelSize(y92.i1);
        boolean z = i3.getBoolean(tb2.ld, true);
        this.f0 = z;
        if (z) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        } else {
            this.g0 = 0;
        }
        P0(i3.getText(tb2.jd));
        wz2 h = xi1.h(this.W, i3, tb2.dd);
        if (h != null) {
            int i4 = tb2.ed;
            if (i3.hasValue(i4)) {
                h.n(xi1.a(this.W, i3, i4));
            }
        }
        Q0(h);
        i0(ColorStateList.valueOf(i3.getColor(tb2.kd, pi1.i(z20.k(pi1.c(this.W, R.attr.colorBackground, d33.class.getCanonicalName()), 229), z20.k(pi1.c(this.W, m92.l, d33.class.getCanonicalName()), 153)))));
        u0(ColorStateList.valueOf(pi1.c(this.W, m92.p, d33.class.getCanonicalName())));
        this.b0 = i3.getDimensionPixelSize(tb2.fd, 0);
        this.c0 = i3.getDimensionPixelSize(tb2.hd, 0);
        this.d0 = i3.getDimensionPixelSize(tb2.id, 0);
        this.e0 = i3.getDimensionPixelSize(tb2.gd, 0);
        i3.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.h0 = iArr[0];
        view.getWindowVisibleDisplayFrame(this.a0);
    }

    public void I0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.Z);
    }

    public void M0(float f, float f2) {
        this.k0 = f;
        this.l0 = f2;
        invalidateSelf();
    }

    public void N0(View view) {
        if (view == null) {
            return;
        }
        R0(view);
        view.addOnLayoutChangeListener(this.Z);
    }

    public void O0(float f) {
        this.i0 = f;
        this.j0 = f;
        this.m0 = q5.b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void P0(CharSequence charSequence) {
        if (TextUtils.equals(this.V, charSequence)) {
            return;
        }
        this.V = charSequence;
        this.Y.m(true);
        invalidateSelf();
    }

    public void Q0(wz2 wz2Var) {
        this.Y.k(wz2Var, this.W);
    }

    @Override // b03.b
    public void a() {
        invalidateSelf();
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float D0 = D0();
        float f = (float) (-((this.g0 * Math.sqrt(2.0d)) - this.g0));
        canvas.scale(this.i0, this.j0, getBounds().left + (getBounds().width() * this.k0), getBounds().top + (getBounds().height() * this.l0));
        canvas.translate(D0, f);
        super.draw(canvas);
        J0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.Y.g().getTextSize(), this.d0);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.b0 * 2) + K0(), this.c0);
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f0) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        }
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable, b03.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
