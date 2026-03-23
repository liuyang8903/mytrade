package net.metaquotes.common.ui;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a extends Drawable {
    static final RectF o = new RectF();
    static final double p = Math.cos(Math.toRadians(45.0d));
    final int a;
    Paint b;
    Paint c;
    Paint d;
    final RectF e;
    float f;
    Path g;
    float h;
    float i;
    float j;
    float k;
    private boolean l = true;
    private final int m;
    private final int n;

    public a(Resources resources, int i, float f, float f2, float f3) {
        if (resources != null) {
            this.m = resources.getColor(R.color.cardview_shadow_start_color);
            this.n = resources.getColor(R.color.cardview_shadow_end_color);
        } else {
            this.m = -7829368;
            this.n = 0;
        }
        this.a = 1;
        Paint paint = new Paint(5);
        this.b = paint;
        paint.setColor(i);
        Paint paint2 = new Paint(5);
        this.c = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f = (int) (f + 0.5f);
        this.e = new RectF();
        Paint paint3 = new Paint(this.c);
        this.d = paint3;
        paint3.setAntiAlias(false);
        g(f2, f3);
    }

    private void a(Rect rect) {
        float f = this.i;
        float f2 = 1.5f * f;
        this.e.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        b();
    }

    private void b() {
        float f = this.f;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.j;
        rectF2.inset(-f2, -f2);
        Path path = this.g;
        if (path == null) {
            this.g = new Path();
        } else {
            path.reset();
        }
        this.g.setFillType(Path.FillType.EVEN_ODD);
        this.g.moveTo(-this.f, 0.0f);
        this.g.rLineTo(-this.j, 0.0f);
        this.g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.g.arcTo(rectF, 270.0f, -90.0f, false);
        this.g.close();
        float f3 = this.f;
        float f4 = f3 / (this.j + f3);
        Paint paint = this.c;
        float f5 = this.f + this.j;
        int i = this.m;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.n}, new float[]{0.0f, f4, 1.0f}, tileMode));
        Paint paint2 = this.d;
        float f6 = this.f;
        float f7 = this.j;
        float f8 = (-f6) + f7;
        float f9 = (-f6) - f7;
        int i2 = this.m;
        paint2.setShader(new LinearGradient(0.0f, f8, 0.0f, f9, new int[]{i2, i2, this.n}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.d.setAntiAlias(false);
    }

    static float c(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - p) * f2)) : f;
    }

    static float d(float f, float f2, boolean z) {
        return z ? (float) ((f * 1.5f) + ((1.0d - p) * f2)) : f * 1.5f;
    }

    private void e(Canvas canvas, RectF rectF, float f, Paint paint) {
        float f2;
        float f3 = 2.0f * f;
        float width = (rectF.width() - f3) - 1.0f;
        float height = (rectF.height() - f3) - 1.0f;
        if (f >= 1.0f) {
            f2 = f + 0.5f;
            RectF rectF2 = o;
            float f4 = -f2;
            rectF2.set(f4, f4, f2, f2);
            int save = canvas.save();
            canvas.translate(rectF.left + f2, rectF.top + f2);
            canvas.drawArc(rectF2, 180.0f, 90.0f, true, paint);
            canvas.translate(width, 0.0f);
            canvas.rotate(90.0f);
            canvas.drawArc(rectF2, 180.0f, 90.0f, true, paint);
            canvas.translate(height, 0.0f);
            canvas.rotate(90.0f);
            canvas.drawArc(rectF2, 180.0f, 90.0f, true, paint);
            canvas.translate(width, 0.0f);
            canvas.rotate(90.0f);
            canvas.drawArc(rectF2, 180.0f, 90.0f, true, paint);
            canvas.restoreToCount(save);
            float f5 = (rectF.left + f2) - 1.0f;
            float f6 = rectF.top;
            canvas.drawRect(f5, f6, (rectF.right - f2) + 1.0f, f6 + f2, paint);
            float f7 = (rectF.left + f2) - 1.0f;
            float f8 = rectF.bottom;
            canvas.drawRect(f7, (f8 - f2) + 1.0f, (rectF.right - f2) + 1.0f, f8, paint);
        } else {
            f2 = f;
        }
        canvas.drawRect(rectF.left, Math.max(0.0f, f2 - 1.0f) + rectF.top, rectF.right, (rectF.bottom - f2) + 1.0f, paint);
    }

    private void f(Canvas canvas) {
        Canvas canvas2;
        float f = this.f;
        float f2 = (-f) - this.j;
        float f3 = f + this.a + (this.k / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.e.width() - f4 > 0.0f;
        boolean z2 = this.e.height() - f4 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.e;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.g, this.c);
        if (z) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, f2, this.e.width() - f4, -this.f, this.d);
        } else {
            canvas2 = canvas;
        }
        canvas2.restoreToCount(save);
        int save2 = canvas2.save();
        RectF rectF2 = this.e;
        canvas2.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas2.rotate(180.0f);
        canvas2.drawPath(this.g, this.c);
        if (z) {
            canvas2.drawRect(0.0f, f2, this.e.width() - f4, -this.f, this.d);
        }
        canvas2.restoreToCount(save2);
        int save3 = canvas2.save();
        RectF rectF3 = this.e;
        canvas2.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas2.rotate(270.0f);
        canvas2.drawPath(this.g, this.c);
        if (z2) {
            canvas2.drawRect(0.0f, f2, this.e.height() - f4, -this.f, this.d);
        }
        canvas2.restoreToCount(save3);
        int save4 = canvas2.save();
        RectF rectF4 = this.e;
        canvas2.translate(rectF4.right - f3, rectF4.top + f3);
        canvas2.rotate(90.0f);
        canvas2.drawPath(this.g, this.c);
        if (z2) {
            canvas2.drawRect(0.0f, f2, this.e.height() - f4, -this.f, this.d);
        }
        canvas2.restoreToCount(save4);
        RectF rectF5 = this.e;
        float f5 = rectF5.left;
        int i = this.a;
        float f6 = this.k;
        RectF rectF6 = new RectF(f5 + i + (f6 / 2.0f), rectF5.top + i + (f6 / 2.0f), rectF5.right - (i + (f6 / 2.0f)), rectF5.bottom - (i + (f6 / 2.0f)));
        float f7 = this.f;
        canvas2.drawRoundRect(rectF6, f7, f7, this.d);
    }

    private int h(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.l) {
            a(getBounds());
            this.l = false;
        }
        canvas.translate(0.0f, this.k / 2.0f);
        f(canvas);
        canvas.translate(0.0f, (-this.k) / 2.0f);
        e(canvas, this.e, this.f, this.b);
    }

    void g(float f, float f2) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float h = h(f);
        float h2 = h(f2);
        if (h > h2) {
            h = h2;
        }
        if (this.k == h && this.i == h2) {
            return;
        }
        this.k = h;
        this.i = h2;
        int i = this.a;
        this.j = (int) ((h * 1.5f) + i + 0.5f);
        this.h = h2 + i;
        this.l = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(d(this.i, this.f, true));
        int ceil2 = (int) Math.ceil(c(this.i, this.f, true));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.b.setAlpha(i);
        this.c.setAlpha(i);
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        this.c.setColorFilter(colorFilter);
        this.d.setColorFilter(colorFilter);
    }
}
