package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qk extends hk {
    private final Iterable p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ nr0 o;
        final /* synthetic */ sm2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nr0 nr0Var, sm2 sm2Var, s80 s80Var) {
            super(2, s80Var);
            this.o = nr0Var;
            this.p = sm2Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 nr0Var = this.o;
                sm2 sm2Var = this.p;
                this.n = 1;
                if (nr0Var.b(sm2Var, this) == e) {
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
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public /* synthetic */ qk(Iterable iterable, f90 f90Var, int i, th thVar, int i2, qc0 qc0Var) {
        this(iterable, (i2 & 2) != 0 ? fk0.m : f90Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? th.m : thVar);
    }

    @Override // defpackage.hk
    protected Object i(t62 t62Var, s80 s80Var) {
        sm2 sm2Var = new sm2(t62Var);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ci.b(t62Var, null, null, new a((nr0) it.next(), sm2Var, null), 3, null);
        }
        return b83.a;
    }

    @Override // defpackage.hk
    protected hk k(f90 f90Var, int i, th thVar) {
        return new qk(this.p, f90Var, i, thVar);
    }

    @Override // defpackage.hk
    public ad2 o(w90 w90Var) {
        return r62.c(w90Var, this.m, this.n, m());
    }

    public qk(Iterable iterable, f90 f90Var, int i, th thVar) {
        super(f90Var, i, thVar);
        this.p = iterable;
    }
}
