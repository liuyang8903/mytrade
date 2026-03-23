package defpackage;

import defpackage.a91;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class sa extends a91 {
    private final long a;
    private final long b;
    private final k00 c;
    private final Integer d;
    private final String e;
    private final List f;
    private final rz1 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends a91.a {
        private Long a;
        private Long b;
        private k00 c;
        private Integer d;
        private String e;
        private List f;
        private rz1 g;

        b() {
        }

        @Override // a91.a
        public a91 a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new sa(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a91.a
        public a91.a b(k00 k00Var) {
            this.c = k00Var;
            return this;
        }

        @Override // a91.a
        public a91.a c(List list) {
            this.f = list;
            return this;
        }

        @Override // a91.a
        a91.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // a91.a
        a91.a e(String str) {
            this.e = str;
            return this;
        }

        @Override // a91.a
        public a91.a f(rz1 rz1Var) {
            this.g = rz1Var;
            return this;
        }

        @Override // a91.a
        public a91.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // a91.a
        public a91.a h(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.a91
    public k00 b() {
        return this.c;
    }

    @Override // defpackage.a91
    public List c() {
        return this.f;
    }

    @Override // defpackage.a91
    public Integer d() {
        return this.d;
    }

    @Override // defpackage.a91
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        k00 k00Var;
        Integer num;
        String str;
        List list;
        rz1 rz1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a91) {
            a91 a91Var = (a91) obj;
            if (this.a == a91Var.g() && this.b == a91Var.h() && ((k00Var = this.c) != null ? k00Var.equals(a91Var.b()) : a91Var.b() == null) && ((num = this.d) != null ? num.equals(a91Var.d()) : a91Var.d() == null) && ((str = this.e) != null ? str.equals(a91Var.e()) : a91Var.e() == null) && ((list = this.f) != null ? list.equals(a91Var.c()) : a91Var.c() == null) && ((rz1Var = this.g) != null ? rz1Var.equals(a91Var.f()) : a91Var.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a91
    public rz1 f() {
        return this.g;
    }

    @Override // defpackage.a91
    public long g() {
        return this.a;
    }

    @Override // defpackage.a91
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        k00 k00Var = this.c;
        int hashCode = (i ^ (k00Var == null ? 0 : k00Var.hashCode())) * 1000003;
        Integer num = this.d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        rz1 rz1Var = this.g;
        return hashCode4 ^ (rz1Var != null ? rz1Var.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    private sa(long j, long j2, k00 k00Var, Integer num, String str, List list, rz1 rz1Var) {
        this.a = j;
        this.b = j2;
        this.c = k00Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = rz1Var;
    }
}
