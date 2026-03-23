package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u72 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements zr0 {
        final /* synthetic */ s72 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s72 s72Var) {
            super(2);
            this.n = s72Var;
        }

        public final Integer a(int i, z70.b bVar) {
            z70.c key = bVar.getKey();
            z70.b b = this.n.q.b(key);
            if (key != t21.d) {
                return Integer.valueOf(bVar != b ? Integer.MIN_VALUE : i + 1);
            }
            t21 t21Var = (t21) b;
            v11.c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            t21 b2 = u72.b((t21) bVar, t21Var);
            if (b2 == t21Var) {
                if (t21Var != null) {
                    i++;
                }
                return Integer.valueOf(i);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b2 + ", expected child of " + t21Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (z70.b) obj2);
        }
    }

    public static final void a(s72 s72Var, z70 z70Var) {
        if (((Number) z70Var.s(0, new a(s72Var))).intValue() == s72Var.r) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + s72Var.q + ",\n\t\tbut emission happened in " + z70Var + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final t21 b(t21 t21Var, t21 t21Var2) {
        while (t21Var != null) {
            if (t21Var == t21Var2 || !(t21Var instanceof s92)) {
                return t21Var;
            }
            t21Var = t21Var.getParent();
        }
        return null;
    }
}
