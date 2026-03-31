package defpackage;

import defpackage.ar1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jr1 {
    private final hr1 a;
    private final cs2 b;
    private int c;
    private String d;
    private String e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private int m = -1;
        private boolean n;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ar1 next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.n = true;
            cs2 i = jr1.this.i();
            int i2 = this.m + 1;
            this.m = i2;
            return (ar1) i.t(i2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m + 1 < jr1.this.i().s();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.n) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            cs2 i = jr1.this.i();
            ((ar1) i.t(this.m)).H(null);
            i.q(this.m);
            this.m--;
            this.n = false;
        }
    }

    public jr1(hr1 hr1Var) {
        k61.e(hr1Var, "graph");
        this.a = hr1Var;
        this.b = new cs2(0, 1, null);
    }

    public static /* synthetic */ ar1 g(jr1 jr1Var, int i, ar1 ar1Var, boolean z, ar1 ar1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            ar1Var2 = null;
        }
        return jr1Var.f(i, ar1Var, z, ar1Var2);
    }

    public final void a(hr1 hr1Var) {
        k61.e(hr1Var, "other");
        Iterator it = hr1Var.iterator();
        while (it.hasNext()) {
            ar1 ar1Var = (ar1) it.next();
            it.remove();
            b(ar1Var);
        }
    }

    public final void b(ar1 ar1Var) {
        k61.e(ar1Var, "node");
        int r = ar1Var.r();
        String x = ar1Var.x();
        if (r == 0 && x == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.a.x() != null && k61.a(x, this.a.x())) {
            throw new IllegalArgumentException(("Destination " + ar1Var + " cannot have the same route as graph " + this.a).toString());
        }
        if (r == this.a.r()) {
            throw new IllegalArgumentException(("Destination " + ar1Var + " cannot have the same id as graph " + this.a).toString());
        }
        ar1 ar1Var2 = (ar1) this.b.g(r);
        if (ar1Var2 == ar1Var) {
            return;
        }
        if (ar1Var.w() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (ar1Var2 != null) {
            ar1Var2.H(null);
        }
        ar1Var.H(this.a);
        this.b.p(ar1Var.r(), ar1Var);
    }

    public final ar1 c(int i) {
        return g(this, i, this.a, false, null, 8, null);
    }

    public final ar1 d(String str) {
        if (str == null || vu2.W(str)) {
            return null;
        }
        return e(str, true);
    }

    public final ar1 e(String str, boolean z) {
        Object obj;
        k61.e(str, "route");
        Iterator it = xm2.d(es2.b(this.b)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            ar1 ar1Var = (ar1) obj;
            if (vu2.y(ar1Var.x(), str, false, 2, null) || ar1Var.B(str) != null) {
                break;
            }
        }
        ar1 ar1Var2 = (ar1) obj;
        if (ar1Var2 != null) {
            return ar1Var2;
        }
        if (!z || this.a.w() == null) {
            return null;
        }
        hr1 w = this.a.w();
        k61.b(w);
        return w.N(str);
    }

    public final ar1 f(int i, ar1 ar1Var, boolean z, ar1 ar1Var2) {
        ar1 ar1Var3 = (ar1) this.b.g(i);
        if (ar1Var2 != null) {
            if (k61.a(ar1Var3, ar1Var2) && k61.a(ar1Var3.w(), ar1Var2.w())) {
                return ar1Var3;
            }
            ar1Var3 = null;
        } else if (ar1Var3 != null) {
            return ar1Var3;
        }
        if (z) {
            Iterator it = xm2.d(es2.b(this.b)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    ar1Var3 = null;
                    break;
                }
                ar1 ar1Var4 = (ar1) it.next();
                ar1 P = (!(ar1Var4 instanceof hr1) || k61.a(ar1Var4, ar1Var)) ? null : ((hr1) ar1Var4).P(i, this.a, true, ar1Var2);
                if (P != null) {
                    ar1Var3 = P;
                    break;
                }
            }
        }
        if (ar1Var3 != null) {
            return ar1Var3;
        }
        if (this.a.w() == null || k61.a(this.a.w(), ar1Var)) {
            return null;
        }
        hr1 w = this.a.w();
        k61.b(w);
        return w.P(i, this.a, z, ar1Var2);
    }

    public final String h(String str) {
        k61.e(str, "superName");
        return this.a.r() != 0 ? str : "the root navigation";
    }

    public final cs2 i() {
        return this.b;
    }

    public final String j() {
        if (this.d == null) {
            String str = this.e;
            if (str == null) {
                str = String.valueOf(this.c);
            }
            this.d = str;
        }
        String str2 = this.d;
        k61.b(str2);
        return str2;
    }

    public final int k() {
        return this.c;
    }

    public final String l() {
        return this.d;
    }

    public final int m() {
        return this.c;
    }

    public final String n() {
        return this.e;
    }

    public final Iterator o() {
        return new a();
    }

    public final ar1.b p(ar1.b bVar, yq1 yq1Var) {
        k61.e(yq1Var, "navDeepLinkRequest");
        return q(bVar, yq1Var, true, false, this.a);
    }

    public final ar1.b q(ar1.b bVar, yq1 yq1Var, boolean z, boolean z2, ar1 ar1Var) {
        ar1.b bVar2;
        k61.e(yq1Var, "navDeepLinkRequest");
        k61.e(ar1Var, "lastVisited");
        ar1.b bVar3 = null;
        if (z) {
            hr1<ar1> hr1Var = this.a;
            ArrayList arrayList = new ArrayList();
            for (ar1 ar1Var2 : hr1Var) {
                ar1.b z3 = !k61.a(ar1Var2, ar1Var) ? ar1Var2.z(yq1Var) : null;
                if (z3 != null) {
                    arrayList.add(z3);
                }
            }
            bVar2 = (ar1.b) j20.g0(arrayList);
        } else {
            bVar2 = null;
        }
        hr1 w = this.a.w();
        if (w != null && z2 && !k61.a(w, ar1Var)) {
            bVar3 = w.V(yq1Var, z, true, this.a);
        }
        return (ar1.b) j20.g0(j20.n(bVar, bVar2, bVar3));
    }

    public final void r(String str) {
        this.d = str;
    }

    public final void s(int i) {
        t(i);
    }

    public final void t(int i) {
        if (i != this.a.r()) {
            if (this.e != null) {
                u(null);
            }
            this.c = i;
            this.d = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i + " cannot use the same id as the graph " + this.a).toString());
    }

    public final void u(String str) {
        int hashCode;
        if (str == null) {
            hashCode = 0;
        } else {
            if (k61.a(str, this.a.x())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this.a).toString());
            }
            if (vu2.W(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            hashCode = ar1.r.c(str).hashCode();
        }
        this.c = hashCode;
        this.e = str;
    }
}
