package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class is3 {
    private static final hs3 a;
    private static final hs3 b;

    static {
        hs3 hs3Var = null;
        try {
            hs3Var = (hs3) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = hs3Var;
        b = new hs3();
    }

    static hs3 a() {
        return a;
    }

    static hs3 b() {
        return b;
    }
}
