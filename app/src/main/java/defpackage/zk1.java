package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.sk1;
import defpackage.zk1;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class zk1 extends sk1 implements Iterable, f41 {
    public static final a u = new a(null);
    private final bl1 t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final sk1 c(sk1 sk1Var) {
            v11.e(sk1Var, "it");
            if (!(sk1Var instanceof zk1)) {
                return null;
            }
            zk1 zk1Var = (zk1) sk1Var;
            return zk1Var.K(zk1Var.R());
        }

        public final vb2 b(zk1 zk1Var) {
            v11.e(zk1Var, "<this>");
            return wb2.d(zk1Var, new lr0() { // from class: yk1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    sk1 c;
                    c = zk1.a.c((sk1) obj);
                    return c;
                }
            });
        }

        public final sk1 d(zk1 zk1Var) {
            v11.e(zk1Var, "<this>");
            return (sk1) wb2.n(b(zk1Var));
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk1(fm1 fm1Var) {
        super(fm1Var);
        v11.e(fm1Var, "navGraphNavigator");
        this.t = new bl1(this);
    }

    private final void W(int i) {
        this.t.t(i);
    }

    @Override // defpackage.sk1
    public void B(Context context, AttributeSet attributeSet) {
        v11.e(context, "context");
        v11.e(attributeSet, "attrs");
        super.B(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, u22.v);
        v11.d(obtainAttributes, "obtainAttributes(...)");
        W(obtainAttributes.getResourceId(u22.w, 0));
        this.t.r(sk1.r.d(new bj1(context), this.t.k()));
        qu2 qu2Var = qu2.a;
        obtainAttributes.recycle();
    }

    public final void I(zk1 zk1Var) {
        v11.e(zk1Var, "other");
        this.t.a(zk1Var);
    }

    public final void J(sk1 sk1Var) {
        v11.e(sk1Var, "node");
        this.t.b(sk1Var);
    }

    public final sk1 K(int i) {
        return this.t.c(i);
    }

    public final sk1 L(String str) {
        return this.t.d(str);
    }

    public final sk1 M(String str, boolean z) {
        v11.e(str, "route");
        return this.t.e(str, z);
    }

    public final sk1 O(int i, sk1 sk1Var, boolean z, sk1 sk1Var2) {
        return this.t.f(i, sk1Var, z, sk1Var2);
    }

    public final ug2 P() {
        return this.t.i();
    }

    public final String Q() {
        return this.t.j();
    }

    public final int R() {
        return this.t.m();
    }

    public final String T() {
        return this.t.n();
    }

    public final sk1.b U(qk1 qk1Var, boolean z, boolean z2, sk1 sk1Var) {
        v11.e(qk1Var, "navDeepLinkRequest");
        v11.e(sk1Var, "lastVisited");
        return this.t.q(super.z(qk1Var), qk1Var, z, z2, sk1Var);
    }

    public final void V(int i) {
        this.t.s(i);
    }

    @Override // defpackage.sk1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zk1) && super.equals(obj)) {
            zk1 zk1Var = (zk1) obj;
            if (P().r() == zk1Var.P().r() && R() == zk1Var.R()) {
                for (sk1 sk1Var : wb2.b(wg2.b(P()))) {
                    if (!v11.a(sk1Var, zk1Var.P().g(sk1Var.s()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sk1
    public int hashCode() {
        int R = R();
        ug2 P = P();
        int r = P.r();
        for (int i = 0; i < r; i++) {
            R = (((R * 31) + P.n(i)) * 31) + ((sk1) P.s(i)).hashCode();
        }
        return R;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.t.o();
    }

    @Override // defpackage.sk1
    public String r() {
        return this.t.h(super.r());
    }

    @Override // defpackage.sk1
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sk1 L = L(T());
        if (L == null) {
            L = K(R());
        }
        sb.append(" startDestination=");
        if (L != null) {
            sb.append("{");
            sb.append(L.toString());
            sb.append("}");
        } else if (T() != null) {
            sb.append(T());
        } else if (this.t.l() != null) {
            sb.append(this.t.l());
        } else {
            sb.append("0x" + Integer.toHexString(this.t.k()));
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    @Override // defpackage.sk1
    public sk1.b z(qk1 qk1Var) {
        v11.e(qk1Var, "navDeepLinkRequest");
        return this.t.p(super.z(qk1Var), qk1Var);
    }
}
