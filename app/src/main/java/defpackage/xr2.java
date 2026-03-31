package defpackage;

import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xr2 implements Comparable {
    private static int D = 1;
    public boolean m;
    private String n;
    public float r;
    a v;
    public int o = -1;
    int p = -1;
    public int q = 0;
    public boolean s = false;
    float[] t = new float[9];
    float[] u = new float[9];
    a8[] w = new a8[16];
    int x = 0;
    public int y = 0;
    boolean z = false;
    int A = -1;
    float B = 0.0f;
    HashSet C = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public xr2(a aVar, String str) {
        this.v = aVar;
    }

    static void f() {
        D++;
    }

    public final void d(a8 a8Var) {
        int i = 0;
        while (true) {
            int i2 = this.x;
            if (i >= i2) {
                a8[] a8VarArr = this.w;
                if (i2 >= a8VarArr.length) {
                    this.w = (a8[]) Arrays.copyOf(a8VarArr, a8VarArr.length * 2);
                }
                a8[] a8VarArr2 = this.w;
                int i3 = this.x;
                a8VarArr2[i3] = a8Var;
                this.x = i3 + 1;
                return;
            }
            if (this.w[i] == a8Var) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(xr2 xr2Var) {
        return this.o - xr2Var.o;
    }

    public final void g(a8 a8Var) {
        int i = this.x;
        int i2 = 0;
        while (i2 < i) {
            if (this.w[i2] == a8Var) {
                while (i2 < i - 1) {
                    a8[] a8VarArr = this.w;
                    int i3 = i2 + 1;
                    a8VarArr[i2] = a8VarArr[i3];
                    i2 = i3;
                }
                this.x--;
                return;
            }
            i2++;
        }
    }

    public void i() {
        this.n = null;
        this.v = a.UNKNOWN;
        this.q = 0;
        this.o = -1;
        this.p = -1;
        this.r = 0.0f;
        this.s = false;
        this.z = false;
        this.A = -1;
        this.B = 0.0f;
        int i = this.x;
        for (int i2 = 0; i2 < i; i2++) {
            this.w[i2] = null;
        }
        this.x = 0;
        this.y = 0;
        this.m = false;
        Arrays.fill(this.u, 0.0f);
    }

    public void j(xb1 xb1Var, float f) {
        this.r = f;
        this.s = true;
        this.z = false;
        this.A = -1;
        this.B = 0.0f;
        int i = this.x;
        this.p = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.w[i2].A(xb1Var, this, false);
        }
        this.x = 0;
    }

    public void k(a aVar, String str) {
        this.v = aVar;
    }

    public final void l(xb1 xb1Var, a8 a8Var) {
        int i = this.x;
        for (int i2 = 0; i2 < i; i2++) {
            this.w[i2].B(xb1Var, a8Var, false);
        }
        this.x = 0;
    }

    public String toString() {
        if (this.n != null) {
            return "" + this.n;
        }
        return "" + this.o;
    }
}
