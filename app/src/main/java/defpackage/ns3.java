package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ns3 implements rt3 {
    private final rt3 m;
    private final String n;

    public ns3(String str) {
        this.m = rt3.e;
        this.n = str;
    }

    public final rt3 a() {
        return this.m;
    }

    public final String b() {
        return this.n;
    }

    @Override // defpackage.rt3
    public final rt3 d() {
        return new ns3(this.n, this.m.d());
    }

    @Override // defpackage.rt3
    public final Double e() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ns3)) {
            return false;
        }
        ns3 ns3Var = (ns3) obj;
        return this.n.equals(ns3Var.n) && this.m.equals(ns3Var.m);
    }

    @Override // defpackage.rt3
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final int hashCode() {
        return (this.n.hashCode() * 31) + this.m.hashCode();
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public ns3(String str, rt3 rt3Var) {
        this.m = rt3Var;
        this.n = str;
    }
}
