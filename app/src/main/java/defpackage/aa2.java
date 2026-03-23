package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class aa2 extends f20 {
    private final String f;
    private final f52 g;

    public aa2(String str, f52 f52Var) {
        v11.e(str, "keyword");
        v11.e(f52Var, "callback");
        this.f = str;
        this.g = f52Var;
    }

    public final f52 a() {
        return this.g;
    }

    public final String b() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa2)) {
            return false;
        }
        aa2 aa2Var = (aa2) obj;
        return v11.a(this.f, aa2Var.f) && v11.a(this.g, aa2Var.g);
    }

    public int hashCode() {
        return (this.f.hashCode() * 31) + this.g.hashCode();
    }

    public String toString() {
        return "SearchFriendsCommand(keyword=" + this.f + ", callback=" + this.g + ")";
    }
}
