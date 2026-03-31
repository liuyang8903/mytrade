package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.ar1;
import defpackage.hr1;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hr1 extends ar1 implements Iterable, b91 {
    public static final a u = new a(null);
    private final jr1 t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ar1 c(ar1 ar1Var) {
            k61.e(ar1Var, "it");
            if (!(ar1Var instanceof hr1)) {
                return null;
            }
            hr1 hr1Var = (hr1) ar1Var;
            return hr1Var.M(hr1Var.S());
        }

        public final um2 b(hr1 hr1Var) {
            k61.e(hr1Var, "<this>");
            return xm2.f(hr1Var, new nv0() { // from class: gr1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    ar1 c;
                    c = hr1.a.c((ar1) obj);
                    return c;
                }
            });
        }

        public final ar1 d(hr1 hr1Var) {
            k61.e(hr1Var, "<this>");
            return (ar1) xm2.s(b(hr1Var));
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(rs1 rs1Var) {
        super(rs1Var);
        k61.e(rs1Var, "navGraphNavigator");
        this.t = new jr1(this);
    }

    private final void X(int i) {
        this.t.t(i);
    }

    @Override // defpackage.ar1
    public void C(Context context, AttributeSet attributeSet) {
        k61.e(context, "context");
        k61.e(attributeSet, "attrs");
        super.C(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, ec2.v);
        k61.d(obtainAttributes, "obtainAttributes(...)");
        X(obtainAttributes.getResourceId(ec2.w, 0));
        this.t.r(ar1.r.d(new jp1(context), this.t.k()));
        b83 b83Var = b83.a;
        obtainAttributes.recycle();
    }

    public final void K(hr1 hr1Var) {
        k61.e(hr1Var, "other");
        this.t.a(hr1Var);
    }

    public final void L(ar1 ar1Var) {
        k61.e(ar1Var, "node");
        this.t.b(ar1Var);
    }

    public final ar1 M(int i) {
        return this.t.c(i);
    }

    public final ar1 N(String str) {
        return this.t.d(str);
    }

    public final ar1 O(String str, boolean z) {
        k61.e(str, "route");
        return this.t.e(str, z);
    }

    public final ar1 P(int i, ar1 ar1Var, boolean z, ar1 ar1Var2) {
        return this.t.f(i, ar1Var, z, ar1Var2);
    }

    public final cs2 Q() {
        return this.t.i();
    }

    public final String R() {
        return this.t.j();
    }

    public final int S() {
        return this.t.m();
    }

    public final String T() {
        return this.t.n();
    }

    public final ar1.b V(yq1 yq1Var, boolean z, boolean z2, ar1 ar1Var) {
        k61.e(yq1Var, "navDeepLinkRequest");
        k61.e(ar1Var, "lastVisited");
        return this.t.q(super.z(yq1Var), yq1Var, z, z2, ar1Var);
    }

    public final void W(int i) {
        this.t.s(i);
    }

    @Override // defpackage.ar1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof hr1) && super.equals(obj)) {
            hr1 hr1Var = (hr1) obj;
            if (Q().s() == hr1Var.Q().s() && S() == hr1Var.S()) {
                for (ar1 ar1Var : xm2.d(es2.b(Q()))) {
                    if (!k61.a(ar1Var, hr1Var.Q().g(ar1Var.r()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ar1
    public int hashCode() {
        int S = S();
        cs2 Q = Q();
        int s = Q.s();
        for (int i = 0; i < s; i++) {
            S = (((S * 31) + Q.o(i)) * 31) + ((ar1) Q.t(i)).hashCode();
        }
        return S;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.t.o();
    }

    @Override // defpackage.ar1
    public String p() {
        return this.t.h(super.p());
    }

    @Override // defpackage.ar1
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        ar1 N = N(T());
        if (N == null) {
            N = M(S());
        }
        sb.append(" startDestination=");
        if (N != null) {
            sb.append("{");
            sb.append(N.toString());
            sb.append("}");
        } else if (T() != null) {
            sb.append(T());
        } else if (this.t.l() != null) {
            sb.append(this.t.l());
        } else {
            sb.append("0x" + Integer.toHexString(this.t.k()));
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    @Override // defpackage.ar1
    public ar1.b z(yq1 yq1Var) {
        k61.e(yq1Var, "navDeepLinkRequest");
        return this.t.p(super.z(yq1Var), yq1Var);
    }
}
