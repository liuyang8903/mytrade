package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zo1 {
    private final ur1 a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final Object e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private ur1 a;
        private boolean b;
        private Object c;
        private boolean d;
        private boolean e;

        public final zo1 a() {
            ur1 ur1Var = this.a;
            if (ur1Var == null) {
                ur1Var = ur1.c.c(this.c);
                k61.c(ur1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            return new zo1(ur1Var, this.b, this.c, this.d, this.e);
        }

        public final a b(Object obj) {
            this.c = obj;
            this.d = true;
            return this;
        }

        public final a c(boolean z) {
            this.b = z;
            return this;
        }

        public final a d(ur1 ur1Var) {
            k61.e(ur1Var, "type");
            this.a = ur1Var;
            return this;
        }
    }

    public zo1(ur1 ur1Var, boolean z, Object obj, boolean z2, boolean z3) {
        k61.e(ur1Var, "type");
        if (!ur1Var.c() && z) {
            throw new IllegalArgumentException((ur1Var.b() + " does not allow nullable values").toString());
        }
        if (!z && z2 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + ur1Var.b() + " has null value but is not nullable.").toString());
        }
        this.a = ur1Var;
        this.b = z;
        this.e = obj;
        this.c = z2 || z3;
        this.d = z3;
    }

    public final ur1 a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        return this.b;
    }

    public final void e(String str, Bundle bundle) {
        Object obj;
        k61.e(str, "name");
        k61.e(bundle, "bundle");
        if (!this.c || (obj = this.e) == null) {
            return;
        }
        this.a.h(bundle, str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zo1.class == obj.getClass()) {
            zo1 zo1Var = (zo1) obj;
            if (this.b != zo1Var.b || this.c != zo1Var.c || !k61.a(this.a, zo1Var.a)) {
                return false;
            }
            Object obj2 = this.e;
            if (obj2 != null) {
                return k61.a(obj2, zo1Var.e);
            }
            if (zo1Var.e == null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(String str, Bundle bundle) {
        k61.e(str, "name");
        k61.e(bundle, "bundle");
        if (!this.b) {
            Bundle a2 = bj2.a(bundle);
            if (bj2.b(a2, str) && bj2.w(a2, str)) {
                return false;
            }
        }
        try {
            this.a.a(bundle, str);
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public int hashCode() {
        int hashCode = ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        Object obj = this.e;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(kd2.b(zo1.class).b());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: " + this.e);
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }
}
