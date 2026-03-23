package defpackage;

import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c6 {
    private final int a;
    private final u5 b;
    private final u5.d c;
    private final String d;

    private c6(u5 u5Var, u5.d dVar, String str) {
        this.b = u5Var;
        this.c = dVar;
        this.d = str;
        this.a = sp1.b(u5Var, dVar, str);
    }

    public static c6 a(u5 u5Var, u5.d dVar, String str) {
        return new c6(u5Var, dVar, str);
    }

    public final String b() {
        return this.b.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return sp1.a(this.b, c6Var.b) && sp1.a(this.c, c6Var.c) && sp1.a(this.d, c6Var.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
