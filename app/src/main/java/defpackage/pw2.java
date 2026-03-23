package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pw2 implements Comparable, Serializable {
    public static final a o = new a(null);
    private static final pw2 p = new pw2(0, 0);
    private final long m;
    private final long n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    private pw2(long j, long j2) {
        this.m = j;
        this.n = j2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(pw2 pw2Var) {
        int compare;
        int compare2;
        v11.e(pw2Var, "other");
        long j = this.m;
        if (j != pw2Var.m) {
            compare2 = Long.compare(pt2.a(j) ^ Long.MIN_VALUE, pt2.a(pw2Var.m) ^ Long.MIN_VALUE);
            return compare2;
        }
        compare = Long.compare(pt2.a(this.n) ^ Long.MIN_VALUE, pt2.a(pw2Var.n) ^ Long.MIN_VALUE);
        return compare;
    }

    public final String b() {
        byte[] bArr = new byte[36];
        qw2.a(this.m, bArr, 0, 0, 4);
        bArr[8] = 45;
        qw2.a(this.m, bArr, 9, 4, 6);
        bArr[13] = 45;
        qw2.a(this.m, bArr, 14, 6, 8);
        bArr[18] = 45;
        qw2.a(this.n, bArr, 19, 0, 2);
        bArr[23] = 45;
        qw2.a(this.n, bArr, 24, 2, 8);
        return yi2.o(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pw2)) {
            return false;
        }
        pw2 pw2Var = (pw2) obj;
        return this.m == pw2Var.m && this.n == pw2Var.n;
    }

    public int hashCode() {
        return y23.a(this.m ^ this.n);
    }

    public String toString() {
        return b();
    }
}
