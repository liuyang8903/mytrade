package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class f23 extends ok2 implements Runnable {
    public final long q;

    public f23(long j, s80 s80Var) {
        super(s80Var.getContext(), s80Var);
        this.q = j;
    }

    @Override // defpackage.g, defpackage.e81
    public String A0() {
        return super.A0() + "(timeMillis=" + this.q + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        I(g23.a(this.q, zd0.c(getContext()), this));
    }
}
