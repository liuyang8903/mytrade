package defpackage;

import defpackage.u81;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ra extends u81 {
    private final long a;
    private final Integer b;
    private final long c;
    private final byte[] d;
    private final String e;
    private final long f;
    private final sm1 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends u81.a {
        private Long a;
        private Integer b;
        private Long c;
        private byte[] d;
        private String e;
        private Long f;
        private sm1 g;

        b() {
        }

        @Override // u81.a
        public u81 a() {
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
                return new ra(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u81.a
        public u81.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // u81.a
        public u81.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // u81.a
        public u81.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // u81.a
        public u81.a e(sm1 sm1Var) {
            this.g = sm1Var;
            return this;
        }

        @Override // u81.a
        u81.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // u81.a
        u81.a g(String str) {
            this.e = str;
            return this;
        }

        @Override // u81.a
        public u81.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.u81
    public Integer b() {
        return this.b;
    }

    @Override // defpackage.u81
    public long c() {
        return this.a;
    }

    @Override // defpackage.u81
    public long d() {
        return this.c;
    }

    @Override // defpackage.u81
    public sm1 e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        sm1 sm1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u81) {
            u81 u81Var = (u81) obj;
            if (this.a == u81Var.c() && ((num = this.b) != null ? num.equals(u81Var.b()) : u81Var.b() == null) && this.c == u81Var.d()) {
                if (Arrays.equals(this.d, u81Var instanceof ra ? ((ra) u81Var).d : u81Var.f()) && ((str = this.e) != null ? str.equals(u81Var.g()) : u81Var.g() == null) && this.f == u81Var.h() && ((sm1Var = this.g) != null ? sm1Var.equals(u81Var.e()) : u81Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.u81
    public byte[] f() {
        return this.d;
    }

    @Override // defpackage.u81
    public String g() {
        return this.e;
    }

    @Override // defpackage.u81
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
        sm1 sm1Var = this.g;
        return i2 ^ (sm1Var != null ? sm1Var.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    private ra(long j, Integer num, long j2, byte[] bArr, String str, long j3, sm1 sm1Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = sm1Var;
    }
}
