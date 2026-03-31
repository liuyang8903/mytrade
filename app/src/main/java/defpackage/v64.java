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
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v64 {
    public static final v64 A;
    public static final v64 B;
    public static final v64 C;
    public static final v64 D;
    public static final v64 E;
    public static final v64 F;
    public static final v64 G;
    public static final v64 H;
    public static final v64 I;
    public static final v64 J;
    public static final v64 K;
    public static final v64 L;
    public static final v64 M;
    public static final v64 N;
    public static final v64 O;
    public static final v64 P;
    public static final v64 Q;
    public static final v64 R;
    public static final v64 S;
    public static final v64 T;
    public static final v64 U;
    public static final v64 V;
    public static final v64 W;
    public static final v64 X;
    public static final v64 Y;
    public static final v64 Z;
    public static final v64 a0;
    public static final v64 b0;
    public static final v64 c0;
    public static final v64 d0;
    public static final v64 e0;
    public static final v64 f0;
    public static final v64 g0;
    public static final v64 h0;
    public static final v64 i0;
    public static final v64 j0;
    public static final v64 k0;
    public static final v64 l0;
    public static final v64 m0;
    public static final v64 n0;
    private static final v64[] o0;
    public static final v64 p;
    private static final /* synthetic */ v64[] p0;
    public static final v64 q;
    public static final v64 r;
    public static final v64 s;
    public static final v64 t;
    public static final v64 u;
    public static final v64 v;
    public static final v64 w;
    public static final v64 x;
    public static final v64 y;
    public static final v64 z;
    private final o74 m;
    private final int n;
    private final Class o;

    static {
        o74 o74Var = o74.t;
        v64 v64Var = new v64("DOUBLE", 0, 0, 1, o74Var);
        p = v64Var;
        o74 o74Var2 = o74.s;
        v64 v64Var2 = new v64("FLOAT", 1, 1, 1, o74Var2);
        q = v64Var2;
        o74 o74Var3 = o74.r;
        v64 v64Var3 = new v64("INT64", 2, 2, 1, o74Var3);
        r = v64Var3;
        v64 v64Var4 = new v64("UINT64", 3, 3, 1, o74Var3);
        s = v64Var4;
        o74 o74Var4 = o74.q;
        v64 v64Var5 = new v64("INT32", 4, 4, 1, o74Var4);
        t = v64Var5;
        v64 v64Var6 = new v64("FIXED64", 5, 5, 1, o74Var3);
        u = v64Var6;
        v64 v64Var7 = new v64("FIXED32", 6, 6, 1, o74Var4);
        v = v64Var7;
        o74 o74Var5 = o74.u;
        v64 v64Var8 = new v64("BOOL", 7, 7, 1, o74Var5);
        w = v64Var8;
        o74 o74Var6 = o74.v;
        v64 v64Var9 = new v64("STRING", 8, 8, 1, o74Var6);
        x = v64Var9;
        o74 o74Var7 = o74.y;
        v64 v64Var10 = new v64("MESSAGE", 9, 9, 1, o74Var7);
        y = v64Var10;
        o74 o74Var8 = o74.w;
        v64 v64Var11 = new v64("BYTES", 10, 10, 1, o74Var8);
        z = v64Var11;
        v64 v64Var12 = new v64("UINT32", 11, 11, 1, o74Var4);
        A = v64Var12;
        o74 o74Var9 = o74.x;
        v64 v64Var13 = new v64("ENUM", 12, 12, 1, o74Var9);
        B = v64Var13;
        v64 v64Var14 = new v64("SFIXED32", 13, 13, 1, o74Var4);
        C = v64Var14;
        v64 v64Var15 = new v64("SFIXED64", 14, 14, 1, o74Var3);
        D = v64Var15;
        v64 v64Var16 = new v64("SINT32", 15, 15, 1, o74Var4);
        E = v64Var16;
        v64 v64Var17 = new v64("SINT64", 16, 16, 1, o74Var3);
        F = v64Var17;
        v64 v64Var18 = new v64("GROUP", 17, 17, 1, o74Var7);
        G = v64Var18;
        v64 v64Var19 = new v64("DOUBLE_LIST", 18, 18, 2, o74Var);
        H = v64Var19;
        v64 v64Var20 = new v64("FLOAT_LIST", 19, 19, 2, o74Var2);
        I = v64Var20;
        v64 v64Var21 = new v64("INT64_LIST", 20, 20, 2, o74Var3);
        J = v64Var21;
        v64 v64Var22 = new v64("UINT64_LIST", 21, 21, 2, o74Var3);
        K = v64Var22;
        v64 v64Var23 = new v64("INT32_LIST", 22, 22, 2, o74Var4);
        L = v64Var23;
        v64 v64Var24 = new v64("FIXED64_LIST", 23, 23, 2, o74Var3);
        M = v64Var24;
        v64 v64Var25 = new v64("FIXED32_LIST", 24, 24, 2, o74Var4);
        N = v64Var25;
        v64 v64Var26 = new v64("BOOL_LIST", 25, 25, 2, o74Var5);
        O = v64Var26;
        v64 v64Var27 = new v64("STRING_LIST", 26, 26, 2, o74Var6);
        P = v64Var27;
        v64 v64Var28 = new v64("MESSAGE_LIST", 27, 27, 2, o74Var7);
        Q = v64Var28;
        v64 v64Var29 = new v64("BYTES_LIST", 28, 28, 2, o74Var8);
        R = v64Var29;
        v64 v64Var30 = new v64("UINT32_LIST", 29, 29, 2, o74Var4);
        S = v64Var30;
        v64 v64Var31 = new v64("ENUM_LIST", 30, 30, 2, o74Var9);
        T = v64Var31;
        v64 v64Var32 = new v64("SFIXED32_LIST", 31, 31, 2, o74Var4);
        U = v64Var32;
        v64 v64Var33 = new v64("SFIXED64_LIST", 32, 32, 2, o74Var3);
        V = v64Var33;
        v64 v64Var34 = new v64("SINT32_LIST", 33, 33, 2, o74Var4);
        W = v64Var34;
        v64 v64Var35 = new v64("SINT64_LIST", 34, 34, 2, o74Var3);
        X = v64Var35;
        v64 v64Var36 = new v64("DOUBLE_LIST_PACKED", 35, 35, 3, o74Var);
        Y = v64Var36;
        v64 v64Var37 = new v64("FLOAT_LIST_PACKED", 36, 36, 3, o74Var2);
        Z = v64Var37;
        v64 v64Var38 = new v64("INT64_LIST_PACKED", 37, 37, 3, o74Var3);
        a0 = v64Var38;
        v64 v64Var39 = new v64("UINT64_LIST_PACKED", 38, 38, 3, o74Var3);
        b0 = v64Var39;
        v64 v64Var40 = new v64("INT32_LIST_PACKED", 39, 39, 3, o74Var4);
        c0 = v64Var40;
        v64 v64Var41 = new v64("FIXED64_LIST_PACKED", 40, 40, 3, o74Var3);
        d0 = v64Var41;
        v64 v64Var42 = new v64("FIXED32_LIST_PACKED", 41, 41, 3, o74Var4);
        e0 = v64Var42;
        v64 v64Var43 = new v64("BOOL_LIST_PACKED", 42, 42, 3, o74Var5);
        f0 = v64Var43;
        v64 v64Var44 = new v64("UINT32_LIST_PACKED", 43, 43, 3, o74Var4);
        g0 = v64Var44;
        v64 v64Var45 = new v64("ENUM_LIST_PACKED", 44, 44, 3, o74Var9);
        h0 = v64Var45;
        v64 v64Var46 = new v64("SFIXED32_LIST_PACKED", 45, 45, 3, o74Var4);
        i0 = v64Var46;
        v64 v64Var47 = new v64("SFIXED64_LIST_PACKED", 46, 46, 3, o74Var3);
        j0 = v64Var47;
        v64 v64Var48 = new v64("SINT32_LIST_PACKED", 47, 47, 3, o74Var4);
        k0 = v64Var48;
        v64 v64Var49 = new v64("SINT64_LIST_PACKED", 48, 48, 3, o74Var3);
        l0 = v64Var49;
        v64 v64Var50 = new v64("GROUP_LIST", 49, 49, 2, o74Var7);
        m0 = v64Var50;
        v64 v64Var51 = new v64("MAP", 50, 50, 4, o74.p);
        n0 = v64Var51;
        p0 = new v64[]{v64Var, v64Var2, v64Var3, v64Var4, v64Var5, v64Var6, v64Var7, v64Var8, v64Var9, v64Var10, v64Var11, v64Var12, v64Var13, v64Var14, v64Var15, v64Var16, v64Var17, v64Var18, v64Var19, v64Var20, v64Var21, v64Var22, v64Var23, v64Var24, v64Var25, v64Var26, v64Var27, v64Var28, v64Var29, v64Var30, v64Var31, v64Var32, v64Var33, v64Var34, v64Var35, v64Var36, v64Var37, v64Var38, v64Var39, v64Var40, v64Var41, v64Var42, v64Var43, v64Var44, v64Var45, v64Var46, v64Var47, v64Var48, v64Var49, v64Var50, v64Var51};
        v64[] values = values();
        o0 = new v64[values.length];
        for (v64 v64Var52 : values) {
            o0[v64Var52.n] = v64Var52;
        }
    }

    private v64(String str, int i, int i2, int i3, o74 o74Var) {
        this.n = i2;
        this.m = o74Var;
        o74 o74Var2 = o74.p;
        int i4 = i3 - 1;
        if (i4 == 1) {
            this.o = o74Var.d();
        } else if (i4 != 3) {
            this.o = null;
        } else {
            this.o = o74Var.d();
        }
        if (i3 == 1) {
            o74Var.ordinal();
        }
    }

    public static v64[] values() {
        return (v64[]) p0.clone();
    }

    public final int d() {
        return this.n;
    }
}
