package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import defpackage.id3;
import defpackage.mr0;
import defpackage.v60;
import defpackage.yb2;
import defpackage.yz0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {
    private mr0 x;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        this.x = new mr0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.w1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.x1) {
                    this.x.x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.y1) {
                    this.x.D1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.I1) {
                    this.x.I1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.J1) {
                    this.x.F1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.z1) {
                    this.x.G1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.A1) {
                    this.x.J1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.B1) {
                    this.x.H1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.C1) {
                    this.x.E1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.n2) {
                    this.x.C2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.d2) {
                    this.x.r2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.m2) {
                    this.x.B2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.X1) {
                    this.x.l2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.f2) {
                    this.x.t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.Z1) {
                    this.x.n2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.h2) {
                    this.x.v2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == yb2.b2) {
                    this.x.p2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.W1) {
                    this.x.k2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.e2) {
                    this.x.s2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.Y1) {
                    this.x.m2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.g2) {
                    this.x.u2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.k2) {
                    this.x.z2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == yb2.a2) {
                    this.x.o2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == yb2.j2) {
                    this.x.y2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == yb2.c2) {
                    this.x.q2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.l2) {
                    this.x.A2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == yb2.i2) {
                    this.x.w2(obtainStyledAttributes.getInt(index, -1));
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
        if (yz0Var instanceof mr0) {
            mr0 mr0Var = (mr0) yz0Var;
            int i = layoutParams.Y;
            if (i != -1) {
                mr0Var.x2(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onMeasure(int i, int i2) {
        w(this.x, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(v60 v60Var, boolean z) {
        this.x.o1(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.x.k2(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.x.l2(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.x.m2(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.x.n2(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.x.o2(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.x.p2(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.x.q2(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.x.r2(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.x.w2(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.x.x2(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.x.D1(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.x.E1(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.x.G1(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.x.H1(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.x.J1(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.x.y2(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.x.z2(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.x.A2(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.x.B2(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.x.C2(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void w(id3 id3Var, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (id3Var == null) {
            setMeasuredDimension(0, 0);
        } else {
            id3Var.x1(mode, size, mode2, size2);
            setMeasuredDimension(id3Var.s1(), id3Var.r1());
        }
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
