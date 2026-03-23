package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ft1 {
    private final b21 a = new b21(c.n, null, 2, null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public static final b c = new b(null);
        private final int a;
        private final boolean b;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ft1$a$a, reason: collision with other inner class name */
        public static final class C0098a extends a {
            private final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0098a(Object obj, int i, boolean z) {
                super(i, z, null);
                v11.e(obj, "key");
                this.d = obj;
            }

            @Override // ft1.a
            public Object a() {
                return this.d;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b {

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ft1$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0099a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[y71.values().length];
                    try {
                        iArr[y71.REFRESH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[y71.PREPEND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[y71.APPEND.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            public /* synthetic */ b(sa0 sa0Var) {
                this();
            }

            public final a a(y71 y71Var, Object obj, int i, boolean z) {
                v11.e(y71Var, "loadType");
                int i2 = C0099a.a[y71Var.ordinal()];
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
                    throw new bo1();
                }
                if (obj != null) {
                    return new C0098a(obj, i, z);
                }
                throw new IllegalArgumentException("key cannot be null for append");
            }

            private b() {
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class c extends a {
            private final Object d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object obj, int i, boolean z) {
                super(i, z, null);
                v11.e(obj, "key");
                this.d = obj;
            }

            @Override // ft1.a
            public Object a() {
                return this.d;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class d extends a {
            private final Object d;

            public d(Object obj, int i, boolean z) {
                super(i, z, null);
                this.d = obj;
            }

            @Override // ft1.a
            public Object a() {
                return this.d;
            }
        }

        public /* synthetic */ a(int i, boolean z, sa0 sa0Var) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends b implements Iterable, f41 {
            public static final C0100a r = new C0100a(null);
            private static final a s = new a(j10.h(), null, null, 0, 0);
            private final List m;
            private final Object n;
            private final Object o;
            private final int p;
            private final int q;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ft1$b$a$a, reason: collision with other inner class name */
            public static final class C0100a {
                public /* synthetic */ C0100a(sa0 sa0Var) {
                    this();
                }

                private C0100a() {
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List list, Object obj, Object obj2, int i, int i2) {
                super(null);
                v11.e(list, "data");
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

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return v11.a(this.m, aVar.m) && v11.a(this.n, aVar.n) && v11.a(this.o, aVar.o) && this.p == aVar.p && this.q == aVar.q;
            }

            public final List f() {
                return this.m;
            }

            public final int h() {
                return this.q;
            }

            public int hashCode() {
                int hashCode = this.m.hashCode() * 31;
                Object obj = this.n;
                int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
                Object obj2 = this.o;
                return ((((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.p) * 31) + this.q;
            }

            public final int i() {
                return this.p;
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return this.m.listIterator();
            }

            public final Object k() {
                return this.o;
            }

            public final Object l() {
                return this.n;
            }

            public String toString() {
                return yi2.l("LoadResult.Page(\n                    |   data size: " + this.m.size() + "\n                    |   first Item: " + j10.Q(this.m) + "\n                    |   last Item: " + j10.Z(this.m) + "\n                    |   nextKey: " + this.o + "\n                    |   prevKey: " + this.n + "\n                    |   itemsBefore: " + this.p + "\n                    |   itemsAfter: " + this.q + "\n                    |) ", null, 1, null);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public a(List list, Object obj, Object obj2) {
                this(list, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
                v11.e(list, "data");
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements lr0 {
        public static final c n = new c();

        c() {
            super(1);
        }

        public final void a(jr0 jr0Var) {
            v11.e(jr0Var, "it");
            jr0Var.b();
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((jr0) obj);
            return qu2.a;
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

    public abstract Object d(gt1 gt1Var);

    public final void e() {
        if (this.a.b()) {
            et1 et1Var = et1.a;
            if (et1Var.a(3)) {
                et1Var.b(3, "Invalidated PagingSource " + this, null);
            }
        }
    }

    public abstract Object f(a aVar, n70 n70Var);

    public final void g(jr0 jr0Var) {
        v11.e(jr0Var, "onInvalidatedCallback");
        this.a.c(jr0Var);
    }

    public final void h(jr0 jr0Var) {
        v11.e(jr0Var, "onInvalidatedCallback");
        this.a.d(jr0Var);
    }
}
