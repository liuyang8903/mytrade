package defpackage;

import defpackage.kb2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ti {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ t21 s;
        final /* synthetic */ zr0 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ti$a$a, reason: collision with other inner class name */
        static final class C0181a extends z41 implements lr0 {
            final /* synthetic */ wf2 n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0181a(wf2 wf2Var) {
                super(1);
                this.n = wf2Var;
            }

            public final void a(Throwable th) {
                kb2.a.a(this.n, null, 1, null);
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((Throwable) obj);
                return qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t21 t21Var, zr0 zr0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = t21Var;
            this.t = zr0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wf2 wf2Var, n70 n70Var) {
            return ((a) s(wf2Var, n70Var)).x(qu2.a);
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
                wf2 wf2Var = (wf2) this.r;
                this.s.c0(new C0181a(wf2Var));
                zr0 zr0Var = this.t;
                this.q = 1;
                if (zr0Var.r(wf2Var, this) == c) {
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

    public static final vn0 a(t21 t21Var, zr0 zr0Var) {
        v11.e(t21Var, "controller");
        v11.e(zr0Var, "block");
        return vf2.a(new a(t21Var, zr0Var, null));
    }
}
