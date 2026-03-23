package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class rd3 extends ld3 {
    private final xd3 o;

    rd3(xd3 xd3Var, int i) {
        super(xd3Var.size(), i);
        this.o = xd3Var;
    }

    @Override // defpackage.ld3
    protected final Object b(int i) {
        return this.o.get(i);
    }
}
