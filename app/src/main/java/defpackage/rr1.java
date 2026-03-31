package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rr1 {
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
    private w81 k;
    private Object l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private boolean a;
        private boolean b;
        private String d;
        private w81 e;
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

        public final rr1 a() {
            String str = this.d;
            if (str != null) {
                return new rr1(this.a, this.b, str, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            w81 w81Var = this.e;
            if (w81Var != null) {
                return new rr1(this.a, this.b, w81Var, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            Object obj = this.f;
            if (obj == null) {
                return new rr1(this.a, this.b, this.c, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            boolean z = this.a;
            boolean z2 = this.b;
            k61.b(obj);
            return new rr1(z, z2, obj, this.g, this.h, this.i, this.j, this.k, this.l);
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

        public final a i(w81 w81Var, boolean z, boolean z2) {
            k61.e(w81Var, "route");
            this.e = w81Var;
            this.c = -1;
            this.g = z;
            this.h = z2;
            return this;
        }

        public final a j(Object obj, boolean z, boolean z2) {
            k61.e(obj, "route");
            this.f = obj;
            h(ig2.c(vn2.a(kd2.b(obj.getClass()))), z, z2);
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

    public rr1(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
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
        if (obj != null && (obj instanceof rr1)) {
            rr1 rr1Var = (rr1) obj;
            if (this.a == rr1Var.a && this.b == rr1Var.b && this.c == rr1Var.c && k61.a(this.j, rr1Var.j) && k61.a(this.k, rr1Var.k) && k61.a(this.l, rr1Var.l) && this.d == rr1Var.d && this.e == rr1Var.e && this.f == rr1Var.f && this.g == rr1Var.g && this.h == rr1Var.h && this.i == rr1Var.i) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.j;
    }

    public final w81 g() {
        return this.k;
    }

    public final Object h() {
        return this.l;
    }

    public int hashCode() {
        int i = (((((j() ? 1 : 0) * 31) + (l() ? 1 : 0)) * 31) + this.c) * 31;
        String str = this.j;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        w81 w81Var = this.k;
        int hashCode2 = (hashCode + (w81Var != null ? w81Var.hashCode() : 0)) * 31;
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
        sb.append(rr1.class.getSimpleName());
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
                w81 w81Var = this.k;
                if (w81Var != null) {
                    sb.append(w81Var);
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
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    public rr1(boolean z, boolean z2, String str, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, ar1.r.c(str).hashCode(), z3, z4, i, i2, i3, i4);
        this.j = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rr1(boolean z, boolean z2, w81 w81Var, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, ig2.c(vn2.a(w81Var)), z3, z4, i, i2, i3, i4);
        k61.b(w81Var);
        this.k = w81Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rr1(boolean z, boolean z2, Object obj, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, ig2.c(vn2.a(kd2.b(obj.getClass()))), z3, z4, i, i2, i3, i4);
        k61.e(obj, "popUpToRouteObject");
        this.l = obj;
    }
}
