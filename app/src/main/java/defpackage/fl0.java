package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fl0 {
    protected abstract void a(ci2 ci2Var, Object obj);

    protected abstract String b();

    public final void c(vg2 vg2Var, Object obj) {
        k61.e(vg2Var, "connection");
        if (obj == null) {
            return;
        }
        ci2 l0 = vg2Var.l0(b());
        try {
            a(l0, obj);
            l0.k0();
            q9.a(l0, null);
        } finally {
        }
    }
}
