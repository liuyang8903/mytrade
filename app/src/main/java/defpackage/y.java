package defpackage;

import defpackage.we2;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class y {
    private a0[] m;
    private int n;
    private int o;
    private rv2 p;

    protected final a0 i() {
        a0 a0Var;
        rv2 rv2Var;
        synchronized (this) {
            try {
                a0[] a0VarArr = this.m;
                if (a0VarArr == null) {
                    a0VarArr = l(2);
                    this.m = a0VarArr;
                } else if (this.n >= a0VarArr.length) {
                    Object[] copyOf = Arrays.copyOf(a0VarArr, a0VarArr.length * 2);
                    k61.d(copyOf, "copyOf(...)");
                    this.m = (a0[]) copyOf;
                    a0VarArr = (a0[]) copyOf;
                }
                int i = this.o;
                do {
                    a0Var = a0VarArr[i];
                    if (a0Var == null) {
                        a0Var = k();
                        a0VarArr[i] = a0Var;
                    }
                    i++;
                    if (i >= a0VarArr.length) {
                        i = 0;
                    }
                    k61.c(a0Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!a0Var.a(this));
                this.o = i;
                this.n++;
                rv2Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (rv2Var != null) {
            rv2Var.b0(1);
        }
        return a0Var;
    }

    public final lt2 j() {
        rv2 rv2Var;
        synchronized (this) {
            rv2Var = this.p;
            if (rv2Var == null) {
                rv2Var = new rv2(this.n);
                this.p = rv2Var;
            }
        }
        return rv2Var;
    }

    protected abstract a0 k();

    protected abstract a0[] l(int i);

    protected final void m(a0 a0Var) {
        rv2 rv2Var;
        int i;
        s80[] b;
        synchronized (this) {
            try {
                int i2 = this.n - 1;
                this.n = i2;
                rv2Var = this.p;
                if (i2 == 0) {
                    this.o = 0;
                }
                k61.c(a0Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b = a0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (s80 s80Var : b) {
            if (s80Var != null) {
                we2.a aVar = we2.n;
                s80Var.resumeWith(we2.b(b83.a));
            }
        }
        if (rv2Var != null) {
            rv2Var.b0(-1);
        }
    }

    protected final int n() {
        return this.n;
    }

    protected final a0[] o() {
        return this.m;
    }
}
