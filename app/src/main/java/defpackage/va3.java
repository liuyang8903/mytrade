package defpackage;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class va3 implements Comparable {
    public static final a r = new a(null);
    private static final va3 s = new va3(0, 0, 0, "");
    private static final va3 t = new va3(0, 1, 0, "");
    private static final va3 u;
    private static final va3 v;
    private final int m;
    private final int n;
    private final int o;
    private final String p;
    private final ra1 q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final va3 a() {
            return va3.t;
        }

        public final va3 b(String str) {
            if (str == null || vu2.W(str)) {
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
            k61.d(group4, "description");
            return new va3(intValue, intValue2, intValue3, group4, null);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements lv0 {
        b() {
            super(0);
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BigInteger invoke() {
            return BigInteger.valueOf(va3.this.g()).shiftLeft(32).or(BigInteger.valueOf(va3.this.i())).shiftLeft(32).or(BigInteger.valueOf(va3.this.j()));
        }
    }

    static {
        va3 va3Var = new va3(1, 0, 0, "");
        u = va3Var;
        v = va3Var;
    }

    public /* synthetic */ va3(int i, int i2, int i3, String str, qc0 qc0Var) {
        this(i, i2, i3, str);
    }

    private final BigInteger f() {
        Object value = this.q.getValue();
        k61.d(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(va3 va3Var) {
        k61.e(va3Var, "other");
        return f().compareTo(va3Var.f());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof va3)) {
            return false;
        }
        va3 va3Var = (va3) obj;
        return this.m == va3Var.m && this.n == va3Var.n && this.o == va3Var.o;
    }

    public final int g() {
        return this.m;
    }

    public int hashCode() {
        return ((((527 + this.m) * 31) + this.n) * 31) + this.o;
    }

    public final int i() {
        return this.n;
    }

    public final int j() {
        return this.o;
    }

    public String toString() {
        return this.m + '.' + this.n + '.' + this.o + (!vu2.W(this.p) ? k61.k("-", this.p) : "");
    }

    private va3(int i, int i2, int i3, String str) {
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = str;
        this.q = va1.a(new b());
    }
}
