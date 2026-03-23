package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e30 implements n70 {
    public static final e30 m = new e30();

    private e30() {
    }

    @Override // defpackage.n70
    public z70 e() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.n70
    public void i(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
