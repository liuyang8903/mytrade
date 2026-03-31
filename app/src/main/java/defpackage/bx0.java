package defpackage;

import defpackage.j61;
import defpackage.n;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bx0 extends n {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, bx0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected e83 unknownFields = e83.c();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a extends n.a {
        private final bx0 m;
        protected bx0 n;

        protected a(bx0 bx0Var) {
            this.m = bx0Var;
            if (bx0Var.C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.n = t();
        }

        private static void s(Object obj, Object obj2) {
            q72.a().d(obj).a(obj, obj2);
        }

        private bx0 t() {
            return this.m.I();
        }

        public final bx0 m() {
            bx0 j = j();
            if (j.A()) {
                return j;
            }
            throw n.a.k(j);
        }

        @Override // dk1.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public bx0 j() {
            if (!this.n.C()) {
                return this.n;
            }
            this.n.D();
            return this.n;
        }

        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a g = a().g();
            g.n = j();
            return g;
        }

        protected final void p() {
            if (this.n.C()) {
                return;
            }
            q();
        }

        protected void q() {
            bx0 t = t();
            s(t, this.n);
            this.n = t;
        }

        @Override // defpackage.ek1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public bx0 a() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class b extends r {
        private final bx0 b;

        public b(bx0 bx0Var) {
            this.b = bx0Var;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends pn0 {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final boolean B(bx0 bx0Var, boolean z) {
        byte byteValue = ((Byte) bx0Var.q(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c2 = q72.a().d(bx0Var).c(bx0Var);
        if (z) {
            bx0Var.r(d.SET_MEMOIZED_IS_INITIALIZED, c2 ? bx0Var : null);
        }
        return c2;
    }

    protected static j61.b F(j61.b bVar) {
        int size = bVar.size();
        return bVar.A(size == 0 ? 10 : size * 2);
    }

    protected static Object H(dk1 dk1Var, String str, Object[] objArr) {
        return new pc2(dk1Var, str, objArr);
    }

    protected static bx0 J(bx0 bx0Var, InputStream inputStream) {
        return k(K(bx0Var, u10.g(inputStream), rn0.b()));
    }

    static bx0 K(bx0 bx0Var, u10 u10Var, rn0 rn0Var) {
        bx0 I = bx0Var.I();
        try {
            ck2 d2 = q72.a().d(I);
            d2.d(I, v10.O(u10Var), rn0Var);
            d2.b(I);
            return I;
        } catch (p61 e) {
            e = e;
            if (e.a()) {
                e = new p61(e);
            }
            throw e.k(I);
        } catch (IOException e2) {
            if (e2.getCause() instanceof p61) {
                throw ((p61) e2.getCause());
            }
            throw new p61(e2).k(I);
        } catch (v73 e3) {
            throw e3.a().k(I);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof p61) {
                throw ((p61) e4.getCause());
            }
            throw e4;
        }
    }

    protected static void L(Class cls, bx0 bx0Var) {
        bx0Var.E();
        defaultInstanceMap.put(cls, bx0Var);
    }

    private static bx0 k(bx0 bx0Var) {
        if (bx0Var == null || bx0Var.A()) {
            return bx0Var;
        }
        throw bx0Var.e().a().k(bx0Var);
    }

    private int o(ck2 ck2Var) {
        return ck2Var == null ? q72.a().d(this).g(this) : ck2Var.g(this);
    }

    protected static j61.b t() {
        return r72.f();
    }

    static bx0 u(Class cls) {
        bx0 bx0Var = defaultInstanceMap.get(cls);
        if (bx0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bx0Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (bx0Var != null) {
            return bx0Var;
        }
        bx0 a2 = ((bx0) n83.i(cls)).a();
        if (a2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, a2);
        return a2;
    }

    static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public final boolean A() {
        return B(this, true);
    }

    boolean C() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void D() {
        q72.a().d(this).b(this);
        E();
    }

    void E() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // defpackage.dk1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final a g() {
        return (a) q(d.NEW_BUILDER);
    }

    bx0 I() {
        return (bx0) q(d.NEW_MUTABLE_INSTANCE);
    }

    void M(int i) {
        this.memoizedHashCode = i;
    }

    void N(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    @Override // defpackage.n
    int c(ck2 ck2Var) {
        if (!C()) {
            if (x() != Integer.MAX_VALUE) {
                return x();
            }
            int o = o(ck2Var);
            N(o);
            return o;
        }
        int o2 = o(ck2Var);
        if (o2 >= 0) {
            return o2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + o2);
    }

    @Override // defpackage.dk1
    public int d() {
        return c(null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q72.a().d(this).e(this, (bx0) obj);
        }
        return false;
    }

    @Override // defpackage.dk1
    public void f(w10 w10Var) {
        q72.a().d(this).f(this, x10.P(w10Var));
    }

    public int hashCode() {
        if (C()) {
            return n();
        }
        if (y()) {
            M(n());
        }
        return w();
    }

    Object i() {
        return q(d.BUILD_MESSAGE_INFO);
    }

    void l() {
        this.memoizedHashCode = 0;
    }

    void m() {
        N(Integer.MAX_VALUE);
    }

    int n() {
        return q72.a().d(this).i(this);
    }

    protected final a p() {
        return (a) q(d.NEW_BUILDER);
    }

    protected Object q(d dVar) {
        return s(dVar, null, null);
    }

    protected Object r(d dVar, Object obj) {
        return s(dVar, obj, null);
    }

    protected abstract Object s(d dVar, Object obj, Object obj2);

    public String toString() {
        return fk1.f(this, super.toString());
    }

    @Override // defpackage.ek1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final bx0 a() {
        return (bx0) q(d.GET_DEFAULT_INSTANCE);
    }

    int w() {
        return this.memoizedHashCode;
    }

    int x() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    boolean y() {
        return w() == 0;
    }
}
