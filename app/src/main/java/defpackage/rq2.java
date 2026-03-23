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
import defpackage.xn2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class rq2 extends nd1 implements xn2.b {
    private static final int d0 = b22.T;
    private static final int e0 = c02.G0;
    private CharSequence L;
    private final Context M;
    private final Paint.FontMetrics N;
    private final xn2 O;
    private final View.OnLayoutChangeListener P;
    private final Rect Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private int W;
    private int X;
    private float Y;
    private float Z;
    private final float a0;
    private float b0;
    private float c0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            rq2.this.E0(view);
        }
    }

    private rq2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.N = new Paint.FontMetrics();
        xn2 xn2Var = new xn2(this);
        this.O = xn2Var;
        this.P = new a();
        this.Q = new Rect();
        this.Y = 1.0f;
        this.Z = 1.0f;
        this.a0 = 0.5f;
        this.b0 = 0.5f;
        this.c0 = 1.0f;
        this.M = context;
        xn2Var.g().density = context.getResources().getDisplayMetrics().density;
        xn2Var.g().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.X = iArr[0];
        view.getWindowVisibleDisplayFrame(this.Q);
    }

    private float r0() {
        int i;
        if (((this.Q.right - getBounds().right) - this.X) - this.U < 0) {
            i = ((this.Q.right - getBounds().right) - this.X) - this.U;
        } else {
            if (((this.Q.left - getBounds().left) - this.X) + this.U <= 0) {
                return 0.0f;
            }
            i = ((this.Q.left - getBounds().left) - this.X) + this.U;
        }
        return i;
    }

    private float s0() {
        this.O.g().getFontMetrics(this.N);
        Paint.FontMetrics fontMetrics = this.N;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float t0(Rect rect) {
        return rect.centerY() - s0();
    }

    public static rq2 u0(Context context, AttributeSet attributeSet, int i, int i2) {
        rq2 rq2Var = new rq2(context, attributeSet, i, i2);
        rq2Var.z0(attributeSet, i, i2);
        return rq2Var;
    }

    private yg0 v0() {
        float f = -r0();
        float width = ((float) (getBounds().width() - (this.W * Math.sqrt(2.0d)))) / 2.0f;
        return new zp1(new kc1(this.W), Math.min(Math.max(f, -width), width));
    }

    private void x0(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int t0 = (int) t0(getBounds());
        if (this.O.e() != null) {
            this.O.g().drawableState = getState();
            this.O.n(this.M);
            this.O.g().setAlpha((int) (this.c0 * 255.0f));
        }
        CharSequence charSequence = this.L;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), t0, this.O.g());
    }

    private float y0() {
        CharSequence charSequence = this.L;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.O.h(charSequence.toString());
    }

    private void z0(AttributeSet attributeSet, int i, int i2) {
        TypedArray i3 = xo2.i(this.M, attributeSet, j22.Tc, i, i2, new int[0]);
        this.W = this.M.getResources().getDimensionPixelSize(o02.a1);
        boolean z = i3.getBoolean(j22.cd, true);
        this.V = z;
        if (z) {
            setShapeAppearanceModel(E().v().s(v0()).m());
        } else {
            this.W = 0;
        }
        C0(i3.getText(j22.ad));
        sn2 h = md1.h(this.M, i3, j22.Uc);
        if (h != null) {
            int i4 = j22.Vc;
            if (i3.hasValue(i4)) {
                h.k(md1.a(this.M, i3, i4));
            }
        }
        D0(h);
        b0(ColorStateList.valueOf(i3.getColor(j22.bd, gd1.j(z10.k(gd1.c(this.M, R.attr.colorBackground, rq2.class.getCanonicalName()), 229), z10.k(gd1.c(this.M, c02.r, rq2.class.getCanonicalName()), 153)))));
        l0(ColorStateList.valueOf(gd1.c(this.M, c02.w, rq2.class.getCanonicalName())));
        this.R = i3.getDimensionPixelSize(j22.Wc, 0);
        this.S = i3.getDimensionPixelSize(j22.Yc, 0);
        this.T = i3.getDimensionPixelSize(j22.Zc, 0);
        this.U = i3.getDimensionPixelSize(j22.Xc, 0);
        i3.recycle();
    }

    public void A0(View view) {
        if (view == null) {
            return;
        }
        E0(view);
        view.addOnLayoutChangeListener(this.P);
    }

    public void B0(float f) {
        this.b0 = 1.2f;
        this.Y = f;
        this.Z = f;
        this.c0 = p5.b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void C0(CharSequence charSequence) {
        if (TextUtils.equals(this.L, charSequence)) {
            return;
        }
        this.L = charSequence;
        this.O.m(true);
        invalidateSelf();
    }

    public void D0(sn2 sn2Var) {
        this.O.k(sn2Var, this.M);
    }

    @Override // xn2.b
    public void a() {
        invalidateSelf();
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float r0 = r0();
        float f = (float) (-((this.W * Math.sqrt(2.0d)) - this.W));
        canvas.scale(this.Y, this.Z, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.b0));
        canvas.translate(r0, f);
        super.draw(canvas);
        x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.O.g().getTextSize(), this.T);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.R * 2) + y0(), this.S);
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.V) {
            setShapeAppearanceModel(E().v().s(v0()).m());
        }
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable, xn2.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.P);
    }
}
