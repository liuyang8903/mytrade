package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ds3 implements ks3 {
    private final ks3[] a;

    ds3(ks3... ks3VarArr) {
        this.a = ks3VarArr;
    }

    @Override // defpackage.ks3
    public final js3 a(Class cls) {
        ks3[] ks3VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            ks3 ks3Var = ks3VarArr[i];
            if (ks3Var.b(cls)) {
                return ks3Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.ks3
    public final boolean b(Class cls) {
        ks3[] ks3VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (ks3VarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
