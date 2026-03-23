package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sz1 {
    private final Class a;
    private final Class b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private @interface a {
    }

    public sz1(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static sz1 a(Class cls, Class cls2) {
        return new sz1(cls, cls2);
    }

    public static sz1 b(Class cls) {
        return new sz1(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sz1.class != obj.getClass()) {
            return false;
        }
        sz1 sz1Var = (sz1) obj;
        if (this.b.equals(sz1Var.b)) {
            return this.a.equals(sz1Var.a);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        if (this.a == a.class) {
            return this.b.getName();
        }
        return "@" + this.a.getName() + " " + this.b.getName();
    }
}
