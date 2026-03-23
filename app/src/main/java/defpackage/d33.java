package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d33 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;

    public d33(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
    }

    public static d33 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4) {
        return new d33(ny1Var, ny1Var2, ny1Var3, ny1Var4);
    }

    public static c33 c(Executor executor, rj0 rj0Var, x33 x33Var, el2 el2Var) {
        return new c33(executor, rj0Var, x33Var, el2Var);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c33 get() {
        return c((Executor) this.a.get(), (rj0) this.b.get(), (x33) this.c.get(), (el2) this.d.get());
    }
}
