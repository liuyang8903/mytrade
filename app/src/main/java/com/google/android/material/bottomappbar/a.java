package com.google.android.material.bottomappbar;

import defpackage.je2;
import defpackage.yg0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a extends yg0 implements Cloneable {
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r = -1.0f;

    public a(float f, float f2, float f3) {
        this.n = f;
        this.m = f2;
        m(f3);
        this.q = 0.0f;
    }

    @Override // defpackage.yg0
    public void d(float f, float f2, float f3, je2 je2Var) {
        float f4;
        float f5;
        float f6 = this.o;
        if (f6 == 0.0f) {
            je2Var.m(f, 0.0f);
            return;
        }
        float f7 = ((this.n * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.m;
        float f9 = f2 + this.q;
        float f10 = (this.p * f3) + ((1.0f - f3) * f7);
        if (f10 / f7 >= 1.0f) {
            je2Var.m(f, 0.0f);
            return;
        }
        float f11 = this.r;
        float f12 = f11 * f3;
        boolean z = f11 == -1.0f || Math.abs((f11 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = f10;
            f5 = 0.0f;
        } else {
            f5 = 1.75f;
            f4 = 0.0f;
        }
        float f13 = f7 + f8;
        float f14 = f4 + f8;
        float sqrt = (float) Math.sqrt((f13 * f13) - (f14 * f14));
        float f15 = f9 - sqrt;
        float f16 = f9 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f14));
        float f17 = (90.0f - degrees) + f5;
        je2Var.m(f15, 0.0f);
        float f18 = f15 - f8;
        float f19 = f15 + f8;
        float f20 = f8 * 2.0f;
        je2Var.a(f18, 0.0f, f19, f20, 270.0f, degrees);
        if (z) {
            je2Var.a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f17, (f17 * 2.0f) - 180.0f);
        } else {
            float f21 = this.n;
            float f22 = f12 * 2.0f;
            float f23 = f21 + f22;
            float f24 = f9 - f7;
            je2Var.a(f24, -(f12 + f21), f23 + f24, f21 + f12, 180.0f - f17, ((f17 * 2.0f) - 180.0f) / 2.0f);
            float f25 = f9 + f7;
            float f26 = this.n;
            je2Var.m(f25 - ((f26 / 2.0f) + f12), f26 + f12);
            float f27 = this.n;
            je2Var.a(f25 - (f22 + f27), -(f12 + f27), f25, f27 + f12, 90.0f, f17 - 90.0f);
        }
        je2Var.a(f16 - f8, 0.0f, f16 + f8, f20, 270.0f - degrees, degrees);
        je2Var.m(f, 0.0f);
    }

    float f() {
        return this.p;
    }

    public float g() {
        return this.r;
    }

    float h() {
        return this.n;
    }

    float j() {
        return this.m;
    }

    public float k() {
        return this.o;
    }

    public float l() {
        return this.q;
    }

    void m(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.p = f;
    }

    public void n(float f) {
        this.r = f;
    }

    void o(float f) {
        this.n = f;
    }

    void p(float f) {
        this.m = f;
    }

    public void q(float f) {
        this.o = f;
    }

    void r(float f) {
        this.q = f;
    }
}
