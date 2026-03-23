package defpackage;

import defpackage.b52;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class v {
    private x[] m;
    private int n;
    private int o;
    private sj2 p;

    protected final x g() {
        x xVar;
        sj2 sj2Var;
        synchronized (this) {
            try {
                x[] xVarArr = this.m;
                if (xVarArr == null) {
                    xVarArr = i(2);
                    this.m = xVarArr;
                } else if (this.n >= xVarArr.length) {
                    Object[] copyOf = Arrays.copyOf(xVarArr, xVarArr.length * 2);
                    v11.d(copyOf, "copyOf(this, newSize)");
                    this.m = (x[]) copyOf;
                    xVarArr = (x[]) copyOf;
                }
                int i = this.o;
                do {
                    xVar = xVarArr[i];
                    if (xVar == null) {
                        xVar = h();
                        xVarArr[i] = xVar;
                    }
                    i++;
                    if (i >= xVarArr.length) {
                        i = 0;
                    }
                    v11.c(xVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!xVar.a(this));
                this.o = i;
                this.n++;
                sj2Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sj2Var != null) {
            sj2Var.b0(1);
        }
        return xVar;
    }

    protected abstract x h();

    protected abstract x[] i(int i);

    protected final void k(x xVar) {
        sj2 sj2Var;
        int i;
        n70[] b;
        synchronized (this) {
            try {
                int i2 = this.n - 1;
                this.n = i2;
                sj2Var = this.p;
                if (i2 == 0) {
                    this.o = 0;
                }
                v11.c(xVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b = xVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (n70 n70Var : b) {
            if (n70Var != null) {
                b52.a aVar = b52.m;
                n70Var.i(b52.a(qu2.a));
            }
        }
        if (sj2Var != null) {
            sj2Var.b0(-1);
        }
    }

    protected final int m() {
        return this.n;
    }

    public final oh2 n() {
        sj2 sj2Var;
        synchronized (this) {
            sj2Var = this.p;
            if (sj2Var == null) {
                sj2Var = new sj2(this.n);
                this.p = sj2Var;
            }
        }
        return sj2Var;
    }

    protected final x[] o() {
        return this.m;
    }
}
