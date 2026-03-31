package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yb {
    private final String a;
    private final String b;

    public yb(String str, String str2) {
        k61.e(str, "content");
        k61.e(str2, "md5Hash");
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
        if (!(obj instanceof yb)) {
            return false;
        }
        yb ybVar = (yb) obj;
        return k61.a(this.a, ybVar.a) && k61.a(this.b, ybVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "Base64Content(content=" + this.a + ", md5Hash=" + this.b + ")";
    }
}
