package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class r11 implements Iterable, f41 {
    public static final a p = new a(null);
    private final int m;
    private final int n;
    private final int o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final r11 a(int i, int i2, int i3) {
            return new r11(i, i2, i3);
        }

        private a() {
        }
    }

    public r11(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.m = i;
        this.n = xx1.b(i, i2, i3);
        this.o = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r11)) {
            return false;
        }
        if (isEmpty() && ((r11) obj).isEmpty()) {
            return true;
        }
        r11 r11Var = (r11) obj;
        return this.m == r11Var.m && this.n == r11Var.n && this.o == r11Var.o;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.m * 31) + this.n) * 31) + this.o;
    }

    public final int i() {
        return this.m;
    }

    public boolean isEmpty() {
        return this.o > 0 ? this.m > this.n : this.m < this.n;
    }

    public final int k() {
        return this.n;
    }

    public final int l() {
        return this.o;
    }

    @Override // java.lang.Iterable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public o11 iterator() {
        return new s11(this.m, this.n, this.o);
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
