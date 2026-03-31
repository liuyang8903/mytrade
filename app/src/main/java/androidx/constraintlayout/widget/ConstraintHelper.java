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
import defpackage.oa2;
import defpackage.v60;
import defpackage.w60;
import defpackage.wz0;
import defpackage.yb2;
import defpackage.yz0;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] m;
    protected int n;
    protected Context o;
    protected wz0 p;
    protected boolean q;
    protected String r;
    protected String s;
    private View[] t;
    protected HashMap u;

    public ConstraintHelper(Context context) {
        super(context);
        this.m = new int[32];
        this.q = false;
        this.t = null;
        this.u = new HashMap();
        this.o = context;
        n(null);
    }

    private void d(String str) {
        if (str == null || str.length() == 0 || this.o == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int l = l(trim);
        if (l != 0) {
            this.u.put(Integer.valueOf(l), trim);
            e(l);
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

    private void f(String str) {
        if (str == null || str.length() == 0 || this.o == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).b0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    e(childAt.getId());
                }
            }
        }
    }

    private int[] j(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int l = l(str2.trim());
            if (l != 0) {
                iArr[i] = l;
                i++;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    private int k(ConstraintLayout constraintLayout, String str) {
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

    private int l(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object g = constraintLayout.g(0, str);
            if (g instanceof Integer) {
                i = ((Integer) g).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = k(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = oa2.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.o.getResources().getIdentifier(str, "id", this.o.getPackageName()) : i;
    }

    protected void g() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        h((ConstraintLayout) parent);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.m, this.n);
    }

    protected void h(ConstraintLayout constraintLayout) {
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

    protected View[] m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.t;
        if (viewArr == null || viewArr.length != this.n) {
            this.t = new View[this.n];
        }
        for (int i = 0; i < this.n; i++) {
            this.t[i] = constraintLayout.i(this.m[i]);
        }
        return this.t;
    }

    protected void n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.w1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.U1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.r = string;
                    setIds(string);
                } else if (index == yb2.V1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.s = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void o(c.a aVar, yz0 yz0Var, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        c.b bVar = aVar.e;
        int[] iArr = bVar.j0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.k0;
            if (str != null && str.length() > 0) {
                c.b bVar2 = aVar.e;
                bVar2.j0 = j(this, bVar2.k0);
            }
        }
        yz0Var.b();
        if (aVar.e.j0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = aVar.e.j0;
            if (i >= iArr2.length) {
                return;
            }
            v60 v60Var = (v60) sparseArray.get(iArr2[i]);
            if (v60Var != null) {
                yz0Var.a(v60Var);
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
        String str2 = this.s;
        if (str2 != null) {
            setReferenceTags(str2);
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

    protected void setReferenceTags(String str) {
        this.s = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.n = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                f(str.substring(i));
                return;
            } else {
                f(str.substring(i, indexOf));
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

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.r == null) {
            e(i);
        }
    }

    public void t(w60 w60Var, wz0 wz0Var, SparseArray sparseArray) {
        wz0Var.b();
        for (int i = 0; i < this.n; i++) {
            wz0Var.a((v60) sparseArray.get(this.m[i]));
        }
    }

    public void u(ConstraintLayout constraintLayout) {
        String str;
        int k;
        if (isInEditMode()) {
            setIds(this.r);
        }
        wz0 wz0Var = this.p;
        if (wz0Var == null) {
            return;
        }
        wz0Var.b();
        for (int i = 0; i < this.n; i++) {
            int i2 = this.m[i];
            View i3 = constraintLayout.i(i2);
            if (i3 == null && (k = k(constraintLayout, (str = (String) this.u.get(Integer.valueOf(i2))))) != 0) {
                this.m[i] = k;
                this.u.put(Integer.valueOf(k), str);
                i3 = constraintLayout.i(k);
            }
            if (i3 != null) {
                this.p.a(constraintLayout.p(i3));
            }
        }
        this.p.c(constraintLayout.o);
    }

    public void v() {
        if (this.p == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).u0 = (v60) this.p;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new int[32];
        this.q = false;
        this.t = null;
        this.u = new HashMap();
        this.o = context;
        n(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new int[32];
        this.q = false;
        this.t = null;
        this.u = new HashMap();
        this.o = context;
        n(attributeSet);
    }

    protected void i(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void r(ConstraintLayout constraintLayout) {
    }

    public void s(ConstraintLayout constraintLayout) {
    }

    public void p(v60 v60Var, boolean z) {
    }
}
