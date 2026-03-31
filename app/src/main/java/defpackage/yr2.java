package defpackage;

import defpackage.a8;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yr2 implements a8.a {
    private static float n = 0.001f;
    private final int a = -1;
    private int b = 16;
    private int c = 16;
    int[] d = new int[16];
    int[] e = new int[16];
    int[] f = new int[16];
    float[] g = new float[16];
    int[] h = new int[16];
    int[] i = new int[16];
    int j = 0;
    int k = -1;
    private final a8 l;
    protected final qi m;

    yr2(a8 a8Var, qi qiVar) {
        this.l = a8Var;
        this.m = qiVar;
        clear();
    }

    private void l(xr2 xr2Var, int i) {
        int[] iArr;
        int i2 = xr2Var.o % this.c;
        int[] iArr2 = this.d;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.e;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.e[i] = -1;
    }

    private void m(int i, xr2 xr2Var, float f) {
        this.f[i] = xr2Var.o;
        this.g[i] = f;
        this.h[i] = -1;
        this.i[i] = -1;
        xr2Var.d(this.l);
        xr2Var.y++;
        this.j++;
    }

    private int n() {
        for (int i = 0; i < this.b; i++) {
            if (this.f[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    private void o() {
        int i = this.b * 2;
        this.f = Arrays.copyOf(this.f, i);
        this.g = Arrays.copyOf(this.g, i);
        this.h = Arrays.copyOf(this.h, i);
        this.i = Arrays.copyOf(this.i, i);
        this.e = Arrays.copyOf(this.e, i);
        for (int i2 = this.b; i2 < i; i2++) {
            this.f[i2] = -1;
            this.e[i2] = -1;
        }
        this.b = i;
    }

    private void q(int i, xr2 xr2Var, float f) {
        int n2 = n();
        m(n2, xr2Var, f);
        if (i != -1) {
            this.h[n2] = i;
            int[] iArr = this.i;
            iArr[n2] = iArr[i];
            iArr[i] = n2;
        } else {
            this.h[n2] = -1;
            if (this.j > 0) {
                this.i[n2] = this.k;
                this.k = n2;
            } else {
                this.i[n2] = -1;
            }
        }
        int i2 = this.i[n2];
        if (i2 != -1) {
            this.h[i2] = n2;
        }
        l(xr2Var, n2);
    }

    private void r(xr2 xr2Var) {
        int[] iArr;
        int i;
        int i2 = xr2Var.o;
        int i3 = i2 % this.c;
        int[] iArr2 = this.d;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.f[i4] == i2) {
            int[] iArr3 = this.e;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.e;
            i = iArr[i4];
            if (i == -1 || this.f[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.f[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    @Override // a8.a
    public float a(xr2 xr2Var) {
        int p = p(xr2Var);
        if (p != -1) {
            return this.g[p];
        }
        return 0.0f;
    }

    @Override // a8.a
    public boolean b(xr2 xr2Var) {
        return p(xr2Var) != -1;
    }

    @Override // a8.a
    public int c() {
        return this.j;
    }

    @Override // a8.a
    public void clear() {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            xr2 d = d(i2);
            if (d != null) {
                d.g(this.l);
            }
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.f[i3] = -1;
            this.e[i3] = -1;
        }
        for (int i4 = 0; i4 < this.c; i4++) {
            this.d[i4] = -1;
        }
        this.j = 0;
        this.k = -1;
    }

    @Override // a8.a
    public xr2 d(int i) {
        int i2 = this.j;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.m.d[this.f[i3]];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // a8.a
    public void e(xr2 xr2Var, float f, boolean z) {
        float f2 = n;
        if (f <= (-f2) || f >= f2) {
            int p = p(xr2Var);
            if (p == -1) {
                k(xr2Var, f);
                return;
            }
            float[] fArr = this.g;
            float f3 = fArr[p] + f;
            fArr[p] = f3;
            float f4 = n;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[p] = 0.0f;
            h(xr2Var, z);
        }
    }

    @Override // a8.a
    public void f() {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a8.a
    public float g(int i) {
        int i2 = this.j;
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.g[i3];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // a8.a
    public float h(xr2 xr2Var, boolean z) {
        int p = p(xr2Var);
        if (p == -1) {
            return 0.0f;
        }
        r(xr2Var);
        float f = this.g[p];
        if (this.k == p) {
            this.k = this.i[p];
        }
        this.f[p] = -1;
        int[] iArr = this.h;
        int i = iArr[p];
        if (i != -1) {
            int[] iArr2 = this.i;
            iArr2[i] = iArr2[p];
        }
        int i2 = this.i[p];
        if (i2 != -1) {
            iArr[i2] = iArr[p];
        }
        this.j--;
        xr2Var.y--;
        if (z) {
            xr2Var.g(this.l);
        }
        return f;
    }

    @Override // a8.a
    public float i(a8 a8Var, boolean z) {
        float a = a(a8Var.a);
        h(a8Var.a, z);
        yr2 yr2Var = (yr2) a8Var.e;
        int c = yr2Var.c();
        int i = 0;
        int i2 = 0;
        while (i < c) {
            int i3 = yr2Var.f[i2];
            if (i3 != -1) {
                e(this.m.d[i3], yr2Var.g[i2] * a, z);
                i++;
            }
            i2++;
        }
        return a;
    }

    @Override // a8.a
    public void j(float f) {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] / f;
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a8.a
    public void k(xr2 xr2Var, float f) {
        float f2 = n;
        if (f > (-f2) && f < f2) {
            h(xr2Var, true);
            return;
        }
        if (this.j == 0) {
            m(0, xr2Var, f);
            l(xr2Var, 0);
            this.k = 0;
            return;
        }
        int p = p(xr2Var);
        if (p != -1) {
            this.g[p] = f;
            return;
        }
        if (this.j + 1 >= this.b) {
            o();
        }
        int i = this.j;
        int i2 = this.k;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.f[i2];
            int i6 = xr2Var.o;
            if (i5 == i6) {
                this.g[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.i[i2];
            if (i2 == -1) {
                break;
            }
        }
        q(i3, xr2Var, f);
    }

    public int p(xr2 xr2Var) {
        if (this.j != 0 && xr2Var != null) {
            int i = xr2Var.o;
            int i2 = this.d[i % this.c];
            if (i2 == -1) {
                return -1;
            }
            if (this.f[i2] == i) {
                return i2;
            }
            do {
                i2 = this.e[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.f[i2] != i);
            if (i2 != -1 && this.f[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            xr2 d = d(i2);
            if (d != null) {
                String str2 = str + d + " = " + g(i2) + " ";
                int p = p(d);
                String str3 = str2 + "[p: ";
                String str4 = (this.h[p] != -1 ? str3 + this.m.d[this.f[this.h[p]]] : str3 + "none") + ", n: ";
                str = (this.i[p] != -1 ? str4 + this.m.d[this.f[this.i[p]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
