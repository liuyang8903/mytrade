package defpackage;

import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.motion.widget.j;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ax2 {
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

    public void c(c cVar, float f) {
        if (cVar != null) {
            this.e = cVar.b(f);
        }
    }

    public void d(j jVar, float f) {
        if (jVar != null) {
            this.e = jVar.b(f);
            this.f = jVar.a(f);
        }
    }

    public void e(c cVar, c cVar2, float f) {
        if (cVar == null && cVar2 == null) {
            return;
        }
        if (cVar == null) {
            this.a = cVar.b(f);
        }
        if (cVar2 == null) {
            this.b = cVar2.b(f);
        }
    }

    public void f(j jVar, j jVar2, float f) {
        if (jVar != null) {
            this.a = jVar.b(f);
        }
        if (jVar2 != null) {
            this.b = jVar2.b(f);
        }
    }

    public void g(c cVar, c cVar2, float f) {
        if (cVar != null) {
            this.c = cVar.b(f);
        }
        if (cVar2 != null) {
            this.d = cVar2.b(f);
        }
    }

    public void h(j jVar, j jVar2, float f) {
        if (jVar != null) {
            this.c = jVar.b(f);
        }
        if (jVar2 != null) {
            this.d = jVar2.b(f);
        }
    }
}
