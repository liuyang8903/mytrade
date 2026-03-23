package defpackage;

import defpackage.ft1;
import defpackage.lz2;
import defpackage.ps1;
import defpackage.v71;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ts1 {
    private final ws1 a;
    private final List b;
    private final List c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private final mj i;
    private final mj j;
    private final Map k;
    private hi1 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private final ws1 a;
        private final ki1 b;
        private final ts1 c;

        public a(ws1 ws1Var) {
            v11.e(ws1Var, "config");
            this.a = ws1Var;
            this.b = mi1.b(false, 1, null);
            this.c = new ts1(ws1Var, null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;

        c(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((c) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return ts1.this.new c(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            ts1.this.j.y(ig.b(ts1.this.h));
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends mk2 implements zr0 {
        int q;

        d(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((d) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return ts1.this.new d(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            ts1.this.i.y(ig.b(ts1.this.g));
            return qu2.a;
        }
    }

    public /* synthetic */ ts1(ws1 ws1Var, sa0 sa0Var) {
        this(ws1Var);
    }

    public final vn0 e() {
        return bo0.D(bo0.j(this.j), new c(null));
    }

    public final vn0 f() {
        return bo0.D(bo0.j(this.i), new d(null));
    }

    public final gt1 g(lz2.a aVar) {
        Integer num;
        List o0 = j10.o0(this.c);
        if (aVar != null) {
            int o = o();
            int i = -this.d;
            int j = j10.j(this.c) - this.d;
            int g = aVar.g();
            int i2 = i;
            while (i2 < g) {
                o += i2 > j ? this.a.a : ((ft1.b.a) this.c.get(this.d + i2)).f().size();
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
        return new gt1(o0, num, this.a, o());
    }

    public final void h(ps1.a aVar) {
        v11.e(aVar, "event");
        if (aVar.f() > this.c.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.c.size() + " but wanted to drop " + aVar.f()).toString());
        }
        this.k.remove(aVar.c());
        this.l.c(aVar.c(), v71.c.b.b());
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
            this.i.y(Integer.valueOf(i3));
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
        this.j.y(Integer.valueOf(i5));
    }

    public final ps1.a i(y71 y71Var, lz2 lz2Var) {
        int size;
        v11.e(y71Var, "loadType");
        v11.e(lz2Var, "hint");
        if (this.a.e == Integer.MAX_VALUE || this.c.size() <= 2 || q() <= this.a.e) {
            return null;
        }
        if (y71Var == y71.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + y71Var).toString());
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.c.size() && q() - i3 > this.a.e) {
            int[] iArr = b.a;
            if (iArr[y71Var.ordinal()] == 2) {
                size = ((ft1.b.a) this.c.get(i2)).f().size();
            } else {
                List list = this.c;
                size = ((ft1.b.a) list.get(j10.j(list) - i2)).f().size();
            }
            if (((iArr[y71Var.ordinal()] == 2 ? lz2Var.d() : lz2Var.c()) - i3) - size < this.a.b) {
                break;
            }
            i3 += size;
            i2++;
        }
        if (i2 == 0) {
            return null;
        }
        int[] iArr2 = b.a;
        int j = iArr2[y71Var.ordinal()] == 2 ? -this.d : (j10.j(this.c) - this.d) - (i2 - 1);
        int j2 = iArr2[y71Var.ordinal()] == 2 ? (i2 - 1) - this.d : j10.j(this.c) - this.d;
        if (this.a.c) {
            i = (y71Var == y71.PREPEND ? o() : n()) + i3;
        }
        return new ps1.a(y71Var, j, j2, i);
    }

    public final int j(y71 y71Var) {
        v11.e(y71Var, "loadType");
        int i = b.a[y71Var.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i == 2) {
            return this.g;
        }
        if (i == 3) {
            return this.h;
        }
        throw new bo1();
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

    public final hi1 p() {
        return this.l;
    }

    public final int q() {
        Iterator it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((ft1.b.a) it.next()).f().size();
        }
        return i;
    }

    public final boolean r(int i, y71 y71Var, ft1.b.a aVar) {
        v11.e(y71Var, "loadType");
        v11.e(aVar, "page");
        int i2 = b.a[y71Var.ordinal()];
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
                    s(aVar.h() == Integer.MIN_VALUE ? z22.a(n() - aVar.f().size(), 0) : aVar.h());
                    this.k.remove(y71.APPEND);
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
                t(aVar.i() == Integer.MIN_VALUE ? z22.a(o() - aVar.f().size(), 0) : aVar.i());
                this.k.remove(y71.PREPEND);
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
            s(aVar.h());
            t(aVar.i());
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

    public final ps1 u(ft1.b.a aVar, y71 y71Var) {
        v11.e(aVar, "<this>");
        v11.e(y71Var, "loadType");
        int[] iArr = b.a;
        int i = iArr[y71Var.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                i2 = 0 - this.d;
            } else {
                if (i != 3) {
                    throw new bo1();
                }
                i2 = (this.c.size() - this.d) - 1;
            }
        }
        List d2 = j10.d(new nr2(i2, aVar.f()));
        int i3 = iArr[y71Var.ordinal()];
        if (i3 == 1) {
            return ps1.b.g.c(d2, o(), n(), this.l.d(), null);
        }
        if (i3 == 2) {
            return ps1.b.g.b(d2, o(), this.l.d(), null);
        }
        if (i3 == 3) {
            return ps1.b.g.a(d2, n(), this.l.d(), null);
        }
        throw new bo1();
    }

    private ts1(ws1 ws1Var) {
        this.a = ws1Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = arrayList;
        this.i = xj.b(-1, null, null, 6, null);
        this.j = xj.b(-1, null, null, 6, null);
        this.k = new LinkedHashMap();
        hi1 hi1Var = new hi1();
        hi1Var.c(y71.REFRESH, v71.b.b);
        this.l = hi1Var;
    }
}
