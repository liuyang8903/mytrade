package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yo1 {
    private final int a;
    private rr1 b;
    private Bundle c;

    public yo1(int i, rr1 rr1Var, Bundle bundle) {
        this.a = i;
        this.b = rr1Var;
        this.c = bundle;
    }

    public final Bundle a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final rr1 c() {
        return this.b;
    }

    public final void d(Bundle bundle) {
        this.c = bundle;
    }

    public final void e(rr1 rr1Var) {
        this.b = rr1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo1)) {
            return false;
        }
        yo1 yo1Var = (yo1) obj;
        if (this.a != yo1Var.a || !k61.a(this.b, yo1Var.b)) {
            return false;
        }
        Bundle bundle = this.c;
        Bundle bundle2 = yo1Var.c;
        if (k61.a(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !bj2.c(bj2.a(bundle), bundle2)) ? false : true;
    }

    public int hashCode() {
        int i = this.a * 31;
        rr1 rr1Var = this.b;
        int hashCode = i + (rr1Var != null ? rr1Var.hashCode() : 0);
        Bundle bundle = this.c;
        return bundle != null ? (hashCode * 31) + bj2.d(bj2.a(bundle)) : hashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(yo1.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.a));
        sb.append(")");
        if (this.b != null) {
            sb.append(" navOptions=");
            sb.append(this.b);
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ yo1(int i, rr1 rr1Var, Bundle bundle, int i2, qc0 qc0Var) {
        this(i, (i2 & 2) != 0 ? null : rr1Var, (i2 & 4) != 0 ? null : bundle);
    }
}
