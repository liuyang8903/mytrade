package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class gt0 implements Comparable {
    private final int m;
    private final int n;
    private final String o;
    private final String p;

    public gt0(int i, int i2, String str, String str2) {
        k61.e(str, "from");
        k61.e(str2, "to");
        this.m = i;
        this.n = i2;
        this.o = str;
        this.p = str2;
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(gt0 gt0Var) {
        k61.e(gt0Var, "other");
        int i = this.m - gt0Var.m;
        return i == 0 ? this.n - gt0Var.n : i;
    }

    public final String e() {
        return this.o;
    }

    public final int f() {
        return this.m;
    }

    public final String g() {
        return this.p;
    }
}
