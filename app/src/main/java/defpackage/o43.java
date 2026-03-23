package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class o43 {
    public static final void a(t50 t50Var, n43 n43Var, String str) {
        v11.e(t50Var, "<this>");
        v11.e(n43Var, "info");
        v11.e(str, "tag");
        try {
            t50Var.accept(n43Var);
        } catch (Throwable th) {
            e91.e().d(str, "Exception handler threw an exception", th);
        }
    }
}
