package defpackage;

import defpackage.hw2;
import defpackage.sf2;
import defpackage.vc;
import defpackage.wf2;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class of2 extends vc {
    private final zb0 d;
    private final wf2 e;
    private final List f;
    private final c60 g;
    private fw2 h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a extends wf2 {
        public a() {
            super(-1, "", "");
        }

        @Override // defpackage.wf2
        public void a(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public void b(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public void f(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public void g(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public void h(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public void i(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // defpackage.wf2
        public wf2.a j(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class b extends hw2.a {
        public b(int i) {
            super(i);
        }

        @Override // hw2.a
        public void d(fw2 fw2Var) {
            k61.e(fw2Var, "db");
            of2.this.x(new cw2(fw2Var));
        }

        @Override // hw2.a
        public void e(fw2 fw2Var, int i, int i2) {
            k61.e(fw2Var, "db");
            g(fw2Var, i, i2);
        }

        @Override // hw2.a
        public void f(fw2 fw2Var) {
            k61.e(fw2Var, "db");
            of2.this.z(new cw2(fw2Var));
            of2.this.h = fw2Var;
        }

        @Override // hw2.a
        public void g(fw2 fw2Var, int i, int i2) {
            k61.e(fw2Var, "db");
            of2.this.y(new cw2(fw2Var), i, i2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends sf2.b {
        final /* synthetic */ nv0 a;

        c(nv0 nv0Var) {
            this.a = nv0Var;
        }

        @Override // sf2.b
        public void f(fw2 fw2Var) {
            k61.e(fw2Var, "db");
            this.a.invoke(fw2Var);
        }
    }

    public of2(zb0 zb0Var, wf2 wf2Var) {
        k61.e(zb0Var, "config");
        k61.e(wf2Var, "openDelegate");
        this.d = zb0Var;
        this.e = wf2Var;
        List list = zb0Var.e;
        this.f = list == null ? j20.j() : list;
        xg2 xg2Var = zb0Var.t;
        if (xg2Var != null) {
            this.g = zb0Var.b == null ? i60.b(new vc.b(this, xg2Var), ":memory:") : i60.a(new vc.b(this, xg2Var), zb0Var.b, p(zb0Var.g), q(zb0Var.g));
        } else {
            if (zb0Var.c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.g = new dw2(new gw2(zb0Var.c.a(hw2.b.f.a(zb0Var.a).d(zb0Var.b).c(new b(wf2Var.e())).b())));
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 D(of2 of2Var, fw2 fw2Var) {
        k61.e(fw2Var, "db");
        of2Var.h = fw2Var;
        return b83.a;
    }

    private final void H() {
        boolean z = o().g == sf2.d.o;
        hw2 G = G();
        if (G != null) {
            G.setWriteAheadLoggingEnabled(z);
        }
    }

    private final zb0 I(zb0 zb0Var, nv0 nv0Var) {
        List list = zb0Var.e;
        if (list == null) {
            list = j20.j();
        }
        return zb0.b(zb0Var, null, null, null, null, j20.j0(list, new c(nv0Var)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // defpackage.vc
    public String A(String str) {
        k61.e(str, "fileName");
        if (k61.a(str, ":memory:")) {
            return str;
        }
        String absolutePath = o().a.getDatabasePath(str).getAbsolutePath();
        k61.b(absolutePath);
        return absolutePath;
    }

    public final void F() {
        this.g.close();
    }

    public final hw2 G() {
        gw2 c2;
        c60 c60Var = this.g;
        dw2 dw2Var = c60Var instanceof dw2 ? (dw2) c60Var : null;
        if (dw2Var == null || (c2 = dw2Var.c()) == null) {
            return null;
        }
        return c2.b();
    }

    public final boolean J() {
        fw2 fw2Var = this.h;
        if (fw2Var != null) {
            return fw2Var.isOpen();
        }
        return false;
    }

    public Object K(boolean z, bw0 bw0Var, s80 s80Var) {
        return this.g.N(z, bw0Var, s80Var);
    }

    @Override // defpackage.vc
    protected List n() {
        return this.f;
    }

    @Override // defpackage.vc
    protected zb0 o() {
        return this.d;
    }

    @Override // defpackage.vc
    protected wf2 r() {
        return this.e;
    }

    public of2(zb0 zb0Var, nv0 nv0Var) {
        k61.e(zb0Var, "config");
        k61.e(nv0Var, "supportOpenHelperFactory");
        this.d = zb0Var;
        this.e = new a();
        List list = zb0Var.e;
        this.f = list == null ? j20.j() : list;
        this.g = new dw2(new gw2((hw2) nv0Var.invoke(I(zb0Var, new nv0() { // from class: nf2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 D;
                D = of2.D(of2.this, (fw2) obj);
                return D;
            }
        }))));
        H();
    }
}
