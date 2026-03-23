package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jt1 {
    public final Object a;
    public final Object b;

    public jt1(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static jt1 a(Object obj, Object obj2) {
        return new jt1(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof jt1)) {
            return false;
        }
        jt1 jt1Var = (jt1) obj;
        return tp1.a(jt1Var.a, this.a) && tp1.a(jt1Var.b, this.b);
    }

    public int hashCode() {
        Object obj = this.a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.a + " " + this.b + "}";
    }
}
