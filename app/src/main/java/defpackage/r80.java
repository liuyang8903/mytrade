package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class r80 {
    public static final c80 a(t52 t52Var) {
        Map k = t52Var.k();
        Object obj = k.get("QueryDispatcher");
        if (obj == null) {
            obj = jk0.b(t52Var.o());
            k.put("QueryDispatcher", obj);
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (c80) obj;
    }

    public static final c80 b(t52 t52Var) {
        Map k = t52Var.k();
        Object obj = k.get("TransactionDispatcher");
        if (obj == null) {
            obj = jk0.b(t52Var.r());
            k.put("TransactionDispatcher", obj);
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (c80) obj;
    }
}
