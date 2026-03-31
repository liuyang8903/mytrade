package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class f12 {
    private final r61 a = new r61(c.m, null, 2, 0 == true ? 1 : 0);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public static final b c = new b(null);
        private final int a;
        private final boolean b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: f12$a$a, reason: collision with other inner class name */
        public static final class C0090a extends a {
            private final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0090a(Object obj, int i, boolean z) {
                super(i, z, null);
                k61.e(obj, "key");
                this.d = obj;
            }

            @Override // f12.a
            public Object a() {
                return this.d;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b {

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: f12$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0091a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[bd1.values().length];
                    try {
                        iArr[bd1.REFRESH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[bd1.PREPEND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[bd1.APPEND.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            public /* synthetic */ b(qc0 qc0Var) {
                this();
            }

            public final a a(bd1 bd1Var, Object obj, int i, boolean z) {
                k61.e(bd1Var, "loadType");
                int i2 = C0091a.a[bd1Var.ordinal()];
                if (i2 == 1) {
                    return new d(obj, i, z);
                }
                if (i2 == 2) {
                    if (obj != null) {
                        return new c(obj, i, z);
                    }
                    throw new IllegalArgumentException("key cannot be null for prepend");
                }
                if (i2 != 3) {
                    throw new yv1();
                }
                if (obj != null) {
                    return new C0090a(obj, i, z);
                }
                throw new IllegalArgumentException("key cannot be null for append");
            }

            private b() {
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class c extends a {
            private final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object obj, int i, boolean z) {
                super(i, z, null);
                k61.e(obj, "key");
                this.d = obj;
            }

            @Override // f12.a
            public Object a() {
                return this.d;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class d extends a {
            private final Object d;

            public d(Object obj, int i, boolean z) {
                super(i, z, null);
                this.d = obj;
            }

            @Override // f12.a
            public Object a() {
                return this.d;
            }
        }

        public /* synthetic */ a(int i, boolean z, qc0 qc0Var) {
            this(i, z);
        }

        public abstract Object a();

        public final int b() {
            return this.a;
        }

        private a(int i, boolean z) {
            this.a = i;
            this.b = z;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a extends b implements Iterable, b91 {
            public static final C0092a r = new C0092a(null);
            private static final a s = new a(j20.j(), null, null, 0, 0);
            private final List m;
            private final Object n;
            private final Object o;
            private final int p;
            private final int q;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: f12$b$a$a, reason: collision with other inner class name */
            public static final class C0092a {
                public /* synthetic */ C0092a(qc0 qc0Var) {
                    this();
                }

                private C0092a() {
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List list, Object obj, Object obj2, int i, int i2) {
                super(null);
                k61.e(list, "data");
                this.m = list;
                this.n = obj;
                this.o = obj2;
                this.p = i;
                this.q = i2;
                if (i != Integer.MIN_VALUE && i < 0) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative");
                }
                if (i2 != Integer.MIN_VALUE && i2 < 0) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative");
                }
            }

            public final List a() {
                return this.m;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return k61.a(this.m, aVar.m) && k61.a(this.n, aVar.n) && k61.a(this.o, aVar.o) && this.p == aVar.p && this.q == aVar.q;
            }

            public final int f() {
                return this.q;
            }

            public final int h() {
                return this.p;
            }

            public int hashCode() {
                int hashCode = this.m.hashCode() * 31;
                Object obj = this.n;
                int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
                Object obj2 = this.o;
                return ((((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.p) * 31) + this.q;
            }

            public final Object i() {
                return this.o;
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return this.m.listIterator();
            }

            public final Object k() {
                return this.n;
            }

            public String toString() {
                return vu2.p("LoadResult.Page(\n                    |   data size: " + this.m.size() + "\n                    |   first Item: " + j20.V(this.m) + "\n                    |   last Item: " + j20.f0(this.m) + "\n                    |   nextKey: " + this.o + "\n                    |   prevKey: " + this.n + "\n                    |   itemsBefore: " + this.p + "\n                    |   itemsAfter: " + this.q + "\n                    |) ", null, 1, null);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public a(List list, Object obj, Object obj2) {
                this(list, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
                k61.e(list, "data");
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements nv0 {
        public static final c m = new c();

        c() {
            super(1);
        }

        public final void a(lv0 lv0Var) {
            k61.e(lv0Var, "it");
            lv0Var.invoke();
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((lv0) obj);
            return b83.a;
        }
    }

    public final boolean a() {
        return this.a.a();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public abstract Object d(g12 g12Var);

    public final void e() {
        if (this.a.b()) {
            e12 e12Var = e12.a;
            if (e12Var.a(3)) {
                e12Var.b(3, "Invalidated PagingSource " + this, null);
            }
        }
    }

    public abstract Object f(a aVar, s80 s80Var);

    public final void g(lv0 lv0Var) {
        k61.e(lv0Var, "onInvalidatedCallback");
        this.a.c(lv0Var);
    }

    public final void h(lv0 lv0Var) {
        k61.e(lv0Var, "onInvalidatedCallback");
        this.a.d(lv0Var);
    }
}
