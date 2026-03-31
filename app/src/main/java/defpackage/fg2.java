package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fg2 {
    private final j91 a;
    private final String b;
    private String c;
    private String d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public static final a m = new a("PATH", 0);
        public static final a n = new a("QUERY", 1);
        private static final /* synthetic */ a[] o;
        private static final /* synthetic */ ll0 p;

        static {
            a[] d = d();
            o = d;
            p = ml0.a(d);
        }

        private a(String str, int i) {
        }

        private static final /* synthetic */ a[] d() {
            return new a[]{m, n};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) o.clone();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    public fg2(j91 j91Var) {
        k61.e(j91Var, "serializer");
        this.c = "";
        this.d = "";
        this.a = j91Var;
        this.b = j91Var.a().a();
    }

    private final void a(String str) {
        this.c += '/' + str;
    }

    private final void b(String str, String str2) {
        this.d += (this.d.length() == 0 ? "?" : "&") + str + '=' + str2;
    }

    private final a e(int i, ur1 ur1Var) {
        return ((ur1Var instanceof f20) || this.a.a().g(i)) ? a.n : a.m;
    }

    public final void c(int i, String str, ur1 ur1Var, List list) {
        k61.e(str, "name");
        k61.e(ur1Var, "type");
        k61.e(list, "value");
        int i2 = b.a[e(i, ur1Var).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new yv1();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b(str, (String) it.next());
            }
            return;
        }
        if (list.size() == 1) {
            a((String) j20.T(list));
            return;
        }
        throw new IllegalArgumentException(("Expected one value for argument " + str + ", found " + list.size() + "values instead.").toString());
    }

    public final String d() {
        return this.b + this.c + this.d;
    }
}
