package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g23 {
    public static final e23 a(long j, yd0 yd0Var, p71 p71Var) {
        return new e23("Timed out waiting for " + j + " ms", p71Var);
    }

    private static final Object b(f23 f23Var, bw0 bw0Var) {
        x71.e(f23Var, zd0.c(f23Var.p.getContext()).w(f23Var.q, f23Var, f23Var.getContext()));
        return s73.c(f23Var, f23Var, bw0Var);
    }

    public static final Object c(long j, bw0 bw0Var, s80 s80Var) {
        if (j <= 0) {
            throw new e23("Timed out immediately");
        }
        Object b = b(new f23(j, s80Var), bw0Var);
        if (b == l61.e()) {
            jc0.c(s80Var);
        }
        return b;
    }

    public static final Object d(long j, bw0 bw0Var, s80 s80Var) {
        return c(zd0.d(j), bw0Var, s80Var);
    }
}
