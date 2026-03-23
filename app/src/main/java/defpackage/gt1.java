package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gt1 {
    private final List a;
    private final Integer b;
    private final ws1 c;
    private final int d;

    public gt1(List list, Integer num, ws1 ws1Var, int i) {
        v11.e(list, "pages");
        v11.e(ws1Var, "config");
        this.a = list;
        this.b = num;
        this.c = ws1Var;
        this.d = i;
    }

    public final Integer a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gt1)) {
            return false;
        }
        gt1 gt1Var = (gt1) obj;
        return v11.a(this.a, gt1Var.a) && v11.a(this.b, gt1Var.b) && v11.a(this.c, gt1Var.c) && this.d == gt1Var.d;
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
