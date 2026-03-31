package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class og2 {
    public static int h;
    zd3 c;
    zd3 d;
    int f;
    int g;
    public int a = 0;
    public boolean b = false;
    ArrayList e = new ArrayList();

    public og2(zd3 zd3Var, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = zd3Var;
        this.d = zd3Var;
        this.g = i;
    }

    private long c(te0 te0Var, long j) {
        zd3 zd3Var = te0Var.d;
        if (zd3Var instanceof xz0) {
            return j;
        }
        int size = te0Var.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            je0 je0Var = (je0) te0Var.k.get(i);
            if (je0Var instanceof te0) {
                te0 te0Var2 = (te0) je0Var;
                if (te0Var2.d != zd3Var) {
                    j2 = Math.min(j2, c(te0Var2, te0Var2.f + j));
                }
            }
        }
        if (te0Var != zd3Var.i) {
            return j2;
        }
        long j3 = j - zd3Var.j();
        return Math.min(Math.min(j2, c(zd3Var.h, j3)), j3 - zd3Var.h.f);
    }

    private long d(te0 te0Var, long j) {
        zd3 zd3Var = te0Var.d;
        if (zd3Var instanceof xz0) {
            return j;
        }
        int size = te0Var.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            je0 je0Var = (je0) te0Var.k.get(i);
            if (je0Var instanceof te0) {
                te0 te0Var2 = (te0) je0Var;
                if (te0Var2.d != zd3Var) {
                    j2 = Math.max(j2, d(te0Var2, te0Var2.f + j));
                }
            }
        }
        if (te0Var != zd3Var.h) {
            return j2;
        }
        long j3 = j + zd3Var.j();
        return Math.max(Math.max(j2, d(zd3Var.i, j3)), j3 - zd3Var.i.f);
    }

    public void a(zd3 zd3Var) {
        this.e.add(zd3Var);
        this.d = zd3Var;
    }

    public long b(w60 w60Var, int i) {
        long j;
        int i2;
        zd3 zd3Var = this.c;
        if (zd3Var instanceof bk) {
            if (((bk) zd3Var).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(zd3Var instanceof c11)) {
                return 0L;
            }
        } else if (!(zd3Var instanceof xa3)) {
            return 0L;
        }
        te0 te0Var = (i == 0 ? w60Var.e : w60Var.f).h;
        te0 te0Var2 = (i == 0 ? w60Var.e : w60Var.f).i;
        boolean contains = zd3Var.h.l.contains(te0Var);
        boolean contains2 = this.c.i.l.contains(te0Var2);
        long j2 = this.c.j();
        if (contains && contains2) {
            long d = d(this.c.h, 0L);
            long c = c(this.c.i, 0L);
            long j3 = d - j2;
            zd3 zd3Var2 = this.c;
            int i3 = zd3Var2.i.f;
            if (j3 >= (-i3)) {
                j3 += i3;
            }
            int i4 = zd3Var2.h.f;
            long j4 = ((-c) - j2) - i4;
            if (j4 >= i4) {
                j4 -= i4;
            }
            float r = zd3Var2.b.r(i);
            float f = r > 0.0f ? (long) ((j4 / r) + (j3 / (1.0f - r))) : 0L;
            long j5 = ((long) ((f * r) + 0.5f)) + j2 + ((long) ((f * (1.0f - r)) + 0.5f));
            j = r12.h.f + j5;
            i2 = this.c.i.f;
        } else {
            if (contains) {
                return Math.max(d(this.c.h, r12.f), this.c.h.f + j2);
            }
            if (contains2) {
                return Math.max(-c(this.c.i, r12.f), (-this.c.i.f) + j2);
            }
            j = r12.h.f + this.c.j();
            i2 = this.c.i.f;
        }
        return j - i2;
    }
}
