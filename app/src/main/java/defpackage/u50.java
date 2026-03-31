package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u50 {
    private final String a;
    private final String b;
    private final List c;
    private final v50 d;
    private final String e;

    public u50(String str, String str2, List list, v50 v50Var, String str3) {
        k61.e(list, "servers");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = v50Var;
        this.e = str3;
    }

    public final v50 a() {
        return this.d;
    }

    public final List b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u50)) {
            return false;
        }
        u50 u50Var = (u50) obj;
        return k61.a(this.a, u50Var.a) && k61.a(this.b, u50Var.b) && k61.a(this.c, u50Var.c) && k61.a(this.d, u50Var.d) && k61.a(this.e, u50Var.e);
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31;
        v50 v50Var = this.d;
        int hashCode3 = (hashCode2 + (v50Var == null ? 0 : v50Var.hashCode())) * 31;
        String str3 = this.e;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ConfirmData(utmCampaign=" + this.a + ", utmSource=" + this.b + ", servers=" + this.c + ", geo=" + this.d + ", utmCookie=" + this.e + ")";
    }
}
