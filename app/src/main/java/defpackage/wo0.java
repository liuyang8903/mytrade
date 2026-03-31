package defpackage;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'r' uses external variables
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
public final class wo0 {
    public static final wo0 A;
    public static final wo0 B;
    public static final wo0 C;
    public static final wo0 D;
    public static final wo0 E;
    public static final wo0 F;
    public static final wo0 G;
    public static final wo0 H;
    public static final wo0 I;
    public static final wo0 J;
    public static final wo0 K;
    public static final wo0 L;
    public static final wo0 M;
    public static final wo0 N;
    public static final wo0 O;
    public static final wo0 P;
    public static final wo0 Q;
    public static final wo0 R;
    public static final wo0 S;
    public static final wo0 T;
    public static final wo0 U;
    public static final wo0 V;
    public static final wo0 W;
    public static final wo0 X;
    public static final wo0 Y;
    public static final wo0 Z;
    public static final wo0 a0;
    public static final wo0 b0;
    public static final wo0 c0;
    public static final wo0 d0;
    public static final wo0 e0;
    public static final wo0 f0;
    public static final wo0 g0;
    public static final wo0 h0;
    public static final wo0 i0;
    public static final wo0 j0;
    public static final wo0 k0;
    public static final wo0 l0;
    public static final wo0 m0;
    public static final wo0 n0;
    public static final wo0 o0;
    public static final wo0 p0;
    private static final wo0[] q0;
    public static final wo0 r;
    private static final Type[] r0;
    public static final wo0 s;
    private static final /* synthetic */ wo0[] s0;
    public static final wo0 t;
    public static final wo0 u;
    public static final wo0 v;
    public static final wo0 w;
    public static final wo0 x;
    public static final wo0 y;
    public static final wo0 z;
    private final j71 m;
    private final int n;
    private final b o;
    private final Class p;
    private final boolean q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[j71.values().length];
            b = iArr;
            try {
                iArr[j71.w.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[j71.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[j71.v.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean m;

        b(boolean z) {
            this.m = z;
        }
    }

    static {
        b bVar = b.SCALAR;
        j71 j71Var = j71.t;
        wo0 wo0Var = new wo0("DOUBLE", 0, 0, bVar, j71Var);
        r = wo0Var;
        j71 j71Var2 = j71.s;
        wo0 wo0Var2 = new wo0("FLOAT", 1, 1, bVar, j71Var2);
        s = wo0Var2;
        j71 j71Var3 = j71.r;
        wo0 wo0Var3 = new wo0("INT64", 2, 2, bVar, j71Var3);
        t = wo0Var3;
        wo0 wo0Var4 = new wo0("UINT64", 3, 3, bVar, j71Var3);
        u = wo0Var4;
        j71 j71Var4 = j71.q;
        wo0 wo0Var5 = new wo0("INT32", 4, 4, bVar, j71Var4);
        v = wo0Var5;
        wo0 wo0Var6 = new wo0("FIXED64", 5, 5, bVar, j71Var3);
        w = wo0Var6;
        wo0 wo0Var7 = new wo0("FIXED32", 6, 6, bVar, j71Var4);
        x = wo0Var7;
        j71 j71Var5 = j71.u;
        wo0 wo0Var8 = new wo0("BOOL", 7, 7, bVar, j71Var5);
        y = wo0Var8;
        j71 j71Var6 = j71.v;
        wo0 wo0Var9 = new wo0("STRING", 8, 8, bVar, j71Var6);
        z = wo0Var9;
        j71 j71Var7 = j71.y;
        wo0 wo0Var10 = new wo0("MESSAGE", 9, 9, bVar, j71Var7);
        A = wo0Var10;
        j71 j71Var8 = j71.w;
        wo0 wo0Var11 = new wo0("BYTES", 10, 10, bVar, j71Var8);
        B = wo0Var11;
        wo0 wo0Var12 = new wo0("UINT32", 11, 11, bVar, j71Var4);
        C = wo0Var12;
        j71 j71Var9 = j71.x;
        wo0 wo0Var13 = new wo0("ENUM", 12, 12, bVar, j71Var9);
        D = wo0Var13;
        wo0 wo0Var14 = new wo0("SFIXED32", 13, 13, bVar, j71Var4);
        E = wo0Var14;
        wo0 wo0Var15 = new wo0("SFIXED64", 14, 14, bVar, j71Var3);
        F = wo0Var15;
        wo0 wo0Var16 = new wo0("SINT32", 15, 15, bVar, j71Var4);
        G = wo0Var16;
        wo0 wo0Var17 = new wo0("SINT64", 16, 16, bVar, j71Var3);
        H = wo0Var17;
        wo0 wo0Var18 = new wo0("GROUP", 17, 17, bVar, j71Var7);
        I = wo0Var18;
        b bVar2 = b.VECTOR;
        wo0 wo0Var19 = new wo0("DOUBLE_LIST", 18, 18, bVar2, j71Var);
        J = wo0Var19;
        wo0 wo0Var20 = new wo0("FLOAT_LIST", 19, 19, bVar2, j71Var2);
        K = wo0Var20;
        wo0 wo0Var21 = new wo0("INT64_LIST", 20, 20, bVar2, j71Var3);
        L = wo0Var21;
        wo0 wo0Var22 = new wo0("UINT64_LIST", 21, 21, bVar2, j71Var3);
        M = wo0Var22;
        wo0 wo0Var23 = new wo0("INT32_LIST", 22, 22, bVar2, j71Var4);
        N = wo0Var23;
        wo0 wo0Var24 = new wo0("FIXED64_LIST", 23, 23, bVar2, j71Var3);
        O = wo0Var24;
        wo0 wo0Var25 = new wo0("FIXED32_LIST", 24, 24, bVar2, j71Var4);
        P = wo0Var25;
        wo0 wo0Var26 = new wo0("BOOL_LIST", 25, 25, bVar2, j71Var5);
        Q = wo0Var26;
        wo0 wo0Var27 = new wo0("STRING_LIST", 26, 26, bVar2, j71Var6);
        R = wo0Var27;
        wo0 wo0Var28 = new wo0("MESSAGE_LIST", 27, 27, bVar2, j71Var7);
        S = wo0Var28;
        wo0 wo0Var29 = new wo0("BYTES_LIST", 28, 28, bVar2, j71Var8);
        T = wo0Var29;
        wo0 wo0Var30 = new wo0("UINT32_LIST", 29, 29, bVar2, j71Var4);
        U = wo0Var30;
        wo0 wo0Var31 = new wo0("ENUM_LIST", 30, 30, bVar2, j71Var9);
        V = wo0Var31;
        wo0 wo0Var32 = new wo0("SFIXED32_LIST", 31, 31, bVar2, j71Var4);
        W = wo0Var32;
        wo0 wo0Var33 = new wo0("SFIXED64_LIST", 32, 32, bVar2, j71Var3);
        X = wo0Var33;
        wo0 wo0Var34 = new wo0("SINT32_LIST", 33, 33, bVar2, j71Var4);
        Y = wo0Var34;
        wo0 wo0Var35 = new wo0("SINT64_LIST", 34, 34, bVar2, j71Var3);
        Z = wo0Var35;
        b bVar3 = b.PACKED_VECTOR;
        wo0 wo0Var36 = new wo0("DOUBLE_LIST_PACKED", 35, 35, bVar3, j71Var);
        a0 = wo0Var36;
        wo0 wo0Var37 = new wo0("FLOAT_LIST_PACKED", 36, 36, bVar3, j71Var2);
        b0 = wo0Var37;
        wo0 wo0Var38 = new wo0("INT64_LIST_PACKED", 37, 37, bVar3, j71Var3);
        c0 = wo0Var38;
        wo0 wo0Var39 = new wo0("UINT64_LIST_PACKED", 38, 38, bVar3, j71Var3);
        d0 = wo0Var39;
        wo0 wo0Var40 = new wo0("INT32_LIST_PACKED", 39, 39, bVar3, j71Var4);
        e0 = wo0Var40;
        wo0 wo0Var41 = new wo0("FIXED64_LIST_PACKED", 40, 40, bVar3, j71Var3);
        f0 = wo0Var41;
        wo0 wo0Var42 = new wo0("FIXED32_LIST_PACKED", 41, 41, bVar3, j71Var4);
        g0 = wo0Var42;
        wo0 wo0Var43 = new wo0("BOOL_LIST_PACKED", 42, 42, bVar3, j71Var5);
        h0 = wo0Var43;
        wo0 wo0Var44 = new wo0("UINT32_LIST_PACKED", 43, 43, bVar3, j71Var4);
        i0 = wo0Var44;
        wo0 wo0Var45 = new wo0("ENUM_LIST_PACKED", 44, 44, bVar3, j71Var9);
        j0 = wo0Var45;
        wo0 wo0Var46 = new wo0("SFIXED32_LIST_PACKED", 45, 45, bVar3, j71Var4);
        k0 = wo0Var46;
        wo0 wo0Var47 = new wo0("SFIXED64_LIST_PACKED", 46, 46, bVar3, j71Var3);
        l0 = wo0Var47;
        wo0 wo0Var48 = new wo0("SINT32_LIST_PACKED", 47, 47, bVar3, j71Var4);
        m0 = wo0Var48;
        wo0 wo0Var49 = new wo0("SINT64_LIST_PACKED", 48, 48, bVar3, j71Var3);
        n0 = wo0Var49;
        wo0 wo0Var50 = new wo0("GROUP_LIST", 49, 49, bVar2, j71Var7);
        o0 = wo0Var50;
        wo0 wo0Var51 = new wo0("MAP", 50, 50, b.MAP, j71.p);
        p0 = wo0Var51;
        s0 = new wo0[]{wo0Var, wo0Var2, wo0Var3, wo0Var4, wo0Var5, wo0Var6, wo0Var7, wo0Var8, wo0Var9, wo0Var10, wo0Var11, wo0Var12, wo0Var13, wo0Var14, wo0Var15, wo0Var16, wo0Var17, wo0Var18, wo0Var19, wo0Var20, wo0Var21, wo0Var22, wo0Var23, wo0Var24, wo0Var25, wo0Var26, wo0Var27, wo0Var28, wo0Var29, wo0Var30, wo0Var31, wo0Var32, wo0Var33, wo0Var34, wo0Var35, wo0Var36, wo0Var37, wo0Var38, wo0Var39, wo0Var40, wo0Var41, wo0Var42, wo0Var43, wo0Var44, wo0Var45, wo0Var46, wo0Var47, wo0Var48, wo0Var49, wo0Var50, wo0Var51};
        r0 = new Type[0];
        wo0[] values = values();
        q0 = new wo0[values.length];
        for (wo0 wo0Var52 : values) {
            q0[wo0Var52.n] = wo0Var52;
        }
    }

    private wo0(String str, int i, int i2, b bVar, j71 j71Var) {
        int i3;
        this.n = i2;
        this.o = bVar;
        this.m = j71Var;
        int i4 = a.a[bVar.ordinal()];
        if (i4 == 1) {
            this.p = j71Var.d();
        } else if (i4 != 2) {
            this.p = null;
        } else {
            this.p = j71Var.d();
        }
        this.q = (bVar != b.SCALAR || (i3 = a.b[j71Var.ordinal()]) == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    public static wo0 valueOf(String str) {
        return (wo0) Enum.valueOf(wo0.class, str);
    }

    public static wo0[] values() {
        return (wo0[]) s0.clone();
    }

    public int d() {
        return this.n;
    }
}
