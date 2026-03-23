package defpackage;

import defpackage.h11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class pa extends h11 {
    private final String a;
    private final String b;
    private final String c;
    private final bq2 d;
    private final h11.b e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends h11.a {
        private String a;
        private String b;
        private String c;
        private bq2 d;
        private h11.b e;

        b() {
        }

        @Override // h11.a
        public h11 a() {
            return new pa(this.a, this.b, this.c, this.d, this.e);
        }

        @Override // h11.a
        public h11.a b(bq2 bq2Var) {
            this.d = bq2Var;
            return this;
        }

        @Override // h11.a
        public h11.a c(String str) {
            this.b = str;
            return this;
        }

        @Override // h11.a
        public h11.a d(String str) {
            this.c = str;
            return this;
        }

        @Override // h11.a
        public h11.a e(h11.b bVar) {
            this.e = bVar;
            return this;
        }

        @Override // h11.a
        public h11.a f(String str) {
            this.a = str;
            return this;
        }
    }

    @Override // defpackage.h11
    public bq2 b() {
        return this.d;
    }

    @Override // defpackage.h11
    public String c() {
        return this.b;
    }

    @Override // defpackage.h11
    public String d() {
        return this.c;
    }

    @Override // defpackage.h11
    public h11.b e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h11) {
            h11 h11Var = (h11) obj;
            String str = this.a;
            if (str != null ? str.equals(h11Var.f()) : h11Var.f() == null) {
                String str2 = this.b;
                if (str2 != null ? str2.equals(h11Var.c()) : h11Var.c() == null) {
                    String str3 = this.c;
                    if (str3 != null ? str3.equals(h11Var.d()) : h11Var.d() == null) {
                        bq2 bq2Var = this.d;
                        if (bq2Var != null ? bq2Var.equals(h11Var.b()) : h11Var.b() == null) {
                            h11.b bVar = this.e;
                            if (bVar != null ? bVar.equals(h11Var.e()) : h11Var.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.h11
    public String f() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        bq2 bq2Var = this.d;
        int hashCode4 = (hashCode3 ^ (bq2Var == null ? 0 : bq2Var.hashCode())) * 1000003;
        h11.b bVar = this.e;
        return hashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }

    private pa(String str, String str2, String str3, bq2 bq2Var, h11.b bVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bq2Var;
        this.e = bVar;
    }
}
