package defpackage;

import defpackage.fm0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class sa extends fm0 {
    private final long b;
    private final int c;
    private final int d;
    private final long e;
    private final int f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends fm0.a {
        private Long a;
        private Integer b;
        private Integer c;
        private Long d;
        private Integer e;

        b() {
        }

        @Override // fm0.a
        fm0 a() {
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
                return new sa(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // fm0.a
        fm0.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // fm0.a
        fm0.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // fm0.a
        fm0.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // fm0.a
        fm0.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // fm0.a
        fm0.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.fm0
    int b() {
        return this.d;
    }

    @Override // defpackage.fm0
    long c() {
        return this.e;
    }

    @Override // defpackage.fm0
    int d() {
        return this.c;
    }

    @Override // defpackage.fm0
    int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fm0) {
            fm0 fm0Var = (fm0) obj;
            if (this.b == fm0Var.f() && this.c == fm0Var.d() && this.d == fm0Var.b() && this.e == fm0Var.c() && this.f == fm0Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fm0
    long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    private sa(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }
}
