package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.e0;
import defpackage.a7;
import defpackage.az2;
import defpackage.b12;
import defpackage.b22;
import defpackage.bd1;
import defpackage.c02;
import defpackage.cd1;
import defpackage.f5;
import defpackage.g03;
import defpackage.gd1;
import defpackage.j22;
import defpackage.j5;
import defpackage.lf0;
import defpackage.n40;
import defpackage.w12;
import defpackage.xf0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    private static final int K = b22.F;
    private static final int[] L = {c02.u0};
    private static final int[] M;
    private static final int[][] N;
    private static final int O;
    ColorStateList A;
    ColorStateList B;
    private PorterDuff.Mode C;
    private int D;
    private int[] E;
    private boolean F;
    private CharSequence G;
    private CompoundButton.OnCheckedChangeListener H;
    private final j5 I;
    private final f5 J;
    private final LinkedHashSet q;
    private final LinkedHashSet r;
    private ColorStateList s;
    private boolean t;
    private boolean u;
    private boolean v;
    private CharSequence w;
    private Drawable x;
    private Drawable y;
    private boolean z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i = this.m;
            return i != 1 ? i != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.m));
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.m = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends f5 {
        a() {
        }

        @Override // defpackage.f5
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.A;
            if (colorStateList != null) {
                lf0.o(drawable, colorStateList);
            }
        }

        @Override // defpackage.f5
        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.A;
            if (colorStateList != null) {
                lf0.n(drawable, colorStateList.getColorForState(materialCheckBox.E, MaterialCheckBox.this.A.getDefaultColor()));
            }
        }
    }

    static {
        int i = c02.t0;
        M = new int[]{i};
        N = new int[][]{new int[]{R.attr.state_enabled, i}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        O = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.j);
    }

    private boolean c(e0 e0Var) {
        return e0Var.n(j22.R5, 0) == O && e0Var.n(j22.S5, 0) == 0;
    }

    private void e() {
        this.x = xf0.d(this.x, this.A, n40.c(this));
        this.y = xf0.d(this.y, this.B, this.C);
        g();
        h();
        super.setButtonDrawable(xf0.a(this.x, this.y));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.G != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        j5 j5Var;
        if (this.z) {
            j5 j5Var2 = this.I;
            if (j5Var2 != null) {
                j5Var2.g(this.J);
                this.I.c(this.J);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.x;
                if (!(drawable instanceof AnimatedStateListDrawable) || (j5Var = this.I) == null) {
                    return;
                }
                int i = b12.b;
                int i2 = b12.u0;
                ((AnimatedStateListDrawable) drawable).addTransition(i, i2, j5Var, false);
                ((AnimatedStateListDrawable) this.x).addTransition(b12.j, i2, this.I, false);
            }
        }
    }

    private String getButtonStateDescription() {
        int i = this.D;
        return i == 1 ? getResources().getString(w12.q) : i == 0 ? getResources().getString(w12.s) : getResources().getString(w12.r);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.s == null) {
            int[][] iArr = N;
            int[] iArr2 = new int[iArr.length];
            int d = gd1.d(this, c02.o);
            int d2 = gd1.d(this, c02.q);
            int d3 = gd1.d(this, c02.w);
            int d4 = gd1.d(this, c02.s);
            iArr2[0] = gd1.k(d3, d2, 1.0f);
            iArr2[1] = gd1.k(d3, d, 1.0f);
            iArr2[2] = gd1.k(d3, d4, 0.54f);
            iArr2[3] = gd1.k(d3, d4, 0.38f);
            iArr2[4] = gd1.k(d3, d4, 0.38f);
            this.s = new ColorStateList(iArr, iArr2);
        }
        return this.s;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.A;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.x;
        if (drawable != null && (colorStateList2 = this.A) != null) {
            lf0.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.y;
        if (drawable2 == null || (colorStateList = this.B) == null) {
            return;
        }
        lf0.o(drawable2, colorStateList);
    }

    public boolean d() {
        return this.v;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.x;
    }

    public Drawable getButtonIconDrawable() {
        return this.y;
    }

    public ColorStateList getButtonIconTintList() {
        return this.B;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.C;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.A;
    }

    public int getCheckedState() {
        return this.D;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.w;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.D == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.t && this.A == null && this.B == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, L);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, M);
        }
        this.E = xf0.f(onCreateDrawableState);
        i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable a2;
        if (!this.u || !TextUtils.isEmpty(getText()) || (a2 = n40.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - a2.getIntrinsicWidth()) / 2) * (az2.o(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a2.getBounds();
            lf0.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.w));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.m);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.m = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a7.b(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.y = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(a7.b(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.B == colorStateList) {
            return;
        }
        this.B = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.C == mode) {
            return;
        }
        this.C = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.A == colorStateList) {
            return;
        }
        this.A = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.u = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        Object systemService;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.D != i) {
            this.D = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            f();
            if (this.F) {
                return;
            }
            this.F = true;
            LinkedHashSet linkedHashSet = this.r;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    g03.a(it.next());
                    throw null;
                }
            }
            if (this.D != 2 && (onCheckedChangeListener = this.H) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = getContext().getSystemService((Class<Object>) bd1.a());
                AutofillManager a2 = cd1.a(systemService);
                if (a2 != null) {
                    a2.notifyValueChanged(this);
                }
            }
            this.F = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.w = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        refreshDrawableState();
        Iterator it = this.q.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.H = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.G = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.t = z;
        if (z) {
            n40.d(this, getMaterialThemeColorsTintList());
        } else {
            n40.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialCheckBox(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.checkbox.MaterialCheckBox.K
            android.content.Context r8 = defpackage.qd1.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.q = r8
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.r = r8
            android.content.Context r8 = r7.getContext()
            int r0 = defpackage.t02.h
            j5 r8 = defpackage.j5.a(r8, r0)
            r7.I = r8
            com.google.android.material.checkbox.MaterialCheckBox$a r8 = new com.google.android.material.checkbox.MaterialCheckBox$a
            r8.<init>()
            r7.J = r8
            android.content.Context r0 = r7.getContext()
            android.graphics.drawable.Drawable r8 = defpackage.n40.a(r7)
            r7.x = r8
            android.content.res.ColorStateList r8 = r7.getSuperButtonTintList()
            r7.A = r8
            r8 = 0
            r7.setSupportButtonTintList(r8)
            int[] r2 = defpackage.j22.Q5
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r9
            r3 = r10
            androidx.appcompat.widget.e0 r9 = defpackage.xo2.j(r0, r1, r2, r3, r4, r5)
            int r10 = defpackage.j22.T5
            android.graphics.drawable.Drawable r10 = r9.g(r10)
            r7.y = r10
            android.graphics.drawable.Drawable r10 = r7.x
            r1 = 1
            if (r10 == 0) goto L7b
            boolean r10 = defpackage.xo2.g(r0)
            if (r10 == 0) goto L7b
            boolean r10 = r7.c(r9)
            if (r10 == 0) goto L7b
            super.setButtonDrawable(r8)
            int r8 = defpackage.t02.g
            android.graphics.drawable.Drawable r8 = defpackage.a7.b(r0, r8)
            r7.x = r8
            r7.z = r1
            android.graphics.drawable.Drawable r8 = r7.y
            if (r8 != 0) goto L7b
            int r8 = defpackage.t02.i
            android.graphics.drawable.Drawable r8 = defpackage.a7.b(r0, r8)
            r7.y = r8
        L7b:
            int r8 = defpackage.j22.U5
            android.content.res.ColorStateList r8 = defpackage.md1.b(r0, r9, r8)
            r7.B = r8
            int r8 = defpackage.j22.V5
            r10 = -1
            int r8 = r9.k(r8, r10)
            android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r8 = defpackage.az2.p(r8, r10)
            r7.C = r8
            int r8 = defpackage.j22.a6
            boolean r8 = r9.a(r8, r6)
            r7.t = r8
            int r8 = defpackage.j22.W5
            boolean r8 = r9.a(r8, r1)
            r7.u = r8
            int r8 = defpackage.j22.Z5
            boolean r8 = r9.a(r8, r6)
            r7.v = r8
            int r8 = defpackage.j22.Y5
            java.lang.CharSequence r8 = r9.p(r8)
            r7.w = r8
            int r8 = defpackage.j22.X5
            boolean r10 = r9.s(r8)
            if (r10 == 0) goto Lc1
            int r8 = r9.k(r8, r6)
            r7.setCheckedState(r8)
        Lc1:
            r9.x()
            r7.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.x = drawable;
        this.z = false;
        e();
    }

    private void i() {
    }
}
