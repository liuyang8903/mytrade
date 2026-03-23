package defpackage;

import android.content.Context;
import defpackage.js2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class u90 extends js2 {
    private ny1 m;
    private ny1 n;
    private ny1 o;
    private ny1 p;
    private ny1 q;
    private ny1 r;
    private ny1 s;
    private ny1 t;
    private ny1 u;
    private ny1 v;
    private ny1 w;
    private ny1 x;
    private ny1 y;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements js2.a {
        private Context a;

        private b() {
        }

        @Override // js2.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.a = (Context) jw1.b(context);
            return this;
        }

        @Override // js2.a
        public js2 build() {
            jw1.a(this.a, Context.class);
            return new u90(this.a);
        }
    }

    public static js2.a c() {
        return new b();
    }

    private void d(Context context) {
        this.m = se0.a(ek0.a());
        jl0 a2 = i11.a(context);
        this.n = a2;
        y80 a3 = y80.a(a2, rp2.a(), sp2.a());
        this.o = a3;
        this.p = se0.a(kf1.a(this.n, a3));
        this.q = r92.a(this.n, uj0.a(), wj0.a());
        this.r = se0.a(vj0.a(this.n));
        this.s = se0.a(r72.a(rp2.a(), sp2.a(), xj0.a(), this.q, this.r));
        i92 b2 = i92.b(rp2.a());
        this.t = b2;
        k92 a4 = k92.a(this.n, this.s, b2, sp2.a());
        this.u = a4;
        ny1 ny1Var = this.m;
        ny1 ny1Var2 = this.p;
        ny1 ny1Var3 = this.s;
        this.v = ib0.a(ny1Var, ny1Var2, a4, ny1Var3, ny1Var3);
        ny1 ny1Var4 = this.n;
        ny1 ny1Var5 = this.p;
        ny1 ny1Var6 = this.s;
        this.w = ov2.a(ny1Var4, ny1Var5, ny1Var6, this.u, this.m, ny1Var6, rp2.a(), sp2.a(), this.s);
        ny1 ny1Var7 = this.m;
        ny1 ny1Var8 = this.s;
        this.x = d33.a(ny1Var7, ny1Var8, this.u, ny1Var8);
        this.y = se0.a(ks2.a(rp2.a(), sp2.a(), this.v, this.w, this.x));
    }

    @Override // defpackage.js2
    rj0 a() {
        return (rj0) this.s.get();
    }

    @Override // defpackage.js2
    is2 b() {
        return (is2) this.y.get();
    }

    private u90(Context context) {
        d(context);
    }
}
