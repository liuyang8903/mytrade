package defpackage;

import defpackage.v4;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class fa extends v4 {
    private final Integer a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends v4.a {
        private Integer a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;

        b() {
        }

        @Override // v4.a
        public v4 a() {
            return new fa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        @Override // v4.a
        public v4.a b(String str) {
            this.l = str;
            return this;
        }

        @Override // v4.a
        public v4.a c(String str) {
            this.j = str;
            return this;
        }

        @Override // v4.a
        public v4.a d(String str) {
            this.d = str;
            return this;
        }

        @Override // v4.a
        public v4.a e(String str) {
            this.h = str;
            return this;
        }

        @Override // v4.a
        public v4.a f(String str) {
            this.c = str;
            return this;
        }

        @Override // v4.a
        public v4.a g(String str) {
            this.i = str;
            return this;
        }

        @Override // v4.a
        public v4.a h(String str) {
            this.g = str;
            return this;
        }

        @Override // v4.a
        public v4.a i(String str) {
            this.k = str;
            return this;
        }

        @Override // v4.a
        public v4.a j(String str) {
            this.b = str;
            return this;
        }

        @Override // v4.a
        public v4.a k(String str) {
            this.f = str;
            return this;
        }

        @Override // v4.a
        public v4.a l(String str) {
            this.e = str;
            return this;
        }

        @Override // v4.a
        public v4.a m(Integer num) {
            this.a = num;
            return this;
        }
    }

    @Override // defpackage.v4
    public String b() {
        return this.l;
    }

    @Override // defpackage.v4
    public String c() {
        return this.j;
    }

    @Override // defpackage.v4
    public String d() {
        return this.d;
    }

    @Override // defpackage.v4
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v4) {
            v4 v4Var = (v4) obj;
            Integer num = this.a;
            if (num != null ? num.equals(v4Var.m()) : v4Var.m() == null) {
                String str = this.b;
                if (str != null ? str.equals(v4Var.j()) : v4Var.j() == null) {
                    String str2 = this.c;
                    if (str2 != null ? str2.equals(v4Var.f()) : v4Var.f() == null) {
                        String str3 = this.d;
                        if (str3 != null ? str3.equals(v4Var.d()) : v4Var.d() == null) {
                            String str4 = this.e;
                            if (str4 != null ? str4.equals(v4Var.l()) : v4Var.l() == null) {
                                String str5 = this.f;
                                if (str5 != null ? str5.equals(v4Var.k()) : v4Var.k() == null) {
                                    String str6 = this.g;
                                    if (str6 != null ? str6.equals(v4Var.h()) : v4Var.h() == null) {
                                        String str7 = this.h;
                                        if (str7 != null ? str7.equals(v4Var.e()) : v4Var.e() == null) {
                                            String str8 = this.i;
                                            if (str8 != null ? str8.equals(v4Var.g()) : v4Var.g() == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(v4Var.c()) : v4Var.c() == null) {
                                                    String str10 = this.k;
                                                    if (str10 != null ? str10.equals(v4Var.i()) : v4Var.i() == null) {
                                                        String str11 = this.l;
                                                        if (str11 != null ? str11.equals(v4Var.b()) : v4Var.b() == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.v4
    public String f() {
        return this.c;
    }

    @Override // defpackage.v4
    public String g() {
        return this.i;
    }

    @Override // defpackage.v4
    public String h() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.a;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return hashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // defpackage.v4
    public String i() {
        return this.k;
    }

    @Override // defpackage.v4
    public String j() {
        return this.b;
    }

    @Override // defpackage.v4
    public String k() {
        return this.f;
    }

    @Override // defpackage.v4
    public String l() {
        return this.e;
    }

    @Override // defpackage.v4
    public Integer m() {
        return this.a;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.a + ", model=" + this.b + ", hardware=" + this.c + ", device=" + this.d + ", product=" + this.e + ", osBuild=" + this.f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.k + ", applicationBuild=" + this.l + "}";
    }

    private fa(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }
}
