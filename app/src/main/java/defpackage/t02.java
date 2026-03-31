package defpackage;

import defpackage.f12;
import defpackage.gd3;
import defpackage.p02;
import defpackage.yc1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t02 {
    private final w02 a;
    private final List b;
    private final List c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private final ek i;
    private final ek j;
    private final Map k;
    private io1 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private final w02 a;
        private final no1 b;
        private final t02 c;

        public a(w02 w02Var) {
            k61.e(w02Var, "config");
            this.a = w02Var;
            this.b = to1.b(false, 1, null);
            this.c = new t02(w02Var, null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return t02.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            t02.this.j.r(qg.b(t02.this.h));
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((c) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;

        d(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return t02.this.new d(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            t02.this.i.r(qg.b(t02.this.g));
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((d) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public /* synthetic */ t02(w02 w02Var, qc0 qc0Var) {
        this(w02Var);
    }

    public final nr0 e() {
        return tr0.F(tr0.j(this.j), new c(null));
    }

    public final nr0 f() {
        return tr0.F(tr0.j(this.i), new d(null));
    }

    public final g12 g(gd3.a aVar) {
        Integer num;
        List v0 = j20.v0(this.c);
        if (aVar != null) {
            int o = o();
            int i = -this.d;
            int l = j20.l(this.c) - this.d;
            int g = aVar.g();
            int i2 = i;
            while (i2 < g) {
                o += i2 > l ? this.a.a : ((f12.b.a) this.c.get(this.d + i2)).a().size();
                i2++;
            }
            int f = o + aVar.f();
            if (aVar.g() < i) {
                f -= this.a.a;
            }
            num = Integer.valueOf(f);
        } else {
            num = null;
        }
        return new g12(v0, num, this.a, o());
    }

    public final void h(p02.a aVar) {
        k61.e(aVar, "event");
        if (aVar.f() > this.c.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.c.size() + " but wanted to drop " + aVar.f()).toString());
        }
        this.k.remove(aVar.c());
        this.l.c(aVar.c(), yc1.c.b.b());
        int i = b.a[aVar.c().ordinal()];
        if (i == 2) {
            int f = aVar.f();
            for (int i2 = 0; i2 < f; i2++) {
                this.b.remove(0);
            }
            this.d -= aVar.f();
            t(aVar.g());
            int i3 = this.g + 1;
            this.g = i3;
            this.i.r(Integer.valueOf(i3));
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("cannot drop " + aVar.c());
        }
        int f2 = aVar.f();
        for (int i4 = 0; i4 < f2; i4++) {
            this.b.remove(this.c.size() - 1);
        }
        s(aVar.g());
        int i5 = this.h + 1;
        this.h = i5;
        this.j.r(Integer.valueOf(i5));
    }

    public final p02.a i(bd1 bd1Var, gd3 gd3Var) {
        int size;
        k61.e(bd1Var, "loadType");
        k61.e(gd3Var, "hint");
        if (this.a.e == Integer.MAX_VALUE || this.c.size() <= 2 || q() <= this.a.e) {
            return null;
        }
        if (bd1Var == bd1.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + bd1Var).toString());
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.c.size() && q() - i3 > this.a.e) {
            int[] iArr = b.a;
            if (iArr[bd1Var.ordinal()] == 2) {
                size = ((f12.b.a) this.c.get(i2)).a().size();
            } else {
                List list = this.c;
                size = ((f12.b.a) list.get(j20.l(list) - i2)).a().size();
            }
            if (((iArr[bd1Var.ordinal()] == 2 ? gd3Var.d() : gd3Var.c()) - i3) - size < this.a.b) {
                break;
            }
            i3 += size;
            i2++;
        }
        if (i2 == 0) {
            return null;
        }
        int[] iArr2 = b.a;
        int l = iArr2[bd1Var.ordinal()] == 2 ? -this.d : (j20.l(this.c) - this.d) - (i2 - 1);
        int l2 = iArr2[bd1Var.ordinal()] == 2 ? (i2 - 1) - this.d : j20.l(this.c) - this.d;
        if (this.a.c) {
            i = (bd1Var == bd1.PREPEND ? o() : n()) + i3;
        }
        return new p02.a(bd1Var, l, l2, i);
    }

    public final int j(bd1 bd1Var) {
        k61.e(bd1Var, "loadType");
        int i = b.a[bd1Var.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i == 2) {
            return this.g;
        }
        if (i == 3) {
            return this.h;
        }
        throw new yv1();
    }

    public final Map k() {
        return this.k;
    }

    public final int l() {
        return this.d;
    }

    public final List m() {
        return this.c;
    }

    public final int n() {
        if (this.a.c) {
            return this.f;
        }
        return 0;
    }

    public final int o() {
        if (this.a.c) {
            return this.e;
        }
        return 0;
    }

    public final io1 p() {
        return this.l;
    }

    public final int q() {
        Iterator it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((f12.b.a) it.next()).a().size();
        }
        return i;
    }

    public final boolean r(int i, bd1 bd1Var, f12.b.a aVar) {
        k61.e(bd1Var, "loadType");
        k61.e(aVar, "page");
        int i2 = b.a[bd1Var.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (this.c.isEmpty()) {
                        throw new IllegalStateException("should've received an init before append");
                    }
                    if (i != this.h) {
                        return false;
                    }
                    this.b.add(aVar);
                    s(aVar.f() == Integer.MIN_VALUE ? jc2.a(n() - aVar.a().size(), 0) : aVar.f());
                    this.k.remove(bd1.APPEND);
                }
            } else {
                if (this.c.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (i != this.g) {
                    return false;
                }
                this.b.add(0, aVar);
                this.d++;
                t(aVar.h() == Integer.MIN_VALUE ? jc2.a(o() - aVar.a().size(), 0) : aVar.h());
                this.k.remove(bd1.PREPEND);
            }
        } else {
            if (!this.c.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (i != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this.b.add(aVar);
            this.d = 0;
            s(aVar.f());
            t(aVar.h());
        }
        return true;
    }

    public final void s(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this.f = i;
    }

    public final void t(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this.e = i;
    }

    public final p02 u(f12.b.a aVar, bd1 bd1Var) {
        k61.e(aVar, "<this>");
        k61.e(bd1Var, "loadType");
        int[] iArr = b.a;
        int i = iArr[bd1Var.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                i2 = 0 - this.d;
            } else {
                if (i != 3) {
                    throw new yv1();
                }
                i2 = (this.c.size() - this.d) - 1;
            }
        }
        List d2 = j20.d(new e43(i2, aVar.a()));
        int i3 = iArr[bd1Var.ordinal()];
        if (i3 == 1) {
            return p02.b.g.c(d2, o(), n(), this.l.d(), null);
        }
        if (i3 == 2) {
            return p02.b.g.b(d2, o(), this.l.d(), null);
        }
        if (i3 == 3) {
            return p02.b.g.a(d2, n(), this.l.d(), null);
        }
        throw new yv1();
    }

    private t02(w02 w02Var) {
        this.a = w02Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = arrayList;
        this.i = pk.b(-1, null, null, 6, null);
        this.j = pk.b(-1, null, null, 6, null);
        this.k = new LinkedHashMap();
        io1 io1Var = new io1();
        io1Var.c(bd1.REFRESH, yc1.b.b);
        this.l = io1Var;
    }
}
