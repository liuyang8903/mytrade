package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ie0 {
    private final c92 a;
    private final int b;
    private final int c;

    private ie0(Class cls, int i, int i2) {
        this(c92.b(cls), i, i2);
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

    public static ie0 g(Class cls) {
        return new ie0(cls, 0, 0);
    }

    public static ie0 h(c92 c92Var) {
        return new ie0(c92Var, 0, 1);
    }

    public static ie0 i(Class cls) {
        return new ie0(cls, 0, 1);
    }

    public static ie0 j(c92 c92Var) {
        return new ie0(c92Var, 1, 0);
    }

    public static ie0 k(Class cls) {
        return new ie0(cls, 1, 0);
    }

    public static ie0 l(Class cls) {
        return new ie0(cls, 1, 1);
    }

    public static ie0 m(Class cls) {
        return new ie0(cls, 2, 0);
    }

    public c92 b() {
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
        if (obj instanceof ie0) {
            ie0 ie0Var = (ie0) obj;
            if (this.a.equals(ie0Var.a) && this.b == ie0Var.b && this.c == ie0Var.c) {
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

    private ie0(c92 c92Var, int i, int i2) {
        this.a = (c92) y42.c(c92Var, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }
}
