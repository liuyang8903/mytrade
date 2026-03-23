package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zt extends f20 {
    private final String f;
    private final String g;
    private final f52 h;

    public zt(String str, String str2, f52 f52Var) {
        v11.e(str, "login");
        v11.e(str2, "password");
        v11.e(f52Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = f52Var;
    }

    public final f52 a() {
        return this.h;
    }

    public final String b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt)) {
            return false;
        }
        zt ztVar = (zt) obj;
        return v11.a(this.f, ztVar.f) && v11.a(this.g, ztVar.g) && v11.a(this.h, ztVar.h);
    }

    public int hashCode() {
        return (((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ChatLoginCommand(login=" + this.f + ", password=" + this.g + ", callback=" + this.h + ")";
    }
}
