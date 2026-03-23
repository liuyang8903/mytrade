package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class i62 {
    public static int h;
    c03 c;
    c03 d;
    int f;
    int g;
    public int a = 0;
    public boolean b = false;
    ArrayList e = new ArrayList();

    public i62(c03 c03Var, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = c03Var;
        this.d = c03Var;
        this.g = i;
    }

    private long c(tc0 tc0Var, long j) {
        c03 c03Var = tc0Var.d;
        if (c03Var instanceof kv0) {
            return j;
        }
        int size = tc0Var.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            nc0 nc0Var = (nc0) tc0Var.k.get(i);
            if (nc0Var instanceof tc0) {
                tc0 tc0Var2 = (tc0) nc0Var;
                if (tc0Var2.d != c03Var) {
                    j2 = Math.min(j2, c(tc0Var2, tc0Var2.f + j));
                }
            }
        }
        if (tc0Var != c03Var.i) {
            return j2;
        }
        long j3 = j - c03Var.j();
        return Math.min(Math.min(j2, c(c03Var.h, j3)), j3 - c03Var.h.f);
    }

    private long d(tc0 tc0Var, long j) {
        c03 c03Var = tc0Var.d;
        if (c03Var instanceof kv0) {
            return j;
        }
        int size = tc0Var.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            nc0 nc0Var = (nc0) tc0Var.k.get(i);
            if (nc0Var instanceof tc0) {
                tc0 tc0Var2 = (tc0) nc0Var;
                if (tc0Var2.d != c03Var) {
                    j2 = Math.max(j2, d(tc0Var2, tc0Var2.f + j));
                }
            }
        }
        if (tc0Var != c03Var.h) {
            return j2;
        }
        long j3 = j + c03Var.j();
        return Math.max(Math.max(j2, d(c03Var.i, j3)), j3 - c03Var.i.f);
    }

    public void a(c03 c03Var) {
        this.e.add(c03Var);
        this.d = c03Var;
    }

    public long b(p50 p50Var, int i) {
        long j;
        int i2;
        c03 c03Var = this.c;
        if (c03Var instanceof jj) {
            if (((jj) c03Var).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(c03Var instanceof pw0)) {
                return 0L;
            }
        } else if (!(c03Var instanceof fx2)) {
            return 0L;
        }
        tc0 tc0Var = (i == 0 ? p50Var.e : p50Var.f).h;
        tc0 tc0Var2 = (i == 0 ? p50Var.e : p50Var.f).i;
        boolean contains = c03Var.h.l.contains(tc0Var);
        boolean contains2 = this.c.i.l.contains(tc0Var2);
        long j2 = this.c.j();
        if (contains && contains2) {
            long d = d(this.c.h, 0L);
            long c = c(this.c.i, 0L);
            long j3 = d - j2;
            c03 c03Var2 = this.c;
            int i3 = c03Var2.i.f;
            if (j3 >= (-i3)) {
                j3 += i3;
            }
            int i4 = c03Var2.h.f;
            long j4 = ((-c) - j2) - i4;
            if (j4 >= i4) {
                j4 -= i4;
            }
            float p = c03Var2.b.p(i);
            float f = p > 0.0f ? (long) ((j4 / p) + (j3 / (1.0f - p))) : 0L;
            long j5 = ((long) ((f * p) + 0.5f)) + j2 + ((long) ((f * (1.0f - p)) + 0.5f));
            j = r13.h.f + j5;
            i2 = this.c.i.f;
        } else {
            if (contains) {
                return Math.max(d(this.c.h, r13.f), this.c.h.f + j2);
            }
            if (contains2) {
                return Math.max(-c(this.c.i, r13.f), (-this.c.i.f) + j2);
            }
            j = r13.h.f + this.c.j();
            i2 = this.c.i.f;
        }
        return j - i2;
    }
}
