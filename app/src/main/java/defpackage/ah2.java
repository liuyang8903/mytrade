package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import defpackage.mg0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ah2 extends mg0 {
    private bh2 A;
    private float B;
    private boolean C;

    public ah2(Object obj, rn0 rn0Var) {
        super(obj, rn0Var);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    private void o() {
        bh2 bh2Var = this.A;
        if (bh2Var == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double a = bh2Var.a();
        if (a > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (a < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // defpackage.mg0
    public void i() {
        o();
        this.A.g(d());
        super.i();
    }

    @Override // defpackage.mg0
    boolean k(long j) {
        if (this.C) {
            float f = this.B;
            if (f != Float.MAX_VALUE) {
                this.A.e(f);
                this.B = Float.MAX_VALUE;
            }
            this.b = this.A.a();
            this.a = 0.0f;
            this.C = false;
            return true;
        }
        if (this.B != Float.MAX_VALUE) {
            this.A.a();
            long j2 = j / 2;
            mg0.o h = this.A.h(this.b, this.a, j2);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            mg0.o h2 = this.A.h(h.a, h.b, j2);
            this.b = h2.a;
            this.a = h2.b;
        } else {
            mg0.o h3 = this.A.h(this.b, this.a, j);
            this.b = h3.a;
            this.a = h3.b;
        }
        float max = Math.max(this.b, this.h);
        this.b = max;
        float min = Math.min(max, this.g);
        this.b = min;
        if (!n(min, this.a)) {
            return false;
        }
        this.b = this.A.a();
        this.a = 0.0f;
        return true;
    }

    public void l(float f) {
        if (e()) {
            this.B = f;
            return;
        }
        if (this.A == null) {
            this.A = new bh2(f);
        }
        this.A.e(f);
        i();
    }

    public boolean m() {
        return this.A.b > 0.0d;
    }

    boolean n(float f, float f2) {
        return this.A.c(f, f2);
    }

    public ah2 p(bh2 bh2Var) {
        this.A = bh2Var;
        return this;
    }

    public void q() {
        if (!m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            this.C = true;
        }
    }
}
