package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class p81 {
    private static final Object a = new qk2("CONDITION_FALSE");

    public static final Object a() {
        return a;
    }

    public static final q81 b(Object obj) {
        q81 q81Var;
        g42 g42Var = obj instanceof g42 ? (g42) obj : null;
        if (g42Var != null && (q81Var = g42Var.a) != null) {
            return q81Var;
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (q81) obj;
    }
}
