package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hi2 extends u80 implements or0, z90 {
    public final or0 m;
    public final f90 n;
    public final int o;
    private f90 p;
    private s80 q;

    public hi2(or0 or0Var, f90 f90Var) {
        super(vv1.m, fk0.m);
        this.m = or0Var;
        this.n = f90Var;
        this.o = ((Number) f90Var.x(0, new bw0() { // from class: gi2
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                int r;
                r = hi2.r(((Integer) obj).intValue(), (f90.b) obj2);
                return Integer.valueOf(r);
            }
        })).intValue();
    }

    private final void q(f90 f90Var, f90 f90Var2, Object obj) {
        if (f90Var2 instanceof kh0) {
            t((kh0) f90Var2, obj);
        }
        ki2.b(this, f90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i, f90.b bVar) {
        return i + 1;
    }

    private final Object s(s80 s80Var, Object obj) {
        dw0 dw0Var;
        f90 context = s80Var.getContext();
        x71.f(context);
        f90 f90Var = this.p;
        if (f90Var != context) {
            q(context, f90Var, obj);
            this.p = context;
        }
        this.q = s80Var;
        dw0Var = ii2.a;
        or0 or0Var = this.m;
        k61.c(or0Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        k61.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object b = dw0Var.b(or0Var, obj, this);
        if (!k61.a(b, l61.e())) {
            this.q = null;
        }
        return b;
    }

    private final void t(kh0 kh0Var, Object obj) {
        throw new IllegalStateException(vu2.n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kh0Var.n + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // defpackage.or0
    public Object a(Object obj, s80 s80Var) {
        try {
            Object s = s(s80Var, obj);
            if (s == l61.e()) {
                jc0.c(s80Var);
            }
            return s == l61.e() ? s : b83.a;
        } catch (Throwable th) {
            this.p = new kh0(th, s80Var.getContext());
            throw th;
        }
    }

    @Override // defpackage.hc, defpackage.z90
    public z90 getCallerFrame() {
        s80 s80Var = this.q;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    @Override // defpackage.u80, defpackage.s80
    public f90 getContext() {
        f90 f90Var = this.p;
        return f90Var == null ? fk0.m : f90Var;
    }

    @Override // defpackage.hc
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.hc
    protected Object invokeSuspend(Object obj) {
        Throwable d = we2.d(obj);
        if (d != null) {
            this.p = new kh0(d, getContext());
        }
        s80 s80Var = this.q;
        if (s80Var != null) {
            s80Var.resumeWith(obj);
        }
        return l61.e();
    }

    @Override // defpackage.u80, defpackage.hc
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
