package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class au3 implements Iterable, rt3 {
    private final String m;

    public au3(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.m = str;
    }

    @Override // defpackage.rt3
    public final rt3 d() {
        return new au3(this.m);
    }

    @Override // defpackage.rt3
    public final Double e() {
        if (this.m.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.m);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof au3) {
            return this.m.equals(((au3) obj).m);
        }
        return false;
    }

    @Override // defpackage.rt3
    public final String f() {
        return this.m;
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        return Boolean.valueOf(!this.m.isEmpty());
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return new wt3(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new yt3(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023c  */
    @Override // defpackage.rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.rt3 k(java.lang.String r27, defpackage.v14 r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 1630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.k(java.lang.String, v14, java.util.List):rt3");
    }

    public final String toString() {
        return "\"" + this.m + "\"";
    }
}
