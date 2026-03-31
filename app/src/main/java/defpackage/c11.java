package defpackage;

import defpackage.o60;
import defpackage.te0;
import defpackage.v60;
import defpackage.zd3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c11 extends zd3 {
    private static int[] k = new int[2];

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

    public c11(v60 v60Var) {
        super(v60Var);
        this.h.e = te0.a.LEFT;
        this.i.e = te0.a.RIGHT;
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

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02a5, code lost:
    
        if (r7 != 1) goto L131;
     */
    @Override // defpackage.zd3, defpackage.je0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.je0 r14) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c11.a(je0):void");
    }

    @Override // defpackage.zd3
    void d() {
        v60 L;
        v60 L2;
        v60 v60Var = this.b;
        if (v60Var.a) {
            this.e.d(v60Var.U());
        }
        if (this.e.j) {
            v60.b bVar = this.d;
            v60.b bVar2 = v60.b.MATCH_PARENT;
            if (bVar == bVar2 && (L = this.b.L()) != null && (L.B() == v60.b.FIXED || L.B() == bVar2)) {
                b(this.h, L.e.h, this.b.P.f());
                b(this.i, L.e.i, -this.b.R.f());
                return;
            }
        } else {
            v60.b B = this.b.B();
            this.d = B;
            if (B != v60.b.MATCH_CONSTRAINT) {
                v60.b bVar3 = v60.b.MATCH_PARENT;
                if (B == bVar3 && (L2 = this.b.L()) != null && (L2.B() == v60.b.FIXED || L2.B() == bVar3)) {
                    int U = (L2.U() - this.b.P.f()) - this.b.R.f();
                    b(this.h, L2.e.h, this.b.P.f());
                    b(this.i, L2.e.i, -this.b.R.f());
                    this.e.d(U);
                    return;
                }
                if (this.d == v60.b.FIXED) {
                    this.e.d(this.b.U());
                }
            }
        }
        rf0 rf0Var = this.e;
        if (rf0Var.j) {
            v60 v60Var2 = this.b;
            if (v60Var2.a) {
                o60[] o60VarArr = v60Var2.X;
                o60 o60Var = o60VarArr[0];
                o60 o60Var2 = o60Var.f;
                if (o60Var2 != null && o60VarArr[1].f != null) {
                    if (v60Var2.g0()) {
                        this.h.f = this.b.X[0].f();
                        this.i.f = -this.b.X[1].f();
                        return;
                    }
                    te0 h = h(this.b.X[0]);
                    if (h != null) {
                        b(this.h, h, this.b.X[0].f());
                    }
                    te0 h2 = h(this.b.X[1]);
                    if (h2 != null) {
                        b(this.i, h2, -this.b.X[1].f());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
                if (o60Var2 != null) {
                    te0 h3 = h(o60Var);
                    if (h3 != null) {
                        b(this.h, h3, this.b.X[0].f());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                o60 o60Var3 = o60VarArr[1];
                if (o60Var3.f != null) {
                    te0 h4 = h(o60Var3);
                    if (h4 != null) {
                        b(this.i, h4, -this.b.X[1].f());
                        b(this.h, this.i, -this.e.g);
                        return;
                    }
                    return;
                }
                if ((v60Var2 instanceof wz0) || v60Var2.L() == null || this.b.p(o60.b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.L().e.h, this.b.V());
                b(this.i, this.h, this.e.g);
                return;
            }
        }
        if (this.d == v60.b.MATCH_CONSTRAINT) {
            v60 v60Var3 = this.b;
            int i = v60Var3.v;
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
            } else if (i == 3) {
                if (v60Var3.w == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    xa3 xa3Var = v60Var3.f;
                    xa3Var.h.a = this;
                    xa3Var.i.a = this;
                    rf0Var.a = this;
                    if (v60Var3.i0()) {
                        this.e.l.add(this.b.f.e);
                        this.b.f.e.k.add(this.e);
                        xa3 xa3Var2 = this.b.f;
                        xa3Var2.e.a = this;
                        this.e.l.add(xa3Var2.h);
                        this.e.l.add(this.b.f.i);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                    } else if (this.b.g0()) {
                        this.b.f.e.l.add(this.e);
                        this.e.k.add(this.b.f.e);
                    } else {
                        this.b.f.e.l.add(this.e);
                    }
                } else {
                    rf0 rf0Var4 = v60Var3.f.e;
                    rf0Var.l.add(rf0Var4);
                    rf0Var4.k.add(this.e);
                    this.b.f.h.k.add(this.e);
                    this.b.f.i.k.add(this.e);
                    rf0 rf0Var5 = this.e;
                    rf0Var5.b = true;
                    rf0Var5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        v60 v60Var4 = this.b;
        o60[] o60VarArr2 = v60Var4.X;
        o60 o60Var4 = o60VarArr2[0];
        o60 o60Var5 = o60Var4.f;
        if (o60Var5 != null && o60VarArr2[1].f != null) {
            if (v60Var4.g0()) {
                this.h.f = this.b.X[0].f();
                this.i.f = -this.b.X[1].f();
                return;
            }
            te0 h5 = h(this.b.X[0]);
            te0 h6 = h(this.b.X[1]);
            if (h5 != null) {
                h5.b(this);
            }
            if (h6 != null) {
                h6.b(this);
            }
            this.j = zd3.b.CENTER;
            return;
        }
        if (o60Var5 != null) {
            te0 h7 = h(o60Var4);
            if (h7 != null) {
                b(this.h, h7, this.b.X[0].f());
                c(this.i, this.h, 1, this.e);
                return;
            }
            return;
        }
        o60 o60Var6 = o60VarArr2[1];
        if (o60Var6.f != null) {
            te0 h8 = h(o60Var6);
            if (h8 != null) {
                b(this.i, h8, -this.b.X[1].f());
                c(this.h, this.i, -1, this.e);
                return;
            }
            return;
        }
        if ((v60Var4 instanceof wz0) || v60Var4.L() == null) {
            return;
        }
        b(this.h, this.b.L().e.h, this.b.V());
        c(this.i, this.h, 1, this.e);
    }

    @Override // defpackage.zd3
    public void e() {
        te0 te0Var = this.h;
        if (te0Var.j) {
            this.b.h1(te0Var.g);
        }
    }

    @Override // defpackage.zd3
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.zd3
    boolean m() {
        return this.d != v60.b.MATCH_CONSTRAINT || this.b.v == 0;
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
        return "HorizontalRun " + this.b.u();
    }
}
