package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import androidx.transition.w;
import defpackage.a7;
import defpackage.c1;
import defpackage.gs1;
import defpackage.jp2;
import defpackage.m92;
import defpackage.n92;
import defpackage.o32;
import defpackage.q03;
import defpackage.q5;
import defpackage.rm1;
import defpackage.s32;
import defpackage.xa2;
import defpackage.yi1;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class e extends ViewGroup implements k {
    private static final int[] l0 = {R.attr.state_checked};
    private static final int[] m0 = {-16842910};
    private int A;
    private int B;
    private int C;
    private boolean D;
    private Drawable E;
    private ColorStateList F;
    private int G;
    private final SparseArray H;
    private int I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private jp2 U;
    private boolean V;
    private ColorStateList W;
    private NavigationBarPresenter a0;
    private d b0;
    private boolean c0;
    private boolean d0;
    private int e0;
    private int f0;
    private boolean g0;
    private MenuItem h0;
    private int i0;
    private boolean j0;
    private final Rect k0;
    private final TransitionSet m;
    private final View.OnClickListener n;
    private o32 o;
    private final SparseArray p;
    private int q;
    private int r;
    private gs1[] s;
    private int t;
    private int u;
    private ColorStateList v;
    private int w;
    private ColorStateList x;
    private final ColorStateList y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g itemData = ((c) view).getItemData();
            boolean e = e.this.b0.e(itemData, e.this.a0, 0);
            if (itemData == null || !itemData.isCheckable()) {
                return;
            }
            if (!e || itemData.isChecked()) {
                e.this.setCheckedItem(itemData);
            }
        }
    }

    public e(Context context) {
        super(context);
        this.p = new SparseArray();
        this.t = -1;
        this.u = -1;
        this.H = new SparseArray();
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.T = 49;
        this.V = false;
        this.e0 = 1;
        this.f0 = 0;
        this.h0 = null;
        this.i0 = 7;
        this.j0 = false;
        this.k0 = new Rect();
        this.y = e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.m = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.m = autoTransition;
            autoTransition.D0(0);
            autoTransition.x(TextView.class, true);
            autoTransition.k0(rm1.f(getContext(), m92.Y, getResources().getInteger(xa2.b)));
            autoTransition.m0(rm1.g(getContext(), m92.h0, q5.b));
            autoTransition.v0(new q03());
        }
        this.n = new a();
        setImportantForAccessibility(1);
    }

    private Drawable f() {
        if (this.U == null || this.W == null) {
            return null;
        }
        yi1 yi1Var = new yi1(this.U);
        yi1Var.i0(this.W);
        return yi1Var;
    }

    private c g(int i, g gVar, boolean z, boolean z2) {
        this.a0.k(true);
        gVar.setCheckable(true);
        this.a0.k(false);
        c newItem = getNewItem();
        newItem.setShifting(z);
        newItem.setLabelMaxLines(this.e0);
        newItem.setIconTintList(this.v);
        newItem.setIconSize(this.w);
        newItem.setTextColor(this.y);
        newItem.setTextAppearanceInactive(this.z);
        newItem.setTextAppearanceActive(this.A);
        newItem.setHorizontalTextAppearanceInactive(this.B);
        newItem.setHorizontalTextAppearanceActive(this.C);
        newItem.setTextAppearanceActiveBoldEnabled(this.D);
        newItem.setTextColor(this.x);
        int i2 = this.I;
        if (i2 != -1) {
            newItem.setItemPaddingTop(i2);
        }
        int i3 = this.J;
        if (i3 != -1) {
            newItem.setItemPaddingBottom(i3);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.c0);
        newItem.setLabelFontScalingEnabled(this.d0);
        int i4 = this.K;
        if (i4 != -1) {
            newItem.setActiveIndicatorLabelPadding(i4);
        }
        int i5 = this.L;
        if (i5 != -1) {
            newItem.setIconLabelHorizontalSpacing(i5);
        }
        newItem.setActiveIndicatorWidth(this.N);
        newItem.setActiveIndicatorHeight(this.O);
        newItem.setActiveIndicatorExpandedWidth(this.P);
        newItem.setActiveIndicatorExpandedHeight(this.Q);
        newItem.setActiveIndicatorMarginHorizontal(this.R);
        newItem.setItemGravity(this.T);
        newItem.setActiveIndicatorExpandedPadding(this.k0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.S);
        newItem.setActiveIndicatorDrawable(f());
        newItem.setActiveIndicatorResizeable(this.V);
        newItem.setActiveIndicatorEnabled(this.M);
        Drawable drawable = this.E;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.G);
        }
        newItem.setItemRippleColor(this.F);
        newItem.setLabelVisibilityMode(this.q);
        newItem.setItemIconGravity(this.r);
        newItem.setOnlyShowWhenExpanded(z2);
        newItem.setExpanded(this.g0);
        newItem.d(gVar, 0);
        newItem.setItemPosition(i);
        int itemId = gVar.getItemId();
        newItem.setOnTouchListener((View.OnTouchListener) this.p.get(itemId));
        newItem.setOnClickListener(this.n);
        int i6 = this.t;
        if (i6 != 0 && itemId == i6) {
            this.u = i;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.i0, this.b0.d());
    }

    private c getNewItem() {
        o32 o32Var = this.o;
        c cVar = o32Var != null ? (c) o32Var.b() : null;
        return cVar == null ? h(getContext()) : cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean i() {
        /*
            r5 = this;
            gs1[] r0 = r5.s
            r1 = 0
            if (r0 == 0) goto L6d
            com.google.android.material.navigation.d r0 = r5.b0
            if (r0 == 0) goto L6d
            int r0 = r0.g()
            gs1[] r2 = r5.s
            int r2 = r2.length
            if (r0 == r2) goto L13
            goto L6d
        L13:
            r0 = r1
        L14:
            gs1[] r2 = r5.s
            int r2 = r2.length
            r3 = 1
            if (r0 >= r2) goto L6c
            com.google.android.material.navigation.d r2 = r5.b0
            android.view.MenuItem r2 = r2.b(r0)
            boolean r2 = r2 instanceof com.google.android.material.navigation.a
            if (r2 == 0) goto L2d
            gs1[] r2 = r5.s
            r2 = r2[r0]
            boolean r2 = r2 instanceof com.google.android.material.navigation.b
            if (r2 != 0) goto L2d
            return r1
        L2d:
            com.google.android.material.navigation.d r2 = r5.b0
            android.view.MenuItem r2 = r2.b(r0)
            boolean r2 = r2.hasSubMenu()
            if (r2 == 0) goto L43
            gs1[] r2 = r5.s
            r2 = r2[r0]
            boolean r2 = r2 instanceof com.google.android.material.navigation.f
            if (r2 != 0) goto L43
            r2 = r3
            goto L44
        L43:
            r2 = r1
        L44:
            com.google.android.material.navigation.d r4 = r5.b0
            android.view.MenuItem r4 = r4.b(r0)
            boolean r4 = r4.hasSubMenu()
            if (r4 != 0) goto L59
            gs1[] r4 = r5.s
            r4 = r4[r0]
            boolean r4 = r4 instanceof com.google.android.material.navigation.c
            if (r4 != 0) goto L59
            goto L5a
        L59:
            r3 = r1
        L5a:
            com.google.android.material.navigation.d r4 = r5.b0
            android.view.MenuItem r4 = r4.b(r0)
            boolean r4 = r4 instanceof com.google.android.material.navigation.a
            if (r4 != 0) goto L69
            if (r2 != 0) goto L68
            if (r3 == 0) goto L69
        L68:
            return r1
        L69:
            int r0 = r0 + 1
            goto L14
        L6c:
            return r3
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.e.i():boolean");
    }

    private boolean k(int i) {
        return i != -1;
    }

    private void l() {
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr == null || this.o == null) {
            return;
        }
        for (gs1 gs1Var : gs1VarArr) {
            if (gs1Var instanceof c) {
                c cVar = (c) gs1Var;
                this.o.a(cVar);
                cVar.g();
            }
        }
    }

    private void m() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.b0.g(); i++) {
            hashSet.add(Integer.valueOf(this.b0.b(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            int keyAt = this.H.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.H.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(c cVar) {
        com.google.android.material.badge.a aVar;
        int id = cVar.getId();
        if (k(id) && (aVar = (com.google.android.material.badge.a) this.H.get(id)) != null) {
            cVar.setBadge(aVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.b0 = new d(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d() {
        c cVar;
        removeAllViews();
        l();
        this.a0.k(true);
        this.b0.f();
        this.a0.k(false);
        int a2 = this.b0.a();
        if (a2 == 0) {
            this.t = 0;
            this.u = 0;
            this.s = null;
            this.o = null;
            return;
        }
        if (this.o == null || this.f0 != a2) {
            this.f0 = a2;
            this.o = new s32(a2);
        }
        m();
        int g = this.b0.g();
        this.s = new gs1[g];
        boolean j = j(this.q, getCurrentVisibleContentItemCount());
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < g; i3++) {
            MenuItem b = this.b0.b(i3);
            boolean z = b instanceof com.google.android.material.navigation.a;
            if (z) {
                b bVar = new b(getContext());
                bVar.setOnlyShowWhenExpanded(true);
                bVar.setDividersEnabled(this.j0);
                cVar = bVar;
            } else if (b.hasSubMenu()) {
                if (i > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                f fVar = new f(getContext());
                int i4 = this.C;
                if (i4 == 0) {
                    i4 = this.A;
                }
                fVar.setTextAppearance(i4);
                fVar.setTextColor(this.x);
                fVar.setOnlyShowWhenExpanded(true);
                fVar.d((g) b, 0);
                i = b.getSubMenu().size();
                cVar = fVar;
            } else if (i > 0) {
                i--;
                cVar = g(i3, (g) b, j, true);
            } else {
                g gVar = (g) b;
                boolean z2 = i2 >= this.i0;
                i2++;
                cVar = g(i3, gVar, j, z2);
            }
            if (!z && b.isCheckable() && this.u == -1) {
                this.u = i3;
            }
            this.s[i3] = cVar;
            addView(cVar);
        }
        int min = Math.min(g - 1, this.u);
        this.u = min;
        setCheckedItem(this.s[min].getItemData());
    }

    public ColorStateList e(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = a7.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(n92.w, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = m0;
        return new ColorStateList(new int[][]{iArr, l0, ViewGroup.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public int getActiveIndicatorLabelPadding() {
        return this.K;
    }

    SparseArray<com.google.android.material.badge.a> getBadgeDrawables() {
        return this.H;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.g0 ? this.b0.c() : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.C;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.B;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.L;
    }

    public ColorStateList getIconTintList() {
        return this.v;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.W;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.M;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.Q;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.S;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.P;
    }

    public int getItemActiveIndicatorHeight() {
        return this.O;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.R;
    }

    public jp2 getItemActiveIndicatorShapeAppearance() {
        return this.U;
    }

    public int getItemActiveIndicatorWidth() {
        return this.N;
    }

    public Drawable getItemBackground() {
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null && gs1VarArr.length > 0) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    return ((c) gs1Var).getBackground();
                }
            }
        }
        return this.E;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.G;
    }

    public int getItemGravity() {
        return this.T;
    }

    public int getItemIconGravity() {
        return this.r;
    }

    public int getItemIconSize() {
        return this.w;
    }

    public int getItemPaddingBottom() {
        return this.J;
    }

    public int getItemPaddingTop() {
        return this.I;
    }

    public ColorStateList getItemRippleColor() {
        return this.F;
    }

    public int getItemTextAppearanceActive() {
        return this.A;
    }

    public int getItemTextAppearanceInactive() {
        return this.z;
    }

    public ColorStateList getItemTextColor() {
        return this.x;
    }

    public int getLabelMaxLines() {
        return this.e0;
    }

    public int getLabelVisibilityMode() {
        return this.q;
    }

    protected d getMenu() {
        return this.b0;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.d0;
    }

    public int getSelectedItemId() {
        return this.t;
    }

    protected int getSelectedItemPosition() {
        return this.u;
    }

    public int getWindowAnimations() {
        return 0;
    }

    protected abstract c h(Context context);

    protected boolean j(int i, int i2) {
        return i == -1 ? i2 > 3 : i == 0;
    }

    void n(SparseArray sparseArray) {
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            if (this.H.indexOfKey(keyAt) < 0) {
                this.H.append(keyAt, (com.google.android.material.badge.a) sparseArray.get(keyAt));
            }
        }
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    c cVar = (c) gs1Var;
                    com.google.android.material.badge.a aVar = (com.google.android.material.badge.a) this.H.get(cVar.getId());
                    if (aVar != null) {
                        cVar.setBadge(aVar);
                    }
                }
            }
        }
    }

    public void o(int i, int i2, int i3, int i4) {
        Rect rect = this.k0;
        rect.left = i;
        rect.top = i2;
        rect.right = i3;
        rect.bottom = i4;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorExpandedPadding(this.k0);
                }
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c1.b1(accessibilityNodeInfo).w0(c1.f.b(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    void p(int i) {
        int g = this.b0.g();
        for (int i2 = 0; i2 < g; i2++) {
            MenuItem b = this.b0.b(i2);
            if (i == b.getItemId()) {
                this.t = i;
                this.u = i2;
                setCheckedItem(b);
                return;
            }
        }
    }

    public void q(int i) {
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).A(i);
                }
            }
        }
    }

    public void r() {
        TransitionSet transitionSet;
        if (this.b0 == null || this.s == null) {
            return;
        }
        this.a0.k(true);
        this.b0.f();
        this.a0.k(false);
        if (!i()) {
            d();
            return;
        }
        int i = this.t;
        int g = this.b0.g();
        for (int i2 = 0; i2 < g; i2++) {
            MenuItem b = this.b0.b(i2);
            if (b.isChecked()) {
                setCheckedItem(b);
                this.t = b.getItemId();
                this.u = i2;
            }
        }
        if (i != this.t && (transitionSet = this.m) != null) {
            w.a(this, transitionSet);
        }
        boolean j = j(this.q, getCurrentVisibleContentItemCount());
        for (int i3 = 0; i3 < g; i3++) {
            this.a0.k(true);
            this.s[i3].setExpanded(this.g0);
            gs1 gs1Var = this.s[i3];
            if (gs1Var instanceof c) {
                c cVar = (c) gs1Var;
                cVar.setLabelVisibilityMode(this.q);
                cVar.setItemIconGravity(this.r);
                cVar.setItemGravity(this.T);
                cVar.setShifting(j);
            }
            if (this.b0.b(i3) instanceof g) {
                this.s[i3].d((g) this.b0.b(i3), 0);
            }
            this.a0.k(false);
        }
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.K = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorLabelPadding(i);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.h0 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.h0;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.h0.setChecked(false);
        }
        menuItem.setChecked(true);
        this.h0 = menuItem;
    }

    public void setCollapsedMaxItemCount(int i) {
        this.i0 = i;
    }

    public void setExpanded(boolean z) {
        this.g0 = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                gs1Var.setExpanded(z);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.C = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setHorizontalTextAppearanceActive(i);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.B = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setHorizontalTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.L = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setIconLabelHorizontalSpacing(i);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.v = colorStateList;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.W = colorStateList;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorDrawable(f());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.M = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorEnabled(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.Q = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorExpandedHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.S = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorExpandedMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.P = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorExpandedWidth(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.O = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.R = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorMarginHorizontal(i);
                }
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z) {
        this.V = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorResizeable(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(jp2 jp2Var) {
        this.U = jp2Var;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorDrawable(f());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.N = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setActiveIndicatorWidth(i);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.E = drawable;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.G = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemBackground(i);
                }
            }
        }
    }

    public void setItemGravity(int i) {
        this.T = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemGravity(i);
                }
            }
        }
    }

    public void setItemIconGravity(int i) {
        this.r = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemIconGravity(i);
                }
            }
        }
    }

    public void setItemIconSize(int i) {
        this.w = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setIconSize(i);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.J = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemPaddingBottom(this.J);
                }
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.I = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemPaddingTop(i);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.A = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setTextAppearanceActive(i);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.D = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setTextAppearanceActiveBoldEnabled(z);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.z = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.x = colorStateList;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.d0 = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setLabelFontScalingEnabled(z);
                }
            }
        }
    }

    public void setLabelMaxLines(int i) {
        this.e0 = i;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setLabelMaxLines(i);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.q = i;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z) {
        this.c0 = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof c) {
                    ((c) gs1Var).setMeasureBottomPaddingFromLabelBaseline(z);
                }
            }
        }
    }

    public void setPresenter(NavigationBarPresenter navigationBarPresenter) {
        this.a0 = navigationBarPresenter;
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        gs1[] gs1VarArr = this.s;
        if (gs1VarArr != null) {
            for (gs1 gs1Var : gs1VarArr) {
                if (gs1Var instanceof b) {
                    ((b) gs1Var).setDividersEnabled(z);
                }
            }
        }
    }
}
