package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class m61 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends ue2 {
        private int m;
        final /* synthetic */ bw0 n;
        final /* synthetic */ Object o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s80 s80Var, bw0 bw0Var, Object obj) {
            super(s80Var);
            this.n = bw0Var;
            this.o = obj;
            k61.c(s80Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.hc
        protected Object invokeSuspend(Object obj) {
            int i = this.m;
            if (i == 0) {
                this.m = 1;
                bf2.b(obj);
                k61.c(this.n, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((bw0) j53.d(this.n, 2)).invoke(this.o, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.m = 2;
            bf2.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends u80 {
        private int m;
        final /* synthetic */ bw0 n;
        final /* synthetic */ Object o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s80 s80Var, f90 f90Var, bw0 bw0Var, Object obj) {
            super(s80Var, f90Var);
            this.n = bw0Var;
            this.o = obj;
            k61.c(s80Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.hc
        protected Object invokeSuspend(Object obj) {
            int i = this.m;
            if (i == 0) {
                this.m = 1;
                bf2.b(obj);
                k61.c(this.n, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((bw0) j53.d(this.n, 2)).invoke(this.o, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.m = 2;
            bf2.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends ue2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s80 s80Var) {
            super(s80Var);
            k61.c(s80Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.hc
        protected Object invokeSuspend(Object obj) {
            bf2.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends u80 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(s80 s80Var, f90 f90Var) {
            super(s80Var, f90Var);
            k61.c(s80Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.hc
        protected Object invokeSuspend(Object obj) {
            bf2.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static s80 a(bw0 bw0Var, Object obj, s80 s80Var) {
        k61.e(bw0Var, "<this>");
        k61.e(s80Var, "completion");
        s80 a2 = jc0.a(s80Var);
        if (bw0Var instanceof hc) {
            return ((hc) bw0Var).create(obj, a2);
        }
        f90 context = a2.getContext();
        return context == fk0.m ? new a(a2, bw0Var, obj) : new b(a2, context, bw0Var, obj);
    }

    private static final s80 b(s80 s80Var) {
        f90 context = s80Var.getContext();
        return context == fk0.m ? new c(s80Var) : new d(s80Var, context);
    }

    public static s80 c(s80 s80Var) {
        s80 intercepted;
        k61.e(s80Var, "<this>");
        u80 u80Var = s80Var instanceof u80 ? (u80) s80Var : null;
        return (u80Var == null || (intercepted = u80Var.intercepted()) == null) ? s80Var : intercepted;
    }

    public static Object d(bw0 bw0Var, Object obj, s80 s80Var) {
        k61.e(bw0Var, "<this>");
        k61.e(s80Var, "completion");
        return ((bw0) j53.d(bw0Var, 2)).invoke(obj, b(jc0.a(s80Var)));
    }
}
