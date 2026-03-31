package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class dk0 implements s21 {
    private final boolean m;

    public dk0(boolean z) {
        this.m = z;
    }

    @Override // defpackage.s21
    public boolean b() {
        return this.m;
    }

    @Override // defpackage.s21
    public zv1 c() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(b() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
