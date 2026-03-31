package defpackage;

import defpackage.we2;
import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hc implements s80, z90, Serializable {
    private final s80 completion;

    public hc(s80 s80Var) {
        this.completion = s80Var;
    }

    public s80 create(s80 s80Var) {
        k61.e(s80Var, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.z90
    public z90 getCallerFrame() {
        s80 s80Var = this.completion;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    public final s80 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return ic0.c(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    @Override // defpackage.s80
    public final void resumeWith(Object obj) {
        Object invokeSuspend;
        s80 s80Var = this;
        while (true) {
            jc0.b(s80Var);
            hc hcVar = (hc) s80Var;
            s80 s80Var2 = hcVar.completion;
            k61.b(s80Var2);
            try {
                invokeSuspend = hcVar.invokeSuspend(obj);
            } catch (Throwable th) {
                we2.a aVar = we2.n;
                obj = we2.b(bf2.a(th));
            }
            if (invokeSuspend == l61.e()) {
                return;
            }
            obj = we2.b(invokeSuspend);
            hcVar.releaseIntercepted();
            if (!(s80Var2 instanceof hc)) {
                s80Var2.resumeWith(obj);
                return;
            }
            s80Var = s80Var2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public s80 create(Object obj, s80 s80Var) {
        k61.e(s80Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    protected void releaseIntercepted() {
    }
}
