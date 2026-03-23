package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import defpackage.o22;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.r) / 2.0f);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.y = true;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.r3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(o22.s3);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.u3) {
                    this.q = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == o22.z3) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == o22.y3) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == o22.t3) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == o22.w3) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == o22.x3) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == o22.v3) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.y));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.w = drawableArr;
                drawableArr[0] = getDrawable();
                this.w[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.w);
                this.x = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.q * 255.0f));
                super.setImageDrawable(this.x);
            }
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
        this.y = true;
        c(context, attributeSet);
    }
}
