package com.google.android.material.dockedtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.e0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.bf3;
import defpackage.ej1;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n51;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.yi1;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DockedToolbarLayout extends FrameLayout {
    private static final int o = lb2.t;
    private Boolean m;
    private Boolean n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements vc3.d {
        a() {
        }

        @Override // vc3.d
        public bf3 a(View view, bf3 bf3Var, vc3.e eVar) {
            if (DockedToolbarLayout.this.m != null && DockedToolbarLayout.this.n != null && !DockedToolbarLayout.this.m.booleanValue() && !DockedToolbarLayout.this.n.booleanValue()) {
                return bf3Var;
            }
            n51 f = bf3Var.f(bf3.p.e() | bf3.p.a() | bf3.p.b());
            int i = f.d;
            int i2 = f.b;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = (DockedToolbarLayout.this.d(layoutParams, 48) && DockedToolbarLayout.this.m == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i2 : 0;
            int i4 = (DockedToolbarLayout.this.d(layoutParams, 80) && DockedToolbarLayout.this.n == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i : 0;
            if (DockedToolbarLayout.this.n != null) {
                if (!DockedToolbarLayout.this.n.booleanValue()) {
                    i = 0;
                }
                i4 = i;
            }
            if (DockedToolbarLayout.this.m != null) {
                if (!DockedToolbarLayout.this.m.booleanValue()) {
                    i2 = 0;
                }
                i3 = i2;
            }
            eVar.b += i3;
            eVar.d += i4;
            eVar.a(view);
            return bf3Var;
        }
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(ViewGroup.LayoutParams layoutParams, int i) {
        return layoutParams instanceof CoordinatorLayout.e ? (((CoordinatorLayout.e) layoutParams).c & i) == i : (layoutParams instanceof FrameLayout.LayoutParams) && (((FrameLayout.LayoutParams) layoutParams).gravity & i) == i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            int childCount = getChildCount();
            int max = Math.max(getMeasuredHeight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
            for (int i3 = 0; i3 < childCount; i3++) {
                measureChild(getChildAt(i3), i, View.MeasureSpec.makeMeasureSpec(max, 1073741824));
            }
            setMeasuredDimension(getMeasuredWidth(), max);
        }
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, o);
    }

    public DockedToolbarLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(ej1.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        e0 j = z03.j(context2, attributeSet, tb2.Z2, i, i2, new int[0]);
        int i3 = tb2.a3;
        if (j.s(i3)) {
            int b = j.b(i3, 0);
            yi1 yi1Var = new yi1(jp2.e(context2, attributeSet, i, i2).m());
            yi1Var.i0(ColorStateList.valueOf(b));
            setBackground(yi1Var);
        }
        int i4 = tb2.c3;
        if (j.s(i4)) {
            this.m = Boolean.valueOf(j.a(i4, true));
        }
        int i5 = tb2.b3;
        if (j.s(i5)) {
            this.n = Boolean.valueOf(j.a(i5, true));
        }
        vc3.e(this, new a());
        setImportantForAccessibility(1);
        j.x();
    }
}
