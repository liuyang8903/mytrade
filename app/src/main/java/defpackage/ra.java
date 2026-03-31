package defpackage;

import defpackage.xl0;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ra extends xl0 {
    private final String a;
    private final Integer b;
    private final qk0 c;
    private final long d;
    private final long e;
    private final Map f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends xl0.a {
        private String a;
        private Integer b;
        private qk0 c;
        private Long d;
        private Long e;
        private Map f;

        b() {
        }

        @Override // xl0.a
        public xl0 d() {
            String str = "";
            if (this.a == null) {
                str = " transportName";
            }
            if (this.c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new ra(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // xl0.a
        protected Map e() {
            Map map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // xl0.a
        protected xl0.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // xl0.a
        public xl0.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // xl0.a
        public xl0.a h(qk0 qk0Var) {
            if (qk0Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = qk0Var;
            return this;
        }

        @Override // xl0.a
        public xl0.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // xl0.a
        public xl0.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        @Override // xl0.a
        public xl0.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.xl0
    protected Map c() {
        return this.f;
    }

    @Override // defpackage.xl0
    public Integer d() {
        return this.b;
    }

    @Override // defpackage.xl0
    public qk0 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof xl0) {
            xl0 xl0Var = (xl0) obj;
            if (this.a.equals(xl0Var.j()) && ((num = this.b) != null ? num.equals(xl0Var.d()) : xl0Var.d() == null) && this.c.equals(xl0Var.e()) && this.d == xl0Var.f() && this.e == xl0Var.k() && this.f.equals(xl0Var.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xl0
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (hashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    @Override // defpackage.xl0
    public String j() {
        return this.a;
    }

    @Override // defpackage.xl0
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    private ra(String str, Integer num, qk0 qk0Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = qk0Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }
}
