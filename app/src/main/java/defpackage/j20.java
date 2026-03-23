package defpackage;

import net.metaquotes.channels.h;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class j20 {
    private final Object a;
    private final h b;

    public j20(Object obj, h hVar) {
        v11.e(hVar, "response");
        this.a = obj;
        this.b = hVar;
    }

    public final Object a() {
        return this.a;
    }

    public final h b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j20)) {
            return false;
        }
        j20 j20Var = (j20) obj;
        return v11.a(this.a, j20Var.a) && v11.a(this.b, j20Var.b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "CommandResponse(command=" + this.a + ", response=" + this.b + ")";
    }
}
