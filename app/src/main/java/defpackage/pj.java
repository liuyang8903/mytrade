package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class pj implements ns0 {
    public final z70 m;
    public final int n;
    public final jh o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ wn0 s;
        final /* synthetic */ pj t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(wn0 wn0Var, pj pjVar, n70 n70Var) {
            super(2, n70Var);
            this.s = wn0Var;
            this.t = pjVar;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, this.t, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                l80 l80Var = (l80) this.r;
                wn0 wn0Var = this.s;
                k32 o = this.t.o(l80Var);
                this.q = 1;
                if (bo0.n(wn0Var, o, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        /* synthetic */ Object r;

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(px1 px1Var, n70 n70Var) {
            return ((b) s(px1Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = pj.this.new b(n70Var);
            bVar.r = obj;
            return bVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                px1 px1Var = (px1) this.r;
                pj pjVar = pj.this;
                this.q = 1;
                if (pjVar.g(px1Var, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public pj(z70 z70Var, int i, jh jhVar) {
        this.m = z70Var;
        this.n = i;
        this.o = jhVar;
    }

    static /* synthetic */ Object f(pj pjVar, wn0 wn0Var, n70 n70Var) {
        Object b2 = m80.b(new a(wn0Var, pjVar, null), n70Var);
        return b2 == w11.c() ? b2 : qu2.a;
    }

    @Override // defpackage.vn0
    public Object b(wn0 wn0Var, n70 n70Var) {
        return f(this, wn0Var, n70Var);
    }

    @Override // defpackage.ns0
    public vn0 c(z70 z70Var, int i, jh jhVar) {
        z70 N = z70Var.N(this.m);
        if (jhVar == jh.SUSPEND) {
            int i2 = this.n;
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            jhVar = this.o;
        }
        return (v11.a(N, this.m) && i == this.n && jhVar == this.o) ? this : h(N, i, jhVar);
    }

    protected String e() {
        return null;
    }

    protected abstract Object g(px1 px1Var, n70 n70Var);

    protected abstract pj h(z70 z70Var, int i, jh jhVar);

    public vn0 i() {
        return null;
    }

    public final zr0 k() {
        return new b(null);
    }

    public final int m() {
        int i = this.n;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public k32 o(l80 l80Var) {
        return nx1.d(l80Var, this.m, m(), this.o, p80.ATOMIC, null, k(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String e = e();
        if (e != null) {
            arrayList.add(e);
        }
        if (this.m != sh0.m) {
            arrayList.add("context=" + this.m);
        }
        if (this.n != -3) {
            arrayList.add("capacity=" + this.n);
        }
        if (this.o != jh.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.o);
        }
        return ma0.a(this) + '[' + j10.X(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
