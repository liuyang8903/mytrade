package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.a7;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    LayerDrawable A;
    float B;
    float C;
    float D;
    float E;
    private c p;
    private boolean q;
    private Drawable r;
    private Drawable s;
    private float t;
    private float u;
    private float v;
    private Path w;
    ViewOutlineProvider x;
    RectF y;
    Drawable[] z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.u) / 2.0f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.v);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c {
        float[] a = new float[20];
        ColorMatrix b = new ColorMatrix();
        ColorMatrix c = new ColorMatrix();
        float d = 1.0f;
        float e = 1.0f;
        float f = 1.0f;
        float g = 1.0f;

        c() {
        }

        private void a(float f) {
            float[] fArr = this.a;
            fArr[0] = f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void b(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.a;
            fArr[0] = f3 + f;
            fArr[1] = f4;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f3;
            fArr[6] = f4 + f;
            fArr[7] = f5;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f3;
            fArr[11] = f4;
            fArr[12] = f5 + f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void d(float f) {
            float log;
            float f2;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f3 = (5000.0f / f) / 100.0f;
            if (f3 > 66.0f) {
                double d = f3 - 60.0f;
                f2 = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                log = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                log = (((float) Math.log(f3)) * 99.4708f) - 161.11957f;
                f2 = 255.0f;
            }
            float log2 = f3 < 66.0f ? f3 > 19.0f ? (((float) Math.log(f3 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f2, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log2, 0.0f));
            float log3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float log4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max(log3, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max(log4, 0.0f));
            float[] fArr = this.a;
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = min6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        void c(ImageView imageView) {
            boolean z;
            this.b.reset();
            float f = this.e;
            boolean z2 = true;
            if (f != 1.0f) {
                b(f);
                this.b.set(this.a);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f;
            if (f2 != 1.0f) {
                this.c.setScale(f2, f2, f2, 1.0f);
                this.b.postConcat(this.c);
                z = true;
            }
            float f3 = this.g;
            if (f3 != 1.0f) {
                d(f3);
                this.c.set(this.a);
                this.b.postConcat(this.c);
                z = true;
            }
            float f4 = this.d;
            if (f4 != 1.0f) {
                a(f4);
                this.c.set(this.a);
                this.b.postConcat(this.c);
            } else {
                z2 = z;
            }
            if (z2) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new c();
        this.q = true;
        this.r = null;
        this.s = null;
        this.t = 0.0f;
        this.u = 0.0f;
        this.v = Float.NaN;
        this.z = new Drawable[2];
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.H5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.r = obtainStyledAttributes.getDrawable(yb2.I5);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.L5) {
                    this.t = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == yb2.U5) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.T5) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.K5) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.J5) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.R5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == yb2.S5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.Q5) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.q));
                } else if (index == yb2.M5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.B));
                } else if (index == yb2.N5) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.C));
                } else if (index == yb2.O5) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.E));
                } else if (index == yb2.P5) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.D));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.s = drawable;
            if (this.r == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.s = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.z;
                    Drawable mutate = drawable2.mutate();
                    this.s = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.z;
            Drawable mutate2 = getDrawable().mutate();
            this.s = mutate2;
            drawableArr2[0] = mutate2;
            this.z[1] = this.r.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.z);
            this.A = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.t * 255.0f));
            if (!this.q) {
                this.A.getDrawable(0).setAlpha((int) ((1.0f - this.t) * 255.0f));
            }
            super.setImageDrawable(this.A);
        }
    }

    private void f() {
        if (Float.isNaN(this.B) && Float.isNaN(this.C) && Float.isNaN(this.D) && Float.isNaN(this.E)) {
            return;
        }
        float f = Float.isNaN(this.B) ? 0.0f : this.B;
        float f2 = Float.isNaN(this.C) ? 0.0f : this.C;
        float f3 = Float.isNaN(this.D) ? 1.0f : this.D;
        float f4 = Float.isNaN(this.E) ? 0.0f : this.E;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate((((f * (width - f6)) + width) - f6) * 0.5f, (((f2 * (height - f7)) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void g() {
        if (Float.isNaN(this.B) && Float.isNaN(this.C) && Float.isNaN(this.D) && Float.isNaN(this.E)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            f();
        }
    }

    private void setOverlay(boolean z) {
        this.q = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.p.d;
    }

    public float getContrast() {
        return this.p.f;
    }

    public float getCrossfade() {
        return this.t;
    }

    public float getImagePanX() {
        return this.B;
    }

    public float getImagePanY() {
        return this.C;
    }

    public float getImageRotate() {
        return this.E;
    }

    public float getImageZoom() {
        return this.D;
    }

    public float getRound() {
        return this.v;
    }

    public float getRoundPercent() {
        return this.u;
    }

    public float getSaturation() {
        return this.p.e;
    }

    public float getWarmth() {
        return this.p.g;
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        f();
    }

    public void setAltImageResource(int i) {
        Drawable mutate = a7.b(getContext(), i).mutate();
        this.r = mutate;
        Drawable[] drawableArr = this.z;
        drawableArr[0] = this.s;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.z);
        this.A = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.t);
    }

    public void setBrightness(float f) {
        c cVar = this.p;
        cVar.d = f;
        cVar.c(this);
    }

    public void setContrast(float f) {
        c cVar = this.p;
        cVar.f = f;
        cVar.c(this);
    }

    public void setCrossfade(float f) {
        this.t = f;
        if (this.z != null) {
            if (!this.q) {
                this.A.getDrawable(0).setAlpha((int) ((1.0f - this.t) * 255.0f));
            }
            this.A.getDrawable(1).setAlpha((int) (this.t * 255.0f));
            super.setImageDrawable(this.A);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.r == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.s = mutate;
        Drawable[] drawableArr = this.z;
        drawableArr[0] = mutate;
        drawableArr[1] = this.r;
        LayerDrawable layerDrawable = new LayerDrawable(this.z);
        this.A = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.t);
    }

    public void setImagePanX(float f) {
        this.B = f;
        g();
    }

    public void setImagePanY(float f) {
        this.C = f;
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.r == null) {
            super.setImageResource(i);
            return;
        }
        Drawable mutate = a7.b(getContext(), i).mutate();
        this.s = mutate;
        Drawable[] drawableArr = this.z;
        drawableArr[0] = mutate;
        drawableArr[1] = this.r;
        LayerDrawable layerDrawable = new LayerDrawable(this.z);
        this.A = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.t);
    }

    public void setImageRotate(float f) {
        this.E = f;
        g();
    }

    public void setImageZoom(float f) {
        this.D = f;
        g();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.v = f;
            float f2 = this.u;
            this.u = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.v != f;
        this.v = f;
        if (f != 0.0f) {
            if (this.w == null) {
                this.w = new Path();
            }
            if (this.y == null) {
                this.y = new RectF();
            }
            if (this.x == null) {
                b bVar = new b();
                this.x = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.y.set(0.0f, 0.0f, getWidth(), getHeight());
            this.w.reset();
            Path path = this.w;
            RectF rectF = this.y;
            float f3 = this.v;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.u != f;
        this.u = f;
        if (f != 0.0f) {
            if (this.w == null) {
                this.w = new Path();
            }
            if (this.y == null) {
                this.y = new RectF();
            }
            if (this.x == null) {
                a aVar = new a();
                this.x = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.u) / 2.0f;
            this.y.set(0.0f, 0.0f, width, height);
            this.w.reset();
            this.w.addRoundRect(this.y, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        c cVar = this.p;
        cVar.e = f;
        cVar.c(this);
    }

    public void setWarmth(float f) {
        c cVar = this.p;
        cVar.g = f;
        cVar.c(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = new c();
        this.q = true;
        this.r = null;
        this.s = null;
        this.t = 0.0f;
        this.u = 0.0f;
        this.v = Float.NaN;
        this.z = new Drawable[2];
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        e(context, attributeSet);
    }
}
