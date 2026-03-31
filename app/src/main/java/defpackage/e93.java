package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e93 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;
    private final y72 d;
    private final y72 e;
    private final y72 f;
    private final y72 g;
    private final y72 h;
    private final y72 i;

    public e93(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5, y72 y72Var6, y72 y72Var7, y72 y72Var8, y72 y72Var9) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
        this.d = y72Var4;
        this.e = y72Var5;
        this.f = y72Var6;
        this.g = y72Var7;
        this.h = y72Var8;
        this.i = y72Var9;
    }

    public static e93 a(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5, y72 y72Var6, y72 y72Var7, y72 y72Var8, y72 y72Var9) {
        return new e93(y72Var, y72Var2, y72Var3, y72Var4, y72Var5, y72Var6, y72Var7, y72Var8, y72Var9);
    }

    public static d93 c(Context context, mb mbVar, em0 em0Var, xi3 xi3Var, Executor executor, gx2 gx2Var, i10 i10Var, i10 i10Var2, c10 c10Var) {
        return new d93(context, mbVar, em0Var, xi3Var, executor, gx2Var, i10Var, i10Var2, c10Var);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d93 get() {
        return c((Context) this.a.get(), (mb) this.b.get(), (em0) this.c.get(), (xi3) this.d.get(), (Executor) this.e.get(), (gx2) this.f.get(), (i10) this.g.get(), (i10) this.h.get(), (c10) this.i.get());
    }
}
