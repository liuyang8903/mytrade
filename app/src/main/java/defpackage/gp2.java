package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gp2 {
    private static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(gp2.class, "_size");
    private volatile int _size;
    private hp2[] a;

    private final hp2[] f() {
        hp2[] hp2VarArr = this.a;
        if (hp2VarArr == null) {
            hp2[] hp2VarArr2 = new hp2[4];
            this.a = hp2VarArr2;
            return hp2VarArr2;
        }
        if (c() < hp2VarArr.length) {
            return hp2VarArr;
        }
        Object[] copyOf = Arrays.copyOf(hp2VarArr, c() * 2);
        v11.d(copyOf, "copyOf(this, newSize)");
        hp2[] hp2VarArr3 = (hp2[]) copyOf;
        this.a = hp2VarArr3;
        return hp2VarArr3;
    }

    private final void j(int i) {
        b.set(this, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (((java.lang.Comparable) r3).compareTo(r4) < 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void k(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            hp2[] r2 = r5.a
            defpackage.v11.b(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            defpackage.v11.b(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            defpackage.v11.b(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            defpackage.v11.b(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            defpackage.v11.b(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.m(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp2.k(int):void");
    }

    private final void l(int i) {
        while (i > 0) {
            hp2[] hp2VarArr = this.a;
            v11.b(hp2VarArr);
            int i2 = (i - 1) / 2;
            hp2 hp2Var = hp2VarArr[i2];
            v11.b(hp2Var);
            hp2 hp2Var2 = hp2VarArr[i];
            v11.b(hp2Var2);
            if (((Comparable) hp2Var).compareTo(hp2Var2) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    private final void m(int i, int i2) {
        hp2[] hp2VarArr = this.a;
        v11.b(hp2VarArr);
        hp2 hp2Var = hp2VarArr[i2];
        v11.b(hp2Var);
        hp2 hp2Var2 = hp2VarArr[i];
        v11.b(hp2Var2);
        hp2VarArr[i] = hp2Var;
        hp2VarArr[i2] = hp2Var2;
        hp2Var.setIndex(i);
        hp2Var2.setIndex(i2);
    }

    public final void a(hp2 hp2Var) {
        hp2Var.b(this);
        hp2[] f = f();
        int c = c();
        j(c + 1);
        f[c] = hp2Var;
        hp2Var.setIndex(c);
        l(c);
    }

    public final hp2 b() {
        hp2[] hp2VarArr = this.a;
        if (hp2VarArr != null) {
            return hp2VarArr[0];
        }
        return null;
    }

    public final int c() {
        return b.get(this);
    }

    public final boolean d() {
        return c() == 0;
    }

    public final hp2 e() {
        hp2 b2;
        synchronized (this) {
            b2 = b();
        }
        return b2;
    }

    public final boolean g(hp2 hp2Var) {
        boolean z;
        synchronized (this) {
            if (hp2Var.a() == null) {
                z = false;
            } else {
                h(hp2Var.getIndex());
                z = true;
            }
        }
        return z;
    }

    public final hp2 h(int i) {
        hp2[] hp2VarArr = this.a;
        v11.b(hp2VarArr);
        j(c() - 1);
        if (i < c()) {
            m(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                hp2 hp2Var = hp2VarArr[i];
                v11.b(hp2Var);
                hp2 hp2Var2 = hp2VarArr[i2];
                v11.b(hp2Var2);
                if (((Comparable) hp2Var).compareTo(hp2Var2) < 0) {
                    m(i, i2);
                    l(i2);
                }
            }
            k(i);
        }
        hp2 hp2Var3 = hp2VarArr[c()];
        v11.b(hp2Var3);
        hp2Var3.b(null);
        hp2Var3.setIndex(-1);
        hp2VarArr[c()] = null;
        return hp2Var3;
    }

    public final hp2 i() {
        hp2 h;
        synchronized (this) {
            h = c() > 0 ? h(0) : null;
        }
        return h;
    }
}
