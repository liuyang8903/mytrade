package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ai2 implements do0 {
    private final y72 a;
    private final y72 b;
    private final y72 c;
    private final y72 d;
    private final y72 e;

    public ai2(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5) {
        this.a = y72Var;
        this.b = y72Var2;
        this.c = y72Var3;
        this.d = y72Var4;
        this.e = y72Var5;
    }

    public static ai2 a(y72 y72Var, y72 y72Var2, y72 y72Var3, y72 y72Var4, y72 y72Var5) {
        return new ai2(y72Var, y72Var2, y72Var3, y72Var4, y72Var5);
    }

    public static zh2 c(i10 i10Var, i10 i10Var2, Object obj, Object obj2, y72 y72Var) {
        return new zh2(i10Var, i10Var2, (fm0) obj, (kk2) obj2, y72Var);
    }

    @Override // defpackage.y72
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zh2 get() {
        return c((i10) this.a.get(), (i10) this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
