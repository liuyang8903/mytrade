package defpackage;

import defpackage.o60;
import defpackage.v60;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zd3 implements je0 {
    public int a;
    v60 b;
    og2 c;
    protected v60.b d;
    rf0 e = new rf0(this);
    public int f = 0;
    boolean g = false;
    public te0 h = new te0(this);
    public te0 i = new te0(this);
    protected b j = b.NONE;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o60.b.values().length];
            a = iArr;
            try {
                iArr[o60.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o60.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o60.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o60.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[o60.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public zd3(v60 v60Var) {
        this.b = v60Var;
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
            v60 L = this.b.L();
            if (L != null) {
                if ((i == 0 ? L.e : L.f).e.j) {
                    v60 v60Var = this.b;
                    this.e.d(g((int) ((r9.g * (i == 0 ? v60Var.A : v60Var.D)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        v60 v60Var2 = this.b;
        zd3 zd3Var = v60Var2.e;
        v60.b bVar = zd3Var.d;
        v60.b bVar2 = v60.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && zd3Var.a == 3) {
            xa3 xa3Var = v60Var2.f;
            if (xa3Var.d == bVar2 && xa3Var.a == 3) {
                return;
            }
        }
        if (i == 0) {
            zd3Var = v60Var2.f;
        }
        if (zd3Var.e.j) {
            float w = v60Var2.w();
            this.e.d(i == 1 ? (int) ((zd3Var.e.g / w) + 0.5f) : (int) ((w * zd3Var.e.g) + 0.5f));
        }
    }

    @Override // defpackage.je0
    public abstract void a(je0 je0Var);

    protected final void b(te0 te0Var, te0 te0Var2, int i) {
        te0Var.l.add(te0Var2);
        te0Var.f = i;
        te0Var2.k.add(te0Var);
    }

    protected final void c(te0 te0Var, te0 te0Var2, int i, rf0 rf0Var) {
        te0Var.l.add(te0Var2);
        te0Var.l.add(this.e);
        te0Var.h = i;
        te0Var.i = rf0Var;
        te0Var2.k.add(te0Var);
        rf0Var.k.add(te0Var);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i, int i2) {
        if (i2 == 0) {
            v60 v60Var = this.b;
            int i3 = v60Var.z;
            int max = Math.max(v60Var.y, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            v60 v60Var2 = this.b;
            int i4 = v60Var2.C;
            int max2 = Math.max(v60Var2.B, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    protected final te0 h(o60 o60Var) {
        o60 o60Var2 = o60Var.f;
        if (o60Var2 == null) {
            return null;
        }
        v60 v60Var = o60Var2.d;
        int i = a.a[o60Var2.e.ordinal()];
        if (i == 1) {
            return v60Var.e.h;
        }
        if (i == 2) {
            return v60Var.e.i;
        }
        if (i == 3) {
            return v60Var.f.h;
        }
        if (i == 4) {
            return v60Var.f.k;
        }
        if (i != 5) {
            return null;
        }
        return v60Var.f.i;
    }

    protected final te0 i(o60 o60Var, int i) {
        o60 o60Var2 = o60Var.f;
        if (o60Var2 == null) {
            return null;
        }
        v60 v60Var = o60Var2.d;
        zd3 zd3Var = i == 0 ? v60Var.e : v60Var.f;
        int i2 = a.a[o60Var2.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return zd3Var.i;
        }
        return zd3Var.h;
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

    protected void n(je0 je0Var, o60 o60Var, o60 o60Var2, int i) {
        te0 h = h(o60Var);
        te0 h2 = h(o60Var2);
        if (h.j && h2.j) {
            int f = h.g + o60Var.f();
            int f2 = h2.g - o60Var2.f();
            int i2 = f2 - f;
            if (!this.e.j && this.d == v60.b.MATCH_CONSTRAINT) {
                l(i, i2);
            }
            rf0 rf0Var = this.e;
            if (rf0Var.j) {
                if (rf0Var.g == i2) {
                    this.h.d(f);
                    this.i.d(f2);
                    return;
                }
                v60 v60Var = this.b;
                float z = i == 0 ? v60Var.z() : v60Var.P();
                if (h == h2) {
                    f = h.g;
                    f2 = h2.g;
                    z = 0.5f;
                }
                this.h.d((int) (f + 0.5f + (((f2 - f) - this.e.g) * z)));
                this.i.d(this.h.g + this.e.g);
            }
        }
    }

    protected void o(je0 je0Var) {
    }

    protected void p(je0 je0Var) {
    }
}
