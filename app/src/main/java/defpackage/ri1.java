package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ri1 {
    private final ml1 a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final Object e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private ml1 a;
        private boolean b;
        private Object c;
        private boolean d;
        private boolean e;

        public final ri1 a() {
            ml1 ml1Var = this.a;
            if (ml1Var == null) {
                ml1Var = ml1.c.c(this.c);
                v11.c(ml1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            return new ri1(ml1Var, this.b, this.c, this.d, this.e);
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

        public final a d(ml1 ml1Var) {
            v11.e(ml1Var, "type");
            this.a = ml1Var;
            return this;
        }
    }

    public ri1(ml1 ml1Var, boolean z, Object obj, boolean z2, boolean z3) {
        v11.e(ml1Var, "type");
        if (!ml1Var.c() && z) {
            throw new IllegalArgumentException((ml1Var.b() + " does not allow nullable values").toString());
        }
        if (!z && z2 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + ml1Var.b() + " has null value but is not nullable.").toString());
        }
        this.a = ml1Var;
        this.b = z;
        this.e = obj;
        this.c = z2 || z3;
        this.d = z3;
    }

    public final ml1 a() {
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
        v11.e(str, "name");
        v11.e(bundle, "bundle");
        if (!this.c || (obj = this.e) == null) {
            return;
        }
        this.a.h(bundle, str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ri1.class == obj.getClass()) {
            ri1 ri1Var = (ri1) obj;
            if (this.b != ri1Var.b || this.c != ri1Var.c || !v11.a(this.a, ri1Var.a)) {
                return false;
            }
            Object obj2 = this.e;
            if (obj2 != null) {
                return v11.a(obj2, ri1Var.e);
            }
            if (ri1Var.e == null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(String str, Bundle bundle) {
        v11.e(str, "name");
        v11.e(bundle, "bundle");
        if (!this.b) {
            Bundle a2 = l82.a(bundle);
            if (l82.b(a2, str) && l82.w(a2, str)) {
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
        sb.append(s32.b(ri1.class).b());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: " + this.e);
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }
}
