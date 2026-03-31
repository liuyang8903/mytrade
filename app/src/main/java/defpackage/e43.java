package defpackage;

import defpackage.gd3;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e43 {
    public static final a e = new a(null);
    private static final e43 f = new e43(0, j20.j());
    private final int[] a;
    private final List b;
    private final int c;
    private final List d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final e43 a() {
            return e43.f;
        }

        private a() {
        }
    }

    public e43(int[] iArr, List list, int i, List list2) {
        k61.e(iArr, "originalPageOffsets");
        k61.e(list, "data");
        this.a = iArr;
        this.b = list;
        this.c = i;
        this.d = list2;
        if (iArr.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list2 == null || list2.size() == list.size()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("If originalIndices (size = ");
        k61.b(list2);
        sb.append(list2.size());
        sb.append(") is provided, it must be same length as data (size = ");
        sb.append(list.size());
        sb.append(')');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final List b() {
        return this.b;
    }

    public final List c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public final int[] e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e43.class != obj.getClass()) {
            return false;
        }
        e43 e43Var = (e43) obj;
        return Arrays.equals(this.a, e43Var.a) && k61.a(this.b, e43Var.b) && this.c == e43Var.c && k61.a(this.d, e43Var.d);
    }

    public final gd3.a f(int i, int i2, int i3, int i4, int i5) {
        e61 k;
        int i6 = this.c;
        List list = this.d;
        if (list != null && (k = j20.k(list)) != null && k.o(i)) {
            i = ((Number) this.d.get(i)).intValue();
        }
        return new gd3.a(i6, i, i2, i3, i4, i5);
    }

    public int hashCode() {
        int hashCode = ((((Arrays.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c) * 31;
        List list = this.d;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.a) + ", data=" + this.b + ", hintOriginalPageOffset=" + this.c + ", hintOriginalIndices=" + this.d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e43(int i, List list) {
        this(new int[]{i}, list, i, null);
        k61.e(list, "data");
    }
}
