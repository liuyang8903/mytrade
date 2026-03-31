package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class om3 implements Runnable {
    final /* synthetic */ int m;
    final /* synthetic */ rm3 n;

    om3(rm3 rm3Var, int i) {
        this.n = rm3Var;
        this.m = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.l(this.m);
    }
}
