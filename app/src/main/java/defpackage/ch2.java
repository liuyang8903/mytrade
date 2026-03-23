package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ch2 implements n70, o80 {
    private final n70 m;
    private final z70 n;

    public ch2(n70 n70Var, z70 z70Var) {
        this.m = n70Var;
        this.n = z70Var;
    }

    @Override // defpackage.n70
    public z70 e() {
        return this.n;
    }

    @Override // defpackage.o80
    public o80 h() {
        n70 n70Var = this.m;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.n70
    public void i(Object obj) {
        this.m.i(obj);
    }
}
