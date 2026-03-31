package defpackage;

import defpackage.o60;
import defpackage.te0;
import defpackage.v60;
import defpackage.zd3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xa3 extends zd3 {
    public te0 k;
    rf0 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zd3.b.values().length];
            a = iArr;
            try {
                iArr[zd3.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zd3.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[zd3.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public xa3(v60 v60Var) {
        super(v60Var);
        te0 te0Var = new te0(this);
        this.k = te0Var;
        this.l = null;
        this.h.e = te0.a.TOP;
        this.i.e = te0.a.BOTTOM;
        te0Var.e = te0.a.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.zd3, defpackage.je0
    public void a(je0 je0Var) {
        float f;
        float w;
        float f2;
        int i;
        int i2 = a.a[this.j.ordinal()];
        if (i2 == 1) {
            p(je0Var);
        } else if (i2 == 2) {
            o(je0Var);
        } else if (i2 == 3) {
            v60 v60Var = this.b;
            n(je0Var, v60Var.Q, v60Var.S, 1);
            return;
        }
        rf0 rf0Var = this.e;
        if (rf0Var.c && !rf0Var.j && this.d == v60.b.MATCH_CONSTRAINT) {
            v60 v60Var2 = this.b;
            int i3 = v60Var2.w;
            if (i3 == 2) {
                v60 L = v60Var2.L();
                if (L != null) {
                    if (L.f.e.j) {
                        this.e.d((int) ((r7.g * this.b.D) + 0.5f));
                    }
                }
            } else if (i3 == 3 && v60Var2.e.e.j) {
                int x = v60Var2.x();
                if (x == -1) {
                    v60 v60Var3 = this.b;
                    f = v60Var3.e.e.g;
                    w = v60Var3.w();
                } else if (x == 0) {
                    f2 = r7.e.e.g * this.b.w();
                    i = (int) (f2 + 0.5f);
                    this.e.d(i);
                } else if (x != 1) {
                    i = 0;
                    this.e.d(i);
                } else {
                    v60 v60Var4 = this.b;
                    f = v60Var4.e.e.g;
                    w = v60Var4.w();
                }
                f2 = f / w;
                i = (int) (f2 + 0.5f);
                this.e.d(i);
            }
        }
        te0 te0Var = this.h;
        if (te0Var.c) {
            te0 te0Var2 = this.i;
            if (te0Var2.c) {
                if (te0Var.j && te0Var2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == v60.b.MATCH_CONSTRAINT) {
                    v60 v60Var5 = this.b;
                    if (v60Var5.v == 0 && !v60Var5.i0()) {
                        te0 te0Var3 = (te0) this.h.l.get(0);
                        te0 te0Var4 = (te0) this.i.l.get(0);
                        int i4 = te0Var3.g;
                        te0 te0Var5 = this.h;
                        int i5 = i4 + te0Var5.f;
                        int i6 = te0Var4.g + this.i.f;
                        te0Var5.d(i5);
                        this.i.d(i6);
                        this.e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == v60.b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    te0 te0Var6 = (te0) this.h.l.get(0);
                    int i7 = (((te0) this.i.l.get(0)).g + this.i.f) - (te0Var6.g + this.h.f);
                    rf0 rf0Var2 = this.e;
                    int i8 = rf0Var2.m;
                    if (i7 < i8) {
                        rf0Var2.d(i7);
                    } else {
                        rf0Var2.d(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    te0 te0Var7 = (te0) this.h.l.get(0);
                    te0 te0Var8 = (te0) this.i.l.get(0);
                    int i9 = te0Var7.g + this.h.f;
                    int i10 = te0Var8.g + this.i.f;
                    float P = this.b.P();
                    if (te0Var7 == te0Var8) {
                        i9 = te0Var7.g;
                        i10 = te0Var8.g;
                        P = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * P)));
                    this.i.d(this.h.g + this.e.g);
                }
            }
        }
    }

    @Override // defpackage.zd3
    void d() {
        v60 L;
        v60 L2;
        v60 v60Var = this.b;
        if (v60Var.a) {
            this.e.d(v60Var.y());
        }
        if (!this.e.j) {
            this.d = this.b.R();
            if (this.b.X()) {
                this.l = new yc(this);
            }
            v60.b bVar = this.d;
            if (bVar != v60.b.MATCH_CONSTRAINT) {
                if (bVar == v60.b.MATCH_PARENT && (L2 = this.b.L()) != null && L2.R() == v60.b.FIXED) {
                    int y = (L2.y() - this.b.Q.f()) - this.b.S.f();
                    b(this.h, L2.f.h, this.b.Q.f());
                    b(this.i, L2.f.i, -this.b.S.f());
                    this.e.d(y);
                    return;
                }
                if (this.d == v60.b.FIXED) {
                    this.e.d(this.b.y());
                }
            }
        } else if (this.d == v60.b.MATCH_PARENT && (L = this.b.L()) != null && L.R() == v60.b.FIXED) {
            b(this.h, L.f.h, this.b.Q.f());
            b(this.i, L.f.i, -this.b.S.f());
            return;
        }
        rf0 rf0Var = this.e;
        boolean z = rf0Var.j;
        if (z) {
            v60 v60Var2 = this.b;
            if (v60Var2.a) {
                o60[] o60VarArr = v60Var2.X;
                o60 o60Var = o60VarArr[2];
                o60 o60Var2 = o60Var.f;
                if (o60Var2 != null && o60VarArr[3].f != null) {
                    if (v60Var2.i0()) {
                        this.h.f = this.b.X[2].f();
                        this.i.f = -this.b.X[3].f();
                    } else {
                        te0 h = h(this.b.X[2]);
                        if (h != null) {
                            b(this.h, h, this.b.X[2].f());
                        }
                        te0 h2 = h(this.b.X[3]);
                        if (h2 != null) {
                            b(this.i, h2, -this.b.X[3].f());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.X()) {
                        b(this.k, this.h, this.b.q());
                        return;
                    }
                    return;
                }
                if (o60Var2 != null) {
                    te0 h3 = h(o60Var);
                    if (h3 != null) {
                        b(this.h, h3, this.b.X[2].f());
                        b(this.i, this.h, this.e.g);
                        if (this.b.X()) {
                            b(this.k, this.h, this.b.q());
                            return;
                        }
                        return;
                    }
                    return;
                }
                o60 o60Var3 = o60VarArr[3];
                if (o60Var3.f != null) {
                    te0 h4 = h(o60Var3);
                    if (h4 != null) {
                        b(this.i, h4, -this.b.X[3].f());
                        b(this.h, this.i, -this.e.g);
                    }
                    if (this.b.X()) {
                        b(this.k, this.h, this.b.q());
                        return;
                    }
                    return;
                }
                o60 o60Var4 = o60VarArr[4];
                if (o60Var4.f != null) {
                    te0 h5 = h(o60Var4);
                    if (h5 != null) {
                        b(this.k, h5, 0);
                        b(this.h, this.k, -this.b.q());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                if ((v60Var2 instanceof wz0) || v60Var2.L() == null || this.b.p(o60.b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.L().f.h, this.b.W());
                b(this.i, this.h, this.e.g);
                if (this.b.X()) {
                    b(this.k, this.h, this.b.q());
                    return;
                }
                return;
            }
        }
        if (z || this.d != v60.b.MATCH_CONSTRAINT) {
            rf0Var.b(this);
        } else {
            v60 v60Var3 = this.b;
            int i = v60Var3.w;
            if (i == 2) {
                v60 L3 = v60Var3.L();
                if (L3 != null) {
                    rf0 rf0Var2 = L3.f.e;
                    this.e.l.add(rf0Var2);
                    rf0Var2.k.add(this.e);
                    rf0 rf0Var3 = this.e;
                    rf0Var3.b = true;
                    rf0Var3.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3 && !v60Var3.i0()) {
                v60 v60Var4 = this.b;
                if (v60Var4.v != 3) {
                    rf0 rf0Var4 = v60Var4.e.e;
                    this.e.l.add(rf0Var4);
                    rf0Var4.k.add(this.e);
                    rf0 rf0Var5 = this.e;
                    rf0Var5.b = true;
                    rf0Var5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        v60 v60Var5 = this.b;
        o60[] o60VarArr2 = v60Var5.X;
        o60 o60Var5 = o60VarArr2[2];
        o60 o60Var6 = o60Var5.f;
        if (o60Var6 != null && o60VarArr2[3].f != null) {
            if (v60Var5.i0()) {
                this.h.f = this.b.X[2].f();
                this.i.f = -this.b.X[3].f();
            } else {
                te0 h6 = h(this.b.X[2]);
                te0 h7 = h(this.b.X[3]);
                if (h6 != null) {
                    h6.b(this);
                }
                if (h7 != null) {
                    h7.b(this);
                }
                this.j = zd3.b.CENTER;
            }
            if (this.b.X()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (o60Var6 != null) {
            te0 h8 = h(o60Var5);
            if (h8 != null) {
                b(this.h, h8, this.b.X[2].f());
                c(this.i, this.h, 1, this.e);
                if (this.b.X()) {
                    c(this.k, this.h, 1, this.l);
                }
                v60.b bVar2 = this.d;
                v60.b bVar3 = v60.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.b.w() > 0.0f) {
                    c11 c11Var = this.b.e;
                    if (c11Var.d == bVar3) {
                        c11Var.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            o60 o60Var7 = o60VarArr2[3];
            if (o60Var7.f != null) {
                te0 h9 = h(o60Var7);
                if (h9 != null) {
                    b(this.i, h9, -this.b.X[3].f());
                    c(this.h, this.i, -1, this.e);
                    if (this.b.X()) {
                        c(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                o60 o60Var8 = o60VarArr2[4];
                if (o60Var8.f != null) {
                    te0 h10 = h(o60Var8);
                    if (h10 != null) {
                        b(this.k, h10, 0);
                        c(this.h, this.k, -1, this.l);
                        c(this.i, this.h, 1, this.e);
                    }
                } else if (!(v60Var5 instanceof wz0) && v60Var5.L() != null) {
                    b(this.h, this.b.L().f.h, this.b.W());
                    c(this.i, this.h, 1, this.e);
                    if (this.b.X()) {
                        c(this.k, this.h, 1, this.l);
                    }
                    v60.b bVar4 = this.d;
                    v60.b bVar5 = v60.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.b.w() > 0.0f) {
                        c11 c11Var2 = this.b.e;
                        if (c11Var2.d == bVar5) {
                            c11Var2.e.k.add(this.e);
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

    @Override // defpackage.zd3
    public void e() {
        te0 te0Var = this.h;
        if (te0Var.j) {
            this.b.i1(te0Var.g);
        }
    }

    @Override // defpackage.zd3
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.zd3
    boolean m() {
        return this.d != v60.b.MATCH_CONSTRAINT || this.b.w == 0;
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
        return "VerticalRun " + this.b.u();
    }
}
