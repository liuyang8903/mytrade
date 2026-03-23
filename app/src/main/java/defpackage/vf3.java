package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vf3 extends xf3 {
    private final String m;

    vf3(String str) {
        this.m = str;
    }

    @Override // defpackage.xf3
    protected final int a() {
        return 3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        xf3 xf3Var = (xf3) obj;
        xf3Var.a();
        String str = this.m;
        int length = str.length();
        String str2 = ((vf3) xf3Var).m;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vf3.class == obj.getClass()) {
            return this.m.equals(((vf3) obj).m);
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
