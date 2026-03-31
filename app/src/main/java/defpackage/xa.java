package defpackage;

import defpackage.ce1;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class xa extends ce1 {
    private final long a;
    private final long b;
    private final d10 c;
    private final Integer d;
    private final String e;
    private final List f;
    private final b92 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends ce1.a {
        private Long a;
        private Long b;
        private d10 c;
        private Integer d;
        private String e;
        private List f;
        private b92 g;

        b() {
        }

        @Override // ce1.a
        public ce1 a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new xa(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ce1.a
        public ce1.a b(d10 d10Var) {
            this.c = d10Var;
            return this;
        }

        @Override // ce1.a
        public ce1.a c(List list) {
            this.f = list;
            return this;
        }

        @Override // ce1.a
        ce1.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // ce1.a
        ce1.a e(String str) {
            this.e = str;
            return this;
        }

        @Override // ce1.a
        public ce1.a f(b92 b92Var) {
            this.g = b92Var;
            return this;
        }

        @Override // ce1.a
        public ce1.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // ce1.a
        public ce1.a h(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.ce1
    public d10 b() {
        return this.c;
    }

    @Override // defpackage.ce1
    public List c() {
        return this.f;
    }

    @Override // defpackage.ce1
    public Integer d() {
        return this.d;
    }

    @Override // defpackage.ce1
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        d10 d10Var;
        Integer num;
        String str;
        List list;
        b92 b92Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ce1) {
            ce1 ce1Var = (ce1) obj;
            if (this.a == ce1Var.g() && this.b == ce1Var.h() && ((d10Var = this.c) != null ? d10Var.equals(ce1Var.b()) : ce1Var.b() == null) && ((num = this.d) != null ? num.equals(ce1Var.d()) : ce1Var.d() == null) && ((str = this.e) != null ? str.equals(ce1Var.e()) : ce1Var.e() == null) && ((list = this.f) != null ? list.equals(ce1Var.c()) : ce1Var.c() == null) && ((b92Var = this.g) != null ? b92Var.equals(ce1Var.f()) : ce1Var.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ce1
    public b92 f() {
        return this.g;
    }

    @Override // defpackage.ce1
    public long g() {
        return this.a;
    }

    @Override // defpackage.ce1
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        d10 d10Var = this.c;
        int hashCode = (i ^ (d10Var == null ? 0 : d10Var.hashCode())) * 1000003;
        Integer num = this.d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        b92 b92Var = this.g;
        return hashCode4 ^ (b92Var != null ? b92Var.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    private xa(long j, long j2, d10 d10Var, Integer num, String str, List list, b92 b92Var) {
        this.a = j;
        this.b = j2;
        this.c = d10Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = b92Var;
    }
}
