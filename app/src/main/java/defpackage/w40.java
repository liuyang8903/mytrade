package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w40 {
    private final String a;
    private final String b;
    private final List c;
    private final x40 d;
    private final String e;

    public w40(String str, String str2, List list, x40 x40Var, String str3) {
        v11.e(list, "servers");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = x40Var;
        this.e = str3;
    }

    public final x40 a() {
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
        if (!(obj instanceof w40)) {
            return false;
        }
        w40 w40Var = (w40) obj;
        return v11.a(this.a, w40Var.a) && v11.a(this.b, w40Var.b) && v11.a(this.c, w40Var.c) && v11.a(this.d, w40Var.d) && v11.a(this.e, w40Var.e);
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31;
        x40 x40Var = this.d;
        int hashCode3 = (hashCode2 + (x40Var == null ? 0 : x40Var.hashCode())) * 31;
        String str3 = this.e;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ConfirmData(utmCampaign=" + this.a + ", utmSource=" + this.b + ", servers=" + this.c + ", geo=" + this.d + ", utmCookie=" + this.e + ")";
    }
}
