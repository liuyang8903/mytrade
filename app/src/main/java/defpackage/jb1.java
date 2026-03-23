package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jb1 extends c80 {
    public abstract jb1 j0();

    protected final String k0() {
        jb1 jb1Var;
        jb1 c = ae0.c();
        if (this == c) {
            return "Dispatchers.Main";
        }
        try {
            jb1Var = c.j0();
        } catch (UnsupportedOperationException unused) {
            jb1Var = null;
        }
        if (this == jb1Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
