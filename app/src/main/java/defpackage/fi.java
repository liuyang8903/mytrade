package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fi implements b41, Serializable {
    public static final Object s = a.m;
    private transient b41 m;
    protected final Object n;
    private final Class o;
    private final String p;
    private final String q;
    private final boolean r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a implements Serializable {
        private static final a m = new a();

        private a() {
        }
    }

    protected fi(Object obj, Class cls, String str, String str2, boolean z) {
        this.n = obj;
        this.o = cls;
        this.p = str;
        this.q = str2;
        this.r = z;
    }

    public b41 a() {
        b41 b41Var = this.m;
        if (b41Var != null) {
            return b41Var;
        }
        b41 d = d();
        this.m = d;
        return d;
    }

    protected abstract b41 d();

    public Object e() {
        return this.n;
    }

    public String h() {
        return this.p;
    }

    public d41 i() {
        Class cls = this.o;
        if (cls == null) {
            return null;
        }
        return this.r ? s32.c(cls) : s32.b(cls);
    }

    public String j() {
        return this.q;
    }
}
