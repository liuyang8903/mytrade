package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.lv0;
import defpackage.o22;
import defpackage.o50;
import defpackage.p50;
import defpackage.tb;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    private int u;
    private int v;
    private tb w;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void v(o50 o50Var, int i, boolean z) {
        this.v = i;
        if (z) {
            int i2 = this.u;
            if (i2 == 5) {
                this.v = 1;
            } else if (i2 == 6) {
                this.v = 0;
            }
        } else {
            int i3 = this.u;
            if (i3 == 5) {
                this.v = 0;
            } else if (i3 == 6) {
                this.v = 1;
            }
        }
        if (o50Var instanceof tb) {
            ((tb) o50Var).Q0(this.v);
        }
    }

    public int getMargin() {
        return this.w.N0();
    }

    public int getType() {
        return this.u;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void l(AttributeSet attributeSet) {
        super.l(attributeSet);
        this.w = new tb();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.p1) {
                    this.w.P0(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == o22.r1) {
                    this.w.R0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.p = this.w;
        t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void m(c.a aVar, lv0 lv0Var, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.m(aVar, lv0Var, layoutParams, sparseArray);
        if (lv0Var instanceof tb) {
            tb tbVar = (tb) lv0Var;
            v(tbVar, aVar.d.b0, ((p50) lv0Var.H()).c1());
            tbVar.P0(aVar.d.j0);
            tbVar.R0(aVar.d.c0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void n(o50 o50Var, boolean z) {
        v(o50Var, this.u, z);
    }

    public void setAllowsGoneWidget(boolean z) {
        this.w.P0(z);
    }

    public void setDpMargin(int i) {
        this.w.R0((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.w.R0(i);
    }

    public void setType(int i) {
        this.u = i;
    }

    public boolean u() {
        return this.w.L0();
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
