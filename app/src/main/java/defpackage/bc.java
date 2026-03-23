package defpackage;

import defpackage.s50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class bc implements i50 {
    private final l50 a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: bc$a$a, reason: collision with other inner class name */
        static final class C0065a extends z41 implements jr0 {
            final /* synthetic */ bc n;
            final /* synthetic */ b o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0065a(bc bcVar, b bVar) {
                super(0);
                this.n = bcVar;
                this.o = bVar;
            }

            public final void a() {
                this.n.a.f(this.o);
            }

            @Override // defpackage.jr0
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b implements j50 {
            final /* synthetic */ bc a;
            final /* synthetic */ px1 b;

            b(bc bcVar, px1 px1Var) {
                this.a = bcVar;
                this.b = px1Var;
            }

            @Override // defpackage.j50
            public void a(Object obj) {
                this.b.x().y(this.a.f(obj) ? new s50.b(this.a.e()) : s50.a.a);
            }
        }

        a(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(px1 px1Var, n70 n70Var) {
            return ((a) s(px1Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = bc.this.new a(n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                px1 px1Var = (px1) this.r;
                b bVar = new b(bc.this, px1Var);
                bc.this.a.c(bVar);
                C0065a c0065a = new C0065a(bc.this, bVar);
                this.q = 1;
                if (nx1.a(px1Var, c0065a, this) == c) {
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

    public bc(l50 l50Var) {
        v11.e(l50Var, "tracker");
        this.a = l50Var;
    }

    @Override // defpackage.i50
    public boolean a(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        return c(a43Var) && f(this.a.e());
    }

    @Override // defpackage.i50
    public vn0 b(q50 q50Var) {
        v11.e(q50Var, "constraints");
        return bo0.e(new a(null));
    }

    protected abstract int e();

    protected abstract boolean f(Object obj);
}
