package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import defpackage.yb2;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {
    private static int H;
    private static float I;
    private int[] A;
    private int B;
    private int C;
    private String D;
    private String E;
    private Float F;
    private Integer G;
    ConstraintLayout x;
    int y;
    private float[] z;

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.C = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                x(str.substring(i).trim());
                return;
            } else {
                x(str.substring(i, indexOf).trim());
                i = indexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.B = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                y(str.substring(i).trim());
                return;
            } else {
                y(str.substring(i, indexOf).trim());
                i = indexOf + 1;
            }
        }
    }

    private void x(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.o == null || (fArr = this.z) == null) {
            return;
        }
        if (this.C + 1 > fArr.length) {
            this.z = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.z[this.C] = Integer.parseInt(str);
        this.C++;
    }

    private void y(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.o == null || (iArr = this.A) == null) {
            return;
        }
        if (this.B + 1 > iArr.length) {
            this.A = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.A[this.B] = (int) (Integer.parseInt(str) * this.o.getResources().getDisplayMetrics().density);
        this.B++;
    }

    private void z() {
        this.x = (ConstraintLayout) getParent();
        for (int i = 0; i < this.n; i++) {
            View i2 = this.x.i(this.m[i]);
            if (i2 != null) {
                int i3 = H;
                float f = I;
                int[] iArr = this.A;
                if (iArr == null || i >= iArr.length) {
                    Integer num = this.G;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) this.u.get(Integer.valueOf(i2.getId()))));
                    } else {
                        this.B++;
                        if (this.A == null) {
                            this.A = new int[1];
                        }
                        int[] radius = getRadius();
                        this.A = radius;
                        radius[this.B - 1] = i3;
                    }
                } else {
                    i3 = iArr[i];
                }
                float[] fArr = this.z;
                if (fArr == null || i >= fArr.length) {
                    Float f2 = this.F;
                    if (f2 == null || f2.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) this.u.get(Integer.valueOf(i2.getId()))));
                    } else {
                        this.C++;
                        if (this.z == null) {
                            this.z = new float[1];
                        }
                        float[] angles = getAngles();
                        this.z = angles;
                        angles[this.C - 1] = f;
                    }
                } else {
                    f = fArr[i];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) i2.getLayoutParams();
                layoutParams.q = f;
                layoutParams.o = this.y;
                layoutParams.p = i3;
                i2.setLayoutParams(layoutParams);
            }
        }
        g();
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.z, this.C);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.A, this.B);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.w1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.S1) {
                    this.y = obtainStyledAttributes.getResourceId(index, 0);
                } else if (index == yb2.O1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.D = string;
                    setAngles(string);
                } else if (index == yb2.R1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.E = string2;
                    setRadius(string2);
                } else if (index == yb2.P1) {
                    Float valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, I));
                    this.F = valueOf;
                    setDefaultAngle(valueOf.floatValue());
                } else if (index == yb2.Q1) {
                    Integer valueOf2 = Integer.valueOf(obtainStyledAttributes.getDimensionPixelSize(index, H));
                    this.G = valueOf2;
                    setDefaultRadius(valueOf2.intValue());
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.D;
        if (str != null) {
            this.z = new float[1];
            setAngles(str);
        }
        String str2 = this.E;
        if (str2 != null) {
            this.A = new int[1];
            setRadius(str2);
        }
        Float f = this.F;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.G;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        z();
    }

    public void setDefaultAngle(float f) {
        I = f;
    }

    public void setDefaultRadius(int i) {
        H = i;
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
