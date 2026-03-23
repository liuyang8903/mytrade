package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.e12;
import defpackage.jv0;
import defpackage.lv0;
import defpackage.o22;
import defpackage.o50;
import defpackage.p50;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] m;
    protected int n;
    protected Context o;
    protected jv0 p;
    protected boolean q;
    protected String r;
    private View[] s;
    private HashMap t;

    public ConstraintHelper(Context context) {
        super(context);
        this.m = new int[32];
        this.q = false;
        this.s = null;
        this.t = new HashMap();
        this.o = context;
        l(null);
    }

    private void d(String str) {
        if (str == null || str.length() == 0 || this.o == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int j = j(trim);
        if (j != 0) {
            this.t.put(Integer.valueOf(j), trim);
            e(j);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void e(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.n + 1;
        int[] iArr = this.m;
        if (i2 > iArr.length) {
            this.m = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.m;
        int i3 = this.n;
        iArr2[i3] = i;
        this.n = i3 + 1;
    }

    private int[] h(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int j = j(str2.trim());
            if (j != 0) {
                iArr[i] = j;
                i++;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    private int i(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.o.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int j(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object g = constraintLayout.g(0, str);
            if (g instanceof Integer) {
                i = ((Integer) g).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = i(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = e12.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.o.getResources().getIdentifier(str, "id", this.o.getPackageName()) : i;
    }

    protected void f() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        g((ConstraintLayout) parent);
    }

    protected void g(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.n; i++) {
            View i2 = constraintLayout.i(this.m[i]);
            if (i2 != null) {
                i2.setVisibility(visibility);
                if (elevation > 0.0f) {
                    i2.setTranslationZ(i2.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.m, this.n);
    }

    protected View[] k(ConstraintLayout constraintLayout) {
        View[] viewArr = this.s;
        if (viewArr == null || viewArr.length != this.n) {
            this.s = new View[this.n];
        }
        for (int i = 0; i < this.n; i++) {
            this.s[i] = constraintLayout.i(this.m[i]);
        }
        return this.s;
    }

    protected void l(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.t1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.r = string;
                    setIds(string);
                }
            }
        }
    }

    public void m(c.a aVar, lv0 lv0Var, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        c.b bVar = aVar.d;
        int[] iArr = bVar.e0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f0;
            if (str != null && str.length() > 0) {
                c.b bVar2 = aVar.d;
                bVar2.e0 = h(this, bVar2.f0);
            }
        }
        lv0Var.b();
        if (aVar.d.e0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = aVar.d.e0;
            if (i >= iArr2.length) {
                return;
            }
            o50 o50Var = (o50) sparseArray.get(iArr2[i]);
            if (o50Var != null) {
                lv0Var.a(o50Var);
            }
            i++;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.r;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.q) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void r(p50 p50Var, jv0 jv0Var, SparseArray sparseArray) {
        jv0Var.b();
        for (int i = 0; i < this.n; i++) {
            jv0Var.a((o50) sparseArray.get(this.m[i]));
        }
    }

    public void s(ConstraintLayout constraintLayout) {
        String str;
        int i;
        if (isInEditMode()) {
            setIds(this.r);
        }
        jv0 jv0Var = this.p;
        if (jv0Var == null) {
            return;
        }
        jv0Var.b();
        for (int i2 = 0; i2 < this.n; i2++) {
            int i3 = this.m[i2];
            View i4 = constraintLayout.i(i3);
            if (i4 == null && (i = i(constraintLayout, (str = (String) this.t.get(Integer.valueOf(i3))))) != 0) {
                this.m[i2] = i;
                this.t.put(Integer.valueOf(i), str);
                i4 = constraintLayout.i(i);
            }
            if (i4 != null) {
                this.p.a(constraintLayout.j(i4));
            }
        }
        this.p.c(constraintLayout.o);
    }

    protected void setIds(String str) {
        this.r = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.n = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                d(str.substring(i));
                return;
            } else {
                d(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.r = null;
        this.n = 0;
        for (int i : iArr) {
            e(i);
        }
    }

    public void t() {
        if (this.p == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).n0 = (o50) this.p;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new int[32];
        this.q = false;
        this.s = null;
        this.t = new HashMap();
        this.o = context;
        l(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new int[32];
        this.q = false;
        this.s = null;
        this.t = new HashMap();
        this.o = context;
        l(attributeSet);
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void p(ConstraintLayout constraintLayout) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void n(o50 o50Var, boolean z) {
    }
}
