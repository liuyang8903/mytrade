package defpackage;

import defpackage.bq2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class cb extends bq2 {
    private final String a;
    private final long b;
    private final bq2.b c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends bq2.a {
        private String a;
        private Long b;
        private bq2.b c;

        b() {
        }

        @Override // bq2.a
        public bq2 a() {
            String str = "";
            if (this.b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new cb(this.a, this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // bq2.a
        public bq2.a b(bq2.b bVar) {
            this.c = bVar;
            return this;
        }

        @Override // bq2.a
        public bq2.a c(String str) {
            this.a = str;
            return this;
        }

        @Override // bq2.a
        public bq2.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.bq2
    public bq2.b b() {
        return this.c;
    }

    @Override // defpackage.bq2
    public String c() {
        return this.a;
    }

    @Override // defpackage.bq2
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        bq2.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bq2) {
            bq2 bq2Var = (bq2) obj;
            String str = this.a;
            if (str != null ? str.equals(bq2Var.c()) : bq2Var.c() == null) {
                if (this.b == bq2Var.d() && ((bVar = this.c) != null ? bVar.equals(bq2Var.b()) : bq2Var.b() == null)) {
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
        bq2.b bVar = this.c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + "}";
    }

    private cb(String str, long j, bq2.b bVar) {
        this.a = str;
        this.b = j;
        this.c = bVar;
    }
}
