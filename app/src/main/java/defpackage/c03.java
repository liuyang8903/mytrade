package defpackage;

import defpackage.h50;
import defpackage.o50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c03 implements nc0 {
    public int a;
    o50 b;
    i62 c;
    protected o50.b d;
    pd0 e = new pd0(this);
    public int f = 0;
    boolean g = false;
    public tc0 h = new tc0(this);
    public tc0 i = new tc0(this);
    protected b j = b.NONE;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h50.b.values().length];
            a = iArr;
            try {
                iArr[h50.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h50.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h50.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h50.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[h50.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public c03(o50 o50Var) {
        this.b = o50Var;
    }

    private void l(int i, int i2) {
        int i3 = this.a;
        if (i3 == 0) {
            this.e.d(g(i2, i));
            return;
        }
        if (i3 == 1) {
            this.e.d(Math.min(g(this.e.m, i), i2));
            return;
        }
        if (i3 == 2) {
            o50 H = this.b.H();
            if (H != null) {
                if ((i == 0 ? H.e : H.f).e.j) {
                    o50 o50Var = this.b;
                    this.e.d(g((int) ((r9.g * (i == 0 ? o50Var.q : o50Var.t)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        o50 o50Var2 = this.b;
        c03 c03Var = o50Var2.e;
        o50.b bVar = c03Var.d;
        o50.b bVar2 = o50.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && c03Var.a == 3) {
            fx2 fx2Var = o50Var2.f;
            if (fx2Var.d == bVar2 && fx2Var.a == 3) {
                return;
            }
        }
        if (i == 0) {
            c03Var = o50Var2.f;
        }
        if (c03Var.e.j) {
            float u = o50Var2.u();
            this.e.d(i == 1 ? (int) ((c03Var.e.g / u) + 0.5f) : (int) ((u * c03Var.e.g) + 0.5f));
        }
    }

    @Override // defpackage.nc0
    public abstract void a(nc0 nc0Var);

    protected final void b(tc0 tc0Var, tc0 tc0Var2, int i) {
        tc0Var.l.add(tc0Var2);
        tc0Var.f = i;
        tc0Var2.k.add(tc0Var);
    }

    protected final void c(tc0 tc0Var, tc0 tc0Var2, int i, pd0 pd0Var) {
        tc0Var.l.add(tc0Var2);
        tc0Var.l.add(this.e);
        tc0Var.h = i;
        tc0Var.i = pd0Var;
        tc0Var2.k.add(tc0Var);
        pd0Var.k.add(tc0Var);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i, int i2) {
        if (i2 == 0) {
            o50 o50Var = this.b;
            int i3 = o50Var.p;
            int max = Math.max(o50Var.o, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            o50 o50Var2 = this.b;
            int i4 = o50Var2.s;
            int max2 = Math.max(o50Var2.r, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    protected final tc0 h(h50 h50Var) {
        h50 h50Var2 = h50Var.d;
        if (h50Var2 == null) {
            return null;
        }
        o50 o50Var = h50Var2.b;
        int i = a.a[h50Var2.c.ordinal()];
        if (i == 1) {
            return o50Var.e.h;
        }
        if (i == 2) {
            return o50Var.e.i;
        }
        if (i == 3) {
            return o50Var.f.h;
        }
        if (i == 4) {
            return o50Var.f.k;
        }
        if (i != 5) {
            return null;
        }
        return o50Var.f.i;
    }

    protected final tc0 i(h50 h50Var, int i) {
        h50 h50Var2 = h50Var.d;
        if (h50Var2 == null) {
            return null;
        }
        o50 o50Var = h50Var2.b;
        c03 c03Var = i == 0 ? o50Var.e : o50Var.f;
        int i2 = a.a[h50Var2.c.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return c03Var.i;
        }
        return c03Var.h;
    }

    public long j() {
        if (this.e.j) {
            return r0.g;
        }
        return 0L;
    }

    public boolean k() {
        return this.g;
    }

    abstract boolean m();

    protected void n(nc0 nc0Var, h50 h50Var, h50 h50Var2, int i) {
        tc0 h = h(h50Var);
        tc0 h2 = h(h50Var2);
        if (h.j && h2.j) {
            int c = h.g + h50Var.c();
            int c2 = h2.g - h50Var2.c();
            int i2 = c2 - c;
            if (!this.e.j && this.d == o50.b.MATCH_CONSTRAINT) {
                l(i, i2);
            }
            pd0 pd0Var = this.e;
            if (pd0Var.j) {
                if (pd0Var.g == i2) {
                    this.h.d(c);
                    this.i.d(c2);
                    return;
                }
                o50 o50Var = this.b;
                float x = i == 0 ? o50Var.x() : o50Var.L();
                if (h == h2) {
                    c = h.g;
                    c2 = h2.g;
                    x = 0.5f;
                }
                this.h.d((int) (c + 0.5f + (((c2 - c) - this.e.g) * x)));
                this.i.d(this.h.g + this.e.g);
            }
        }
    }

    protected void o(nc0 nc0Var) {
    }

    protected void p(nc0 nc0Var) {
    }
}
