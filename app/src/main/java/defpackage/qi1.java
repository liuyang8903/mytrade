package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qi1 {
    private final int a;
    private jl1 b;
    private Bundle c;

    public qi1(int i, jl1 jl1Var, Bundle bundle) {
        this.a = i;
        this.b = jl1Var;
        this.c = bundle;
    }

    public final Bundle a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final jl1 c() {
        return this.b;
    }

    public final void d(Bundle bundle) {
        this.c = bundle;
    }

    public final void e(jl1 jl1Var) {
        this.b = jl1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi1)) {
            return false;
        }
        qi1 qi1Var = (qi1) obj;
        if (this.a != qi1Var.a || !v11.a(this.b, qi1Var.b)) {
            return false;
        }
        Bundle bundle = this.c;
        Bundle bundle2 = qi1Var.c;
        if (v11.a(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !l82.c(l82.a(bundle), bundle2)) ? false : true;
    }

    public int hashCode() {
        int i = this.a * 31;
        jl1 jl1Var = this.b;
        int hashCode = i + (jl1Var != null ? jl1Var.hashCode() : 0);
        Bundle bundle = this.c;
        return bundle != null ? (hashCode * 31) + l82.d(l82.a(bundle)) : hashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(qi1.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.a));
        sb.append(")");
        if (this.b != null) {
            sb.append(" navOptions=");
            sb.append(this.b);
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ qi1(int i, jl1 jl1Var, Bundle bundle, int i2, sa0 sa0Var) {
        this(i, (i2 & 2) != 0 ? null : jl1Var, (i2 & 4) != 0 ? null : bundle);
    }
}
