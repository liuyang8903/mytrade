package defpackage;

import defpackage.sk1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bl1 {
    private final zk1 a;
    private final ug2 b;
    private int c;
    private String d;
    private String e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private int m = -1;
        private boolean n;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public sk1 next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.n = true;
            ug2 i = bl1.this.i();
            int i2 = this.m + 1;
            this.m = i2;
            return (sk1) i.s(i2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m + 1 < bl1.this.i().r();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.n) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            ug2 i = bl1.this.i();
            ((sk1) i.s(this.m)).F(null);
            i.p(this.m);
            this.m--;
            this.n = false;
        }
    }

    public bl1(zk1 zk1Var) {
        v11.e(zk1Var, "graph");
        this.a = zk1Var;
        this.b = new ug2(0, 1, null);
    }

    public static /* synthetic */ sk1 g(bl1 bl1Var, int i, sk1 sk1Var, boolean z, sk1 sk1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            sk1Var2 = null;
        }
        return bl1Var.f(i, sk1Var, z, sk1Var2);
    }

    public final void a(zk1 zk1Var) {
        v11.e(zk1Var, "other");
        Iterator it = zk1Var.iterator();
        while (it.hasNext()) {
            sk1 sk1Var = (sk1) it.next();
            it.remove();
            b(sk1Var);
        }
    }

    public final void b(sk1 sk1Var) {
        v11.e(sk1Var, "node");
        int s = sk1Var.s();
        String w = sk1Var.w();
        if (s == 0 && w == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.a.w() != null && v11.a(w, this.a.w())) {
            throw new IllegalArgumentException(("Destination " + sk1Var + " cannot have the same route as graph " + this.a).toString());
        }
        if (s == this.a.s()) {
            throw new IllegalArgumentException(("Destination " + sk1Var + " cannot have the same id as graph " + this.a).toString());
        }
        sk1 sk1Var2 = (sk1) this.b.g(s);
        if (sk1Var2 == sk1Var) {
            return;
        }
        if (sk1Var.v() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (sk1Var2 != null) {
            sk1Var2.F(null);
        }
        sk1Var.F(this.a);
        this.b.o(sk1Var.s(), sk1Var);
    }

    public final sk1 c(int i) {
        return g(this, i, this.a, false, null, 8, null);
    }

    public final sk1 d(String str) {
        if (str == null || yi2.O(str)) {
            return null;
        }
        return e(str, true);
    }

    public final sk1 e(String str, boolean z) {
        Object obj;
        v11.e(str, "route");
        Iterator it = wb2.b(wg2.b(this.b)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            sk1 sk1Var = (sk1) obj;
            if (yi2.s(sk1Var.w(), str, false, 2, null) || sk1Var.A(str) != null) {
                break;
            }
        }
        sk1 sk1Var2 = (sk1) obj;
        if (sk1Var2 != null) {
            return sk1Var2;
        }
        if (!z || this.a.v() == null) {
            return null;
        }
        zk1 v = this.a.v();
        v11.b(v);
        return v.L(str);
    }

    public final sk1 f(int i, sk1 sk1Var, boolean z, sk1 sk1Var2) {
        sk1 sk1Var3 = (sk1) this.b.g(i);
        if (sk1Var2 != null) {
            if (v11.a(sk1Var3, sk1Var2) && v11.a(sk1Var3.v(), sk1Var2.v())) {
                return sk1Var3;
            }
            sk1Var3 = null;
        } else if (sk1Var3 != null) {
            return sk1Var3;
        }
        if (z) {
            Iterator it = wb2.b(wg2.b(this.b)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    sk1Var3 = null;
                    break;
                }
                sk1 sk1Var4 = (sk1) it.next();
                sk1 O = (!(sk1Var4 instanceof zk1) || v11.a(sk1Var4, sk1Var)) ? null : ((zk1) sk1Var4).O(i, this.a, true, sk1Var2);
                if (O != null) {
                    sk1Var3 = O;
                    break;
                }
            }
        }
        if (sk1Var3 != null) {
            return sk1Var3;
        }
        if (this.a.v() == null || v11.a(this.a.v(), sk1Var)) {
            return null;
        }
        zk1 v = this.a.v();
        v11.b(v);
        return v.O(i, this.a, z, sk1Var2);
    }

    public final String h(String str) {
        v11.e(str, "superName");
        return this.a.s() != 0 ? str : "the root navigation";
    }

    public final ug2 i() {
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
        v11.b(str2);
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

    public final sk1.b p(sk1.b bVar, qk1 qk1Var) {
        v11.e(qk1Var, "navDeepLinkRequest");
        return q(bVar, qk1Var, true, false, this.a);
    }

    public final sk1.b q(sk1.b bVar, qk1 qk1Var, boolean z, boolean z2, sk1 sk1Var) {
        sk1.b bVar2;
        v11.e(qk1Var, "navDeepLinkRequest");
        v11.e(sk1Var, "lastVisited");
        sk1.b bVar3 = null;
        if (z) {
            zk1<sk1> zk1Var = this.a;
            ArrayList arrayList = new ArrayList();
            for (sk1 sk1Var2 : zk1Var) {
                sk1.b z3 = !v11.a(sk1Var2, sk1Var) ? sk1Var2.z(qk1Var) : null;
                if (z3 != null) {
                    arrayList.add(z3);
                }
            }
            bVar2 = (sk1.b) j10.a0(arrayList);
        } else {
            bVar2 = null;
        }
        zk1 v = this.a.v();
        if (v != null && z2 && !v11.a(v, sk1Var)) {
            bVar3 = v.U(qk1Var, z, true, this.a);
        }
        return (sk1.b) j10.a0(j10.l(bVar, bVar2, bVar3));
    }

    public final void r(String str) {
        this.d = str;
    }

    public final void s(int i) {
        t(i);
    }

    public final void t(int i) {
        if (i != this.a.s()) {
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
            if (v11.a(str, this.a.w())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this.a).toString());
            }
            if (yi2.O(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            hashCode = sk1.r.c(str).hashCode();
        }
        this.c = hashCode;
        this.e = str;
    }
}
