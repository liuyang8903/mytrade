package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zu2 {
    public static final String a(long j, int i) {
        if (j >= 0) {
            String l = Long.toString(j, xk.a(i));
            v11.d(l, "toString(...)");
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
        String l2 = Long.toString(j3, xk.a(i));
        v11.d(l2, "toString(...)");
        sb.append(l2);
        String l3 = Long.toString(j4, xk.a(i));
        v11.d(l3, "toString(...)");
        sb.append(l3);
        return sb.toString();
    }
}
