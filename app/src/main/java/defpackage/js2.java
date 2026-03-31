package defpackage;

import android.util.AndroidRuntimeException;
import defpackage.ri0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class js2 extends ri0 {
    private ks2 B;
    private float C;
    private boolean D;

    public js2(Object obj, hr0 hr0Var) {
        super(obj, hr0Var);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    private void r() {
        ks2 ks2Var = this.B;
        if (ks2Var == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double b = ks2Var.b();
        if (b > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (b < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // defpackage.ri0
    public void l() {
        r();
        this.B.i(e());
        super.l();
    }

    @Override // defpackage.ri0
    boolean n(long j) {
        if (this.D) {
            float f = this.C;
            if (f != Float.MAX_VALUE) {
                this.B.g(f);
                this.C = Float.MAX_VALUE;
            }
            this.b = this.B.b();
            this.a = 0.0f;
            this.D = false;
            return true;
        }
        if (this.C != Float.MAX_VALUE) {
            long j2 = j / 2;
            ri0.o j3 = this.B.j(this.b, this.a, j2);
            this.B.g(this.C);
            this.C = Float.MAX_VALUE;
            ri0.o j4 = this.B.j(j3.a, j3.b, j2);
            this.b = j4.a;
            this.a = j4.b;
        } else {
            ri0.o j5 = this.B.j(this.b, this.a, j);
            this.b = j5.a;
            this.a = j5.b;
        }
        float max = Math.max(this.b, this.h);
        this.b = max;
        float min = Math.min(max, this.g);
        this.b = min;
        if (!q(min, this.a)) {
            return false;
        }
        this.b = this.B.b();
        this.a = 0.0f;
        return true;
    }

    public void o(float f) {
        if (f()) {
            this.C = f;
            return;
        }
        if (this.B == null) {
            this.B = new ks2(f);
        }
        this.B.g(f);
        l();
    }

    public boolean p() {
        return this.B.b > 0.0d;
    }

    boolean q(float f, float f2) {
        return this.B.e(f, f2);
    }

    public js2 s(ks2 ks2Var) {
        this.B = ks2Var;
        return this;
    }

    public void t() {
        if (!p()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!c().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f) {
            this.D = true;
        }
    }

    @Override // defpackage.ri0
    void k(float f) {
    }
}
