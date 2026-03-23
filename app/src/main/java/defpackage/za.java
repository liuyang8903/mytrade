package defpackage;

import defpackage.c92;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class za extends c92.b {
    private final long a;
    private final long b;
    private final Set c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends c92.b.a {
        private Long a;
        private Long b;
        private Set c;

        b() {
        }

        @Override // c92.b.a
        public c92.b a() {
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
                return new za(this.a.longValue(), this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c92.b.a
        public c92.b.a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // c92.b.a
        public c92.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.c = set;
            return this;
        }

        @Override // c92.b.a
        public c92.b.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // c92.b
    long b() {
        return this.a;
    }

    @Override // c92.b
    Set c() {
        return this.c;
    }

    @Override // c92.b
    long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c92.b) {
            c92.b bVar = (c92.b) obj;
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
        return this.c.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }

    private za(long j, long j2, Set set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }
}
