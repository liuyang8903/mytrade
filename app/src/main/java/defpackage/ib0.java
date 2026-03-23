package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ib0 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;
    private final ny1 e;

    public ib0(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
        this.e = ny1Var5;
    }

    public static ib0 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5) {
        return new ib0(ny1Var, ny1Var2, ny1Var3, ny1Var4, ny1Var5);
    }

    public static hb0 c(Executor executor, ib ibVar, x33 x33Var, rj0 rj0Var, el2 el2Var) {
        return new hb0(executor, ibVar, x33Var, rj0Var, el2Var);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hb0 get() {
        return c((Executor) this.a.get(), (ib) this.b.get(), (x33) this.c.get(), (rj0) this.d.get(), (el2) this.e.get());
    }
}
