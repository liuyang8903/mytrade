package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qh0 implements iy0 {
    private final boolean m;

    public qh0(boolean z) {
        this.m = z;
    }

    @Override // defpackage.iy0
    public boolean a() {
        return this.m;
    }

    @Override // defpackage.iy0
    public co1 e() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
