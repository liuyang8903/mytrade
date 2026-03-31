package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a83 {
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
                    return s22.a((int) (parseLong >> 57));
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
