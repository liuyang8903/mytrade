package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o83 {
    public static final String a(long j, int i) {
        if (j >= 0) {
            String l = Long.toString(j, pl.a(i));
            k61.d(l, "toString(...)");
            return l;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String l2 = Long.toString(j3, pl.a(i));
        k61.d(l2, "toString(...)");
        sb.append(l2);
        String l3 = Long.toString(j4, pl.a(i));
        k61.d(l3, "toString(...)");
        sb.append(l3);
        return sb.toString();
    }
}
