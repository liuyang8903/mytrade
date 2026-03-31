package defpackage;

import defpackage.tj2;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class eb extends tj2.b {
    private final long a;
    private final long b;
    private final Set c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends tj2.b.a {
        private Long a;
        private Long b;
        private Set c;

        b() {
        }

        @Override // tj2.b.a
        public tj2.b a() {
            String str = "";
            if (this.a == null) {
                str = " delta";
            }
            if (this.b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new eb(this.a.longValue(), this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // tj2.b.a
        public tj2.b.a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // tj2.b.a
        public tj2.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.c = set;
            return this;
        }

        @Override // tj2.b.a
        public tj2.b.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // tj2.b
    long b() {
        return this.a;
    }

    @Override // tj2.b
    Set c() {
        return this.c;
    }

    @Override // tj2.b
    long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tj2.b) {
            tj2.b bVar = (tj2.b) obj;
            if (this.a == bVar.b() && this.b == bVar.d() && this.c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }

    private eb(long j, long j2, Set set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }
}
