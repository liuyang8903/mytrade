package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pa3 implements Runnable {
    private Object m;
    private e21 n;

    public pa3 a(e21 e21Var) {
        this.n = e21Var;
        return this;
    }

    public pa3 b(Object obj) {
        this.m = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        e21 e21Var = this.n;
        if (e21Var != null) {
            e21Var.a(this.m);
        }
    }
}
