package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qh2 {
    private static final qk2 a = new qk2("NONE");
    private static final qk2 b = new qk2("PENDING");

    public static final ji1 a(Object obj) {
        if (obj == null) {
            obj = po1.a;
        }
        return new ph2(obj);
    }

    public static final vn0 d(oh2 oh2Var, z70 z70Var, int i, jh jhVar) {
        return (((i < 0 || i >= 2) && i != -2) || jhVar != jh.DROP_OLDEST) ? te2.e(oh2Var, z70Var, i, jhVar) : oh2Var;
    }
}
