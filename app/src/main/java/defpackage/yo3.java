package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class yo3 extends xo3 {
    private final Object m;

    yo3(Object obj) {
        this.m = obj;
    }

    @Override // defpackage.xo3
    public final Object a() {
        return this.m;
    }

    @Override // defpackage.xo3
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yo3) {
            return this.m.equals(((yo3) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return this.m.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.m + ")";
    }
}
