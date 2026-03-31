package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.e;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d extends e {
    private int n0;
    private int o0;
    private final FrameLayout.LayoutParams p0;

    public d(Context context) {
        super(context);
        this.n0 = -1;
        this.o0 = 0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.p0 = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    private int s(int i, int i2, int i3) {
        int max = i2 / Math.max(1, i3);
        int i4 = this.n0;
        if (i4 == -1) {
            i4 = View.MeasureSpec.getSize(i);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(i4, max), 0);
    }

    private int t(View view, int i, int i2) {
        view.measure(i, i2);
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    private int u(int i, int i2, int i3, View view) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 0);
        int childCount = getChildCount();
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (!(childAt instanceof com.google.android.material.navigation.c)) {
                int t = t(childAt, i, makeMeasureSpec);
                i2 -= t;
                i4 += t;
            }
        }
        int s = view == null ? s(i, Math.max(i2, 0), i3) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = getChildAt(i7);
            if (childAt2.getVisibility() == 0) {
                i6++;
            }
            if ((childAt2 instanceof com.google.android.material.navigation.c) && childAt2 != view) {
                i4 += t(childAt2, i, s);
            }
        }
        return i4 + (Math.max(0, i6 - 1) * this.o0);
    }

    private int v(int i, int i2, int i3) {
        int i4;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            i4 = t(childAt, i, s(i, i2, i3));
            i2 -= i4;
            i3--;
        } else {
            i4 = 0;
        }
        return i4 + u(i, i2, i3, childAt);
    }

    public int getItemMinimumHeight() {
        return this.n0;
    }

    public int getItemSpacing() {
        return this.o0;
    }

    int getMenuGravity() {
        return this.p0.gravity;
    }

    @Override // com.google.android.material.navigation.e
    protected com.google.android.material.navigation.c h(Context context) {
        return new c(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                i7 += childAt.getMeasuredHeight();
                i6++;
            }
        }
        int max = i6 <= 1 ? 0 : Math.max(0, Math.min((getMeasuredHeight() - i7) / (i6 - 1), this.o0));
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8) {
                int measuredHeight = childAt2.getMeasuredHeight();
                childAt2.layout(0, i9, i5, measuredHeight + i9);
                i9 += measuredHeight + max;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int currentVisibleContentItemCount = getCurrentVisibleContentItemCount();
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSizeAndState((currentVisibleContentItemCount <= 1 || !j(getLabelVisibilityMode(), currentVisibleContentItemCount)) ? u(i, size, currentVisibleContentItemCount, null) : v(i, size, currentVisibleContentItemCount), i2, 0));
    }

    public void setItemMinimumHeight(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            requestLayout();
        }
    }

    public void setItemSpacing(int i) {
        if (this.o0 != i) {
            this.o0 = i;
            requestLayout();
        }
    }

    void setMenuGravity(int i) {
        FrameLayout.LayoutParams layoutParams = this.p0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            setLayoutParams(layoutParams);
        }
    }
}
