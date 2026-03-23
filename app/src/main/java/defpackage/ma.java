package defpackage;

import defpackage.kj0;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ma extends kj0 {
    private final String a;
    private final Integer b;
    private final di0 c;
    private final long d;
    private final long e;
    private final Map f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends kj0.a {
        private String a;
        private Integer b;
        private di0 c;
        private Long d;
        private Long e;
        private Map f;

        b() {
        }

        @Override // kj0.a
        public kj0 d() {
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
                return new ma(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // kj0.a
        protected Map e() {
            Map map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // kj0.a
        protected kj0.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // kj0.a
        public kj0.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // kj0.a
        public kj0.a h(di0 di0Var) {
            if (di0Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = di0Var;
            return this;
        }

        @Override // kj0.a
        public kj0.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // kj0.a
        public kj0.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        @Override // kj0.a
        public kj0.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.kj0
    protected Map c() {
        return this.f;
    }

    @Override // defpackage.kj0
    public Integer d() {
        return this.b;
    }

    @Override // defpackage.kj0
    public di0 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof kj0) {
            kj0 kj0Var = (kj0) obj;
            if (this.a.equals(kj0Var.j()) && ((num = this.b) != null ? num.equals(kj0Var.d()) : kj0Var.d() == null) && this.c.equals(kj0Var.e()) && this.d == kj0Var.f() && this.e == kj0Var.k() && this.f.equals(kj0Var.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kj0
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

    @Override // defpackage.kj0
    public String j() {
        return this.a;
    }

    @Override // defpackage.kj0
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    private ma(String str, Integer num, di0 di0Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = di0Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }
}
