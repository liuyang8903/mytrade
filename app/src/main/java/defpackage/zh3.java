package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zh3 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;
    private final y72 d;

    public zh3(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
        this.d = y72Var4;
    }

    public static zh3 a(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4) {
        return new zh3(y72Var, y72Var2, y72Var3, y72Var4);
    }

    public static yh3 c(Executor executor, em0 em0Var, xi3 xi3Var, gx2 gx2Var) {
        return new yh3(executor, em0Var, xi3Var, gx2Var);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yh3 get() {
        return c((Executor) this.a.get(), (em0) this.b.get(), (xi3) this.c.get(), (gx2) this.d.get());
    }
}
