package defpackage;

import android.content.Context;
import defpackage.z43;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class jb0 extends z43 {
    private y72 m;
    private y72 n;
    private y72 o;
    private y72 p;
    private y72 q;
    private y72 r;
    private y72 s;
    private y72 t;
    private y72 u;
    private y72 v;
    private y72 w;
    private y72 x;
    private y72 y;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements z43.a {
        private Context a;

        private b() {
        }

        @Override // z43.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.a = (Context) w42.b(context);
            return this;
        }

        @Override // z43.a
        public z43 build() {
            w42.a(this.a, Context.class);
            return new jb0(this.a);
        }
    }

    public static z43.a e() {
        return new b();
    }

    private void g(Context context) {
        this.m = xg0.a(sm0.a());
        do0 a2 = t51.a(context);
        this.n = a2;
        ka0 a3 = ka0.a(a2, b23.a(), c23.a());
        this.o = a3;
        this.p = xg0.a(il1.a(this.n, a3));
        this.q = lk2.a(this.n, hm0.a(), jm0.a());
        this.r = xg0.a(im0.a(this.n));
        this.s = xg0.a(ai2.a(b23.a(), c23.a(), km0.a(), this.q, this.r));
        zj2 b2 = zj2.b(b23.a());
        this.t = b2;
        bk2 a4 = bk2.a(this.n, this.s, b2, c23.a());
        this.u = a4;
        y72 y72Var = this.m;
        y72 y72Var2 = this.p;
        y72 y72Var3 = this.s;
        this.v = gd0.a(y72Var, y72Var2, a4, y72Var3, y72Var3);
        y72 y72Var4 = this.n;
        y72 y72Var5 = this.p;
        y72 y72Var6 = this.s;
        this.w = e93.a(y72Var4, y72Var5, y72Var6, this.u, this.m, y72Var6, b23.a(), c23.a(), this.s);
        y72 y72Var7 = this.m;
        y72 y72Var8 = this.s;
        this.x = zh3.a(y72Var7, y72Var8, this.u, y72Var8);
        this.y = xg0.a(a53.a(b23.a(), c23.a(), this.v, this.w, this.x));
    }

    @Override // defpackage.z43
    em0 b() {
        return (em0) this.s.get();
    }

    @Override // defpackage.z43
    y43 c() {
        return (y43) this.y.get();
    }

    private jb0(Context context) {
        g(context);
    }
}
