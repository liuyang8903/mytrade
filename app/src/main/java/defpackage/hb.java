package defpackage;

import defpackage.n23;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class hb extends n23 {
    private final String a;
    private final long b;
    private final n23.b c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends n23.a {
        private String a;
        private Long b;
        private n23.b c;

        b() {
        }

        @Override // n23.a
        public n23 a() {
            String str = "";
            if (this.b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new hb(this.a, this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n23.a
        public n23.a b(n23.b bVar) {
            this.c = bVar;
            return this;
        }

        @Override // n23.a
        public n23.a c(String str) {
            this.a = str;
            return this;
        }

        @Override // n23.a
        public n23.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.n23
    public n23.b b() {
        return this.c;
    }

    @Override // defpackage.n23
    public String c() {
        return this.a;
    }

    @Override // defpackage.n23
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        n23.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof n23) {
            n23 n23Var = (n23) obj;
            String str = this.a;
            if (str != null ? str.equals(n23Var.c()) : n23Var.c() == null) {
                if (this.b == n23Var.d() && ((bVar = this.c) != null ? bVar.equals(n23Var.b()) : n23Var.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        n23.b bVar = this.c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + "}";
    }

    private hb(String str, long j, n23.b bVar) {
        this.a = str;
        this.b = j;
        this.c = bVar;
    }
}
