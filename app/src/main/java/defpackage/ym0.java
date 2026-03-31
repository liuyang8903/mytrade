package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ym0 {
    public static final Executor a(m90 m90Var) {
        Executor s0;
        vm0 vm0Var = m90Var instanceof vm0 ? (vm0) m90Var : null;
        return (vm0Var == null || (s0 = vm0Var.s0()) == null) ? new cg0(m90Var) : s0;
    }

    public static final m90 b(Executor executor) {
        m90 m90Var;
        cg0 cg0Var = executor instanceof cg0 ? (cg0) executor : null;
        return (cg0Var == null || (m90Var = cg0Var.m) == null) ? new wm0(executor) : m90Var;
    }
}
