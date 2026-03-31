package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.h92;
import defpackage.jb2;
import defpackage.q92;
import defpackage.xb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] t = {R.attr.colorBackground};
    private static final c u;
    private boolean m;
    private boolean n;
    int o;
    int p;
    final Rect q;
    final Rect r;
    private final b s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements b {
        private Drawable a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(int i, int i2, int i3, int i4) {
            CardView.this.r.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.q;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }

        @Override // androidx.cardview.widget.b
        public void b(Drawable drawable) {
            this.a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean c() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public boolean d() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public Drawable e() {
            return this.a;
        }

        @Override // androidx.cardview.widget.b
        public View f() {
            return CardView.this;
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        u = aVar;
        aVar.j();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h92.a);
    }

    public void f(int i, int i2, int i3, int i4) {
        this.q.set(i, i2, i3, i4);
        u.i(this.s);
    }

    public ColorStateList getCardBackgroundColor() {
        return u.h(this.s);
    }

    public float getCardElevation() {
        return u.c(this.s);
    }

    public int getContentPaddingBottom() {
        return this.q.bottom;
    }

    public int getContentPaddingLeft() {
        return this.q.left;
    }

    public int getContentPaddingRight() {
        return this.q.right;
    }

    public int getContentPaddingTop() {
        return this.q.top;
    }

    public float getMaxCardElevation() {
        return u.g(this.s);
    }

    public boolean getPreventCornerOverlap() {
        return this.n;
    }

    public float getRadius() {
        return u.d(this.s);
    }

    public boolean getUseCompatPadding() {
        return this.m;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (u instanceof androidx.cardview.widget.a) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.l(this.s)), View.MeasureSpec.getSize(i)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.k(this.s)), View.MeasureSpec.getSize(i2)), mode2);
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        u.n(this.s, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        u.f(this.s, f);
    }

    public void setMaxCardElevation(float f) {
        u.o(this.s, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.p = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.o = i;
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.n) {
            this.n = z;
            u.m(this.s);
        }
    }

    public void setRadius(float f) {
        u.b(this.s, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.m != z) {
            this.m = z;
            u.e(this.s);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.q = rect;
        this.r = new Rect();
        a aVar = new a();
        this.s = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xb2.a, i, jb2.a);
        int i2 = xb2.d;
        if (obtainStyledAttributes.hasValue(i2)) {
            valueOf = obtainStyledAttributes.getColorStateList(i2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(t);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(q92.b) : getResources().getColor(q92.a));
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(xb2.e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(xb2.f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(xb2.g, 0.0f);
        this.m = obtainStyledAttributes.getBoolean(xb2.i, false);
        this.n = obtainStyledAttributes.getBoolean(xb2.h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(xb2.j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(xb2.l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(xb2.n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(xb2.m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(xb2.k, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.o = obtainStyledAttributes.getDimensionPixelSize(xb2.b, 0);
        this.p = obtainStyledAttributes.getDimensionPixelSize(xb2.c, 0);
        obtainStyledAttributes.recycle();
        u.a(aVar, context, colorStateList, dimension, dimension2, f);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        u.n(this.s, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}
