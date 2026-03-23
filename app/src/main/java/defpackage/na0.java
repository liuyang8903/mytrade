package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class na0 {
    private final String a;
    private final String b;
    private final List c;

    public na0(String str, String str2, List list) {
        v11.e(list, "servers");
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final String a() {
        return (String) j10.Q(this.c);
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
        if (!(obj instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) obj;
        return v11.a(this.a, na0Var.a) && v11.a(this.b, na0Var.b) && v11.a(this.c, na0Var.c);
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
