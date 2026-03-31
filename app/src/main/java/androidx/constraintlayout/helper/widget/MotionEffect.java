package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionEffect extends MotionHelper {
    private int A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private int F;
    private int G;
    private float z;

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = 0.1f;
        this.A = 49;
        this.B = 50;
        this.C = 0;
        this.D = 0;
        this.E = true;
        this.F = -1;
        this.G = -1;
        E(context, attributeSet);
    }

    private void E(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yb2.o8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.s8) {
                    int i2 = obtainStyledAttributes.getInt(index, this.A);
                    this.A = i2;
                    this.A = Math.max(Math.min(i2, 99), 0);
                } else if (index == yb2.q8) {
                    int i3 = obtainStyledAttributes.getInt(index, this.B);
                    this.B = i3;
                    this.B = Math.max(Math.min(i3, 99), 0);
                } else if (index == yb2.u8) {
                    this.C = obtainStyledAttributes.getDimensionPixelOffset(index, this.C);
                } else if (index == yb2.v8) {
                    this.D = obtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                } else if (index == yb2.p8) {
                    this.z = obtainStyledAttributes.getFloat(index, this.z);
                } else if (index == yb2.r8) {
                    this.G = obtainStyledAttributes.getInt(index, this.G);
                } else if (index == yb2.t8) {
                    this.E = obtainStyledAttributes.getBoolean(index, this.E);
                } else if (index == yb2.w8) {
                    this.F = obtainStyledAttributes.getResourceId(index, this.F);
                }
            }
            int i4 = this.A;
            int i5 = this.B;
            if (i4 == i5) {
                if (i4 > 0) {
                    this.A = i4 - 1;
                } else {
                    this.B = i5 + 1;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0180, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0196, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a7, code lost:
    
        if (r15 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b8, code lost:
    
        if (r15 == 0.0f) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e3  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(androidx.constraintlayout.motion.widget.MotionLayout r23, java.util.HashMap r24) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.C(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    public boolean w() {
        return true;
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = 0.1f;
        this.A = 49;
        this.B = 50;
        this.C = 0;
        this.D = 0;
        this.E = true;
        this.F = -1;
        this.G = -1;
        E(context, attributeSet);
    }
}
