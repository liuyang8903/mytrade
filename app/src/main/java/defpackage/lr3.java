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
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lr3 {
    public static final lr3 p;
    public static final lr3 q;
    public static final lr3 r;
    public static final lr3 s;
    public static final lr3 t;
    public static final lr3 u;
    public static final lr3 v;
    public static final lr3 w;
    public static final lr3 x;
    public static final lr3 y;
    private static final /* synthetic */ lr3[] z;
    private final Class m;
    private final Class n;
    private final Object o;

    static {
        lr3 lr3Var = new lr3("VOID", 0, Void.class, Void.class, null);
        p = lr3Var;
        Class cls = Integer.TYPE;
        lr3 lr3Var2 = new lr3("INT", 1, cls, Integer.class, 0);
        q = lr3Var2;
        lr3 lr3Var3 = new lr3("LONG", 2, Long.TYPE, Long.class, 0L);
        r = lr3Var3;
        lr3 lr3Var4 = new lr3("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        s = lr3Var4;
        lr3 lr3Var5 = new lr3("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        t = lr3Var5;
        lr3 lr3Var6 = new lr3("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        u = lr3Var6;
        lr3 lr3Var7 = new lr3("STRING", 6, String.class, String.class, "");
        v = lr3Var7;
        lr3 lr3Var8 = new lr3("BYTE_STRING", 7, bq3.class, bq3.class, bq3.n);
        w = lr3Var8;
        lr3 lr3Var9 = new lr3("ENUM", 8, cls, Integer.class, null);
        x = lr3Var9;
        lr3 lr3Var10 = new lr3("MESSAGE", 9, Object.class, Object.class, null);
        y = lr3Var10;
        z = new lr3[]{lr3Var, lr3Var2, lr3Var3, lr3Var4, lr3Var5, lr3Var6, lr3Var7, lr3Var8, lr3Var9, lr3Var10};
    }

    private lr3(String str, int i, Class cls, Class cls2, Object obj) {
        this.m = cls;
        this.n = cls2;
        this.o = obj;
    }

    public static lr3[] values() {
        return (lr3[]) z.clone();
    }

    public final Class a() {
        return this.n;
    }
}
