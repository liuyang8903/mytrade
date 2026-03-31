package defpackage;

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
/* loaded from: classes.dex */
public final class j71 {
    public static final j71 p;
    public static final j71 q;
    public static final j71 r;
    public static final j71 s;
    public static final j71 t;
    public static final j71 u;
    public static final j71 v;
    public static final j71 w;
    public static final j71 x;
    public static final j71 y;
    private static final /* synthetic */ j71[] z;
    private final Class m;
    private final Class n;
    private final Object o;

    static {
        j71 j71Var = new j71("VOID", 0, Void.class, Void.class, null);
        p = j71Var;
        Class cls = Integer.TYPE;
        j71 j71Var2 = new j71("INT", 1, cls, Integer.class, 0);
        q = j71Var2;
        j71 j71Var3 = new j71("LONG", 2, Long.TYPE, Long.class, 0L);
        r = j71Var3;
        j71 j71Var4 = new j71("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        s = j71Var4;
        j71 j71Var5 = new j71("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        t = j71Var5;
        j71 j71Var6 = new j71("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        u = j71Var6;
        j71 j71Var7 = new j71("STRING", 6, String.class, String.class, "");
        v = j71Var7;
        j71 j71Var8 = new j71("BYTE_STRING", 7, ni.class, ni.class, ni.n);
        w = j71Var8;
        j71 j71Var9 = new j71("ENUM", 8, cls, Integer.class, null);
        x = j71Var9;
        j71 j71Var10 = new j71("MESSAGE", 9, Object.class, Object.class, null);
        y = j71Var10;
        z = new j71[]{j71Var, j71Var2, j71Var3, j71Var4, j71Var5, j71Var6, j71Var7, j71Var8, j71Var9, j71Var10};
    }

    private j71(String str, int i, Class cls, Class cls2, Object obj) {
        this.m = cls;
        this.n = cls2;
        this.o = obj;
    }

    public static j71 valueOf(String str) {
        return (j71) Enum.valueOf(j71.class, str);
    }

    public static j71[] values() {
        return (j71[]) z.clone();
    }

    public Class d() {
        return this.n;
    }
}
