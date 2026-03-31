package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wg0 implements x72, qa1 {
    private static final Object c = new Object();
    private volatile x72 a;
    private volatile Object b = c;

    private wg0(x72 x72Var) {
        this.a = x72Var;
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

    public static qa1 b(x72 x72Var) {
        return x72Var instanceof qa1 ? (qa1) x72Var : new wg0((x72) a52.b(x72Var));
    }

    public static x72 c(x72 x72Var) {
        a52.b(x72Var);
        return x72Var instanceof wg0 ? x72Var : new wg0(x72Var);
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

    @Override // defpackage.y72
    public Object get() {
        Object obj = this.b;
        return obj == c ? a() : obj;
    }
}
