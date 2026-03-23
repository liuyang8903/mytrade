package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class x11 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends a52 {
        private int n;
        final /* synthetic */ zr0 o;
        final /* synthetic */ Object p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n70 n70Var, zr0 zr0Var, Object obj) {
            super(n70Var);
            this.o = zr0Var;
            this.p = obj;
            v11.c(n70Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.cc
        protected Object x(Object obj) {
            int i = this.n;
            if (i == 0) {
                this.n = 1;
                g52.b(obj);
                v11.c(this.o, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((zr0) qs2.d(this.o, 2)).r(this.p, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.n = 2;
            g52.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends p70 {
        private int p;
        final /* synthetic */ zr0 q;
        final /* synthetic */ Object r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n70 n70Var, z70 z70Var, zr0 zr0Var, Object obj) {
            super(n70Var, z70Var);
            this.q = zr0Var;
            this.r = obj;
            v11.c(n70Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.cc
        protected Object x(Object obj) {
            int i = this.p;
            if (i == 0) {
                this.p = 1;
                g52.b(obj);
                v11.c(this.q, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((zr0) qs2.d(this.q, 2)).r(this.r, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.p = 2;
            g52.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static n70 a(zr0 zr0Var, Object obj, n70 n70Var) {
        v11.e(zr0Var, "<this>");
        v11.e(n70Var, "completion");
        n70 a2 = la0.a(n70Var);
        if (zr0Var instanceof cc) {
            return ((cc) zr0Var).s(obj, a2);
        }
        z70 e = a2.e();
        return e == sh0.m ? new a(a2, zr0Var, obj) : new b(a2, e, zr0Var, obj);
    }

    public static n70 b(n70 n70Var) {
        n70 z;
        v11.e(n70Var, "<this>");
        p70 p70Var = n70Var instanceof p70 ? (p70) n70Var : null;
        return (p70Var == null || (z = p70Var.z()) == null) ? n70Var : z;
    }
}
