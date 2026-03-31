package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vi implements v81, Serializable {
    public static final Object s = a.m;
    private transient v81 m;
    protected final Object n;
    private final Class o;
    private final String p;
    private final String q;
    private final boolean r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a implements Serializable {
        private static final a m = new a();

        private a() {
        }
    }

    protected vi(Object obj, Class cls, String str, String str2, boolean z) {
        this.n = obj;
        this.o = cls;
        this.p = str;
        this.q = str2;
        this.r = z;
    }

    public v81 a() {
        v81 v81Var = this.m;
        if (v81Var != null) {
            return v81Var;
        }
        v81 c = c();
        this.m = c;
        return c;
    }

    protected abstract v81 c();

    public Object e() {
        return this.n;
    }

    public String f() {
        return this.p;
    }

    public z81 g() {
        Class cls = this.o;
        if (cls == null) {
            return null;
        }
        return this.r ? kd2.c(cls) : kd2.b(cls);
    }

    protected v81 i() {
        v81 a2 = a();
        if (a2 != this) {
            return a2;
        }
        throw new t91();
    }

    public String j() {
        return this.q;
    }
}
