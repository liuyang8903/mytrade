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
public final class o74 {
    public static final o74 p;
    public static final o74 q;
    public static final o74 r;
    public static final o74 s;
    public static final o74 t;
    public static final o74 u;
    public static final o74 v;
    public static final o74 w;
    public static final o74 x;
    public static final o74 y;
    private static final /* synthetic */ o74[] z;
    private final Class m;
    private final Class n;
    private final Object o;

    static {
        o74 o74Var = new o74("VOID", 0, Void.class, Void.class, null);
        p = o74Var;
        Class cls = Integer.TYPE;
        o74 o74Var2 = new o74("INT", 1, cls, Integer.class, 0);
        q = o74Var2;
        o74 o74Var3 = new o74("LONG", 2, Long.TYPE, Long.class, 0L);
        r = o74Var3;
        o74 o74Var4 = new o74("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        s = o74Var4;
        o74 o74Var5 = new o74("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        t = o74Var5;
        o74 o74Var6 = new o74("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        u = o74Var6;
        o74 o74Var7 = new o74("STRING", 6, String.class, String.class, "");
        v = o74Var7;
        o74 o74Var8 = new o74("BYTE_STRING", 7, e64.class, e64.class, e64.n);
        w = o74Var8;
        o74 o74Var9 = new o74("ENUM", 8, cls, Integer.class, null);
        x = o74Var9;
        o74 o74Var10 = new o74("MESSAGE", 9, Object.class, Object.class, null);
        y = o74Var10;
        z = new o74[]{o74Var, o74Var2, o74Var3, o74Var4, o74Var5, o74Var6, o74Var7, o74Var8, o74Var9, o74Var10};
    }

    private o74(String str, int i, Class cls, Class cls2, Object obj) {
        this.m = cls;
        this.n = cls2;
        this.o = obj;
    }

    public static o74[] values() {
        return (o74[]) z.clone();
    }

    public final Class d() {
        return this.n;
    }
}
