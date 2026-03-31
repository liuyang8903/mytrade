package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class sa3 {
    float a;
    float b;
    float c;
    float d;
    float e;
    float f;

    public void a(float f, float f2, int i, int i2, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f2 - 0.5f) * 2.0f;
        float f6 = f3 + this.c;
        float f7 = f4 + this.d;
        float f8 = f6 + (this.a * (f - 0.5f) * 2.0f);
        float f9 = f7 + (this.b * f5);
        float radians = (float) Math.toRadians(this.f);
        float radians2 = (float) Math.toRadians(this.e);
        double d = radians;
        double d2 = i2 * f5;
        float sin = f8 + (((float) ((((-i) * r7) * Math.sin(d)) - (Math.cos(d) * d2))) * radians2);
        float cos = f9 + (radians2 * ((float) (((i * r7) * Math.cos(d)) - (d2 * Math.sin(d)))));
        fArr[0] = sin;
        fArr[1] = cos;
    }

    public void b() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }

    public void c(m91 m91Var, float f) {
        if (m91Var != null) {
            this.e = m91Var.b(f);
        }
    }

    public void d(is2 is2Var, float f) {
        if (is2Var != null) {
            this.e = is2Var.b(f);
            this.f = is2Var.a(f);
        }
    }

    public void e(m91 m91Var, m91 m91Var2, float f) {
        if (m91Var != null) {
            this.a = m91Var.b(f);
        }
        if (m91Var2 != null) {
            this.b = m91Var2.b(f);
        }
    }

    public void f(is2 is2Var, is2 is2Var2, float f) {
        if (is2Var != null) {
            this.a = is2Var.b(f);
        }
        if (is2Var2 != null) {
            this.b = is2Var2.b(f);
        }
    }

    public void g(m91 m91Var, m91 m91Var2, float f) {
        if (m91Var != null) {
            this.c = m91Var.b(f);
        }
        if (m91Var2 != null) {
            this.d = m91Var2.b(f);
        }
    }

    public void h(is2 is2Var, is2 is2Var2, float f) {
        if (is2Var != null) {
            this.c = is2Var.b(f);
        }
        if (is2Var2 != null) {
            this.d = is2Var2.b(f);
        }
    }
}
