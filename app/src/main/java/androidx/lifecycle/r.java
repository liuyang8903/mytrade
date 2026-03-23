package androidx.lifecycle;

import defpackage.gi1;
import defpackage.w72;
import defpackage.yp1;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class r extends gi1 {
    private w72 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a implements yp1 {
        final q m;
        final yp1 n;
        int o = -1;

        a(q qVar, yp1 yp1Var) {
            this.m = qVar;
            this.n = yp1Var;
        }

        void a() {
            this.m.k(this);
        }

        void b() {
            this.m.o(this);
        }

        @Override // defpackage.yp1
        public void d(Object obj) {
            if (this.o != this.m.g()) {
                this.o = this.m.g();
                this.n.d(obj);
            }
        }
    }

    public r() {
        this.l = new w72();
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

    public void r(q qVar, yp1 yp1Var) {
        if (qVar == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(qVar, yp1Var);
        a aVar2 = (a) this.l.l(qVar, aVar);
        if (aVar2 != null && aVar2.n != yp1Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && h()) {
            aVar.a();
        }
    }

    public r(Object obj) {
        super(obj);
        this.l = new w72();
    }
}
