package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'p' uses external variables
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
public final class sq3 {
    public static final sq3 A;
    public static final sq3 B;
    public static final sq3 C;
    public static final sq3 D;
    public static final sq3 E;
    public static final sq3 F;
    public static final sq3 G;
    public static final sq3 H;
    public static final sq3 I;
    public static final sq3 J;
    public static final sq3 K;
    public static final sq3 L;
    public static final sq3 M;
    public static final sq3 N;
    public static final sq3 O;
    public static final sq3 P;
    public static final sq3 Q;
    public static final sq3 R;
    public static final sq3 S;
    public static final sq3 T;
    public static final sq3 U;
    public static final sq3 V;
    public static final sq3 W;
    public static final sq3 X;
    public static final sq3 Y;
    public static final sq3 Z;
    public static final sq3 a0;
    public static final sq3 b0;
    public static final sq3 c0;
    public static final sq3 d0;
    public static final sq3 e0;
    public static final sq3 f0;
    public static final sq3 g0;
    public static final sq3 h0;
    public static final sq3 i0;
    public static final sq3 j0;
    public static final sq3 k0;
    public static final sq3 l0;
    public static final sq3 m0;
    public static final sq3 n0;
    private static final sq3[] o0;
    public static final sq3 p;
    private static final /* synthetic */ sq3[] p0;
    public static final sq3 q;
    public static final sq3 r;
    public static final sq3 s;
    public static final sq3 t;
    public static final sq3 u;
    public static final sq3 v;
    public static final sq3 w;
    public static final sq3 x;
    public static final sq3 y;
    public static final sq3 z;
    private final lr3 m;
    private final int n;
    private final Class o;

