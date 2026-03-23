package defpackage;

import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pg2 {
    private static int o = 1;
    public boolean a;
    private String b;
    public float f;
    a j;
    public int c = -1;
    int d = -1;
    public int e = 0;
    public boolean g = false;
    float[] h = new float[9];
    float[] i = new float[9];
    d8[] k = new d8[16];
    int l = 0;
    public int m = 0;
    HashSet n = null;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public pg2(a aVar, String str) {
        this.j = aVar;
    }

    static void b() {
        o++;
    }

    public final void a(d8 d8Var) {
        int i = 0;
        while (true) {
            int i2 = this.l;
            if (i >= i2) {
                d8[] d8VarArr = this.k;
                if (i2 >= d8VarArr.length) {
                    this.k = (d8[]) Arrays.copyOf(d8VarArr, d8VarArr.length * 2);
                }
                d8[] d8VarArr2 = this.k;
                int i3 = this.l;
                d8VarArr2[i3] = d8Var;
                this.l = i3 + 1;
                return;
            }
            if (this.k[i] == d8Var) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void c(d8 d8Var) {
        int i = this.l;
        int i2 = 0;
        while (i2 < i) {
            if (this.k[i2] == d8Var) {
                while (i2 < i - 1) {
                    d8[] d8VarArr = this.k;
                    int i3 = i2 + 1;
                    d8VarArr[i2] = d8VarArr[i3];
                    i2 = i3;
                }
                this.l--;
                return;
            }
            i2++;
        }
    }

    public void d() {
        this.b = null;
        this.j = a.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2] = null;
        }
        this.l = 0;
        this.m = 0;
        this.a = false;
        Arrays.fill(this.i, 0.0f);
    }

    public void e(y61 y61Var, float f) {
        this.f = f;
        this.g = true;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].B(y61Var, this, false);
        }
        this.l = 0;
    }

    public void f(a aVar, String str) {
        this.j = aVar;
    }

    public final void g(d8 d8Var) {
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].C(d8Var, false);
        }
        this.l = 0;
    }

    public String toString() {
        if (this.b != null) {
            return "" + this.b;
        }
        return "" + this.c;
    }
}
