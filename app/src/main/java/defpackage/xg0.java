package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xg0 implements y72 {
    private static final Object c = new Object();
    private volatile y72 a;
    private volatile Object b = c;

    private xg0(y72 y72Var) {
        this.a = y72Var;
    }

    public static y72 a(y72 y72Var) {
        w42.b(y72Var);
        return y72Var instanceof xg0 ? y72Var : new xg0(y72Var);
    }

    public static Object b(Object obj, Object obj2) {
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
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    this.b = b(this.b, obj);
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
