package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p13 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(p13.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    private q13[] a;

    private final q13[] g() {
        q13[] q13VarArr = this.a;
        if (q13VarArr == null) {
            q13[] q13VarArr2 = new q13[4];
            this.a = q13VarArr2;
            return q13VarArr2;
        }
        if (c() < q13VarArr.length) {
            return q13VarArr;
        }
        Object[] copyOf = Arrays.copyOf(q13VarArr, c() * 2);
        k61.d(copyOf, "copyOf(...)");
        q13[] q13VarArr3 = (q13[]) copyOf;
        this.a = q13VarArr3;
        return q13VarArr3;
    }

    private final void k(int i) {
        b.set(this, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (((java.lang.Comparable) r3).compareTo(r4) < 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            q13[] r2 = r5.a
            defpackage.k61.b(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            defpackage.k61.b(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            defpackage.k61.b(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            defpackage.k61.b(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            defpackage.k61.b(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p13.l(int):void");
    }

    private final void m(int i) {
        while (i > 0) {
            q13[] q13VarArr = this.a;
            k61.b(q13VarArr);
            int i2 = (i - 1) / 2;
            q13 q13Var = q13VarArr[i2];
            k61.b(q13Var);
            q13 q13Var2 = q13VarArr[i];
            k61.b(q13Var2);
            if (((Comparable) q13Var).compareTo(q13Var2) <= 0) {
                return;
            }
            n(i, i2);
            i = i2;
        }
    }

    private final void n(int i, int i2) {
        q13[] q13VarArr = this.a;
        k61.b(q13VarArr);
        q13 q13Var = q13VarArr[i2];
        k61.b(q13Var);
        q13 q13Var2 = q13VarArr[i];
        k61.b(q13Var2);
        q13VarArr[i] = q13Var;
        q13VarArr[i2] = q13Var2;
        q13Var.setIndex(i);
        q13Var2.setIndex(i2);
    }

    public final void a(q13 q13Var) {
        q13Var.g(this);
        q13[] g = g();
        int c = c();
        k(c + 1);
        g[c] = q13Var;
        q13Var.setIndex(c);
        m(c);
    }

    public final q13 b() {
        q13[] q13VarArr = this.a;
        if (q13VarArr != null) {
            return q13VarArr[0];
        }
        return null;
    }

    public final int c() {
        return b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final q13 f() {
        q13 b2;
        synchronized (this) {
            b2 = b();
        }
        return b2;
    }

    public final boolean h(q13 q13Var) {
        boolean z;
        synchronized (this) {
            if (q13Var.e() == null) {
                z = false;
            } else {
                i(q13Var.getIndex());
                z = true;
            }
        }
        return z;
    }

    public final q13 i(int i) {
        q13[] q13VarArr = this.a;
        k61.b(q13VarArr);
        k(c() - 1);
        if (i < c()) {
            n(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                q13 q13Var = q13VarArr[i];
                k61.b(q13Var);
                q13 q13Var2 = q13VarArr[i2];
                k61.b(q13Var2);
                if (((Comparable) q13Var).compareTo(q13Var2) < 0) {
                    n(i, i2);
                    m(i2);
                }
            }
            l(i);
        }
        q13 q13Var3 = q13VarArr[c()];
        k61.b(q13Var3);
        q13Var3.g(null);
        q13Var3.setIndex(-1);
        q13VarArr[c()] = null;
        return q13Var3;
    }

    public final q13 j() {
        q13 i;
        synchronized (this) {
            i = c() > 0 ? i(0) : null;
        }
        return i;
    }
}
