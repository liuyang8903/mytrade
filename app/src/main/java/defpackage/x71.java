package defpackage;

import defpackage.v71;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x71 {
    public static final a f = new a(null);
    private static final x71 g;
    private final v71 a;
    private final v71 b;
    private final v71 c;
    private final boolean d;
    private final boolean e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final x71 a() {
            return x71.g;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        v71.c.a aVar = v71.c.b;
        g = new x71(aVar.b(), aVar.b(), aVar.b());
    }

    public x71(v71 v71Var, v71 v71Var2, v71 v71Var3) {
        v11.e(v71Var, "refresh");
        v11.e(v71Var2, "prepend");
        v11.e(v71Var3, "append");
        this.a = v71Var;
        this.b = v71Var2;
        this.c = v71Var3;
        this.d = (v71Var instanceof v71.a) || (v71Var3 instanceof v71.a) || (v71Var2 instanceof v71.a);
        this.e = (v71Var instanceof v71.c) && (v71Var3 instanceof v71.c) && (v71Var2 instanceof v71.c);
    }

    public static /* synthetic */ x71 c(x71 x71Var, v71 v71Var, v71 v71Var2, v71 v71Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            v71Var = x71Var.a;
        }
        if ((i & 2) != 0) {
            v71Var2 = x71Var.b;
        }
        if ((i & 4) != 0) {
            v71Var3 = x71Var.c;
        }
        return x71Var.b(v71Var, v71Var2, v71Var3);
    }

    public final x71 b(v71 v71Var, v71 v71Var2, v71 v71Var3) {
        v11.e(v71Var, "refresh");
        v11.e(v71Var2, "prepend");
        v11.e(v71Var3, "append");
        return new x71(v71Var, v71Var2, v71Var3);
    }

    public final v71 d() {
        return this.c;
    }

    public final v71 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x71)) {
            return false;
        }
        x71 x71Var = (x71) obj;
        return v11.a(this.a, x71Var.a) && v11.a(this.b, x71Var.b) && v11.a(this.c, x71Var.c);
    }

    public final v71 f() {
        return this.a;
    }

    public final boolean g() {
        return this.d;
    }

    public final boolean h() {
        return this.e;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final x71 i(y71 y71Var, v71 v71Var) {
        v11.e(y71Var, "loadType");
        v11.e(v71Var, "newState");
        int i = b.a[y71Var.ordinal()];
        if (i == 1) {
            return c(this, null, null, v71Var, 3, null);
        }
        if (i == 2) {
            return c(this, null, v71Var, null, 5, null);
        }
        if (i == 3) {
            return c(this, v71Var, null, null, 6, null);
        }
        throw new bo1();
    }

    public String toString() {
        return "LoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ')';
    }
}
