package defpackage;

import java.util.Calendar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w81 {
    private final String a;
    private final String b;
    private final String c;
    private final Calendar d;

    public w81(String str, String str2, String str3, Calendar calendar) {
        v11.e(str, "name");
        v11.e(str2, "path");
        v11.e(str3, "shortName");
        v11.e(calendar, "date");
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
        if (!(obj instanceof w81)) {
            return false;
        }
        w81 w81Var = (w81) obj;
        return v11.a(this.a, w81Var.a) && v11.a(this.b, w81Var.b) && v11.a(this.c, w81Var.c) && v11.a(this.d, w81Var.d);
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "LogFile(name=" + this.a + ", path=" + this.b + ", shortName=" + this.c + ", date=" + this.d + ")";
    }
}
