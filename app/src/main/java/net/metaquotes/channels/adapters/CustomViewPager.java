package net.metaquotes.channels.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import net.metaquotes.channels.adapters.CustomViewPager;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CustomViewPager extends ViewPager {
    private boolean A0;
    private ViewPager.i B0;
    private int C0;
    private c D0;
    private boolean E0;
    private volatile boolean F0;
    private boolean v0;
    private boolean w0;
    private boolean x0;
    private boolean y0;
    private SparseIntArray z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ViewPager.i {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i, float f, int i2) {
            if (!CustomViewPager.this.E0 || CustomViewPager.this.F0) {
                return;
            }
            if (i == CustomViewPager.this.getCurrentItem() && f > 0.2d) {
                CustomViewPager.this.F0 = true;
                CustomViewPager customViewPager = CustomViewPager.this;
                customViewPager.M(customViewPager.getCurrentItem() + 1, true);
            } else {
                if (i != CustomViewPager.this.getCurrentItem() - 1 || f >= 0.7d) {
                    return;
                }
                CustomViewPager.this.F0 = true;
                CustomViewPager customViewPager2 = CustomViewPager.this;
                customViewPager2.M(customViewPager2.getCurrentItem() - 1, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void c(int i) {
            if (i == 0) {
                CustomViewPager.this.F0 = false;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i) {
            CustomViewPager.this.setScrollDurationFactor(1.0d);
            CustomViewPager.this.setScrollDuration(null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b extends ViewPager.i {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class c extends Scroller {
        private double a;
        private Integer b;

        public c(Context context, Interpolator interpolator) {
            super(context, interpolator);
            this.a = 1.0d;
        }

        public void a(Integer num) {
            this.b = num;
        }

        public void b(double d) {
            this.a = d;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            Integer num = this.b;
            super.startScroll(i, i2, i3, i4, num != null ? num.intValue() : (int) (i5 * this.a));
        }
    }

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = false;
        this.z0 = new SparseIntArray();
        this.D0 = null;
        this.E0 = false;
        this.F0 = false;
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(int i) {
        requestLayout();
    }

    private void Z() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("v");
            declaredField.setAccessible(true);
            Field declaredField2 = ViewPager.class.getDeclaredField("t0");
            declaredField2.setAccessible(true);
            c cVar = new c(getContext(), (Interpolator) declaredField2.get(null));
            this.D0 = cVar;
            declaredField.set(this, cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        c(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollDuration(Integer num) {
        c cVar = this.D0;
        if (cVar != null) {
            cVar.a(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollDurationFactor(double d) {
        c cVar = this.D0;
        if (cVar != null) {
            cVar.b(d);
        }
    }

    public int getHrzOffset() {
        return this.C0;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.v0 && this.w0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.A0) {
            super.onMeasure(i, i2);
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((measuredWidth - getPaddingLeft()) - getPaddingRight(), 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int currentItem = getCurrentItem();
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                childAt.measure(makeMeasureSpec, makeMeasureSpec2);
                i3 += childAt.getMeasuredWidth();
                if (i4 == currentItem) {
                    measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom();
                }
            }
            this.w0 = measuredWidth < i3;
            setMeasuredDimension(measuredWidth, measuredHeight);
            return;
        }
        if (this.y0) {
            setOffscreenPageLimit(Math.max(getAdapter() != null ? getAdapter().d() : 0, getChildCount()));
            super.onMeasure(i, i2);
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt2 = getChildAt(i7);
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredWidth(), Integer.MIN_VALUE), 0);
                int measuredHeight2 = childAt2.getMeasuredHeight();
                this.z0.put(i7, measuredHeight2);
                if (measuredHeight2 > i6) {
                    i6 = measuredHeight2;
                }
                i5 += childAt2.getMeasuredWidth();
            }
            this.w0 = getMeasuredWidth() < i5;
            i2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            if (this.v0 && this.w0) {
                if (super.onTouchEvent(motionEvent)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        super.M(i, this.x0);
        this.x0 = true;
    }

    public void setDynamicHeight(boolean z) {
        if (this.A0 == z) {
            return;
        }
        this.A0 = z;
        if (z) {
            setOffscreenPageLimit(100);
            b bVar = new b() { // from class: m90
                @Override // androidx.viewpager.widget.ViewPager.i
                public /* synthetic */ void a(int i, float f, int i2) {
                    n90.b(this, i, f, i2);
                }

                @Override // androidx.viewpager.widget.ViewPager.i
                public /* synthetic */ void c(int i) {
                    n90.a(this, i);
                }

                @Override // androidx.viewpager.widget.ViewPager.i
                public final void d(int i) {
                    CustomViewPager.this.Y(i);
                }
            };
            this.B0 = bVar;
            c(bVar);
            return;
        }
        setOffscreenPageLimit(1);
        ViewPager.i iVar = this.B0;
        if (iVar != null) {
            I(iVar);
        }
    }

    public void setExpandToMaxChildHeight(boolean z) {
        this.y0 = z;
    }

    public void setSwipeEnabled(boolean z) {
        this.v0 = z;
    }
}
