package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t00 implements AutoCloseable, l80 {
    private final z70 m;

    public t00(z70 z70Var) {
        v11.e(z70Var, "coroutineContext");
        this.m = z70Var;
    }

    @Override // defpackage.l80
    public z70 L() {
        return this.m;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        e31.d(L(), null, 1, null);
    }
}
