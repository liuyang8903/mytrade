package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gc3 implements nd3 {
    private final boolean m;

    public gc3(Boolean bool) {
        this.m = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        return new gc3(Boolean.valueOf(this.m));
    }

    @Override // defpackage.nd3
    public final Double e() {
        return Double.valueOf(true != this.m ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gc3) && this.m == ((gc3) obj).m;
    }

    @Override // defpackage.nd3
    public final String f() {
        return Boolean.toString(this.m);
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.valueOf(this.m);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.m).hashCode();
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        if ("toString".equals(str)) {
            return new wd3(Boolean.toString(this.m));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.m), str));
    }

    public final String toString() {
        return String.valueOf(this.m);
    }
}
