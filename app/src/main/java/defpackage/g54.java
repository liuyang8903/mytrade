package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g54 implements Serializable, c54 {
    final Object m;

    g54(Object obj) {
        this.m = obj;
    }

    @Override // defpackage.c54
    public final Object a() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g54)) {
            return false;
        }
        Object obj2 = this.m;
        Object obj3 = ((g54) obj).m;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.m});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.m + ")";
    }
}
