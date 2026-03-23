package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class t72 {
    private static final bs0 a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class a extends ms0 implements bs0 {
        public static final a v = new a();

        a() {
            super(3, wn0.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.bs0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Object obj, n70 n70Var) {
            return wn0Var.a(obj, n70Var);
        }
    }

    static {
        a aVar = a.v;
        v11.c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        a = (bs0) qs2.d(aVar, 3);
    }
}
