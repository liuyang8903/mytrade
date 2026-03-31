package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class we2 implements Serializable {
    public static final a n = new a(null);
    private final Object m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Serializable {
        public final Throwable m;

        public b(Throwable th) {
            k61.e(th, "exception");
            this.m = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && k61.a(this.m, ((b) obj).m);
        }

        public int hashCode() {
            return this.m.hashCode();
        }

        public String toString() {
            return "Failure(" + this.m + ')';
        }
    }

    private /* synthetic */ we2(Object obj) {
        this.m = obj;
    }

    public static final /* synthetic */ we2 a(Object obj) {
        return new we2(obj);
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof we2) && k61.a(obj, ((we2) obj2).i());
    }

    public static final Throwable d(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).m;
        }
        return null;
    }

    public static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean f(Object obj) {
        return obj instanceof b;
    }

    public static final boolean g(Object obj) {
        return !(obj instanceof b);
    }

    public static String h(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.m, obj);
    }

    public int hashCode() {
        return e(this.m);
    }

    public final /* synthetic */ Object i() {
        return this.m;
    }

    public String toString() {
        return h(this.m);
    }

    public static Object b(Object obj) {
        return obj;
    }
}
