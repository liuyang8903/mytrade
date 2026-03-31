package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lc0 {
    private final String a;
    private final String b;
    private final List c;

    public lc0(String str, String str2, List list) {
        k61.e(list, "servers");
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final String a() {
        return (String) j20.V(this.c);
    }

    public final List b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc0)) {
            return false;
        }
        lc0 lc0Var = (lc0) obj;
        return k61.a(this.a, lc0Var.a) && k61.a(this.b, lc0Var.b) && k61.a(this.c, lc0Var.c);
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DecodeData(utmCampaign=" + this.a + ", utmSource=" + this.b + ", servers=" + this.c + ")";
    }
}
