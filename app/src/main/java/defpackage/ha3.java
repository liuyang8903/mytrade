package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ha3 implements Comparable, Serializable {
    public static final a o = new a(null);
    private static final ha3 p = new ha3(0, 0);
    private final long m;
    private final long n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    private ha3(long j, long j2) {
        this.m = j;
        this.n = j2;
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(ha3 ha3Var) {
        int compare;
        int compare2;
        k61.e(ha3Var, "other");
        long j = this.m;
        if (j != ha3Var.m) {
            compare2 = Long.compare(x63.d(j) ^ Long.MIN_VALUE, x63.d(ha3Var.m) ^ Long.MIN_VALUE);
            return compare2;
        }
        compare = Long.compare(x63.d(this.n) ^ Long.MIN_VALUE, x63.d(ha3Var.n) ^ Long.MIN_VALUE);
        return compare;
    }

    public final String e() {
        byte[] bArr = new byte[36];
        ia3.a(this.m, bArr, 0, 0, 4);
        bArr[8] = 45;
        ia3.a(this.m, bArr, 9, 4, 6);
        bArr[13] = 45;
        ia3.a(this.m, bArr, 14, 6, 8);
        bArr[18] = 45;
        ia3.a(this.n, bArr, 19, 0, 2);
        bArr[23] = 45;
        ia3.a(this.n, bArr, 24, 2, 8);
        return vu2.u(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha3)) {
            return false;
        }
        ha3 ha3Var = (ha3) obj;
        return this.m == ha3Var.m && this.n == ha3Var.n;
    }

    public int hashCode() {
        return ar0.a(this.m ^ this.n);
    }

    public String toString() {
        return e();
    }
}
