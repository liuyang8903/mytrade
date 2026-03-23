package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pu2 {
    private int a(long j) {
        int i = 0;
        while (j != 0) {
            j /= 10;
            i++;
        }
        return i;
    }

    public boolean b(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                long parseLong = Long.parseLong(str);
                int a = a(parseLong);
                if (a >= 9 && a <= 20) {
                    return nu1.a((int) (parseLong >> 57));
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
