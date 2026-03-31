package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d43 {
    public static final Object b(m32 m32Var, String str, s80 s80Var) {
        Object c = m32Var.c(str, new nv0() { // from class: c43
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean c2;
                c2 = d43.c((ci2) obj);
                return Boolean.valueOf(c2);
            }
        }, s80Var);
        return c == l61.e() ? c : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(ci2 ci2Var) {
        k61.e(ci2Var, "it");
        return ci2Var.k0();
    }
}
