package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ss1 {
    public static final boolean a(zs0 zs0Var, zs0 zs0Var2, y71 y71Var) {
        v11.e(zs0Var, "<this>");
        v11.e(zs0Var2, "previous");
        v11.e(y71Var, "loadType");
        if (zs0Var.a() > zs0Var2.a()) {
            return true;
        }
        if (zs0Var.a() < zs0Var2.a()) {
            return false;
        }
        return fw0.a(zs0Var.b(), zs0Var2.b(), y71Var);
    }
}
