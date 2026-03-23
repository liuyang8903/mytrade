package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jk0 {
    public static final Executor a(c80 c80Var) {
        Executor j0;
        gk0 gk0Var = c80Var instanceof gk0 ? (gk0) c80Var : null;
        return (gk0Var == null || (j0 = gk0Var.j0()) == null) ? new zd0(c80Var) : j0;
    }

    public static final c80 b(Executor executor) {
        c80 c80Var;
        zd0 zd0Var = executor instanceof zd0 ? (zd0) executor : null;
        return (zd0Var == null || (c80Var = zd0Var.m) == null) ? new hk0(executor) : c80Var;
    }
}
