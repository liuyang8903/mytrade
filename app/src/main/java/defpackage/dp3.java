package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class dp3 implements Serializable, zo3 {
    final Object m;

    dp3(Object obj) {
        this.m = obj;
    }

    @Override // defpackage.zo3
    public final Object a() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dp3)) {
            return false;
        }
        Object obj2 = this.m;
        Object obj3 = ((dp3) obj).m;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.m});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.m + ")";
    }
}
