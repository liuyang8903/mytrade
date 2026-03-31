package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pg3 {
    static final int a = c(1, 3);
    static final int b = c(1, 4);
    static final int c = c(2, 0);
    static final int d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'q' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b {
        public static final b A;
        public static final b B;
        public static final b C;
        public static final b D;
        public static final b E;
        public static final b F;
        private static final /* synthetic */ b[] G;
        public static final b o;
        public static final b p;
        public static final b q;
        public static final b r;
        public static final b s;
        public static final b t;
        public static final b u;
        public static final b v;
        public static final b w;
        public static final b x;
        public static final b y;
        public static final b z;
        private final c m;
        private final int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        enum a extends b {
            a(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: pg3$b$b, reason: collision with other inner class name */
        enum C0161b extends b {
            C0161b(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        enum c extends b {
            c(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        enum d extends b {
            d(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            o = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            p = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            q = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            r = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            s = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            t = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            u = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            v = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            w = aVar;
            c cVar3 = c.MESSAGE;
            C0161b c0161b = new C0161b("GROUP", 9, cVar3, 3);
            x = c0161b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            y = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            z = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            A = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            B = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            C = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            D = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            E = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            F = bVar14;
            G = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0161b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) G.clone();
        }

        public c d() {
            return this.m;
        }

        public int e() {
            return this.n;
        }

        private b(String str, int i, c cVar, int i2) {
            this.m = cVar;
            this.n = i2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ni.n),
        ENUM(null),
        MESSAGE(null);

        private final Object m;

        c(Object obj) {
            this.m = obj;
        }
    }

    public static int a(int i) {
        return i >>> 3;
    }

    public static int b(int i) {
        return i & 7;
    }

    static int c(int i, int i2) {
        return (i << 3) | i2;
    }
}
