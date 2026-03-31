package defpackage;

import defpackage.s51;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ua extends s51 {
    private final String a;
    private final String b;
    private final String c;
    private final n23 d;
    private final s51.b e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends s51.a {
        private String a;
        private String b;
        private String c;
        private n23 d;
        private s51.b e;

        b() {
        }

        @Override // s51.a
        public s51 a() {
            return new ua(this.a, this.b, this.c, this.d, this.e);
        }

        @Override // s51.a
        public s51.a b(n23 n23Var) {
            this.d = n23Var;
            return this;
        }

        @Override // s51.a
        public s51.a c(String str) {
            this.b = str;
            return this;
        }

        @Override // s51.a
        public s51.a d(String str) {
            this.c = str;
            return this;
        }

        @Override // s51.a
        public s51.a e(s51.b bVar) {
            this.e = bVar;
            return this;
        }

        @Override // s51.a
        public s51.a f(String str) {
            this.a = str;
            return this;
        }
    }

    @Override // defpackage.s51
    public n23 b() {
        return this.d;
    }

    @Override // defpackage.s51
    public String c() {
        return this.b;
    }

    @Override // defpackage.s51
    public String d() {
        return this.c;
    }

    @Override // defpackage.s51
    public s51.b e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s51) {
            s51 s51Var = (s51) obj;
            String str = this.a;
            if (str != null ? str.equals(s51Var.f()) : s51Var.f() == null) {
                String str2 = this.b;
                if (str2 != null ? str2.equals(s51Var.c()) : s51Var.c() == null) {
                    String str3 = this.c;
                    if (str3 != null ? str3.equals(s51Var.d()) : s51Var.d() == null) {
                        n23 n23Var = this.d;
                        if (n23Var != null ? n23Var.equals(s51Var.b()) : s51Var.b() == null) {
                            s51.b bVar = this.e;
                            if (bVar != null ? bVar.equals(s51Var.e()) : s51Var.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.s51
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
        n23 n23Var = this.d;
        int hashCode4 = (hashCode3 ^ (n23Var == null ? 0 : n23Var.hashCode())) * 1000003;
        s51.b bVar = this.e;
        return hashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }

    private ua(String str, String str2, String str3, n23 n23Var, s51.b bVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = n23Var;
        this.e = bVar;
    }
}
