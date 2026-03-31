package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface b43 extends m32 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final a m = new a("DEFERRED", 0);
        public static final a n = new a("IMMEDIATE", 1);
        public static final a o = new a("EXCLUSIVE", 2);
        private static final /* synthetic */ a[] p;
        private static final /* synthetic */ ll0 q;

        static {
            a[] d = d();
            p = d;
            q = ml0.a(d);
        }

        private a(String str, int i) {
        }

        private static final /* synthetic */ a[] d() {
            return new a[]{m, n, o};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) p.clone();
        }
    }

    Object a(s80 s80Var);

    Object d(a aVar, bw0 bw0Var, s80 s80Var);
}
