package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wt0 extends f20 {
    private final String f;
    private final String g;
    private final f52 h;

    public wt0(String str, String str2, f52 f52Var) {
        v11.e(str, "email");
        v11.e(str2, "accessToken");
        v11.e(f52Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = f52Var;
    }

    public final String a() {
        return this.g;
    }

    public final f52 b() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt0)) {
            return false;
        }
        wt0 wt0Var = (wt0) obj;
        return v11.a(this.f, wt0Var.f) && v11.a(this.g, wt0Var.g) && v11.a(this.h, wt0Var.h);
    }

    public int hashCode() {
        return (((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "GoogleLoginCommand(email=" + this.f + ", accessToken=" + this.g + ", callback=" + this.h + ")";
    }
}
