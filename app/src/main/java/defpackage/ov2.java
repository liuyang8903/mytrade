package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ov2 implements jl0 {
    private final ny1 a;
    private final ny1 b;
    private final ny1 c;
    private final ny1 d;
    private final ny1 e;
    private final ny1 f;
    private final ny1 g;
    private final ny1 h;
    private final ny1 i;

    public ov2(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5, ny1 ny1Var6, ny1 ny1Var7, ny1 ny1Var8, ny1 ny1Var9) {
        this.a = ny1Var;
        this.b = ny1Var2;
        this.c = ny1Var3;
        this.d = ny1Var4;
        this.e = ny1Var5;
        this.f = ny1Var6;
        this.g = ny1Var7;
        this.h = ny1Var8;
        this.i = ny1Var9;
    }

    public static ov2 a(ny1 ny1Var, ny1 ny1Var2, ny1 ny1Var3, ny1 ny1Var4, ny1 ny1Var5, ny1 ny1Var6, ny1 ny1Var7, ny1 ny1Var8, ny1 ny1Var9) {
        return new ov2(ny1Var, ny1Var2, ny1Var3, ny1Var4, ny1Var5, ny1Var6, ny1Var7, ny1Var8, ny1Var9);
    }

    public static nv2 c(Context context, ib ibVar, rj0 rj0Var, x33 x33Var, Executor executor, el2 el2Var, p00 p00Var, p00 p00Var2, j00 j00Var) {
        return new nv2(context, ibVar, rj0Var, x33Var, executor, el2Var, p00Var, p00Var2, j00Var);
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nv2 get() {
        return c((Context) this.a.get(), (ib) this.b.get(), (rj0) this.c.get(), (x33) this.d.get(), (Executor) this.e.get(), (el2) this.f.get(), (p00) this.g.get(), (p00) this.h.get(), (j00) this.i.get());
    }
}
