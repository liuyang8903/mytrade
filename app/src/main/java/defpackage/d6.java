package defpackage;

import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d6 {
    private final int a;
    private final v5 b;
    private final v5.d c;
    private final String d;

    private d6(v5 v5Var, v5.d dVar, String str) {
        this.b = v5Var;
        this.c = dVar;
        this.d = str;
        this.a = rx1.b(v5Var, dVar, str);
    }

    public static d6 a(v5 v5Var, v5.d dVar, String str) {
        return new d6(v5Var, dVar, str);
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
        if (!(obj instanceof d6)) {
            return false;
        }
        d6 d6Var = (d6) obj;
        return rx1.a(this.b, d6Var.b) && rx1.a(this.c, d6Var.c) && rx1.a(this.d, d6Var.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
