package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import defpackage.a7;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    private Drawable A;
    private float B;
    private float C;
    private float D;
    private float E;
    private ImageFilterView.c p;
    private float q;
    private float r;
    private float s;
    private Path t;
    ViewOutlineProvider u;
    RectF v;
    Drawable[] w;
    LayerDrawable x;
    private boolean y;
    private Drawable z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.r) / 2.0f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.s);
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new ImageFilterView.c();
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = Float.NaN;
        this.w = new Drawable[2];
        this.y = true;
        this.z = null;
        this.A = null;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.H5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.z = obtainStyledAttributes.getDrawable(yb2.I5);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.L5) {
                    this.q = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == yb2.U5) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.T5) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.K5) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.R5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == yb2.S5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == yb2.Q5) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.y));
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
            this.A = drawable;
            if (this.z == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.A = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.w;
                    Drawable mutate = drawable2.mutate();
                    this.A = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.w;
            Drawable mutate2 = getDrawable().mutate();
            this.A = mutate2;
            drawableArr2[0] = mutate2;
            this.w[1] = this.z.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.w);
            this.x = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.q * 255.0f));
            if (!this.y) {
                this.x.getDrawable(0).setAlpha((int) ((1.0f - this.q) * 255.0f));
            }
            super.setImageDrawable(this.x);
        }
    }

    private void d() {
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

    private void e() {
        if (Float.isNaN(this.B) && Float.isNaN(this.C) && Float.isNaN(this.D) && Float.isNaN(this.E)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            d();
        }
    }

    private void setOverlay(boolean z) {
        this.y = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.p.f;
    }

    public float getCrossfade() {
        return this.q;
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
        return this.s;
    }

    public float getRoundPercent() {
        return this.r;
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
        d();
    }

    public void setAltImageResource(int i) {
        Drawable mutate = a7.b(getContext(), i).mutate();
        this.z = mutate;
        Drawable[] drawableArr = this.w;
        drawableArr[0] = this.A;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.w);
        this.x = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.q);
    }

    public void setBrightness(float f) {
        ImageFilterView.c cVar = this.p;
        cVar.d = f;
        cVar.c(this);
    }

    public void setContrast(float f) {
        ImageFilterView.c cVar = this.p;
        cVar.f = f;
        cVar.c(this);
    }

    public void setCrossfade(float f) {
        this.q = f;
        if (this.w != null) {
            if (!this.y) {
                this.x.getDrawable(0).setAlpha((int) ((1.0f - this.q) * 255.0f));
            }
            this.x.getDrawable(1).setAlpha((int) (this.q * 255.0f));
            super.setImageDrawable(this.x);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.z == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.A = mutate;
        Drawable[] drawableArr = this.w;
        drawableArr[0] = mutate;
        drawableArr[1] = this.z;
        LayerDrawable layerDrawable = new LayerDrawable(this.w);
        this.x = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.q);
    }

    public void setImagePanX(float f) {
        this.B = f;
        e();
    }

    public void setImagePanY(float f) {
        this.C = f;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.z == null) {
            super.setImageResource(i);
            return;
        }
        Drawable mutate = a7.b(getContext(), i).mutate();
        this.A = mutate;
        Drawable[] drawableArr = this.w;
        drawableArr[0] = mutate;
        drawableArr[1] = this.z;
        LayerDrawable layerDrawable = new LayerDrawable(this.w);
        this.x = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.q);
    }

    public void setImageRotate(float f) {
        this.E = f;
        e();
    }

    public void setImageZoom(float f) {
        this.D = f;
        e();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.s = f;
            float f2 = this.r;
            this.r = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.s != f;
        this.s = f;
        if (f != 0.0f) {
            if (this.t == null) {
                this.t = new Path();
            }
            if (this.v == null) {
                this.v = new RectF();
            }
            if (this.u == null) {
                b bVar = new b();
                this.u = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.v.set(0.0f, 0.0f, getWidth(), getHeight());
            this.t.reset();
            Path path = this.t;
            RectF rectF = this.v;
            float f3 = this.s;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.r != f;
        this.r = f;
        if (f != 0.0f) {
            if (this.t == null) {
                this.t = new Path();
            }
            if (this.v == null) {
                this.v = new RectF();
            }
            if (this.u == null) {
                a aVar = new a();
                this.u = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.r) / 2.0f;
            this.v.set(0.0f, 0.0f, width, height);
            this.t.reset();
            this.t.addRoundRect(this.v, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.c cVar = this.p;
        cVar.e = f;
        cVar.c(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.c cVar = this.p;
        cVar.g = f;
        cVar.c(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = new ImageFilterView.c();
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = Float.NaN;
        this.w = new Drawable[2];
        this.y = true;
        this.z = null;
        this.A = null;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        c(context, attributeSet);
    }
}
