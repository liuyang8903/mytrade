package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b extends com.google.android.material.navigation.b {
    private int T;
    private final FrameLayout.LayoutParams U;

    public b(Context context) {
        super(context);
        this.T = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.U = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    private int o(int i, int i2, int i3) {
        int max = i2 / Math.max(1, i3);
        int i4 = this.T;
        if (i4 == -1) {
            i4 = View.MeasureSpec.getSize(i);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(i4, max), 0);
    }

    private int p(View view, int i, int i2) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i, i2);
        return view.getMeasuredHeight();
    }

    private int q(int i, int i2, int i3, View view) {
        int o = view == null ? o(i, i2, i3) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != view) {
                i4 += p(childAt, i, o);
            }
        }
        return i4;
    }

    private int r(int i, int i2, int i3) {
        int i4;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            i4 = p(childAt, i, o(i, i2, i3));
            i2 -= i4;
            i3--;
        } else {
            i4 = 0;
        }
        return i4 + q(i, i2, i3, childAt);
    }

    @Override // com.google.android.material.navigation.b
    protected com.google.android.material.navigation.a g(Context context) {
        return new a(context);
    }

    public int getItemMinimumHeight() {
        return this.T;
    }

    int getMenuGravity() {
        return this.U.gravity;
    }

    boolean n() {
        return (this.U.gravity & 112) == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i6;
                childAt.layout(0, i6, i5, measuredHeight);
                i6 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = getMenu().G().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSizeAndState((size2 <= 1 || !h(getLabelVisibilityMode(), size2)) ? q(i, size, size2, null) : r(i, size, size2), i2, 0));
    }

    public void setItemMinimumHeight(int i) {
        if (this.T != i) {
            this.T = i;
            requestLayout();
        }
    }

    void setMenuGravity(int i) {
        FrameLayout.LayoutParams layoutParams = this.U;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            setLayoutParams(layoutParams);
        }
    }
}
