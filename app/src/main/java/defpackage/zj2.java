package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zj2 implements do0 {
    private final y72 a;

    public zj2(y72 y72Var) {
        this.a = y72Var;
    }

    public static tj2 a(i10 i10Var) {
        return (tj2) w42.c(yj2.a(i10Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static zj2 b(y72 y72Var) {
        return new zj2(y72Var);
    }

    @Override // defpackage.y72
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public tj2 get() {
        return a((i10) this.a.get());
    }
}
