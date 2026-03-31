package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gd0 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;
    private final y72 d;
    private final y72 e;

    public gd0(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
        this.d = y72Var4;
        this.e = y72Var5;
    }

    public static gd0 a(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5) {
        return new gd0(y72Var, y72Var2, y72Var3, y72Var4, y72Var5);
    }

    public static fd0 c(Executor executor, mb mbVar, xi3 xi3Var, em0 em0Var, gx2 gx2Var) {
        return new fd0(executor, mbVar, xi3Var, em0Var, gx2Var);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fd0 get() {
        return c((Executor) this.a.get(), (mb) this.b.get(), (xi3) this.c.get(), (em0) this.d.get(), (gx2) this.e.get());
    }
}
