package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ub {
    private final String a;
    private final String b;

    public ub(String str, String str2) {
        v11.e(str, "content");
        v11.e(str2, "md5Hash");
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        return v11.a(this.a, ubVar.a) && v11.a(this.b, ubVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "Base64Content(content=" + this.a + ", md5Hash=" + this.b + ")";
    }
}
