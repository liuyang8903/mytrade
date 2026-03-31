package defpackage;

import net.metaquotes.channels.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j30 {
    private final Object a;
    private final h b;

    public j30(Object obj, h hVar) {
        k61.e(hVar, "response");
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
        if (!(obj instanceof j30)) {
            return false;
        }
        j30 j30Var = (j30) obj;
        return k61.a(this.a, j30Var.a) && k61.a(this.b, j30Var.b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "CommandResponse(command=" + this.a + ", response=" + this.b + ")";
    }
}
