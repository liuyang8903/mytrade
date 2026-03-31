package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g12 {
    private final List a;
    private final Integer b;
    private final w02 c;
    private final int d;

    public g12(List list, Integer num, w02 w02Var, int i) {
        k61.e(list, "pages");
        k61.e(w02Var, "config");
        this.a = list;
        this.b = num;
        this.c = w02Var;
        this.d = i;
    }

    public final Integer a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g12)) {
            return false;
        }
        g12 g12Var = (g12) obj;
        return k61.a(this.a, g12Var.a) && k61.a(this.b, g12Var.b) && k61.a(this.c, g12Var.c) && this.d == g12Var.d;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode();
        Integer num = this.b;
        return hashCode + (num != null ? num.hashCode() : 0) + this.c.hashCode() + this.d;
    }

    public String toString() {
        return "PagingState(pages=" + this.a + ", anchorPosition=" + this.b + ", config=" + this.c + ", leadingPlaceholderCount=" + this.d + ')';
    }
}
