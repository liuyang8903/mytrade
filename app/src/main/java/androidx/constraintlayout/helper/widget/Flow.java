package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import defpackage.lv0;
import defpackage.nz2;
import defpackage.o22;
import defpackage.o50;
import defpackage.un0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {
    private un0 w;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void l(AttributeSet attributeSet) {
        super.l(attributeSet);
        this.w = new un0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.b1) {
                    this.w.T1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.c1) {
                    this.w.Z0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.m1) {
                    this.w.e1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.n1) {
                    this.w.b1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.d1) {
                    this.w.c1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.e1) {
                    this.w.f1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.f1) {
                    this.w.d1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.g1) {
                    this.w.a1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.L1) {
                    this.w.Y1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.B1) {
                    this.w.N1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.K1) {
                    this.w.X1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.v1) {
                    this.w.H1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.D1) {
                    this.w.P1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.x1) {
                    this.w.J1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.F1) {
                    this.w.R1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == o22.z1) {
                    this.w.L1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.u1) {
                    this.w.G1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.C1) {
                    this.w.O1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.w1) {
                    this.w.I1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.E1) {
                    this.w.Q1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.I1) {
                    this.w.V1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == o22.y1) {
                    this.w.K1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == o22.H1) {
                    this.w.U1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == o22.A1) {
                    this.w.M1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.J1) {
                    this.w.W1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == o22.G1) {
                    this.w.S1(obtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.p = this.w;
        t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void m(c.a aVar, lv0 lv0Var, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.m(aVar, lv0Var, layoutParams, sparseArray);
        if (lv0Var instanceof un0) {
            un0 un0Var = (un0) lv0Var;
            int i = layoutParams.S;
            if (i != -1) {
                un0Var.T1(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void n(o50 o50Var, boolean z) {
        this.w.L0(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onMeasure(int i, int i2) {
        u(this.w, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.w.G1(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.w.H1(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.w.I1(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.w.J1(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.w.K1(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.w.L1(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.w.M1(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.w.N1(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.w.S1(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.w.T1(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.w.Z0(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.w.a1(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.w.c1(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.w.d1(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.w.f1(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.w.U1(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.w.V1(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.w.W1(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.w.X1(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.w.Y1(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void u(nz2 nz2Var, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (nz2Var == null) {
            setMeasuredDimension(0, 0);
        } else {
            nz2Var.T0(mode, size, mode2, size2);
            setMeasuredDimension(nz2Var.O0(), nz2Var.N0());
        }
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
