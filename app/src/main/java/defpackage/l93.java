package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class l93 extends i93 {
    private final n93 o;

    l93(n93 n93Var, int i) {
        super(n93Var.size(), i);
        this.o = n93Var;
    }

    @Override // defpackage.i93
    protected final Object b(int i) {
        return this.o.get(i);
    }
}
