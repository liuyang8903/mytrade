package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wg2 {
    public static final int a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        ci2 l0 = vg2Var.l0("SELECT changes()");
        try {
            l0.k0();
            int i = (int) l0.getLong(0);
            q9.a(l0, null);
            return i;
        } finally {
        }
    }
}
