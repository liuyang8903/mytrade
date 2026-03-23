package defpackage;

import defpackage.sj0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class na extends sj0 {
    private final long b;
    private final int c;
    private final int d;
    private final long e;
    private final int f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends sj0.a {
        private Long a;
        private Integer b;
        private Integer c;
        private Long d;
        private Integer e;

        b() {
        }

        @Override // sj0.a
        sj0 a() {
            String str = "";
            if (this.a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.b == null) {
                str = str + " loadBatchSize";
            }
            if (this.c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new na(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // sj0.a
        sj0.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // sj0.a
        sj0.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // sj0.a
        sj0.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // sj0.a
        sj0.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // sj0.a
        sj0.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.sj0
    int b() {
        return this.d;
    }

    @Override // defpackage.sj0
    long c() {
        return this.e;
    }

    @Override // defpackage.sj0
    int d() {
        return this.c;
    }

    @Override // defpackage.sj0
    int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sj0) {
            sj0 sj0Var = (sj0) obj;
            if (this.b == sj0Var.f() && this.c == sj0Var.d() && this.d == sj0Var.b() && this.e == sj0Var.c() && this.f == sj0Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sj0
    long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    private na(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }
}
