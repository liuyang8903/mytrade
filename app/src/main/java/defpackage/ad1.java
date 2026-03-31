package defpackage;

import defpackage.yc1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ad1 {
    public static final a f = new a(null);
    private static final ad1 g;
    private final yc1 a;
    private final yc1 b;
    private final yc1 c;
    private final boolean d;
    private final boolean e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final ad1 a() {
            return ad1.g;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        yc1.c.a aVar = yc1.c.b;
        g = new ad1(aVar.b(), aVar.b(), aVar.b());
    }

    public ad1(yc1 yc1Var, yc1 yc1Var2, yc1 yc1Var3) {
        k61.e(yc1Var, "refresh");
        k61.e(yc1Var2, "prepend");
        k61.e(yc1Var3, "append");
        this.a = yc1Var;
        this.b = yc1Var2;
        this.c = yc1Var3;
        this.d = (yc1Var instanceof yc1.a) || (yc1Var3 instanceof yc1.a) || (yc1Var2 instanceof yc1.a);
        this.e = (yc1Var instanceof yc1.c) && (yc1Var3 instanceof yc1.c) && (yc1Var2 instanceof yc1.c);
    }

    public static /* synthetic */ ad1 c(ad1 ad1Var, yc1 yc1Var, yc1 yc1Var2, yc1 yc1Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            yc1Var = ad1Var.a;
        }
        if ((i & 2) != 0) {
            yc1Var2 = ad1Var.b;
        }
        if ((i & 4) != 0) {
            yc1Var3 = ad1Var.c;
        }
        return ad1Var.b(yc1Var, yc1Var2, yc1Var3);
    }

    public final ad1 b(yc1 yc1Var, yc1 yc1Var2, yc1 yc1Var3) {
        k61.e(yc1Var, "refresh");
        k61.e(yc1Var2, "prepend");
        k61.e(yc1Var3, "append");
        return new ad1(yc1Var, yc1Var2, yc1Var3);
    }

    public final yc1 d() {
        return this.c;
    }

    public final yc1 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad1)) {
            return false;
        }
        ad1 ad1Var = (ad1) obj;
        return k61.a(this.a, ad1Var.a) && k61.a(this.b, ad1Var.b) && k61.a(this.c, ad1Var.c);
    }

    public final yc1 f() {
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

    public final ad1 i(bd1 bd1Var, yc1 yc1Var) {
        k61.e(bd1Var, "loadType");
        k61.e(yc1Var, "newState");
        int i = b.a[bd1Var.ordinal()];
        if (i == 1) {
            return c(this, null, null, yc1Var, 3, null);
        }
        if (i == 2) {
            return c(this, null, yc1Var, null, 5, null);
        }
        if (i == 3) {
            return c(this, yc1Var, null, null, 6, null);
        }
        throw new yv1();
    }

    public String toString() {
        return "LoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ')';
    }
}