    static {
        lr3 lr3Var = lr3.t;
        sq3 sq3Var = new sq3("DOUBLE", 0, 0, 1, lr3Var);
        p = sq3Var;
        lr3 lr3Var2 = lr3.s;
        sq3 sq3Var2 = new sq3("FLOAT", 1, 1, 1, lr3Var2);
        q = sq3Var2;
        lr3 lr3Var3 = lr3.r;
        sq3 sq3Var3 = new sq3("INT64", 2, 2, 1, lr3Var3);
        r = sq3Var3;
        sq3 sq3Var4 = new sq3("UINT64", 3, 3, 1, lr3Var3);
        s = sq3Var4;
        lr3 lr3Var4 = lr3.q;
        sq3 sq3Var5 = new sq3("INT32", 4, 4, 1, lr3Var4);
        t = sq3Var5;
        sq3 sq3Var6 = new sq3("FIXED64", 5, 5, 1, lr3Var3);
        u = sq3Var6;
        sq3 sq3Var7 = new sq3("FIXED32", 6, 6, 1, lr3Var4);
        v = sq3Var7;
        lr3 lr3Var5 = lr3.u;
        sq3 sq3Var8 = new sq3("BOOL", 7, 7, 1, lr3Var5);
        w = sq3Var8;
        lr3 lr3Var6 = lr3.v;
        sq3 sq3Var9 = new sq3("STRING", 8, 8, 1, lr3Var6);
        x = sq3Var9;
        lr3 lr3Var7 = lr3.y;
        sq3 sq3Var10 = new sq3("MESSAGE", 9, 9, 1, lr3Var7);
        y = sq3Var10;
        lr3 lr3Var8 = lr3.w;
        sq3 sq3Var11 = new sq3("BYTES", 10, 10, 1, lr3Var8);
        z = sq3Var11;
        sq3 sq3Var12 = new sq3("UINT32", 11, 11, 1, lr3Var4);
        A = sq3Var12;
        lr3 lr3Var9 = lr3.x;
        sq3 sq3Var13 = new sq3("ENUM", 12, 12, 1, lr3Var9);
        B = sq3Var13;
        sq3 sq3Var14 = new sq3("SFIXED32", 13, 13, 1, lr3Var4);
        C = sq3Var14;
        sq3 sq3Var15 = new sq3("SFIXED64", 14, 14, 1, lr3Var3);
        D = sq3Var15;
        sq3 sq3Var16 = new sq3("SINT32", 15, 15, 1, lr3Var4);
        E = sq3Var16;
        sq3 sq3Var17 = new sq3("SINT64", 16, 16, 1, lr3Var3);
        F = sq3Var17;
        sq3 sq3Var18 = new sq3("GROUP", 17, 17, 1, lr3Var7);
        G = sq3Var18;
        sq3 sq3Var19 = new sq3("DOUBLE_LIST", 18, 18, 2, lr3Var);
        H = sq3Var19;
        sq3 sq3Var20 = new sq3("FLOAT_LIST", 19, 19, 2, lr3Var2);
        I = sq3Var20;
        sq3 sq3Var21 = new sq3("INT64_LIST", 20, 20, 2, lr3Var3);
        J = sq3Var21;
        sq3 sq3Var22 = new sq3("UINT64_LIST", 21, 21, 2, lr3Var3);
        K = sq3Var22;
        sq3 sq3Var23 = new sq3("INT32_LIST", 22, 22, 2, lr3Var4);
        L = sq3Var23;
        sq3 sq3Var24 = new sq3("FIXED64_LIST", 23, 23, 2, lr3Var3);
        M = sq3Var24;
        sq3 sq3Var25 = new sq3("FIXED32_LIST", 24, 24, 2, lr3Var4);
        N = sq3Var25;
        sq3 sq3Var26 = new sq3("BOOL_LIST", 25, 25, 2, lr3Var5);
        O = sq3Var26;
        sq3 sq3Var27 = new sq3("STRING_LIST", 26, 26, 2, lr3Var6);
        P = sq3Var27;
        sq3 sq3Var28 = new sq3("MESSAGE_LIST", 27, 27, 2, lr3Var7);
        Q = sq3Var28;
        sq3 sq3Var29 = new sq3("BYTES_LIST", 28, 28, 2, lr3Var8);
        R = sq3Var29;
        sq3 sq3Var30 = new sq3("UINT32_LIST", 29, 29, 2, lr3Var4);
        S = sq3Var30;
        sq3 sq3Var31 = new sq3("ENUM_LIST", 30, 30, 2, lr3Var9);
        T = sq3Var31;
        sq3 sq3Var32 = new sq3("SFIXED32_LIST", 31, 31, 2, lr3Var4);
        U = sq3Var32;
        sq3 sq3Var33 = new sq3("SFIXED64_LIST", 32, 32, 2, lr3Var3);
        V = sq3Var33;
        sq3 sq3Var34 = new sq3("SINT32_LIST", 33, 33, 2, lr3Var4);
        W = sq3Var34;
        sq3 sq3Var35 = new sq3("SINT64_LIST", 34, 34, 2, lr3Var3);
        X = sq3Var35;
        sq3 sq3Var36 = new sq3("DOUBLE_LIST_PACKED", 35, 35, 3, lr3Var);
        Y = sq3Var36;
        sq3 sq3Var37 = new sq3("FLOAT_LIST_PACKED", 36, 36, 3, lr3Var2);
        Z = sq3Var37;
        sq3 sq3Var38 = new sq3("INT64_LIST_PACKED", 37, 37, 3, lr3Var3);
        a0 = sq3Var38;
        sq3 sq3Var39 = new sq3("UINT64_LIST_PACKED", 38, 38, 3, lr3Var3);
        b0 = sq3Var39;
        sq3 sq3Var40 = new sq3("INT32_LIST_PACKED", 39, 39, 3, lr3Var4);
        c0 = sq3Var40;
        sq3 sq3Var41 = new sq3("FIXED64_LIST_PACKED", 40, 40, 3, lr3Var3);
        d0 = sq3Var41;
        sq3 sq3Var42 = new sq3("FIXED32_LIST_PACKED", 41, 41, 3, lr3Var4);
        e0 = sq3Var42;
        sq3 sq3Var43 = new sq3("BOOL_LIST_PACKED", 42, 42, 3, lr3Var5);
        f0 = sq3Var43;
        sq3 sq3Var44 = new sq3("UINT32_LIST_PACKED", 43, 43, 3, lr3Var4);
        g0 = sq3Var44;
        sq3 sq3Var45 = new sq3("ENUM_LIST_PACKED", 44, 44, 3, lr3Var9);
        h0 = sq3Var45;
        sq3 sq3Var46 = new sq3("SFIXED32_LIST_PACKED", 45, 45, 3, lr3Var4);
        i0 = sq3Var46;
        sq3 sq3Var47 = new sq3("SFIXED64_LIST_PACKED", 46, 46, 3, lr3Var3);
        j0 = sq3Var47;
        sq3 sq3Var48 = new sq3("SINT32_LIST_PACKED", 47, 47, 3, lr3Var4);
        k0 = sq3Var48;
        sq3 sq3Var49 = new sq3("SINT64_LIST_PACKED", 48, 48, 3, lr3Var3);
        l0 = sq3Var49;
        sq3 sq3Var50 = new sq3("GROUP_LIST", 49, 49, 2, lr3Var7);
        m0 = sq3Var50;
        sq3 sq3Var51 = new sq3("MAP", 50, 50, 4, lr3.p);
        n0 = sq3Var51;
        p0 = new sq3[]{sq3Var, sq3Var2, sq3Var3, sq3Var4, sq3Var5, sq3Var6, sq3Var7, sq3Var8, sq3Var9, sq3Var10, sq3Var11, sq3Var12, sq3Var13, sq3Var14, sq3Var15, sq3Var16, sq3Var17, sq3Var18, sq3Var19, sq3Var20, sq3Var21, sq3Var22, sq3Var23, sq3Var24, sq3Var25, sq3Var26, sq3Var27, sq3Var28, sq3Var29, sq3Var30, sq3Var31, sq3Var32, sq3Var33, sq3Var34, sq3Var35, sq3Var36, sq3Var37, sq3Var38, sq3Var39, sq3Var40, sq3Var41, sq3Var42, sq3Var43, sq3Var44, sq3Var45, sq3Var46, sq3Var47, sq3Var48, sq3Var49, sq3Var50, sq3Var51};
        sq3[] values = values();
        o0 = new sq3[values.length];
        for (sq3 sq3Var52 : values) {
            o0[sq3Var52.n] = sq3Var52;
        }
    }

    private sq3(String str, int i, int i2, int i3, lr3 lr3Var) {
        this.n = i2;
        this.m = lr3Var;
        lr3 lr3Var2 = lr3.p;
        int i4 = i3 - 1;
        if (i4 == 1) {
            this.o = lr3Var.a();
        } else if (i4 != 3) {
            this.o = null;
        } else {
            this.o = lr3Var.a();
        }
        if (i3 == 1) {
            lr3Var.ordinal();
        }
    }

    public static sq3[] values() {
        return (sq3[]) p0.clone();
    }

    public final int a() {
        return this.n;
    }
}
