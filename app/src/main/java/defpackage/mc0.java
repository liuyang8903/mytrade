package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mc0 {
    private final sz1 a;
    private final int b;
    private final int c;

    private mc0(Class cls, int i, int i2) {
        this(sz1.b(cls), i, i2);
    }

    private static String a(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    public static mc0 g(Class cls) {
        return new mc0(cls, 0, 0);
    }

    public static mc0 h(sz1 sz1Var) {
        return new mc0(sz1Var, 0, 1);
    }

    public static mc0 i(Class cls) {
        return new mc0(cls, 0, 1);
    }

    public static mc0 j(sz1 sz1Var) {
        return new mc0(sz1Var, 1, 0);
    }

    public static mc0 k(Class cls) {
        return new mc0(cls, 1, 0);
    }

    public static mc0 l(Class cls) {
        return new mc0(cls, 1, 1);
    }

    public static mc0 m(Class cls) {
        return new mc0(cls, 2, 0);
    }

    public sz1 b() {
        return this.a;
    }

    public boolean c() {
        return this.c == 2;
    }

    public boolean d() {
        return this.c == 0;
    }

    public boolean e() {
        return this.b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof mc0) {
            mc0 mc0Var = (mc0) obj;
            if (this.a.equals(mc0Var.a) && this.b == mc0Var.b && this.c == mc0Var.c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.b == 2;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(a(this.c));
        sb.append("}");
        return sb.toString();
    }

    private mc0(sz1 sz1Var, int i, int i2) {
        this.a = (sz1) lw1.c(sz1Var, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }
}
