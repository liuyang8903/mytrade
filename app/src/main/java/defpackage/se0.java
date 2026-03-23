package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class se0 implements ny1 {
    private static final Object c = new Object();
    private volatile ny1 a;
    private volatile Object b = c;

    private se0(ny1 ny1Var) {
        this.a = ny1Var;
    }

    public static ny1 a(ny1 ny1Var) {
        jw1.b(ny1Var);
        return ny1Var instanceof se0 ? ny1Var : new se0(ny1Var);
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

    @Override // defpackage.ny1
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
