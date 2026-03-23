package defpackage;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dx2 implements Comparable {
    public static final a r = new a(null);
    private static final dx2 s = new dx2(0, 0, 0, "");
    private static final dx2 t = new dx2(0, 1, 0, "");
    private static final dx2 u;
    private static final dx2 v;
    private final int m;
    private final int n;
    private final int o;
    private final String p;
    private final t51 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final dx2 a() {
            return dx2.t;
        }

        public final dx2 b(String str) {
            if (str == null || yi2.O(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String group = matcher.group(1);
            Integer valueOf = group == null ? null : Integer.valueOf(Integer.parseInt(group));
            if (valueOf == null) {
                return null;
            }
            int intValue = valueOf.intValue();
            String group2 = matcher.group(2);
            Integer valueOf2 = group2 == null ? null : Integer.valueOf(Integer.parseInt(group2));
            if (valueOf2 == null) {
                return null;
            }
            int intValue2 = valueOf2.intValue();
            String group3 = matcher.group(3);
            Integer valueOf3 = group3 == null ? null : Integer.valueOf(Integer.parseInt(group3));
            if (valueOf3 == null) {
                return null;
            }
            int intValue3 = valueOf3.intValue();
            String group4 = matcher.group(4) != null ? matcher.group(4) : "";
            v11.d(group4, "description");
            return new dx2(intValue, intValue2, intValue3, group4, null);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements jr0 {
        b() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BigInteger b() {
            return BigInteger.valueOf(dx2.this.d()).shiftLeft(32).or(BigInteger.valueOf(dx2.this.e())).shiftLeft(32).or(BigInteger.valueOf(dx2.this.f()));
        }
    }

    static {
        dx2 dx2Var = new dx2(1, 0, 0, "");
        u = dx2Var;
        v = dx2Var;
    }

    public /* synthetic */ dx2(int i, int i2, int i3, String str, sa0 sa0Var) {
        this(i, i2, i3, str);
    }

    private final BigInteger c() {
        Object value = this.q.getValue();
        v11.d(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(dx2 dx2Var) {
        v11.e(dx2Var, "other");
        return c().compareTo(dx2Var.c());
    }

    public final int d() {
        return this.m;
    }

    public final int e() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof dx2)) {
            return false;
        }
        dx2 dx2Var = (dx2) obj;
        return this.m == dx2Var.m && this.n == dx2Var.n && this.o == dx2Var.o;
    }

    public final int f() {
        return this.o;
    }

    public int hashCode() {
        return ((((527 + this.m) * 31) + this.n) * 31) + this.o;
    }

    public String toString() {
        return this.m + '.' + this.n + '.' + this.o + (!yi2.O(this.p) ? v11.k("-", this.p) : "");
    }

    private dx2(int i, int i2, int i3, String str) {
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = str;
        this.q = w51.a(new b());
    }
}
