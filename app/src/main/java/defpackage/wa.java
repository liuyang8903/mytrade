package defpackage;

import defpackage.wd1;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class wa extends wd1 {
    private final long a;
    private final Integer b;
    private final long c;
    private final byte[] d;
    private final String e;
    private final long f;
    private final ct1 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends wd1.a {
        private Long a;
        private Integer b;
        private Long c;
        private byte[] d;
        private String e;
        private Long f;
        private ct1 g;

        b() {
        }

        @Override // wd1.a
        public wd1 a() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new wa(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // wd1.a
        public wd1.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // wd1.a
        public wd1.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // wd1.a
        public wd1.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // wd1.a
        public wd1.a e(ct1 ct1Var) {
            this.g = ct1Var;
            return this;
        }

        @Override // wd1.a
        wd1.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // wd1.a
        wd1.a g(String str) {
            this.e = str;
            return this;
        }

        @Override // wd1.a
        public wd1.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.wd1
    public Integer b() {
        return this.b;
    }

    @Override // defpackage.wd1
    public long c() {
        return this.a;
    }

    @Override // defpackage.wd1
    public long d() {
        return this.c;
    }

    @Override // defpackage.wd1
    public ct1 e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        ct1 ct1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof wd1) {
            wd1 wd1Var = (wd1) obj;
            if (this.a == wd1Var.c() && ((num = this.b) != null ? num.equals(wd1Var.b()) : wd1Var.b() == null) && this.c == wd1Var.d()) {
                if (Arrays.equals(this.d, wd1Var instanceof wa ? ((wa) wd1Var).d : wd1Var.f()) && ((str = this.e) != null ? str.equals(wd1Var.g()) : wd1Var.g() == null) && this.f == wd1Var.h() && ((ct1Var = this.g) != null ? ct1Var.equals(wd1Var.e()) : wd1Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.wd1
    public byte[] f() {
        return this.d;
    }

    @Override // defpackage.wd1
    public String g() {
        return this.e;
    }

    @Override // defpackage.wd1
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int hashCode2 = (((((i ^ hashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        ct1 ct1Var = this.g;
        return i2 ^ (ct1Var != null ? ct1Var.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    private wa(long j, Integer num, long j2, byte[] bArr, String str, long j3, ct1 ct1Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = ct1Var;
    }
}
