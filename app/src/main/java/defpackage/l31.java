package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l31 {
    private static final qk2 a = new qk2("COMPLETING_ALREADY");
    public static final qk2 b = new qk2("COMPLETING_WAITING_CHILDREN");
    private static final qk2 c = new qk2("COMPLETING_RETRY");
    private static final qk2 d = new qk2("TOO_LATE_TO_CANCEL");
    private static final qk2 e = new qk2("SEALED");
    private static final qh0 f = new qh0(false);
    private static final qh0 g = new qh0(true);

    public static final Object g(Object obj) {
        return obj instanceof iy0 ? new jy0((iy0) obj) : obj;
    }

    public static final Object h(Object obj) {
        iy0 iy0Var;
        jy0 jy0Var = obj instanceof jy0 ? (jy0) obj : null;
        return (jy0Var == null || (iy0Var = jy0Var.a) == null) ? obj : iy0Var;
    }
}
