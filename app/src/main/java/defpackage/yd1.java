package defpackage;

import java.util.Calendar;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yd1 {
    private final String a;
    private final String b;
    private final String c;
    private final Calendar d;

    public yd1(String str, String str2, String str3, Calendar calendar) {
        k61.e(str, "name");
        k61.e(str2, "path");
        k61.e(str3, "shortName");
        k61.e(calendar, "date");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = calendar;
    }

    public final Calendar a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd1)) {
            return false;
        }
        yd1 yd1Var = (yd1) obj;
        return k61.a(this.a, yd1Var.a) && k61.a(this.b, yd1Var.b) && k61.a(this.c, yd1Var.c) && k61.a(this.d, yd1Var.d);
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "LogFile(name=" + this.a + ", path=" + this.b + ", shortName=" + this.c + ", date=" + this.d + ")";
    }
}
