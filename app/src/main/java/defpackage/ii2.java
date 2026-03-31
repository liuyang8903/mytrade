package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ii2 {
    private static final dw0 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class a extends ow0 implements dw0 {
        public static final a v = new a();

        a() {
            super(3, or0.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.dw0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public final Object b(or0 or0Var, Object obj, s80 s80Var) {
            return or0Var.a(obj, s80Var);
        }
    }

    static {
        a aVar = a.v;
        k61.c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        a = (dw0) j53.d(aVar, 3);
    }
}
