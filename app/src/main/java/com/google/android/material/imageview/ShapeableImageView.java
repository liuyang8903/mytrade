package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.a7;
import defpackage.jp2;
import defpackage.kp2;
import defpackage.lb2;
import defpackage.mp2;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements mp2 {
    private static final int H = lb2.S;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private final kp2 p;
    private final RectF q;
    private final RectF r;
    private final Paint s;
    private final Paint t;
    private final Path u;
    private ColorStateList v;
    private yi1 w;
    private jp2 x;
    private float y;
    private Path z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        private final Rect a = new Rect();

        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.x == null) {
                return;
            }
            if (ShapeableImageView.this.w == null) {
                ShapeableImageView.this.w = new yi1(ShapeableImageView.this.x);
            }
            ShapeableImageView.this.q.round(this.a);
            ShapeableImageView.this.w.setBounds(this.a);
            ShapeableImageView.this.w.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void g(Canvas canvas) {
        if (this.v == null) {
            return;
        }
        this.s.setStrokeWidth(this.y);
        int colorForState = this.v.getColorForState(getDrawableState(), this.v.getDefaultColor());
        if (this.y <= 0.0f || colorForState == 0) {
            return;
        }
        this.s.setColor(colorForState);
        canvas.drawPath(this.u, this.s);
    }

    private boolean h() {
        return (this.E == Integer.MIN_VALUE && this.F == Integer.MIN_VALUE) ? false : true;
    }

    private boolean i() {
        return getLayoutDirection() == 1;
    }

    private void j(int i, int i2) {
        this.q.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.p.e(this.x, 1.0f, this.q, this.u);
        this.z.rewind();
        this.z.addPath(this.u);
        this.r.set(0.0f, 0.0f, i, i2);
        this.z.addRect(this.r, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.D;
    }

    public final int getContentPaddingEnd() {
        int i = this.F;
        return i != Integer.MIN_VALUE ? i : i() ? this.A : this.C;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (h()) {
            if (i() && (i2 = this.F) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!i() && (i = this.E) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.A;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (h()) {
            if (i() && (i2 = this.E) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!i() && (i = this.F) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.C;
    }

    public final int getContentPaddingStart() {
        int i = this.E;
        return i != Integer.MIN_VALUE ? i : i() ? this.C : this.A;
    }

    public int getContentPaddingTop() {
        return this.B;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public jp2 getShapeAppearanceModel() {
        return this.x;
    }

    public ColorStateList getStrokeColor() {
        return this.v;
    }

    public float getStrokeWidth() {
        return this.y;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.z, this.t);
        g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.G && isLayoutDirectionResolved()) {
            this.G = true;
            if (isPaddingRelative() || h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j(i, i2);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // defpackage.mp2
    public void setShapeAppearanceModel(jp2 jp2Var) {
        this.x = jp2Var;
        yi1 yi1Var = this.w;
        if (yi1Var != null) {
            yi1Var.setShapeAppearanceModel(jp2Var);
        }
        j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.v = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        setStrokeColor(a7.a(getContext(), i));
    }

    public void setStrokeWidth(float f) {
        if (this.y != f) {
            this.y = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ShapeableImageView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r0 = com.google.android.material.imageview.ShapeableImageView.H
            android.content.Context r7 = defpackage.ej1.d(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            kp2 r7 = defpackage.kp2.l()
            r6.p = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r6.u = r7
            r7 = 0
            r6.G = r7
            android.content.Context r1 = r6.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r6.t = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.q = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.r = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r6.z = r2
            int[] r2 = defpackage.tb2.z9
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r8, r2, r9, r0)
            r4 = 2
            r5 = 0
            r6.setLayerType(r4, r5)
            int r4 = defpackage.tb2.H9
            android.content.res.ColorStateList r4 = defpackage.xi1.a(r1, r2, r4)
            r6.v = r4
            int r4 = defpackage.tb2.I9
            int r4 = r2.getDimensionPixelSize(r4, r7)
            float r4 = (float) r4
            r6.y = r4
            int r4 = defpackage.tb2.A9
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.A = r7
            r6.B = r7
            r6.C = r7
            r6.D = r7
            int r4 = defpackage.tb2.D9
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.A = r4
            int r4 = defpackage.tb2.G9
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.B = r4
            int r4 = defpackage.tb2.E9
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.C = r4
            int r4 = defpackage.tb2.B9
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.D = r7
            int r7 = defpackage.tb2.F9
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.E = r7
            int r7 = defpackage.tb2.C9
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.F = r7
            r2.recycle()
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r6.s = r7
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r2)
            r7.setAntiAlias(r3)
            jp2$b r7 = defpackage.jp2.e(r1, r8, r9, r0)
            jp2 r7 = r7.m()
            r6.x = r7
            com.google.android.material.imageview.ShapeableImageView$a r7 = new com.google.android.material.imageview.ShapeableImageView$a
            r7.<init>()
            r6.setOutlineProvider(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.imageview.ShapeableImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
