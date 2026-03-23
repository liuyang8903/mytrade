package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import defpackage.so2;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@ViewPager.e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {
    private static final int[] A = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    private static final int[] B = {R.attr.textAllCaps};
    ViewPager m;
    TextView n;
    TextView o;
    TextView p;
    private int q;
    float r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private final a w;
    private WeakReference x;
    private int y;
    int z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a extends DataSetObserver implements ViewPager.i, ViewPager.h {
        private int a;

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.d(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void b(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            PagerTitleStrip.this.b(aVar, aVar2);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void c(int i) {
            this.a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i) {
            if (this.a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.c(pagerTitleStrip.m.getCurrentItem(), PagerTitleStrip.this.m.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.r;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.d(pagerTitleStrip2.m.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.c(pagerTitleStrip.m.getCurrentItem(), PagerTitleStrip.this.m.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.r;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.d(pagerTitleStrip2.m.getCurrentItem(), f, true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b extends SingleLineTransformationMethod {
        private Locale m;

        b(Context context) {
            this.m = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.m);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = -1;
        this.r = -1.0f;
        this.w = new a();
        TextView textView = new TextView(context);
        this.n = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.o = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.p = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            so2.r(this.n, resourceId);
            so2.r(this.o, resourceId);
            so2.r(this.p, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.n.setTextColor(color);
            this.o.setTextColor(color);
            this.p.setTextColor(color);
        }
        this.t = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.z = this.o.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextView textView4 = this.n;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.o.setEllipsize(truncateAt);
        this.p.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, B);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.n);
            setSingleLineAllCaps(this.o);
            setSingleLineAllCaps(this.p);
        } else {
            this.n.setSingleLine();
            this.o.setSingleLine();
            this.p.setSingleLine();
        }
        this.s = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    public void a(int i, float f) {
        this.n.setTextSize(i, f);
        this.o.setTextSize(i, f);
        this.p.setTextSize(i, f);
    }

    void b(androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        if (aVar != null) {
            aVar.s(this.w);
            this.x = null;
        }
        if (aVar2 != null) {
            aVar2.k(this.w);
            this.x = new WeakReference(aVar2);
        }
        ViewPager viewPager = this.m;
        if (viewPager != null) {
            this.q = -1;
            this.r = -1.0f;
            c(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    void c(int i, androidx.viewpager.widget.a aVar) {
        int d = aVar != null ? aVar.d() : 0;
        this.u = true;
        CharSequence charSequence = null;
        this.n.setText((i < 1 || aVar == null) ? null : aVar.f(i - 1));
        this.o.setText((aVar == null || i >= d) ? null : aVar.f(i));
        int i2 = i + 1;
        if (i2 < d && aVar != null) {
            charSequence = aVar.f(i2);
        }
        this.p.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.n.measure(makeMeasureSpec, makeMeasureSpec2);
        this.o.measure(makeMeasureSpec, makeMeasureSpec2);
        this.p.measure(makeMeasureSpec, makeMeasureSpec2);
        this.q = i;
        if (!this.v) {
            d(i, this.r, false);
        }
        this.u = false;
    }

    void d(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.q) {
            c(i, this.m.getAdapter());
        } else if (!z && f == this.r) {
            return;
        }
        this.v = true;
        int measuredWidth = this.n.getMeasuredWidth();
        int measuredWidth2 = this.o.getMeasuredWidth();
        int measuredWidth3 = this.p.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.n.getBaseline();
        int baseline2 = this.o.getBaseline();
        int baseline3 = this.p.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.n.getMeasuredHeight() + i11, this.o.getMeasuredHeight() + i12), this.p.getMeasuredHeight() + i13);
        int i14 = this.t & 112;
        if (i14 == 16) {
            i2 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else {
            if (i14 != 80) {
                i3 = i11 + paddingTop;
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
                TextView textView = this.o;
                textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
                int min = Math.min(paddingLeft, (i9 - this.s) - measuredWidth);
                TextView textView2 = this.n;
                textView2.layout(min, i3, min + measuredWidth, textView2.getMeasuredHeight() + i3);
                int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.s);
                TextView textView3 = this.p;
                textView3.layout(max3, i5, max3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
                this.r = f;
                this.v = false;
            }
            i2 = (height - paddingBottom) - max2;
        }
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.o;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int min2 = Math.min(paddingLeft, (i9 - this.s) - measuredWidth);
        TextView textView22 = this.n;
        textView22.layout(min2, i3, min2 + measuredWidth, textView22.getMeasuredHeight() + i3);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.s);
        TextView textView32 = this.p;
        textView32.layout(max32, i5, max32 + measuredWidth3, textView32.getMeasuredHeight() + i5);
        this.r = f;
        this.v = false;
    }

    int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        viewPager.P(this.w);
        viewPager.b(this.w);
        this.m = viewPager;
        WeakReference weakReference = this.x;
        b(weakReference != null ? (androidx.viewpager.widget.a) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.m;
        if (viewPager != null) {
            b(viewPager.getAdapter(), null);
            this.m.P(null);
            this.m.H(this.w);
            this.m = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.m != null) {
            float f = this.r;
            if (f < 0.0f) {
                f = 0.0f;
            }
            d(this.q, f, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int max;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.n.measure(childMeasureSpec2, childMeasureSpec);
        this.o.measure(childMeasureSpec2, childMeasureSpec);
        this.p.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            max = View.MeasureSpec.getSize(i2);
        } else {
            max = Math.max(getMinHeight(), this.o.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(max, i2, this.o.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.u) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.t = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.y = i;
        int i2 = (i << 24) | (this.z & 16777215);
        this.n.setTextColor(i2);
        this.p.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.z = i;
        this.o.setTextColor(i);
        int i2 = (this.y << 24) | (this.z & 16777215);
        this.n.setTextColor(i2);
        this.p.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.s = i;
        requestLayout();
    }
}
