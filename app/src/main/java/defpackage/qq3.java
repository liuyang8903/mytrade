package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class qq3 {
    private static final oq3 a = new pq3();
    private static final oq3 b;

    static {
        oq3 oq3Var = null;
        try {
            oq3Var = (oq3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oq3Var;
    }

    static oq3 a() {
        oq3 oq3Var = b;
        if (oq3Var != null) {
            return oq3Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static oq3 b() {
        return a;
    }
}
