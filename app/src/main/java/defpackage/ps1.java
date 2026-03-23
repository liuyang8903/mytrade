package defpackage;

import defpackage.v71;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ps1 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends ps1 {
        private final y71 a;
        private final int b;
        private final int c;
        private final int d;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ps1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0168a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[y71.values().length];
                try {
                    iArr[y71.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[y71.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y71 y71Var, int i, int i2, int i3) {
            super(null);
            v11.e(y71Var, "loadType");
            this.a = y71Var;
            this.b = i;
            this.c = i2;
            this.d = i3;
            if (y71Var == y71.REFRESH) {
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

        public final y71 c() {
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
            int i = C0168a.a[this.a.ordinal()];
            if (i == 1) {
                str = "end";
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            return yi2.l("PageEvent.Drop from the " + str + " (\n                    |   minPageOffset: " + this.b + "\n                    |   maxPageOffset: " + this.c + "\n                    |   placeholdersRemaining: " + this.d + "\n                    |)", null, 1, null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends ps1 {
        public static final a g;
        private static final b h;
        private final y71 a;
        private final List b;
        private final int c;
        private final int d;
        private final x71 e;
        private final x71 f;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public /* synthetic */ a(sa0 sa0Var) {
                this();
            }

            public static /* synthetic */ b d(a aVar, List list, int i, int i2, x71 x71Var, x71 x71Var2, int i3, Object obj) {
                if ((i3 & 16) != 0) {
                    x71Var2 = null;
                }
                return aVar.c(list, i, i2, x71Var, x71Var2);
            }

            public final b a(List list, int i, x71 x71Var, x71 x71Var2) {
                v11.e(list, "pages");
                v11.e(x71Var, "sourceLoadStates");
                return new b(y71.APPEND, list, -1, i, x71Var, x71Var2, null);
            }

            public final b b(List list, int i, x71 x71Var, x71 x71Var2) {
                v11.e(list, "pages");
                v11.e(x71Var, "sourceLoadStates");
                return new b(y71.PREPEND, list, i, -1, x71Var, x71Var2, null);
            }

            public final b c(List list, int i, int i2, x71 x71Var, x71 x71Var2) {
                v11.e(list, "pages");
                v11.e(x71Var, "sourceLoadStates");
                return new b(y71.REFRESH, list, i, i2, x71Var, x71Var2, null);
            }

            public final b e() {
                return b.h;
            }

            private a() {
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ps1$b$b, reason: collision with other inner class name */
        static final class C0169b extends p70 {
            /* synthetic */ Object A;
            int C;
            Object p;
            Object q;
            Object r;
            Object s;
            Object t;
            Object u;
            Object v;
            Object w;
            Object x;
            Object y;
            Object z;

            C0169b(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.A = obj;
                this.C |= Integer.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        static {
            a aVar = new a(null);
            g = aVar;
            List d = j10.d(nr2.e.a());
            v71.c.a aVar2 = v71.c.b;
            h = a.d(aVar, d, 0, 0, new x71(aVar2.b(), aVar2.a(), aVar2.a()), null, 16, null);
        }

        public /* synthetic */ b(y71 y71Var, List list, int i, int i2, x71 x71Var, x71 x71Var2, sa0 sa0Var) {
            this(y71Var, list, i, i2, x71Var, x71Var2);
        }

        public static /* synthetic */ b e(b bVar, y71 y71Var, List list, int i, int i2, x71 x71Var, x71 x71Var2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                y71Var = bVar.a;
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
                x71Var = bVar.e;
            }
            if ((i3 & 32) != 0) {
                x71Var2 = bVar.f;
            }
            x71 x71Var3 = x71Var;
            x71 x71Var4 = x71Var2;
            return bVar.d(y71Var, list, i, i2, x71Var3, x71Var4);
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
        @Override // defpackage.ps1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(defpackage.zr0 r18, defpackage.n70 r19) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ps1.b.a(zr0, n70):java.lang.Object");
        }

        public final b d(y71 y71Var, List list, int i, int i2, x71 x71Var, x71 x71Var2) {
            v11.e(y71Var, "loadType");
            v11.e(list, "pages");
            v11.e(x71Var, "sourceLoadStates");
            return new b(y71Var, list, i, i2, x71Var, x71Var2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && v11.a(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && v11.a(this.e, bVar.e) && v11.a(this.f, bVar.f);
        }

        public final y71 f() {
            return this.a;
        }

        public final x71 g() {
            return this.f;
        }

        public final List h() {
            return this.b;
        }

        public int hashCode() {
            int hashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode()) * 31;
            x71 x71Var = this.f;
            return hashCode + (x71Var == null ? 0 : x71Var.hashCode());
        }

        public final int i() {
            return this.d;
        }

        public final int j() {
            return this.c;
        }

        public final x71 k() {
            return this.e;
        }

        public String toString() {
            List b;
            List b2;
            Iterator it = this.b.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((nr2) it.next()).b().size();
            }
            int i2 = this.c;
            String valueOf = i2 != -1 ? String.valueOf(i2) : "none";
            int i3 = this.d;
            String valueOf2 = i3 != -1 ? String.valueOf(i3) : "none";
            x71 x71Var = this.f;
            StringBuilder sb = new StringBuilder();
            sb.append("PageEvent.Insert for ");
            sb.append(this.a);
            sb.append(", with ");
            sb.append(i);
            sb.append(" items (\n                    |   first item: ");
            nr2 nr2Var = (nr2) j10.Q(this.b);
            sb.append((nr2Var == null || (b2 = nr2Var.b()) == null) ? null : j10.Q(b2));
            sb.append("\n                    |   last item: ");
            nr2 nr2Var2 = (nr2) j10.Z(this.b);
            sb.append((nr2Var2 == null || (b = nr2Var2.b()) == null) ? null : j10.Z(b));
            sb.append("\n                    |   placeholdersBefore: ");
            sb.append(valueOf);
            sb.append("\n                    |   placeholdersAfter: ");
            sb.append(valueOf2);
            sb.append("\n                    |   sourceLoadStates: ");
            sb.append(this.e);
            sb.append("\n                    ");
            String sb2 = sb.toString();
            if (x71Var != null) {
                sb2 = sb2 + "|   mediatorLoadStates: " + x71Var + '\n';
            }
            return yi2.l(sb2 + "|)", null, 1, null);
        }

        private b(y71 y71Var, List list, int i, int i2, x71 x71Var, x71 x71Var2) {
            super(null);
            this.a = y71Var;
            this.b = list;
            this.c = i;
            this.d = i2;
            this.e = x71Var;
            this.f = x71Var2;
            if (y71Var != y71.APPEND && i < 0) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i).toString());
            }
            if (y71Var == y71.PREPEND || i2 >= 0) {
                if (y71Var == y71.REFRESH && list.isEmpty()) {
                    throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
                }
            } else {
                throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i2).toString());
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends ps1 {
        private final x71 a;
        private final x71 b;

        public /* synthetic */ c(x71 x71Var, x71 x71Var2, int i, sa0 sa0Var) {
            this(x71Var, (i & 2) != 0 ? null : x71Var2);
        }

        public final x71 c() {
            return this.b;
        }

        public final x71 d() {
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
            return v11.a(this.a, cVar.a) && v11.a(this.b, cVar.b);
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            x71 x71Var = this.b;
            return hashCode + (x71Var == null ? 0 : x71Var.hashCode());
        }

        public String toString() {
            x71 x71Var = this.b;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.a + "\n                    ";
            if (x71Var != null) {
                str = str + "|   mediatorLoadStates: " + x71Var + '\n';
            }
            return yi2.l(str + "|)", null, 1, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(x71 x71Var, x71 x71Var2) {
            super(null);
            v11.e(x71Var, "source");
            this.a = x71Var;
            this.b = x71Var2;
        }
    }

    public /* synthetic */ ps1(sa0 sa0Var) {
        this();
    }

    static /* synthetic */ Object b(ps1 ps1Var, zr0 zr0Var, n70 n70Var) {
        v11.c(ps1Var, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.map>");
        return ps1Var;
    }

    public Object a(zr0 zr0Var, n70 n70Var) {
        return b(this, zr0Var, n70Var);
    }

    private ps1() {
    }
}
