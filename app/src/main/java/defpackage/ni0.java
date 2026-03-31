package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ni0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j) {
        return li0.e((j << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? g(jc2.h(j, -4611686018427387903L, 4611686018427387903L)) : i(k(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j) {
        return li0.e(j << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j) {
        return (-4611686018426999999L > j || j >= 4611686018427000000L) ? g(l(j)) : i(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j) {
        return j * 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j) {
        return j / 1000000;
    }

    public static final long m(int i, pi0 pi0Var) {
        k61.e(pi0Var, "unit");
        return pi0Var.compareTo(pi0.q) <= 0 ? i(qi0.b(i, pi0Var, pi0.n)) : n(i, pi0Var);
    }

    public static final long n(long j, pi0 pi0Var) {
        k61.e(pi0Var, "unit");
        pi0 pi0Var2 = pi0.n;
        long b = qi0.b(4611686018426999999L, pi0Var2, pi0Var);
        return ((-b) > j || j > b) ? g(jc2.h(qi0.a(j, pi0Var, pi0.p), -4611686018427387903L, 4611686018427387903L)) : i(qi0.b(j, pi0Var, pi0Var2));
    }
}
