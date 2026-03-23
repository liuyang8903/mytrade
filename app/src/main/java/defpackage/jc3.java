package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jc3 implements nd3 {
    private final nd3 m;
    private final String n;

    public jc3(String str) {
        this.m = nd3.e;
        this.n = str;
    }

    public final nd3 a() {
        return this.m;
    }

    public final String b() {
        return this.n;
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        return new jc3(this.n, this.m.d());
    }

    @Override // defpackage.nd3
    public final Double e() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jc3)) {
            return false;
        }
        jc3 jc3Var = (jc3) obj;
        return this.n.equals(jc3Var.n) && this.m.equals(jc3Var.m);
    }

    @Override // defpackage.nd3
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final int hashCode() {
        return (this.n.hashCode() * 31) + this.m.hashCode();
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public jc3(String str, nd3 nd3Var) {
        this.m = nd3Var;
        this.n = str;
    }
}
