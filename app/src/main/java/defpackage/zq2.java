package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zq2 {
    public static final Object a(yq2 yq2Var, String str, jr0 jr0Var) {
        v11.e(yq2Var, "<this>");
        v11.e(str, "label");
        v11.e(jr0Var, "block");
        boolean isEnabled = yq2Var.isEnabled();
        if (isEnabled) {
            try {
                yq2Var.a(str);
            } catch (Throwable th) {
                u01.b(1);
                if (isEnabled) {
                    yq2Var.b();
                }
                u01.a(1);
                throw th;
            }
        }
        Object b = jr0Var.b();
        u01.b(1);
        if (isEnabled) {
            yq2Var.b();
        }
        u01.a(1);
        return b;
    }
}
