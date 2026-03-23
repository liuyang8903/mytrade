package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jl1 {
    private final boolean a;
    private final boolean b;
    private final int c;
    private final boolean d;
    private final boolean e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private String j;
    private c41 k;
    private Object l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private boolean a;
        private boolean b;
        private String d;
        private c41 e;
        private Object f;
        private boolean g;
        private boolean h;
        private int c = -1;
        private int i = -1;
        private int j = -1;
        private int k = -1;
        private int l = -1;

        public static /* synthetic */ a l(a aVar, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return aVar.h(i, z, z2);
        }

        public final jl1 a() {
            String str = this.d;
            if (str != null) {
                return new jl1(this.a, this.b, str, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            c41 c41Var = this.e;
            if (c41Var != null) {
                return new jl1(this.a, this.b, c41Var, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            Object obj = this.f;
            if (obj == null) {
                return new jl1(this.a, this.b, this.c, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            boolean z = this.a;
            boolean z2 = this.b;
            v11.b(obj);
            return new jl1(z, z2, obj, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        public final a b(int i) {
            this.i = i;
            return this;
        }

        public final a c(int i) {
            this.j = i;
            return this;
        }

        public final a d(boolean z) {
            this.a = z;
            return this;
        }

        public final a e(int i) {
            this.k = i;
            return this;
        }

        public final a f(int i) {
            this.l = i;
            return this;
        }

        public final a g(int i, boolean z) {
            return l(this, i, z, false, 4, null);
        }

        public final a h(int i, boolean z, boolean z2) {
            this.c = i;
            this.d = null;
            this.g = z;
            this.h = z2;
            return this;
        }

        public final a i(c41 c41Var, boolean z, boolean z2) {
            v11.e(c41Var, "route");
            this.e = c41Var;
            this.c = -1;
            this.g = z;
            this.h = z2;
            return this;
        }

        public final a j(Object obj, boolean z, boolean z2) {
            v11.e(obj, "route");
            this.f = obj;
            h(d62.c(tc2.a(s32.b(obj.getClass()))), z, z2);
            return this;
        }

        public final a k(String str, boolean z, boolean z2) {
            this.d = str;
            this.c = -1;
            this.g = z;
            this.h = z2;
            return this;
        }

        public final a m(boolean z) {
            this.b = z;
            return this;
        }
    }

    public jl1(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = z4;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.g;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.i;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof jl1)) {
            jl1 jl1Var = (jl1) obj;
            if (this.a == jl1Var.a && this.b == jl1Var.b && this.c == jl1Var.c && v11.a(this.j, jl1Var.j) && v11.a(this.k, jl1Var.k) && v11.a(this.l, jl1Var.l) && this.d == jl1Var.d && this.e == jl1Var.e && this.f == jl1Var.f && this.g == jl1Var.g && this.h == jl1Var.h && this.i == jl1Var.i) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.j;
    }

    public final c41 g() {
        return this.k;
    }

    public final Object h() {
        return this.l;
    }

    public int hashCode() {
        int i = (((((j() ? 1 : 0) * 31) + (l() ? 1 : 0)) * 31) + this.c) * 31;
        String str = this.j;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        c41 c41Var = this.k;
        int hashCode2 = (hashCode + (c41Var != null ? c41Var.hashCode() : 0)) * 31;
        Object obj = this.l;
        return ((((((((((((hashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + (i() ? 1 : 0)) * 31) + (k() ? 1 : 0)) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i;
    }

    public final boolean i() {
        return this.d;
    }

    public final boolean j() {
        return this.a;
    }

    public final boolean k() {
        return this.e;
    }

    public final boolean l() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(jl1.class.getSimpleName());
        sb.append("(");
        if (this.a) {
            sb.append("launchSingleTop ");
        }
        if (this.b) {
            sb.append("restoreState ");
        }
        String str = this.j;
        if ((str != null || this.c != -1) && str != null) {
            sb.append("popUpTo(");
            String str2 = this.j;
            if (str2 != null) {
                sb.append(str2);
            } else {
                c41 c41Var = this.k;
                if (c41Var != null) {
                    sb.append(c41Var);
                } else {
                    Object obj = this.l;
                    if (obj != null) {
                        sb.append(obj);
                    } else {
                        sb.append("0x");
                        sb.append(Integer.toHexString(this.c));
                    }
                }
            }
            if (this.d) {
                sb.append(" inclusive");
            }
            if (this.e) {
                sb.append(" saveState");
            }
            sb.append(")");
        }
        if (this.f != -1 || this.g != -1 || this.h != -1 || this.i != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(this.f));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(this.g));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(this.h));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(this.i));
            sb.append(")");
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    public jl1(boolean z, boolean z2, String str, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, sk1.r.c(str).hashCode(), z3, z4, i, i2, i3, i4);
        this.j = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jl1(boolean z, boolean z2, c41 c41Var, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, d62.c(tc2.a(c41Var)), z3, z4, i, i2, i3, i4);
        v11.b(c41Var);
        this.k = c41Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jl1(boolean z, boolean z2, Object obj, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, d62.c(tc2.a(s32.b(obj.getClass()))), z3, z4, i, i2, i3, i4);
        v11.e(obj, "popUpToRouteObject");
        this.l = obj;
    }
}
