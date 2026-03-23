package defpackage;

import defpackage.c03;
import defpackage.h50;
import defpackage.o50;
import defpackage.tc0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fx2 extends c03 {
    public tc0 k;
    pd0 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c03.b.values().length];
            a = iArr;
            try {
                iArr[c03.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c03.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c03.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public fx2(o50 o50Var) {
        super(o50Var);
        tc0 tc0Var = new tc0(this);
        this.k = tc0Var;
        this.l = null;
        this.h.e = tc0.a.TOP;
        this.i.e = tc0.a.BOTTOM;
        tc0Var.e = tc0.a.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.c03, defpackage.nc0
    public void a(nc0 nc0Var) {
        float f;
        float u;
        float f2;
        int i;
        int i2 = a.a[this.j.ordinal()];
        if (i2 == 1) {
            p(nc0Var);
        } else if (i2 == 2) {
            o(nc0Var);
        } else if (i2 == 3) {
            o50 o50Var = this.b;
            n(nc0Var, o50Var.E, o50Var.G, 1);
            return;
        }
        pd0 pd0Var = this.e;
        if (pd0Var.c && !pd0Var.j && this.d == o50.b.MATCH_CONSTRAINT) {
            o50 o50Var2 = this.b;
            int i3 = o50Var2.m;
            if (i3 == 2) {
                o50 H = o50Var2.H();
                if (H != null) {
                    if (H.f.e.j) {
                        this.e.d((int) ((r7.g * this.b.t) + 0.5f));
                    }
                }
            } else if (i3 == 3 && o50Var2.e.e.j) {
                int v = o50Var2.v();
                if (v == -1) {
                    o50 o50Var3 = this.b;
                    f = o50Var3.e.e.g;
                    u = o50Var3.u();
                } else if (v == 0) {
                    f2 = r7.e.e.g * this.b.u();
                    i = (int) (f2 + 0.5f);
                    this.e.d(i);
                } else if (v != 1) {
                    i = 0;
                    this.e.d(i);
                } else {
                    o50 o50Var4 = this.b;
                    f = o50Var4.e.e.g;
                    u = o50Var4.u();
                }
                f2 = f / u;
                i = (int) (f2 + 0.5f);
                this.e.d(i);
            }
        }
        tc0 tc0Var = this.h;
        if (tc0Var.c) {
            tc0 tc0Var2 = this.i;
            if (tc0Var2.c) {
                if (tc0Var.j && tc0Var2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == o50.b.MATCH_CONSTRAINT) {
                    o50 o50Var5 = this.b;
                    if (o50Var5.l == 0 && !o50Var5.Y()) {
                        tc0 tc0Var3 = (tc0) this.h.l.get(0);
                        tc0 tc0Var4 = (tc0) this.i.l.get(0);
                        int i4 = tc0Var3.g;
                        tc0 tc0Var5 = this.h;
                        int i5 = i4 + tc0Var5.f;
                        int i6 = tc0Var4.g + this.i.f;
                        tc0Var5.d(i5);
                        this.i.d(i6);
                        this.e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == o50.b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    tc0 tc0Var6 = (tc0) this.h.l.get(0);
                    int i7 = (((tc0) this.i.l.get(0)).g + this.i.f) - (tc0Var6.g + this.h.f);
                    pd0 pd0Var2 = this.e;
                    int i8 = pd0Var2.m;
                    if (i7 < i8) {
                        pd0Var2.d(i7);
                    } else {
                        pd0Var2.d(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    tc0 tc0Var7 = (tc0) this.h.l.get(0);
                    tc0 tc0Var8 = (tc0) this.i.l.get(0);
                    int i9 = tc0Var7.g + this.h.f;
                    int i10 = tc0Var8.g + this.i.f;
                    float L = this.b.L();
                    if (tc0Var7 == tc0Var8) {
                        i9 = tc0Var7.g;
                        i10 = tc0Var8.g;
                        L = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * L)));
                    this.i.d(this.h.g + this.e.g);
                }
            }
        }
    }

    @Override // defpackage.c03
    void d() {
        o50 H;
        o50 H2;
        o50 o50Var = this.b;
        if (o50Var.a) {
            this.e.d(o50Var.w());
        }
        if (!this.e.j) {
            this.d = this.b.N();
            if (this.b.T()) {
                this.l = new qc(this);
            }
            o50.b bVar = this.d;
            if (bVar != o50.b.MATCH_CONSTRAINT) {
                if (bVar == o50.b.MATCH_PARENT && (H2 = this.b.H()) != null && H2.N() == o50.b.FIXED) {
                    int w = (H2.w() - this.b.E.c()) - this.b.G.c();
                    b(this.h, H2.f.h, this.b.E.c());
                    b(this.i, H2.f.i, -this.b.G.c());
                    this.e.d(w);
                    return;
                }
                if (this.d == o50.b.FIXED) {
                    this.e.d(this.b.w());
                }
            }
        } else if (this.d == o50.b.MATCH_PARENT && (H = this.b.H()) != null && H.N() == o50.b.FIXED) {
            b(this.h, H.f.h, this.b.E.c());
            b(this.i, H.f.i, -this.b.G.c());
            return;
        }
        pd0 pd0Var = this.e;
        boolean z = pd0Var.j;
        if (z) {
            o50 o50Var2 = this.b;
            if (o50Var2.a) {
                h50[] h50VarArr = o50Var2.L;
                h50 h50Var = h50VarArr[2];
                h50 h50Var2 = h50Var.d;
                if (h50Var2 != null && h50VarArr[3].d != null) {
                    if (o50Var2.Y()) {
                        this.h.f = this.b.L[2].c();
                        this.i.f = -this.b.L[3].c();
                    } else {
                        tc0 h = h(this.b.L[2]);
                        if (h != null) {
                            b(this.h, h, this.b.L[2].c());
                        }
                        tc0 h2 = h(this.b.L[3]);
                        if (h2 != null) {
                            b(this.i, h2, -this.b.L[3].c());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.T()) {
                        b(this.k, this.h, this.b.o());
                        return;
                    }
                    return;
                }
                if (h50Var2 != null) {
                    tc0 h3 = h(h50Var);
                    if (h3 != null) {
                        b(this.h, h3, this.b.L[2].c());
                        b(this.i, this.h, this.e.g);
                        if (this.b.T()) {
                            b(this.k, this.h, this.b.o());
                            return;
                        }
                        return;
                    }
                    return;
                }
                h50 h50Var3 = h50VarArr[3];
                if (h50Var3.d != null) {
                    tc0 h4 = h(h50Var3);
                    if (h4 != null) {
                        b(this.i, h4, -this.b.L[3].c());
                        b(this.h, this.i, -this.e.g);
                    }
                    if (this.b.T()) {
                        b(this.k, this.h, this.b.o());
                        return;
                    }
                    return;
                }
                h50 h50Var4 = h50VarArr[4];
                if (h50Var4.d != null) {
                    tc0 h5 = h(h50Var4);
                    if (h5 != null) {
                        b(this.k, h5, 0);
                        b(this.h, this.k, -this.b.o());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                if ((o50Var2 instanceof jv0) || o50Var2.H() == null || this.b.n(h50.b.CENTER).d != null) {
                    return;
                }
                b(this.h, this.b.H().f.h, this.b.S());
                b(this.i, this.h, this.e.g);
                if (this.b.T()) {
                    b(this.k, this.h, this.b.o());
                    return;
                }
                return;
            }
        }
        if (z || this.d != o50.b.MATCH_CONSTRAINT) {
            pd0Var.b(this);
        } else {
            o50 o50Var3 = this.b;
            int i = o50Var3.m;
            if (i == 2) {
                o50 H3 = o50Var3.H();
                if (H3 != null) {
                    pd0 pd0Var2 = H3.f.e;
                    this.e.l.add(pd0Var2);
                    pd0Var2.k.add(this.e);
                    pd0 pd0Var3 = this.e;
                    pd0Var3.b = true;
                    pd0Var3.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3 && !o50Var3.Y()) {
                o50 o50Var4 = this.b;
                if (o50Var4.l != 3) {
                    pd0 pd0Var4 = o50Var4.e.e;
                    this.e.l.add(pd0Var4);
                    pd0Var4.k.add(this.e);
                    pd0 pd0Var5 = this.e;
                    pd0Var5.b = true;
                    pd0Var5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        o50 o50Var5 = this.b;
        h50[] h50VarArr2 = o50Var5.L;
        h50 h50Var5 = h50VarArr2[2];
        h50 h50Var6 = h50Var5.d;
        if (h50Var6 != null && h50VarArr2[3].d != null) {
            if (o50Var5.Y()) {
                this.h.f = this.b.L[2].c();
                this.i.f = -this.b.L[3].c();
            } else {
                tc0 h6 = h(this.b.L[2]);
                tc0 h7 = h(this.b.L[3]);
                h6.b(this);
                h7.b(this);
                this.j = c03.b.CENTER;
            }
            if (this.b.T()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (h50Var6 != null) {
            tc0 h8 = h(h50Var5);
            if (h8 != null) {
                b(this.h, h8, this.b.L[2].c());
                c(this.i, this.h, 1, this.e);
                if (this.b.T()) {
                    c(this.k, this.h, 1, this.l);
                }
                o50.b bVar2 = this.d;
                o50.b bVar3 = o50.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.b.u() > 0.0f) {
                    pw0 pw0Var = this.b.e;
                    if (pw0Var.d == bVar3) {
                        pw0Var.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            h50 h50Var7 = h50VarArr2[3];
            if (h50Var7.d != null) {
                tc0 h9 = h(h50Var7);
                if (h9 != null) {
                    b(this.i, h9, -this.b.L[3].c());
                    c(this.h, this.i, -1, this.e);
                    if (this.b.T()) {
                        c(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                h50 h50Var8 = h50VarArr2[4];
                if (h50Var8.d != null) {
                    tc0 h10 = h(h50Var8);
                    if (h10 != null) {
                        b(this.k, h10, 0);
                        c(this.h, this.k, -1, this.l);
                        c(this.i, this.h, 1, this.e);
                    }
                } else if (!(o50Var5 instanceof jv0) && o50Var5.H() != null) {
                    b(this.h, this.b.H().f.h, this.b.S());
                    c(this.i, this.h, 1, this.e);
                    if (this.b.T()) {
                        c(this.k, this.h, 1, this.l);
                    }
                    o50.b bVar4 = this.d;
                    o50.b bVar5 = o50.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.b.u() > 0.0f) {
                        pw0 pw0Var2 = this.b.e;
                        if (pw0Var2.d == bVar5) {
                            pw0Var2.e.k.add(this.e);
                            this.e.l.add(this.b.e.e);
                            this.e.a = this;
                        }
                    }
                }
            }
        }
        if (this.e.l.size() == 0) {
            this.e.c = true;
        }
    }

    @Override // defpackage.c03
    public void e() {
        tc0 tc0Var = this.h;
        if (tc0Var.j) {
            this.b.H0(tc0Var.g);
        }
    }

    @Override // defpackage.c03
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.c03
    boolean m() {
        return this.d != o50.b.MATCH_CONSTRAINT || this.b.m == 0;
    }

    void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.b.s();
    }
}
