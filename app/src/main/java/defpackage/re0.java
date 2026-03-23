package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class re0 implements my1, s51 {
    private static final Object c = new Object();
    private volatile my1 a;
    private volatile Object b = c;

    private re0(my1 my1Var) {
        this.a = my1Var;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.b;
        if (obj == c) {
            obj = this.a.get();
            this.b = d(this.b, obj);
            this.a = null;
        }
        return obj;
    }

    public static s51 b(my1 my1Var) {
        return my1Var instanceof s51 ? (s51) my1Var : new re0((my1) nw1.b(my1Var));
    }

    public static my1 c(my1 my1Var) {
        nw1.b(my1Var);
        return my1Var instanceof re0 ? my1Var : new re0(my1Var);
    }

    private static Object d(Object obj, Object obj2) {
        if (obj == c) {
            return obj2;
        }
        if (obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // defpackage.ny1
    public Object get() {
        Object obj = this.b;
        return obj == c ? a() : obj;
    }
}
