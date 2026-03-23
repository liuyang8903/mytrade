package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class gu2 implements wn0 {
    private final z70 m;
    private final Object n;
    private final zr0 o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        /* synthetic */ Object r;
        final /* synthetic */ wn0 s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(wn0 wn0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = wn0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(Object obj, n70 n70Var) {
            return ((a) s(obj, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                Object obj2 = this.r;
                wn0 wn0Var = this.s;
                this.q = 1;
                if (wn0Var.a(obj2, this) == c) {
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

    public gu2(wn0 wn0Var, z70 z70Var) {
        this.m = z70Var;
        this.n = ap2.b(z70Var);
        this.o = new a(wn0Var, null);
    }

    @Override // defpackage.wn0
    public Object a(Object obj, n70 n70Var) {
        Object b = sj.b(this.m, obj, this.n, this.o, n70Var);
        return b == w11.c() ? b : qu2.a;
    }
}
