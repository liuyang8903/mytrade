package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a62 {
    private final m41 a;
    private final String b;
    private String c;
    private String d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public static final a m = new a("PATH", 0);
        public static final a n = new a("QUERY", 1);
        private static final /* synthetic */ a[] o;
        private static final /* synthetic */ yi0 p;

        static {
            a[] a = a();
            o = a;
            p = zi0.a(a);
        }

        private a(String str, int i) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{m, n};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) o.clone();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public a62(m41 m41Var) {
        v11.e(m41Var, "serializer");
        this.c = "";
        this.d = "";
        this.a = m41Var;
        this.b = m41Var.a().a();
    }

    private final void a(String str) {
        this.c += '/' + str;
    }

    private final void b(String str, String str2) {
        this.d += (this.d.length() == 0 ? "?" : "&") + str + '=' + str2;
    }

    private final a e(int i, ml1 ml1Var) {
        return ((ml1Var instanceof g10) || this.a.a().g(i)) ? a.n : a.m;
    }

    public final void c(int i, String str, ml1 ml1Var, List list) {
        v11.e(str, "name");
        v11.e(ml1Var, "type");
        v11.e(list, "value");
        int i2 = b.a[e(i, ml1Var).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new bo1();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b(str, (String) it.next());
            }
            return;
        }
        if (list.size() == 1) {
            a((String) j10.O(list));
            return;
        }
        throw new IllegalArgumentException(("Expected one value for argument " + str + ", found " + list.size() + "values instead.").toString());
    }

    public final String d() {
        return this.b + this.c + this.d;
    }
}
