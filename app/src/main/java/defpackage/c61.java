package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c61 implements Iterable, b91 {
    public static final a p = new a(null);
    private final int m;
    private final int n;
    private final int o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final c61 a(int i, int i2, int i3) {
            return new c61(i, i2, i3);
        }

        private a() {
        }
    }

    public c61(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.m = i;
        this.n = c72.b(i, i2, i3);
        this.o = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c61)) {
            return false;
        }
        if (isEmpty() && ((c61) obj).isEmpty()) {
            return true;
        }
        c61 c61Var = (c61) obj;
        return this.m == c61Var.m && this.n == c61Var.n && this.o == c61Var.o;
    }

    public final int h() {
        return this.m;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.m * 31) + this.n) * 31) + this.o;
    }

    public final int i() {
        return this.n;
    }

    public boolean isEmpty() {
        return this.o > 0 ? this.m > this.n : this.m < this.n;
    }

    public final int k() {
        return this.o;
    }

    @Override // java.lang.Iterable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public z51 iterator() {
        return new d61(this.m, this.n, this.o);
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.o > 0) {
            sb = new StringBuilder();
            sb.append(this.m);
            sb.append("..");
            sb.append(this.n);
            sb.append(" step ");
            i = this.o;
        } else {
            sb = new StringBuilder();
            sb.append(this.m);
            sb.append(" downTo ");
            sb.append(this.n);
            sb.append(" step ");
            i = -this.o;
        }
        sb.append(i);
        return sb.toString();
    }
}
