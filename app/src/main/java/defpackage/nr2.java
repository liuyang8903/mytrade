package defpackage;

import defpackage.lz2;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nr2 {
    public static final a e = new a(null);
    private static final nr2 f = new nr2(0, j10.h());
    private final int[] a;
    private final List b;
    private final int c;
    private final List d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final nr2 a() {
            return nr2.f;
        }

        private a() {
        }
    }

    public nr2(int[] iArr, List list, int i, List list2) {
        v11.e(iArr, "originalPageOffsets");
        v11.e(list, "data");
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
        v11.b(list2);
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
        if (obj == null || nr2.class != obj.getClass()) {
            return false;
        }
        nr2 nr2Var = (nr2) obj;
        return Arrays.equals(this.a, nr2Var.a) && v11.a(this.b, nr2Var.b) && this.c == nr2Var.c && v11.a(this.d, nr2Var.d);
    }

    public final lz2.a f(int i, int i2, int i3, int i4, int i5) {
        t11 i6;
        int i7 = this.c;
        List list = this.d;
        if (list != null && (i6 = j10.i(list)) != null && i6.p(i)) {
            i = ((Number) this.d.get(i)).intValue();
        }
        return new lz2.a(i7, i, i2, i3, i4, i5);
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
    public nr2(int i, List list) {
        this(new int[]{i}, list, i, null);
        v11.e(list, "data");
    }
}
