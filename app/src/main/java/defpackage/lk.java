package defpackage;

import defpackage.v80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lk extends hk {
    protected final nr0 p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = lk.this.new a(s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                or0 or0Var = (or0) this.o;
                lk lkVar = lk.this;
                this.n = 1;
                if (lkVar.s(or0Var, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((a) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public lk(nr0 nr0Var, f90 f90Var, int i, th thVar) {
        super(f90Var, i, thVar);
        this.p = nr0Var;
    }

    static /* synthetic */ Object p(lk lkVar, or0 or0Var, s80 s80Var) {
        if (lkVar.n == -3) {
            f90 context = s80Var.getContext();
            f90 j = j90.j(context, lkVar.m);
            if (k61.a(j, context)) {
                Object s = lkVar.s(or0Var, s80Var);
                return s == l61.e() ? s : b83.a;
            }
            v80.b bVar = v80.b;
            if (k61.a(j.c(bVar), context.c(bVar))) {
                Object r = lkVar.r(or0Var, j, s80Var);
                return r == l61.e() ? r : b83.a;
            }
        }
        Object b = super.b(or0Var, s80Var);
        return b == l61.e() ? b : b83.a;
    }

    static /* synthetic */ Object q(lk lkVar, t62 t62Var, s80 s80Var) {
        Object s = lkVar.s(new sm2(t62Var), s80Var);
        return s == l61.e() ? s : b83.a;
    }

    private final Object r(or0 or0Var, f90 f90Var, s80 s80Var) {
        or0 d;
        d = kk.d(or0Var, s80Var.getContext());
        return kk.c(f90Var, d, null, new a(null), s80Var, 4, null);
    }

    @Override // defpackage.hk, defpackage.nr0
    public Object b(or0 or0Var, s80 s80Var) {
        return p(this, or0Var, s80Var);
    }

    @Override // defpackage.hk
    protected Object i(t62 t62Var, s80 s80Var) {
        return q(this, t62Var, s80Var);
    }

    protected abstract Object s(or0 or0Var, s80 s80Var);

    @Override // defpackage.hk
    public String toString() {
        return this.p + " -> " + super.toString();
    }
}
