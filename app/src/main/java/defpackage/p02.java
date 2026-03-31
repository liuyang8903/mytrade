package defpackage;

import defpackage.yc1;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p02 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends p02 {
        private final bd1 a;
        private final int b;
        private final int c;
        private final int d;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: p02$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0159a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[bd1.values().length];
                try {
                    iArr[bd1.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[bd1.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bd1 bd1Var, int i, int i2, int i3) {
            super(null);
            k61.e(bd1Var, "loadType");
            this.a = bd1Var;
            this.b = i;
            this.c = i2;
            this.d = i3;
            if (bd1Var == bd1.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (f() <= 0) {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + f()).toString());
            }
            if (i3 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i3).toString());
        }

        public final bd1 c() {
            return this.a;
        }

        public final int d() {
            return this.c;
        }

        public final int e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public final int f() {
            return (this.c - this.b) + 1;
        }

        public final int g() {
            return this.d;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }

        public String toString() {
            String str;
            int i = C0159a.a[this.a.ordinal()];
            if (i == 1) {
                str = "end";
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            return vu2.p("PageEvent.Drop from the " + str + " (\n                    |   minPageOffset: " + this.b + "\n                    |   maxPageOffset: " + this.c + "\n                    |   placeholdersRemaining: " + this.d + "\n                    |)", null, 1, null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends p02 {
        public static final a g;
        private static final b h;
        private final bd1 a;
        private final List b;
        private final int c;
        private final int d;
        private final ad1 e;
        private final ad1 f;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            public static /* synthetic */ b d(a aVar, List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2, int i3, Object obj) {
                if ((i3 & 16) != 0) {
                    ad1Var2 = null;
                }
                return aVar.c(list, i, i2, ad1Var, ad1Var2);
            }

            public final b a(List list, int i, ad1 ad1Var, ad1 ad1Var2) {
                k61.e(list, "pages");
                k61.e(ad1Var, "sourceLoadStates");
                return new b(bd1.APPEND, list, -1, i, ad1Var, ad1Var2, null);
            }

            public final b b(List list, int i, ad1 ad1Var, ad1 ad1Var2) {
                k61.e(list, "pages");
                k61.e(ad1Var, "sourceLoadStates");
                return new b(bd1.PREPEND, list, i, -1, ad1Var, ad1Var2, null);
            }

            public final b c(List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2) {
                k61.e(list, "pages");
                k61.e(ad1Var, "sourceLoadStates");
                return new b(bd1.REFRESH, list, i, i2, ad1Var, ad1Var2, null);
            }

            public final b e() {
                return b.h;
            }

            private a() {
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: p02$b$b, reason: collision with other inner class name */
        static final class C0160b extends u80 {
            Object m;
            Object n;
            Object o;
            Object p;
            Object q;
            Object r;
            Object s;
            Object t;
            Object u;
            Object v;
            Object w;
            /* synthetic */ Object x;
            int z;

            C0160b(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.x = obj;
                this.z |= Integer.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        static {
            a aVar = new a(null);
            g = aVar;
            List d = j20.d(e43.e.a());
            yc1.c.a aVar2 = yc1.c.b;
            h = a.d(aVar, d, 0, 0, new ad1(aVar2.b(), aVar2.a(), aVar2.a()), null, 16, null);
        }

        public /* synthetic */ b(bd1 bd1Var, List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2, qc0 qc0Var) {
            this(bd1Var, list, i, i2, ad1Var, ad1Var2);
        }

        public static /* synthetic */ b e(b bVar, bd1 bd1Var, List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bd1Var = bVar.a;
            }
            if ((i3 & 2) != 0) {
                list = bVar.b;
            }
            if ((i3 & 4) != 0) {
                i = bVar.c;
            }
            if ((i3 & 8) != 0) {
                i2 = bVar.d;
            }
            if ((i3 & 16) != 0) {
                ad1Var = bVar.e;
            }
            if ((i3 & 32) != 0) {
                ad1Var2 = bVar.f;
            }
            ad1 ad1Var3 = ad1Var;
            ad1 ad1Var4 = ad1Var2;
            return bVar.d(bd1Var, list, i, i2, ad1Var3, ad1Var4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
        /* JADX WARN: Type inference failed for: r13v9, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v10, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r9v8, types: [java.util.Collection] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00da -> B:10:0x00e2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:11:0x00b0). Please report as a decompilation issue!!! */
        @Override // defpackage.p02
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(defpackage.bw0 r18, defpackage.s80 r19) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p02.b.a(bw0, s80):java.lang.Object");
        }

        public final b d(bd1 bd1Var, List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2) {
            k61.e(bd1Var, "loadType");
            k61.e(list, "pages");
            k61.e(ad1Var, "sourceLoadStates");
            return new b(bd1Var, list, i, i2, ad1Var, ad1Var2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && k61.a(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && k61.a(this.e, bVar.e) && k61.a(this.f, bVar.f);
        }

        public final bd1 f() {
            return this.a;
        }

        public final ad1 g() {
            return this.f;
        }

        public final List h() {
            return this.b;
        }

        public int hashCode() {
            int hashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode()) * 31;
            ad1 ad1Var = this.f;
            return hashCode + (ad1Var == null ? 0 : ad1Var.hashCode());
        }

        public final int i() {
            return this.d;
        }

        public final int j() {
            return this.c;
        }

        public final ad1 k() {
            return this.e;
        }

        public String toString() {
            List b;
            List b2;
            Iterator it = this.b.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((e43) it.next()).b().size();
            }
            int i2 = this.c;
            String valueOf = i2 != -1 ? String.valueOf(i2) : "none";
            int i3 = this.d;
            String valueOf2 = i3 != -1 ? String.valueOf(i3) : "none";
            ad1 ad1Var = this.f;
            StringBuilder sb = new StringBuilder();
            sb.append("PageEvent.Insert for ");
            sb.append(this.a);
            sb.append(", with ");
            sb.append(i);
            sb.append(" items (\n                    |   first item: ");
            e43 e43Var = (e43) j20.V(this.b);
            sb.append((e43Var == null || (b2 = e43Var.b()) == null) ? null : j20.V(b2));
            sb.append("\n                    |   last item: ");
            e43 e43Var2 = (e43) j20.f0(this.b);
            sb.append((e43Var2 == null || (b = e43Var2.b()) == null) ? null : j20.f0(b));
            sb.append("\n                    |   placeholdersBefore: ");
            sb.append(valueOf);
            sb.append("\n                    |   placeholdersAfter: ");
            sb.append(valueOf2);
            sb.append("\n                    |   sourceLoadStates: ");
            sb.append(this.e);
            sb.append("\n                    ");
            String sb2 = sb.toString();
            if (ad1Var != null) {
                sb2 = sb2 + "|   mediatorLoadStates: " + ad1Var + '\n';
            }
            return vu2.p(sb2 + "|)", null, 1, null);
        }

        private b(bd1 bd1Var, List list, int i, int i2, ad1 ad1Var, ad1 ad1Var2) {
            super(null);
            this.a = bd1Var;
            this.b = list;
            this.c = i;
            this.d = i2;
            this.e = ad1Var;
            this.f = ad1Var2;
            if (bd1Var != bd1.APPEND && i < 0) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i).toString());
            }
            if (bd1Var == bd1.PREPEND || i2 >= 0) {
                if (bd1Var == bd1.REFRESH && list.isEmpty()) {
                    throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
                }
            } else {
                throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i2).toString());
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends p02 {
        private final ad1 a;
        private final ad1 b;

        public /* synthetic */ c(ad1 ad1Var, ad1 ad1Var2, int i, qc0 qc0Var) {
            this(ad1Var, (i & 2) != 0 ? null : ad1Var2);
        }

        public final ad1 c() {
            return this.b;
        }

        public final ad1 d() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return k61.a(this.a, cVar.a) && k61.a(this.b, cVar.b);
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            ad1 ad1Var = this.b;
            return hashCode + (ad1Var == null ? 0 : ad1Var.hashCode());
        }

        public String toString() {
            ad1 ad1Var = this.b;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.a + "\n                    ";
            if (ad1Var != null) {
                str = str + "|   mediatorLoadStates: " + ad1Var + '\n';
            }
            return vu2.p(str + "|)", null, 1, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ad1 ad1Var, ad1 ad1Var2) {
            super(null);
            k61.e(ad1Var, "source");
            this.a = ad1Var;
            this.b = ad1Var2;
        }
    }

    public /* synthetic */ p02(qc0 qc0Var) {
        this();
    }

    static /* synthetic */ Object b(p02 p02Var, bw0 bw0Var, s80 s80Var) {
        k61.c(p02Var, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.map>");
        return p02Var;
    }

    public Object a(bw0 bw0Var, s80 s80Var) {
        return b(this, bw0Var, s80Var);
    }

    private p02() {
    }
}
