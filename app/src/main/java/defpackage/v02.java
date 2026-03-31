package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v02 {
    private final nr0 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements nv0 {
        int n;
        final /* synthetic */ lv0 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lv0 lv0Var, s80 s80Var) {
            super(1, s80Var);
            this.o = lv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(s80 s80Var) {
            return new a(this.o, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return this.o.invoke();
        }

        @Override // defpackage.nv0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s80 s80Var) {
            return ((a) create(s80Var)).invokeSuspend(b83.a);
        }
    }

    public v02(w02 w02Var, Object obj, wd2 wd2Var, lv0 lv0Var) {
        k61.e(w02Var, "config");
        k61.e(lv0Var, "pagingSourceFactory");
        this.a = new q02(new a(lv0Var, null), obj, w02Var, wd2Var).i();
    }

    public final nr0 a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v02(w02 w02Var, Object obj, lv0 lv0Var) {
        this(w02Var, obj, null, lv0Var);
        k61.e(w02Var, "config");
        k61.e(lv0Var, "pagingSourceFactory");
    }
}
