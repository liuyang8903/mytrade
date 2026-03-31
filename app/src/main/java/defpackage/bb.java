package defpackage;

import defpackage.e22;
import defpackage.f22;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class bb extends f22 {
    private final String b;
    private final e22.a c;
    private final String d;
    private final String e;
    private final long f;
    private final long g;
    private final String h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends f22.a {
        private String a;
        private e22.a b;
        private String c;
        private String d;
        private Long e;
        private Long f;
        private String g;

        @Override // f22.a
        public f22 a() {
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
                return new bb(this.a, this.b, this.c, this.d, this.e.longValue(), this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f22.a
        public f22.a b(String str) {
            this.c = str;
            return this;
        }

        @Override // f22.a
        public f22.a c(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // f22.a
        public f22.a d(String str) {
            this.a = str;
            return this;
        }

        @Override // f22.a
        public f22.a e(String str) {
            this.g = str;
            return this;
        }

        @Override // f22.a
        public f22.a f(String str) {
            this.d = str;
            return this;
        }

        @Override // f22.a
        public f22.a g(e22.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.b = aVar;
            return this;
        }

        @Override // f22.a
        public f22.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        b() {
        }

        private b(f22 f22Var) {
            this.a = f22Var.d();
            this.b = f22Var.g();
            this.c = f22Var.b();
            this.d = f22Var.f();
            this.e = Long.valueOf(f22Var.c());
            this.f = Long.valueOf(f22Var.h());
            this.g = f22Var.e();
        }
    }

    @Override // defpackage.f22
    public String b() {
        return this.d;
    }

    @Override // defpackage.f22
    public long c() {
        return this.f;
    }

    @Override // defpackage.f22
    public String d() {
        return this.b;
    }

    @Override // defpackage.f22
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
        if (obj instanceof f22) {
            f22 f22Var = (f22) obj;
            String str4 = this.b;
            if (str4 != null ? str4.equals(f22Var.d()) : f22Var.d() == null) {
                if (this.c.equals(f22Var.g()) && ((str = this.d) != null ? str.equals(f22Var.b()) : f22Var.b() == null) && ((str2 = this.e) != null ? str2.equals(f22Var.f()) : f22Var.f() == null) && this.f == f22Var.c() && this.g == f22Var.h() && ((str3 = this.h) != null ? str3.equals(f22Var.e()) : f22Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.f22
    public String f() {
        return this.e;
    }

    @Override // defpackage.f22
    public e22.a g() {
        return this.c;
    }

    @Override // defpackage.f22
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

    @Override // defpackage.f22
    public f22.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.b + ", registrationStatus=" + this.c + ", authToken=" + this.d + ", refreshToken=" + this.e + ", expiresInSecs=" + this.f + ", tokenCreationEpochInSecs=" + this.g + ", fisError=" + this.h + "}";
    }

    private bb(String str, e22.a aVar, String str2, String str3, long j, long j2, String str4) {
        this.b = str;
        this.c = aVar;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }
}
