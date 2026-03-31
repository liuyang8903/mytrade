package androidx.lifecycle;

import defpackage.ho1;
import defpackage.mi2;
import defpackage.zx1;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class r extends ho1 {
    private mi2 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a implements zx1 {
        final q m;
        final zx1 n;
        int o = -1;

        a(q qVar, zx1 zx1Var) {
            this.m = qVar;
            this.n = zx1Var;
        }

        void a() {
            this.m.k(this);
        }

        void b() {
            this.m.o(this);
        }

        @Override // defpackage.zx1
        public void d(Object obj) {
            if (this.o != this.m.g()) {
                this.o = this.m.g();
                this.n.d(obj);
            }
        }
    }

    public r() {
        this.l = new mi2();
    }

    @Override // androidx.lifecycle.q
    protected void l() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.q
    protected void m() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).b();
        }
    }

    public void r(q qVar, zx1 zx1Var) {
        if (qVar == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(qVar, zx1Var);
        a aVar2 = (a) this.l.k(qVar, aVar);
        if (aVar2 != null && aVar2.n != zx1Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && h()) {
            aVar.a();
        }
    }

    public r(Object obj) {
        super(obj);
        this.l = new mi2();
    }
}
