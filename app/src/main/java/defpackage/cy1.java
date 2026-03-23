package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cy1 extends fi implements l41 {
    private final boolean t;

    public cy1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.t = (i & 2) == 2;
    }

    @Override // defpackage.fi
    public b41 a() {
        return this.t ? this : super.a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cy1) {
            cy1 cy1Var = (cy1) obj;
            return i().equals(cy1Var.i()) && h().equals(cy1Var.h()) && j().equals(cy1Var.j()) && v11.a(e(), cy1Var.e());
        }
        if (obj instanceof l41) {
            return obj.equals(a());
        }
        return false;
    }

    public int hashCode() {
        return (((i().hashCode() * 31) + h().hashCode()) * 31) + j().hashCode();
    }

    public String toString() {
        b41 a = a();
        if (a != this) {
            return a.toString();
        }
        return "property " + h() + " (Kotlin reflection is not available)";
    }
}
