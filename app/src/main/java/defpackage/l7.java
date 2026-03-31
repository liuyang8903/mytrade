package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l7 implements yw0 {
    private volatile Object m;
    private final Object n = new Object();
    private final j50 o;

    public l7(j50 j50Var) {
        this.o = j50Var;
    }

    @Override // defpackage.yw0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = this.o.get();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }
}
