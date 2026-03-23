package defpackage;

import defpackage.zj;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class z40 extends kh {
    private final int y;
    private final jh z;

    public z40(int i, jh jhVar, lr0 lr0Var) {
        super(i, lr0Var);
        this.y = i;
        this.z = jhVar;
        if (jhVar == jh.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + s32.b(kh.class).b() + " instead").toString());
        }
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
    }

    static /* synthetic */ Object K0(z40 z40Var, Object obj, n70 n70Var) {
        fu2 d;
        Object N0 = z40Var.N0(obj, true);
        if (!(N0 instanceof zj.a)) {
            return qu2.a;
        }
        zj.e(N0);
        lr0 lr0Var = z40Var.n;
        if (lr0Var == null || (d = zq1.d(lr0Var, obj, null, 2, null)) == null) {
            throw z40Var.P();
        }
        ak0.a(d, z40Var.P());
        throw d;
    }

    private final Object L0(Object obj, boolean z) {
        lr0 lr0Var;
        fu2 d;
        Object y = super.y(obj);
        if (zj.i(y) || zj.h(y)) {
            return y;
        }
        if (!z || (lr0Var = this.n) == null || (d = zq1.d(lr0Var, obj, null, 2, null)) == null) {
            return zj.b.c(qu2.a);
        }
        throw d;
    }

    private final Object M0(Object obj) {
        bk bkVar;
        int i;
        z40 z40Var;
        Object obj2 = lh.d;
        bk bkVar2 = (bk) kh.t.get(this);
        while (true) {
            long andIncrement = kh.p.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean a0 = a0(andIncrement);
            int i2 = lh.b;
            long j2 = j / i2;
            int i3 = (int) (j % i2);
            if (bkVar2.o != j2) {
                bkVar = K(j2, bkVar2);
                if (bkVar != null) {
                    z40Var = this;
                    i = i3;
                } else if (a0) {
                    return zj.b.a(P());
                }
            } else {
                bkVar = bkVar2;
                i = i3;
                z40Var = this;
            }
            Object obj3 = obj;
            int F0 = z40Var.F0(bkVar, i, obj3, j, obj2, a0);
            bkVar2 = bkVar;
            if (F0 == 0) {
                bkVar2.b();
                return zj.b.c(qu2.a);
            }
            if (F0 == 1) {
                return zj.b.c(qu2.a);
            }
            if (F0 == 2) {
                if (a0) {
                    bkVar2.p();
                    return zj.b.a(P());
                }
                sz2 sz2Var = obj2 instanceof sz2 ? (sz2) obj2 : null;
                if (sz2Var != null) {
                    p0(sz2Var, bkVar2, i);
                }
                G((bkVar2.o * i2) + i);
                return zj.b.c(qu2.a);
            }
            if (F0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (F0 == 4) {
                if (j < O()) {
                    bkVar2.b();
                }
                return zj.b.a(P());
            }
            if (F0 == 5) {
                bkVar2.b();
            }
            obj = obj3;
        }
    }

    private final Object N0(Object obj, boolean z) {
        return this.z == jh.DROP_LATEST ? L0(obj, z) : M0(obj);
    }

    @Override // defpackage.kh
    protected boolean b0() {
        return this.z == jh.DROP_OLDEST;
    }

    @Override // defpackage.kh, defpackage.kb2
    public Object l(Object obj, n70 n70Var) {
        return K0(this, obj, n70Var);
    }

    @Override // defpackage.kh, defpackage.kb2
    public Object y(Object obj) {
        return N0(obj, false);
    }
}
