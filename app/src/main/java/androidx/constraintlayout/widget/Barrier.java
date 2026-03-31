package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.v60;
import defpackage.w60;
import defpackage.xb;
import defpackage.yb2;
import defpackage.yz0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    private int v;
    private int w;
    private xb x;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void w(v60 v60Var, int i, boolean z) {
        this.w = i;
        if (z) {
            int i2 = this.v;
            if (i2 == 5) {
                this.w = 1;
            } else if (i2 == 6) {
                this.w = 0;
            }
        } else {
            int i3 = this.v;
            if (i3 == 5) {
                this.w = 0;
            } else if (i3 == 6) {
                this.w = 1;
            }
        }
        if (v60Var instanceof xb) {
            ((xb) v60Var).v1(this.w);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.x.p1();
    }

    public int getMargin() {
        return this.x.r1();
    }

    public int getType() {
        return this.v;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        this.x = new xb();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.w1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.M1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.L1) {
                    this.x.u1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == yb2.N1) {
                    this.x.w1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.p = this.x;
        v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void o(c.a aVar, yz0 yz0Var, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.o(aVar, yz0Var, layoutParams, sparseArray);
        if (yz0Var instanceof xb) {
            xb xbVar = (xb) yz0Var;
            w(xbVar, aVar.e.g0, ((w60) yz0Var.L()).K1());
            xbVar.u1(aVar.e.o0);
            xbVar.w1(aVar.e.h0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(v60 v60Var, boolean z) {
        w(v60Var, this.v, z);
    }

    public void setAllowsGoneWidget(boolean z) {
        this.x.u1(z);
    }

    public void setDpMargin(int i) {
        this.x.w1((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.x.w1(i);
    }

    public void setType(int i) {
        this.v = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }
}
