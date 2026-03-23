package defpackage;

import defpackage.c03;
import defpackage.h50;
import defpackage.o50;
import defpackage.tc0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pw0 extends c03 {
    private static int[] k = new int[2];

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

    public pw0(o50 o50Var) {
        super(o50Var);
        this.h.e = tc0.a.LEFT;
        this.i.e = tc0.a.RIGHT;
        this.f = 0;
    }

    private void q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02a8, code lost:
    
        if (r7 != 1) goto L131;
     */
    @Override // defpackage.c03, defpackage.nc0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.nc0 r14) {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw0.a(nc0):void");
    }

    @Override // defpackage.c03
    void d() {
        o50 H;
        o50 H2;
        o50 o50Var = this.b;
        if (o50Var.a) {
            this.e.d(o50Var.Q());
        }
        if (this.e.j) {
            o50.b bVar = this.d;
            o50.b bVar2 = o50.b.MATCH_PARENT;
            if (bVar == bVar2 && (((H = this.b.H()) != null && H.z() == o50.b.FIXED) || H.z() == bVar2)) {
                b(this.h, H.e.h, this.b.D.c());
                b(this.i, H.e.i, -this.b.F.c());
                return;
            }
        } else {
            o50.b z = this.b.z();
            this.d = z;
            if (z != o50.b.MATCH_CONSTRAINT) {
                o50.b bVar3 = o50.b.MATCH_PARENT;
                if (z == bVar3 && (((H2 = this.b.H()) != null && H2.z() == o50.b.FIXED) || H2.z() == bVar3)) {
                    int Q = (H2.Q() - this.b.D.c()) - this.b.F.c();
                    b(this.h, H2.e.h, this.b.D.c());
                    b(this.i, H2.e.i, -this.b.F.c());
                    this.e.d(Q);
                    return;
                }
                if (this.d == o50.b.FIXED) {
                    this.e.d(this.b.Q());
                }
            }
        }
        pd0 pd0Var = this.e;
        if (pd0Var.j) {
            o50 o50Var2 = this.b;
            if (o50Var2.a) {
                h50[] h50VarArr = o50Var2.L;
                h50 h50Var = h50VarArr[0];
                h50 h50Var2 = h50Var.d;
                if (h50Var2 != null && h50VarArr[1].d != null) {
                    if (o50Var2.W()) {
                        this.h.f = this.b.L[0].c();
                        this.i.f = -this.b.L[1].c();
                        return;
                    }
                    tc0 h = h(this.b.L[0]);
                    if (h != null) {
                        b(this.h, h, this.b.L[0].c());
                    }
                    tc0 h2 = h(this.b.L[1]);
                    if (h2 != null) {
                        b(this.i, h2, -this.b.L[1].c());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
                if (h50Var2 != null) {
                    tc0 h3 = h(h50Var);
                    if (h3 != null) {
                        b(this.h, h3, this.b.L[0].c());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                h50 h50Var3 = h50VarArr[1];
                if (h50Var3.d != null) {
                    tc0 h4 = h(h50Var3);
                    if (h4 != null) {
                        b(this.i, h4, -this.b.L[1].c());
                        b(this.h, this.i, -this.e.g);
                        return;
                    }
                    return;
                }
                if ((o50Var2 instanceof jv0) || o50Var2.H() == null || this.b.n(h50.b.CENTER).d != null) {
                    return;
                }
                b(this.h, this.b.H().e.h, this.b.R());
                b(this.i, this.h, this.e.g);
                return;
            }
        }
        if (this.d == o50.b.MATCH_CONSTRAINT) {
            o50 o50Var3 = this.b;
            int i = o50Var3.l;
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
            } else if (i == 3) {
                if (o50Var3.m == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    fx2 fx2Var = o50Var3.f;
                    fx2Var.h.a = this;
                    fx2Var.i.a = this;
                    pd0Var.a = this;
                    if (o50Var3.Y()) {
                        this.e.l.add(this.b.f.e);
                        this.b.f.e.k.add(this.e);
                        fx2 fx2Var2 = this.b.f;
                        fx2Var2.e.a = this;
                        this.e.l.add(fx2Var2.h);
                        this.e.l.add(this.b.f.i);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                    } else if (this.b.W()) {
                        this.b.f.e.l.add(this.e);
                        this.e.k.add(this.b.f.e);
                    } else {
                        this.b.f.e.l.add(this.e);
                    }
                } else {
                    pd0 pd0Var4 = o50Var3.f.e;
                    pd0Var.l.add(pd0Var4);
                    pd0Var4.k.add(this.e);
                    this.b.f.h.k.add(this.e);
                    this.b.f.i.k.add(this.e);
                    pd0 pd0Var5 = this.e;
                    pd0Var5.b = true;
                    pd0Var5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        o50 o50Var4 = this.b;
        h50[] h50VarArr2 = o50Var4.L;
        h50 h50Var4 = h50VarArr2[0];
        h50 h50Var5 = h50Var4.d;
        if (h50Var5 != null && h50VarArr2[1].d != null) {
            if (o50Var4.W()) {
                this.h.f = this.b.L[0].c();
                this.i.f = -this.b.L[1].c();
                return;
            }
            tc0 h5 = h(this.b.L[0]);
            tc0 h6 = h(this.b.L[1]);
            h5.b(this);
            h6.b(this);
            this.j = c03.b.CENTER;
            return;
        }
        if (h50Var5 != null) {
            tc0 h7 = h(h50Var4);
            if (h7 != null) {
                b(this.h, h7, this.b.L[0].c());
                c(this.i, this.h, 1, this.e);
                return;
            }
            return;
        }
        h50 h50Var6 = h50VarArr2[1];
        if (h50Var6.d != null) {
            tc0 h8 = h(h50Var6);
            if (h8 != null) {
                b(this.i, h8, -this.b.L[1].c());
                c(this.h, this.i, -1, this.e);
                return;
            }
            return;
        }
        if ((o50Var4 instanceof jv0) || o50Var4.H() == null) {
            return;
        }
        b(this.h, this.b.H().e.h, this.b.R());
        c(this.i, this.h, 1, this.e);
    }

    @Override // defpackage.c03
    public void e() {
        tc0 tc0Var = this.h;
        if (tc0Var.j) {
            this.b.G0(tc0Var.g);
        }
    }

    @Override // defpackage.c03
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.c03
    boolean m() {
        return this.d != o50.b.MATCH_CONSTRAINT || this.b.l == 0;
    }

    void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.s();
    }
}
