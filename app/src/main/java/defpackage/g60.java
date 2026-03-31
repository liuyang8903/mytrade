package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g60 extends nw2 implements bw0 {
    Object n;
    int o;
    final /* synthetic */ hd2 p;
    final /* synthetic */ k32 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g60(hd2 hd2Var, k32 k32Var, s80 s80Var) {
        super(2, s80Var);
        this.p = hd2Var;
        this.q = k32Var;
    }

    @Override // defpackage.hc
    public final s80 create(Object obj, s80 s80Var) {
        return new g60(this.p, this.q, s80Var);
    }

    @Override // defpackage.hc
    public final Object invokeSuspend(Object obj) {
        hd2 hd2Var;
        Object e = l61.e();
        int i = this.o;
        if (i == 0) {
            bf2.b(obj);
            hd2 hd2Var2 = this.p;
            k32 k32Var = this.q;
            this.n = hd2Var2;
            this.o = 1;
            Object a = k32Var.a(this);
            if (a == e) {
                return e;
            }
            hd2Var = hd2Var2;
            obj = a;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hd2Var = (hd2) this.n;
            bf2.b(obj);
        }
        hd2Var.m = obj;
        return b83.a;
    }

    @Override // defpackage.bw0
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final Object invoke(w90 w90Var, s80 s80Var) {
        return ((g60) create(w90Var, s80Var)).invokeSuspend(b83.a);
    }
}
