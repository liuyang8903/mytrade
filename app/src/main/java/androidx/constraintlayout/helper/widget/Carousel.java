package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.i;
import defpackage.yb2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Carousel extends MotionHelper {
    private int A;
    private int B;
    private MotionLayout C;
    private int D;
    private boolean E;
    private int F;
    private int G;
    private int H;
    private int I;
    private float J;
    private int K;
    private int L;
    private int M;
    private float N;
    private int O;
    private int P;
    int Q;
    Runnable R;
    private final ArrayList z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.C.setProgress(0.0f);
            Carousel.this.J();
            Carousel.H(Carousel.this);
            int unused = Carousel.this.B;
            throw null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = new ArrayList();
        this.A = 0;
        this.B = 0;
        this.D = -1;
        this.E = false;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = 0.9f;
        this.K = 0;
        this.L = 4;
        this.M = 1;
        this.N = 2.0f;
        this.O = -1;
        this.P = 200;
        this.Q = -1;
        this.R = new a();
        I(context, attributeSet);
    }

    static /* synthetic */ b H(Carousel carousel) {
        carousel.getClass();
        return null;
    }

    private void I(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yb2.q);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.t) {
                    this.D = obtainStyledAttributes.getResourceId(index, this.D);
                } else if (index == yb2.r) {
                    this.F = obtainStyledAttributes.getResourceId(index, this.F);
                } else if (index == yb2.u) {
                    this.G = obtainStyledAttributes.getResourceId(index, this.G);
                } else if (index == yb2.s) {
                    this.L = obtainStyledAttributes.getInt(index, this.L);
                } else if (index == yb2.x) {
                    this.H = obtainStyledAttributes.getResourceId(index, this.H);
                } else if (index == yb2.w) {
                    this.I = obtainStyledAttributes.getResourceId(index, this.I);
                } else if (index == yb2.z) {
                    this.J = obtainStyledAttributes.getFloat(index, this.J);
                } else if (index == yb2.y) {
                    this.M = obtainStyledAttributes.getInt(index, this.M);
                } else if (index == yb2.A) {
                    this.N = obtainStyledAttributes.getFloat(index, this.N);
                } else if (index == yb2.v) {
                    this.E = obtainStyledAttributes.getBoolean(index, this.E);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.j
    public void a(MotionLayout motionLayout, int i, int i2, float f) {
        this.Q = i;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.j
    public void c(MotionLayout motionLayout, int i) {
        int i2 = this.B;
        this.A = i2;
        if (i == this.I) {
            this.B = i2 + 1;
        } else if (i == this.H) {
            this.B = i2 - 1;
        }
        if (!this.E) {
            throw null;
        }
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.B;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i = 0; i < this.n; i++) {
                int i2 = this.m[i];
                View i3 = motionLayout.i(i2);
                if (this.D == i2) {
                    this.K = i;
                }
                this.z.add(i3);
            }
            this.C = motionLayout;
            if (this.M == 2) {
                i.b r0 = motionLayout.r0(this.G);
                if (r0 != null) {
                    r0.G(5);
                }
                i.b r02 = this.C.r0(this.F);
                if (r02 != null) {
                    r02.G(5);
                }
            }
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
    }

    public void setAdapter(b bVar) {
    }

    public Carousel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = new ArrayList();
        this.A = 0;
        this.B = 0;
        this.D = -1;
        this.E = false;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = 0.9f;
        this.K = 0;
        this.L = 4;
        this.M = 1;
        this.N = 2.0f;
        this.O = -1;
        this.P = 200;
        this.Q = -1;
        this.R = new a();
        I(context, attributeSet);
    }
}
