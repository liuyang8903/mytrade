package com.google.android.material.button;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import defpackage.c90;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.pt2;
import defpackage.rt2;
import defpackage.st2;
import defpackage.vc3;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialButtonGroup extends LinearLayout {
    private static final int w = lb2.w;
    private final List m;
    private final List n;
    private final b o;
    private final Comparator p;
    private Integer[] q;
    pt2 r;
    private rt2 s;
    private int t;
    private st2 u;
    private boolean v;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b implements MaterialButton.c {
        private b() {
        }

        @Override // com.google.android.material.button.MaterialButton.c
        public void a(MaterialButton materialButton, boolean z) {
            MaterialButtonGroup.this.invalidate();
        }
    }

    public MaterialButtonGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.F);
    }

    public static /* synthetic */ int a(MaterialButtonGroup materialButtonGroup, MaterialButton materialButton, MaterialButton materialButton2) {
        materialButtonGroup.getClass();
        int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return compareTo2 != 0 ? compareTo2 : Integer.compare(materialButtonGroup.indexOfChild(materialButton), materialButtonGroup.indexOfChild(materialButton2));
    }

    private void b() {
        int i;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i2 = firstVisibleChildIndex + 1; i2 < getChildCount(); i2++) {
            MaterialButton f = f(i2);
            MaterialButton f2 = f(i2 - 1);
            if (this.t <= 0) {
                i = Math.min(f.getStrokeWidth(), f2.getStrokeWidth());
                f.setShouldDrawSurfaceColorStroke(true);
                f2.setShouldDrawSurfaceColorStroke(true);
            } else {
                f.setShouldDrawSurfaceColorStroke(false);
                f2.setShouldDrawSurfaceColorStroke(false);
                i = 0;
            }
            LinearLayout.LayoutParams d = d(f);
            if (getOrientation() == 0) {
                d.setMarginEnd(0);
                d.setMarginStart(this.t - i);
                d.topMargin = 0;
            } else {
                d.bottomMargin = 0;
                d.topMargin = this.t - i;
                d.setMarginStart(0);
            }
            f.setLayoutParams(d);
        }
        m(firstVisibleChildIndex);
    }

    private void c() {
        if (this.u == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int i = Integer.MAX_VALUE;
        for (int i2 = firstVisibleChildIndex; i2 <= lastVisibleChildIndex; i2++) {
            if (j(i2)) {
                int e = e(i2);
                if (i2 != firstVisibleChildIndex && i2 != lastVisibleChildIndex) {
                    e /= 2;
                }
                i = Math.min(i, e);
            }
        }
        int i3 = firstVisibleChildIndex;
        while (i3 <= lastVisibleChildIndex) {
            if (j(i3)) {
                f(i3).setSizeChange(this.u);
                f(i3).setWidthChangeMax((i3 == firstVisibleChildIndex || i3 == lastVisibleChildIndex) ? i : i * 2);
            }
            i3++;
        }
    }

    private int e(int i) {
        if (!j(i) || this.u == null) {
            return 0;
        }
        int max = Math.max(0, this.u.c(f(i).getWidth()));
        MaterialButton i2 = i(i);
        int allowedWidthDecrease = i2 == null ? 0 : i2.getAllowedWidthDecrease();
        MaterialButton g = g(i);
        return Math.min(max, allowedWidthDecrease + (g != null ? g.getAllowedWidthDecrease() : 0));
    }

    private MaterialButton g(int i) {
        int childCount = getChildCount();
        do {
            i++;
            if (i >= childCount) {
                return null;
            }
        } while (!j(i));
        return f(i);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (j(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (j(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private rt2.b h(boolean z, boolean z2, int i) {
        rt2 rt2Var = this.s;
        if (rt2Var == null || (!z && !z2)) {
            rt2Var = (rt2) this.n.get(i);
        }
        return rt2Var == null ? new rt2.b((jp2) this.m.get(i)) : rt2Var.i();
    }

    private MaterialButton i(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (j(i2)) {
                return f(i2);
            }
        }
        return null;
    }

    private boolean j(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    private void l() {
        for (int i = 0; i < getChildCount(); i++) {
            f(i).p();
        }
    }

    private void m(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) f(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.setMarginEnd(0);
            layoutParams.setMarginStart(0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void n() {
        TreeMap treeMap = new TreeMap(this.p);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(f(i), Integer.valueOf(i));
        }
        this.q = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        l();
        this.v = true;
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.o);
        this.m.add(materialButton.getShapeAppearanceModel());
        this.n.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        n();
        super.dispatchDraw(canvas);
    }

    MaterialButton f(int i) {
        return (MaterialButton) getChildAt(i);
    }

    public st2 getButtonSizeChange() {
        return this.u;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.q;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public c90 getInnerCornerSize() {
        return this.r.e();
    }

    public pt2 getInnerCornerSizeStateList() {
        return this.r;
    }

    public jp2 getShapeAppearance() {
        rt2 rt2Var = this.s;
        if (rt2Var == null) {
            return null;
        }
        return rt2Var.c(true);
    }

    public int getSpacing() {
        return this.t;
    }

    public rt2 getStateListShapeAppearance() {
        return this.s;
    }

    void k(MaterialButton materialButton, int i) {
        int indexOfChild = indexOfChild(materialButton);
        if (indexOfChild < 0) {
            return;
        }
        MaterialButton i2 = i(indexOfChild);
        MaterialButton g = g(indexOfChild);
        if (i2 == null && g == null) {
            return;
        }
        if (i2 == null) {
            g.setDisplayedWidthDecrease(i);
        }
        if (g == null) {
            i2.setDisplayedWidthDecrease(i);
        }
        if (i2 == null || g == null) {
            return;
        }
        i2.setDisplayedWidthDecrease(i / 2);
        g.setDisplayedWidthDecrease((i + 1) / 2);
    }

    void o() {
        int i;
        if (!(this.r == null && this.s == null) && this.v) {
            this.v = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i2 = 0;
            while (i2 < childCount) {
                MaterialButton f = f(i2);
                if (f.getVisibility() != 8) {
                    boolean z = i2 == firstVisibleChildIndex;
                    boolean z2 = i2 == lastVisibleChildIndex;
                    rt2.b h = h(z, z2, i2);
                    boolean z3 = getOrientation() == 0;
                    boolean m = vc3.m(this);
                    if (z3) {
                        i = z ? 5 : 0;
                        if (z2) {
                            i |= 10;
                        }
                        if (m) {
                            i = rt2.h(i);
                        }
                    } else {
                        i = z ? 3 : 0;
                        if (z2) {
                            i |= 12;
                        }
                    }
                    rt2 j = h.n(this.r, ~i).j();
                    if (j.f()) {
                        f.setStateListShapeAppearanceModel(j);
                    } else {
                        f.setShapeAppearanceModel(j.c(true));
                    }
                }
                i2++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            l();
            c();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        o();
        b();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.m.remove(indexOfChild);
            this.n.remove(indexOfChild);
        }
        this.v = true;
        o();
        l();
        b();
    }

    public void setButtonSizeChange(st2 st2Var) {
        if (this.u != st2Var) {
            this.u = st2Var;
            c();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            f(i).setEnabled(z);
        }
    }

    public void setInnerCornerSize(c90 c90Var) {
        this.r = pt2.b(c90Var);
        this.v = true;
        o();
        invalidate();
    }

    public void setInnerCornerSizeStateList(pt2 pt2Var) {
        this.r = pt2Var;
        this.v = true;
        o();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.v = true;
        }
        super.setOrientation(i);
    }

    public void setShapeAppearance(jp2 jp2Var) {
        this.s = new rt2.b(jp2Var).j();
        this.v = true;
        o();
        invalidate();
    }

    public void setSpacing(int i) {
        this.t = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(rt2 rt2Var) {
        this.s = rt2Var;
        this.v = true;
        o();
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButtonGroup(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.button.MaterialButtonGroup.w
            android.content.Context r8 = defpackage.ej1.d(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.m = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.n = r8
            com.google.android.material.button.MaterialButtonGroup$b r8 = new com.google.android.material.button.MaterialButtonGroup$b
            r0 = 0
            r8.<init>()
            r7.o = r8
            ji1 r8 = new ji1
            r8.<init>()
            r7.p = r8
            r8 = 1
            r7.v = r8
            android.content.Context r0 = r7.getContext()
            int[] r2 = defpackage.tb2.V4
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = defpackage.z03.i(r0, r1, r2, r3, r4, r5)
            int r10 = defpackage.tb2.Y4
            boolean r1 = r9.hasValue(r10)
            if (r1 == 0) goto L46
            st2 r10 = defpackage.st2.b(r0, r9, r10)
            r7.u = r10
        L46:
            int r10 = defpackage.tb2.a5
            boolean r1 = r9.hasValue(r10)
            if (r1 == 0) goto L73
            rt2 r1 = defpackage.rt2.b(r0, r9, r10)
            r7.s = r1
            if (r1 != 0) goto L73
            rt2$b r1 = new rt2$b
            int r10 = r9.getResourceId(r10, r6)
            int r2 = defpackage.tb2.b5
            int r2 = r9.getResourceId(r2, r6)
            jp2$b r10 = defpackage.jp2.b(r0, r10, r2)
            jp2 r10 = r10.m()
            r1.<init>(r10)
            rt2 r10 = r1.j()
            r7.s = r10
        L73:
            int r10 = defpackage.tb2.Z4
            boolean r1 = r9.hasValue(r10)
            if (r1 == 0) goto L87
            c r1 = new c
            r2 = 0
            r1.<init>(r2)
            pt2 r10 = defpackage.pt2.c(r0, r9, r10, r1)
            r7.r = r10
        L87:
            int r10 = defpackage.tb2.X4
            int r10 = r9.getDimensionPixelSize(r10, r6)
            r7.t = r10
            r7.setChildrenDrawingOrderEnabled(r8)
            int r10 = defpackage.tb2.W4
            boolean r8 = r9.getBoolean(r10, r8)
            r7.setEnabled(r8)
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
