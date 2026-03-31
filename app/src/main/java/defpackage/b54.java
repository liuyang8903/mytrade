package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b54 extends a54 {
    private final Object m;

    b54(Object obj) {
        this.m = obj;
    }

    @Override // defpackage.a54
    public final Object a() {
        return this.m;
    }

    @Override // defpackage.a54
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b54) {
            return this.m.equals(((b54) obj).m);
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
