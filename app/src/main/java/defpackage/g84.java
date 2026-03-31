package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g84 implements n84 {
    private final n84[] a;

    g84(n84... n84VarArr) {
        this.a = n84VarArr;
    }

    @Override // defpackage.n84
    public final m84 a(Class cls) {
        n84[] n84VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            n84 n84Var = n84VarArr[i];
            if (n84Var.b(cls)) {
                return n84Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.n84
    public final boolean b(Class cls) {
        n84[] n84VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (n84VarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
