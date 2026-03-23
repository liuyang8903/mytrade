package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class ss3 {
    private static final rs3 a;
    private static final rs3 b;

    static {
        rs3 rs3Var = null;
        try {
            rs3Var = (rs3) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = rs3Var;
        b = new rs3();
    }

    static rs3 a() {
        return a;
    }

    static rs3 b() {
        return b;
    }
}
