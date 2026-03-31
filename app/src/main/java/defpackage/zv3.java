package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zv3 extends bw3 {
    private final String m;

    zv3(String str) {
        this.m = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bw3 bw3Var = (bw3) obj;
        bw3Var.d();
        String str = this.m;
        int length = str.length();
        String str2 = ((zv3) bw3Var).m;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    @Override // defpackage.bw3
    protected final int d() {
        return 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zv3.class == obj.getClass()) {
            return this.m.equals(((zv3) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.m});
    }

    public final String toString() {
        return "\"" + this.m + "\"";
    }
}
