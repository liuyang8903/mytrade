package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bu0 extends f20 {
    private final String f;
    private final String g;
    private final String h;
    private final f52 i;

    public bu0(String str, String str2, String str3, f52 f52Var) {
        v11.e(str, "login");
        v11.e(str2, "email");
        v11.e(str3, "accessToken");
        v11.e(f52Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = f52Var;
    }

    public final String a() {
        return this.h;
    }

    public final f52 b() {
        return this.i;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu0)) {
            return false;
        }
        bu0 bu0Var = (bu0) obj;
        return v11.a(this.f, bu0Var.f) && v11.a(this.g, bu0Var.g) && v11.a(this.h, bu0Var.h) && v11.a(this.i, bu0Var.i);
    }

    public int hashCode() {
        return (((((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public String toString() {
        return "GoogleRegisterCommand(login=" + this.f + ", email=" + this.g + ", accessToken=" + this.h + ", callback=" + this.i + ")";
    }
}
