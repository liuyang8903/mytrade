package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wd3 implements Iterable, nd3 {
    private final String m;

    public wd3(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.m = str;
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        return new wd3(this.m);
    }

    @Override // defpackage.nd3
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
        if (obj instanceof wd3) {
            return this.m.equals(((wd3) obj).m);
        }
        return false;
    }

    @Override // defpackage.nd3
    public final String f() {
        return this.m;
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.valueOf(!this.m.isEmpty());
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return new sd3(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ud3(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023b  */
    @Override // defpackage.nd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.nd3 k(java.lang.String r27, defpackage.rl3 r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 1626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd3.k(java.lang.String, rl3, java.util.List):nd3");
    }

    public final String toString() {
        return "\"" + this.m + "\"";
    }
}
