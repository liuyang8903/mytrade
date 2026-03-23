package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l52 {
    public static Object a(int i, Object obj, vr0 vr0Var, m52 m52Var) {
        Object apply;
        if (i < 1) {
            return vr0Var.apply(obj);
        }
        do {
            apply = vr0Var.apply(obj);
            obj = m52Var.a(obj, apply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return apply;
    }
}
