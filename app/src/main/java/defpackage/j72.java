package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j72 extends vi implements i91 {
    private final boolean t;

    public j72(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.t = (i & 2) == 2;
    }

    @Override // defpackage.vi
    public v81 a() {
        return this.t ? this : super.a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j72) {
            j72 j72Var = (j72) obj;
            return g().equals(j72Var.g()) && f().equals(j72Var.f()) && j().equals(j72Var.j()) && k61.a(e(), j72Var.e());
        }
        if (obj instanceof i91) {
            return obj.equals(a());
        }
        return false;
    }

    public int hashCode() {
        return (((g().hashCode() * 31) + f().hashCode()) * 31) + j().hashCode();
    }

    protected i91 k() {
        if (this.t) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (i91) super.i();
    }

    public String toString() {
        v81 a = a();
        if (a != this) {
            return a.toString();
        }
        return "property " + f() + " (Kotlin reflection is not available)";
    }
}
