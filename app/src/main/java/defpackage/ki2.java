package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ki2 {
    public static final void b(final hi2 hi2Var, f90 f90Var) {
        if (((Number) f90Var.x(0, new bw0() { // from class: ji2
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                int c;
                c = ki2.c(hi2.this, ((Integer) obj).intValue(), (f90.b) obj2);
                return Integer.valueOf(c);
            }
        })).intValue() == hi2Var.o) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + hi2Var.n + ",\n\t\tbut emission happened in " + f90Var + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(hi2 hi2Var, int i, f90.b bVar) {
        f90.c key = bVar.getKey();
        f90.b c = hi2Var.n.c(key);
        if (key != p71.d) {
            if (bVar != c) {
                return Integer.MIN_VALUE;
            }
            return i + 1;
        }
        p71 p71Var = (p71) c;
        k61.c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        p71 d = d((p71) bVar, p71Var);
        if (d == p71Var) {
            return p71Var == null ? i : i + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + d + ", expected child of " + p71Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final p71 d(p71 p71Var, p71 p71Var2) {
        while (p71Var != null) {
            if (p71Var == p71Var2 || !(p71Var instanceof ok2)) {
                return p71Var;
            }
            p71Var = ((ok2) p71Var).l0();
        }
        return null;
    }
}
