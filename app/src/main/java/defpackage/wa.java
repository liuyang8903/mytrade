package defpackage;

import defpackage.yt1;
import defpackage.zt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class wa extends zt1 {
    private final String b;
    private final yt1.a c;
    private final String d;
    private final String e;
    private final long f;
    private final long g;
    private final String h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends zt1.a {
        private String a;
        private yt1.a b;
        private String c;
        private String d;
        private Long e;
        private Long f;
        private String g;

        @Override // zt1.a
        public zt1 a() {
            String str = "";
            if (this.b == null) {
                str = " registrationStatus";
            }
            if (this.e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new wa(this.a, this.b, this.c, this.d, this.e.longValue(), this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // zt1.a
        public zt1.a b(String str) {
            this.c = str;
            return this;
        }

        @Override // zt1.a
        public zt1.a c(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // zt1.a
        public zt1.a d(String str) {
            this.a = str;
            return this;
        }

        @Override // zt1.a
        public zt1.a e(String str) {
            this.g = str;
            return this;
        }

        @Override // zt1.a
        public zt1.a f(String str) {
            this.d = str;
            return this;
        }

        @Override // zt1.a
        public zt1.a g(yt1.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.b = aVar;
            return this;
        }

        @Override // zt1.a
        public zt1.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        b() {
        }

        private b(zt1 zt1Var) {
            this.a = zt1Var.d();
            this.b = zt1Var.g();
            this.c = zt1Var.b();
            this.d = zt1Var.f();
            this.e = Long.valueOf(zt1Var.c());
            this.f = Long.valueOf(zt1Var.h());
            this.g = zt1Var.e();
        }
    }

    @Override // defpackage.zt1
    public String b() {
        return this.d;
    }

    @Override // defpackage.zt1
    public long c() {
        return this.f;
    }

    @Override // defpackage.zt1
    public String d() {
        return this.b;
    }

    @Override // defpackage.zt1
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zt1) {
            zt1 zt1Var = (zt1) obj;
            String str4 = this.b;
            if (str4 != null ? str4.equals(zt1Var.d()) : zt1Var.d() == null) {
                if (this.c.equals(zt1Var.g()) && ((str = this.d) != null ? str.equals(zt1Var.b()) : zt1Var.b() == null) && ((str2 = this.e) != null ? str2.equals(zt1Var.f()) : zt1Var.f() == null) && this.f == zt1Var.c() && this.g == zt1Var.h() && ((str3 = this.h) != null ? str3.equals(zt1Var.e()) : zt1Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.zt1
    public String f() {
        return this.e;
    }

    @Override // defpackage.zt1
    public yt1.a g() {
        return this.c;
    }

    @Override // defpackage.zt1
    public long h() {
        return this.g;
    }

    public int hashCode() {
        String str = this.b;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str2 = this.d;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f;
        int i = (hashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.g;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.h;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // defpackage.zt1
    public zt1.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.b + ", registrationStatus=" + this.c + ", authToken=" + this.d + ", refreshToken=" + this.e + ", expiresInSecs=" + this.f + ", tokenCreationEpochInSecs=" + this.g + ", fisError=" + this.h + "}";
    }

    private wa(String str, yt1.a aVar, String str2, String str3, long j, long j2, String str4) {
        this.b = str;
        this.c = aVar;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }
}
