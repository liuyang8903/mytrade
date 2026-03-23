package defpackage;

import defpackage.h50;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class o50 {
    public static float F0 = 0.5f;
    public float[] A0;
    private boolean B;
    protected o50[] B0;
    protected o50[] C0;
    o50 D0;
    o50 E0;
    h50 K;
    public h50[] L;
    protected ArrayList M;
    private boolean[] N;
    public b[] O;
    public o50 P;
    int Q;
    int R;
    public float S;
    protected int T;
    protected int U;
    protected int V;
    int W;
    int X;
    protected int Y;
    protected int Z;
    int a0;
    protected int b0;
    public jj c;
    protected int c0;
    public jj d;
    float d0;
    float e0;
    private Object f0;
    private int g0;
    private int h0;
    private String i0;
    private String j0;
    int k0;
    int l0;
    int m0;
    int n0;
    boolean o0;
    boolean p0;
    boolean q0;
    boolean r0;
    boolean s0;
    boolean t0;
    public boolean u;
    boolean u0;
    public boolean v;
    boolean v0;
    int w0;
    int x0;
    boolean y0;
    boolean z0;
    public boolean a = false;
    public c03[] b = new c03[2];
    public pw0 e = new pw0(this);
    public fx2 f = new fx2(this);
    public boolean[] g = {true, true};
    public int[] h = {0, 0, 0, 0};
    boolean i = false;
    public int j = -1;
    public int k = -1;
    public int l = 0;
    public int m = 0;
    public int[] n = new int[2];
    public int o = 0;
    public int p = 0;
    public float q = 1.0f;
    public int r = 0;
    public int s = 0;
    public float t = 1.0f;
    int w = -1;
    float x = 1.0f;
    private int[] y = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float z = 0.0f;
    private boolean A = false;
    private boolean C = false;
    public h50 D = new h50(this, h50.b.LEFT);
    public h50 E = new h50(this, h50.b.TOP);
    public h50 F = new h50(this, h50.b.RIGHT);
    public h50 G = new h50(this, h50.b.BOTTOM);
    h50 H = new h50(this, h50.b.BASELINE);
    h50 I = new h50(this, h50.b.CENTER_X);
    h50 J = new h50(this, h50.b.CENTER_Y);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[h50.b.values().length];
            a = iArr2;
            try {
                iArr2[h50.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[h50.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[h50.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[h50.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[h50.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[h50.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[h50.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[h50.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[h50.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public o50() {
        h50 h50Var = new h50(this, h50.b.CENTER);
        this.K = h50Var;
        this.L = new h50[]{this.D, this.F, this.E, this.G, this.H, h50Var};
        this.M = new ArrayList();
        this.N = new boolean[2];
        b bVar = b.FIXED;
        this.O = new b[]{bVar, bVar};
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        float f = F0;
        this.d0 = f;
        this.e0 = f;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = null;
        this.j0 = null;
        this.u0 = false;
        this.v0 = false;
        this.w0 = 0;
        this.x0 = 0;
        this.A0 = new float[]{-1.0f, -1.0f};
        this.B0 = new o50[]{null, null};
        this.C0 = new o50[]{null, null};
        this.D0 = null;
        this.E0 = null;
        d();
    }

    private boolean V(int i) {
        h50 h50Var;
        h50 h50Var2;
        int i2 = i * 2;
        h50[] h50VarArr = this.L;
        h50 h50Var3 = h50VarArr[i2];
        h50 h50Var4 = h50Var3.d;
        return (h50Var4 == null || h50Var4.d == h50Var3 || (h50Var2 = (h50Var = h50VarArr[i2 + 1]).d) == null || h50Var2.d != h50Var) ? false : true;
    }

    private void d() {
        this.M.add(this.D);
        this.M.add(this.E);
        this.M.add(this.F);
        this.M.add(this.G);
        this.M.add(this.I);
        this.M.add(this.J);
        this.M.add(this.K);
        this.M.add(this.H);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0328, code lost:
    
        if ((r7 instanceof defpackage.tb) != false) goto L198;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0402 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h(defpackage.y61 r31, boolean r32, boolean r33, boolean r34, boolean r35, defpackage.pg2 r36, defpackage.pg2 r37, o50.b r38, boolean r39, defpackage.h50 r40, defpackage.h50 r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, int r51, int r52, int r53, int r54, float r55, boolean r56) {
        /*
            Method dump skipped, instructions count: 1091
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o50.h(y61, boolean, boolean, boolean, boolean, pg2, pg2, o50$b, boolean, h50, h50, int, int, int, int, float, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public int A() {
        h50 h50Var = this.D;
        int i = h50Var != null ? h50Var.e : 0;
        h50 h50Var2 = this.F;
        return h50Var2 != null ? i + h50Var2.e : i;
    }

    public void A0(int i, int i2) {
        this.V = i;
        int i3 = i2 - i;
        this.R = i3;
        int i4 = this.c0;
        if (i3 < i4) {
            this.R = i4;
        }
    }

    public int B(int i) {
        if (i == 0) {
            return Q();
        }
        if (i == 1) {
            return w();
        }
        return 0;
    }

    public void B0(b bVar) {
        this.O[1] = bVar;
    }

    public int C() {
        return this.y[1];
    }

    public void C0(int i, int i2, int i3, float f) {
        this.m = i;
        this.r = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.s = i3;
        this.t = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.m = 2;
    }

    public int D() {
        return this.y[0];
    }

    public void D0(float f) {
        this.A0[1] = f;
    }

    public int E() {
        return this.c0;
    }

    public void E0(int i) {
        this.h0 = i;
    }

    public int F() {
        return this.b0;
    }

    public void F0(int i) {
        this.Q = i;
        int i2 = this.b0;
        if (i < i2) {
            this.Q = i2;
        }
    }

    public o50 G(int i) {
        h50 h50Var;
        h50 h50Var2;
        if (i != 0) {
            if (i == 1 && (h50Var2 = (h50Var = this.G).d) != null && h50Var2.d == h50Var) {
                return h50Var2.b;
            }
            return null;
        }
        h50 h50Var3 = this.F;
        h50 h50Var4 = h50Var3.d;
        if (h50Var4 == null || h50Var4.d != h50Var3) {
            return null;
        }
        return h50Var4.b;
    }

    public void G0(int i) {
        this.U = i;
    }

    public o50 H() {
        return this.P;
    }

    public void H0(int i) {
        this.V = i;
    }

    public o50 I(int i) {
        h50 h50Var;
        h50 h50Var2;
        if (i != 0) {
            if (i == 1 && (h50Var2 = (h50Var = this.E).d) != null && h50Var2.d == h50Var) {
                return h50Var2.b;
            }
            return null;
        }
        h50 h50Var3 = this.D;
        h50 h50Var4 = h50Var3.d;
        if (h50Var4 == null || h50Var4.d != h50Var3) {
            return null;
        }
        return h50Var4.b;
    }

    public void I0(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.w == -1) {
            if (z3 && !z4) {
                this.w = 0;
            } else if (!z3 && z4) {
                this.w = 1;
                if (this.T == -1) {
                    this.x = 1.0f / this.x;
                }
            }
        }
        if (this.w == 0 && (!this.E.j() || !this.G.j())) {
            this.w = 1;
        } else if (this.w == 1 && (!this.D.j() || !this.F.j())) {
            this.w = 0;
        }
        if (this.w == -1 && (!this.E.j() || !this.G.j() || !this.D.j() || !this.F.j())) {
            if (this.E.j() && this.G.j()) {
                this.w = 0;
            } else if (this.D.j() && this.F.j()) {
                this.x = 1.0f / this.x;
                this.w = 1;
            }
        }
        if (this.w == -1) {
            int i = this.o;
            if (i > 0 && this.r == 0) {
                this.w = 0;
            } else {
                if (i != 0 || this.r <= 0) {
                    return;
                }
                this.x = 1.0f / this.x;
                this.w = 1;
            }
        }
    }

    public int J() {
        return R() + this.Q;
    }

    public void J0(boolean z, boolean z2) {
        int i;
        int i2;
        boolean k = z & this.e.k();
        boolean k2 = z2 & this.f.k();
        pw0 pw0Var = this.e;
        int i3 = pw0Var.h.g;
        fx2 fx2Var = this.f;
        int i4 = fx2Var.h.g;
        int i5 = pw0Var.i.g;
        int i6 = fx2Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (k) {
            this.U = i3;
        }
        if (k2) {
            this.V = i4;
        }
        if (this.h0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        if (k) {
            if (this.O[0] == b.FIXED && i8 < (i2 = this.Q)) {
                i8 = i2;
            }
            this.Q = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.Q = i10;
            }
        }
        if (k2) {
            if (this.O[1] == b.FIXED && i9 < (i = this.R)) {
                i9 = i;
            }
            this.R = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.R = i11;
            }
        }
    }

    public c03 K(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void K0(y61 y61Var) {
        int x = y61Var.x(this.D);
        int x2 = y61Var.x(this.E);
        int x3 = y61Var.x(this.F);
        int x4 = y61Var.x(this.G);
        pw0 pw0Var = this.e;
        tc0 tc0Var = pw0Var.h;
        if (tc0Var.j) {
            tc0 tc0Var2 = pw0Var.i;
            if (tc0Var2.j) {
                x = tc0Var.g;
                x3 = tc0Var2.g;
            }
        }
        fx2 fx2Var = this.f;
        tc0 tc0Var3 = fx2Var.h;
        if (tc0Var3.j) {
            tc0 tc0Var4 = fx2Var.i;
            if (tc0Var4.j) {
                x2 = tc0Var3.g;
                x4 = tc0Var4.g;
            }
        }
        int i = x4 - x2;
        if (x3 - x < 0 || i < 0 || x == Integer.MIN_VALUE || x == Integer.MAX_VALUE || x2 == Integer.MIN_VALUE || x2 == Integer.MAX_VALUE || x3 == Integer.MIN_VALUE || x3 == Integer.MAX_VALUE || x4 == Integer.MIN_VALUE || x4 == Integer.MAX_VALUE) {
            x = 0;
            x4 = 0;
            x2 = 0;
            x3 = 0;
        }
        g0(x, x2, x3, x4);
    }

    public float L() {
        return this.e0;
    }

    public int M() {
        return this.x0;
    }

    public b N() {
        return this.O[1];
    }

    public int O() {
        int i = this.D != null ? this.E.e : 0;
        return this.F != null ? i + this.G.e : i;
    }

    public int P() {
        return this.h0;
    }

    public int Q() {
        if (this.h0 == 8) {
            return 0;
        }
        return this.Q;
    }

    public int R() {
        o50 o50Var = this.P;
        return (o50Var == null || !(o50Var instanceof p50)) ? this.U : ((p50) o50Var).M0 + this.U;
    }

    public int S() {
        o50 o50Var = this.P;
        return (o50Var == null || !(o50Var instanceof p50)) ? this.V : ((p50) o50Var).N0 + this.V;
    }

    public boolean T() {
        return this.A;
    }

    public void U(h50.b bVar, o50 o50Var, h50.b bVar2, int i, int i2) {
        n(bVar).b(o50Var.n(bVar2), i, i2, true);
    }

    public boolean W() {
        h50 h50Var = this.D;
        h50 h50Var2 = h50Var.d;
        if (h50Var2 != null && h50Var2.d == h50Var) {
            return true;
        }
        h50 h50Var3 = this.F;
        h50 h50Var4 = h50Var3.d;
        return h50Var4 != null && h50Var4.d == h50Var3;
    }

    public boolean X() {
        return this.B;
    }

    public boolean Y() {
        h50 h50Var = this.E;
        h50 h50Var2 = h50Var.d;
        if (h50Var2 != null && h50Var2.d == h50Var) {
            return true;
        }
        h50 h50Var3 = this.G;
        h50 h50Var4 = h50Var3.d;
        return h50Var4 != null && h50Var4.d == h50Var3;
    }

    public void Z() {
        this.D.l();
        this.E.l();
        this.F.l();
        this.G.l();
        this.H.l();
        this.I.l();
        this.J.l();
        this.K.l();
        this.P = null;
        this.z = 0.0f;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        float f = F0;
        this.d0 = f;
        this.e0 = f;
        b[] bVarArr = this.O;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f0 = null;
        this.g0 = 0;
        this.h0 = 0;
        this.j0 = null;
        this.s0 = false;
        this.t0 = false;
        this.w0 = 0;
        this.x0 = 0;
        this.y0 = false;
        this.z0 = false;
        float[] fArr = this.A0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.j = -1;
        this.k = -1;
        int[] iArr = this.y;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.l = 0;
        this.m = 0;
        this.q = 1.0f;
        this.t = 1.0f;
        this.p = Integer.MAX_VALUE;
        this.s = Integer.MAX_VALUE;
        this.o = 0;
        this.r = 0;
        this.i = false;
        this.w = -1;
        this.x = 1.0f;
        this.u0 = false;
        this.v0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.C = false;
        boolean[] zArr2 = this.N;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void a0() {
        o50 H = H();
        if (H != null && (H instanceof p50) && ((p50) H()).Y0()) {
            return;
        }
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            ((h50) this.M.get(i)).l();
        }
    }

    public void b0(ai aiVar) {
        this.D.m(aiVar);
        this.E.m(aiVar);
        this.F.m(aiVar);
        this.G.m(aiVar);
        this.H.m(aiVar);
        this.K.m(aiVar);
        this.I.m(aiVar);
        this.J.m(aiVar);
    }

    public void c0(int i) {
        this.a0 = i;
        this.A = i > 0;
    }

    public void d0(Object obj) {
        this.f0 = obj;
    }

    boolean e() {
        return (this instanceof nz2) || (this instanceof mu0);
    }

    public void e0(String str) {
        this.i0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x022b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(defpackage.y61 r46) {
        /*
            Method dump skipped, instructions count: 1183
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o50.f(y61):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0087 -> B:31:0x0088). Please report as a decompilation issue!!! */
    public void f0(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.S = 0.0f;
            return;
        }
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i2 = -1;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            i2 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
            r3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(r3);
            if (substring2.length() > 0) {
                f = Float.parseFloat(substring2);
            }
            f = 0.0f;
        } else {
            String substring3 = str.substring(r3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f = i2 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f = 0.0f;
        }
        i = (f > i ? 1 : (f == i ? 0 : -1));
        if (i > 0) {
            this.S = f;
            this.T = i2;
        }
    }

    public boolean g() {
        return this.h0 != 8;
    }

    public void g0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.U = i;
        this.V = i2;
        if (this.h0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        b[] bVarArr = this.O;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.Q)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.R)) {
            i8 = i5;
        }
        this.Q = i7;
        this.R = i8;
        int i9 = this.c0;
        if (i8 < i9) {
            this.R = i9;
        }
        int i10 = this.b0;
        if (i7 < i10) {
            this.Q = i10;
        }
    }

    public void h0(boolean z) {
        this.A = z;
    }

    public void i(h50.b bVar, o50 o50Var, h50.b bVar2, int i) {
        h50.b bVar3;
        h50.b bVar4;
        boolean z;
        h50.b bVar5 = h50.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                h50.b bVar6 = h50.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == h50.b.RIGHT) {
                    i(bVar6, o50Var, bVar2, 0);
                    i(h50.b.RIGHT, o50Var, bVar2, 0);
                    n(bVar5).a(o50Var.n(bVar2), 0);
                    return;
                }
                h50.b bVar7 = h50.b.TOP;
                if (bVar2 == bVar7 || bVar2 == h50.b.BOTTOM) {
                    i(bVar7, o50Var, bVar2, 0);
                    i(h50.b.BOTTOM, o50Var, bVar2, 0);
                    n(bVar5).a(o50Var.n(bVar2), 0);
                    return;
                }
                return;
            }
            h50.b bVar8 = h50.b.LEFT;
            h50 n = n(bVar8);
            h50.b bVar9 = h50.b.RIGHT;
            h50 n2 = n(bVar9);
            h50.b bVar10 = h50.b.TOP;
            h50 n3 = n(bVar10);
            h50.b bVar11 = h50.b.BOTTOM;
            h50 n4 = n(bVar11);
            boolean z2 = true;
            if ((n == null || !n.j()) && (n2 == null || !n2.j())) {
                i(bVar8, o50Var, bVar8, 0);
                i(bVar9, o50Var, bVar9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((n3 == null || !n3.j()) && (n4 == null || !n4.j())) {
                i(bVar10, o50Var, bVar10, 0);
                i(bVar11, o50Var, bVar11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                n(bVar5).a(o50Var.n(bVar5), 0);
                return;
            }
            if (z) {
                h50.b bVar12 = h50.b.CENTER_X;
                n(bVar12).a(o50Var.n(bVar12), 0);
                return;
            } else {
                if (z2) {
                    h50.b bVar13 = h50.b.CENTER_Y;
                    n(bVar13).a(o50Var.n(bVar13), 0);
                    return;
                }
                return;
            }
        }
        h50.b bVar14 = h50.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = h50.b.LEFT) || bVar2 == h50.b.RIGHT)) {
            h50 n5 = n(bVar4);
            h50 n6 = o50Var.n(bVar2);
            h50 n7 = n(h50.b.RIGHT);
            n5.a(n6, 0);
            n7.a(n6, 0);
            n(bVar14).a(n6, 0);
            return;
        }
        h50.b bVar15 = h50.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = h50.b.TOP) || bVar2 == h50.b.BOTTOM)) {
            h50 n8 = o50Var.n(bVar2);
            n(bVar3).a(n8, 0);
            n(h50.b.BOTTOM).a(n8, 0);
            n(bVar15).a(n8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            h50.b bVar16 = h50.b.LEFT;
            n(bVar16).a(o50Var.n(bVar16), 0);
            h50.b bVar17 = h50.b.RIGHT;
            n(bVar17).a(o50Var.n(bVar17), 0);
            n(bVar14).a(o50Var.n(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            h50.b bVar18 = h50.b.TOP;
            n(bVar18).a(o50Var.n(bVar18), 0);
            h50.b bVar19 = h50.b.BOTTOM;
            n(bVar19).a(o50Var.n(bVar19), 0);
            n(bVar15).a(o50Var.n(bVar2), 0);
            return;
        }
        h50 n9 = n(bVar);
        h50 n10 = o50Var.n(bVar2);
        if (n9.k(n10)) {
            h50.b bVar20 = h50.b.BASELINE;
            if (bVar == bVar20) {
                h50 n11 = n(h50.b.TOP);
                h50 n12 = n(h50.b.BOTTOM);
                if (n11 != null) {
                    n11.l();
                }
                if (n12 != null) {
                    n12.l();
                }
                i = 0;
            } else if (bVar == h50.b.TOP || bVar == h50.b.BOTTOM) {
                h50 n13 = n(bVar20);
                if (n13 != null) {
                    n13.l();
                }
                h50 n14 = n(bVar5);
                if (n14.g() != n10) {
                    n14.l();
                }
                h50 d = n(bVar).d();
                h50 n15 = n(bVar15);
                if (n15.j()) {
                    d.l();
                    n15.l();
                }
            } else if (bVar == h50.b.LEFT || bVar == h50.b.RIGHT) {
                h50 n16 = n(bVar5);
                if (n16.g() != n10) {
                    n16.l();
                }
                h50 d2 = n(bVar).d();
                h50 n17 = n(bVar14);
                if (n17.j()) {
                    d2.l();
                    n17.l();
                }
            }
            n9.a(n10, i);
        }
    }

    public void i0(int i) {
        this.R = i;
        int i2 = this.c0;
        if (i < i2) {
            this.R = i2;
        }
    }

    public void j(h50 h50Var, h50 h50Var2, int i) {
        if (h50Var.e() == this) {
            i(h50Var.h(), h50Var2.e(), h50Var2.h(), i);
        }
    }

    public void j0(float f) {
        this.d0 = f;
    }

    public void k(o50 o50Var, float f, int i) {
        h50.b bVar = h50.b.CENTER;
        U(bVar, o50Var, bVar, i, 0);
        this.z = f;
    }

    public void k0(int i) {
        this.w0 = i;
    }

    public void l(o50 o50Var, HashMap hashMap) {
        this.j = o50Var.j;
        this.k = o50Var.k;
        this.l = o50Var.l;
        this.m = o50Var.m;
        int[] iArr = this.n;
        int[] iArr2 = o50Var.n;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.o = o50Var.o;
        this.p = o50Var.p;
        this.r = o50Var.r;
        this.s = o50Var.s;
        this.t = o50Var.t;
        this.u = o50Var.u;
        this.v = o50Var.v;
        this.w = o50Var.w;
        this.x = o50Var.x;
        int[] iArr3 = o50Var.y;
        this.y = Arrays.copyOf(iArr3, iArr3.length);
        this.z = o50Var.z;
        this.A = o50Var.A;
        this.B = o50Var.B;
        this.D.l();
        this.E.l();
        this.F.l();
        this.G.l();
        this.H.l();
        this.I.l();
        this.J.l();
        this.K.l();
        this.O = (b[]) Arrays.copyOf(this.O, 2);
        this.P = this.P == null ? null : (o50) hashMap.get(o50Var.P);
        this.Q = o50Var.Q;
        this.R = o50Var.R;
        this.S = o50Var.S;
        this.T = o50Var.T;
        this.U = o50Var.U;
        this.V = o50Var.V;
        this.W = o50Var.W;
        this.X = o50Var.X;
        this.Y = o50Var.Y;
        this.Z = o50Var.Z;
        this.a0 = o50Var.a0;
        this.b0 = o50Var.b0;
        this.c0 = o50Var.c0;
        this.d0 = o50Var.d0;
        this.e0 = o50Var.e0;
        this.f0 = o50Var.f0;
        this.g0 = o50Var.g0;
        this.h0 = o50Var.h0;
        this.i0 = o50Var.i0;
        this.j0 = o50Var.j0;
        this.k0 = o50Var.k0;
        this.l0 = o50Var.l0;
        this.m0 = o50Var.m0;
        this.n0 = o50Var.n0;
        this.o0 = o50Var.o0;
        this.p0 = o50Var.p0;
        this.q0 = o50Var.q0;
        this.r0 = o50Var.r0;
        this.s0 = o50Var.s0;
        this.t0 = o50Var.t0;
        this.u0 = o50Var.u0;
        this.v0 = o50Var.v0;
        this.w0 = o50Var.w0;
        this.x0 = o50Var.x0;
        this.y0 = o50Var.y0;
        this.z0 = o50Var.z0;
        float[] fArr = this.A0;
        float[] fArr2 = o50Var.A0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        o50[] o50VarArr = this.B0;
        o50[] o50VarArr2 = o50Var.B0;
        o50VarArr[0] = o50VarArr2[0];
        o50VarArr[1] = o50VarArr2[1];
        o50[] o50VarArr3 = this.C0;
        o50[] o50VarArr4 = o50Var.C0;
        o50VarArr3[0] = o50VarArr4[0];
        o50VarArr3[1] = o50VarArr4[1];
        o50 o50Var2 = o50Var.D0;
        this.D0 = o50Var2 == null ? null : (o50) hashMap.get(o50Var2);
        o50 o50Var3 = o50Var.E0;
        this.E0 = o50Var3 != null ? (o50) hashMap.get(o50Var3) : null;
    }

    public void l0(int i, int i2) {
        this.U = i;
        int i3 = i2 - i;
        this.Q = i3;
        int i4 = this.b0;
        if (i3 < i4) {
            this.Q = i4;
        }
    }

    public void m(y61 y61Var) {
        y61Var.q(this.D);
        y61Var.q(this.E);
        y61Var.q(this.F);
        y61Var.q(this.G);
        if (this.a0 > 0) {
            y61Var.q(this.H);
        }
    }

    public void m0(b bVar) {
        this.O[0] = bVar;
    }

    public h50 n(h50.b bVar) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return this.D;
            case 2:
                return this.E;
            case 3:
                return this.F;
            case 4:
                return this.G;
            case 5:
                return this.H;
            case 6:
                return this.K;
            case 7:
                return this.I;
            case 8:
                return this.J;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void n0(int i, int i2, int i3, float f) {
        this.l = i;
        this.o = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.p = i3;
        this.q = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.l = 2;
    }

    public int o() {
        return this.a0;
    }

    public void o0(float f) {
        this.A0[0] = f;
    }

    public float p(int i) {
        if (i == 0) {
            return this.d0;
        }
        if (i == 1) {
            return this.e0;
        }
        return -1.0f;
    }

    protected void p0(int i, boolean z) {
        this.N[i] = z;
    }

    public int q() {
        return S() + this.R;
    }

    public void q0(boolean z) {
        this.B = z;
    }

    public Object r() {
        return this.f0;
    }

    public void r0(boolean z) {
        this.C = z;
    }

    public String s() {
        return this.i0;
    }

    public void s0(int i) {
        this.y[1] = i;
    }

    public b t(int i) {
        if (i == 0) {
            return z();
        }
        if (i == 1) {
            return N();
        }
        return null;
    }

    public void t0(int i) {
        this.y[0] = i;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.j0 != null) {
            str = "type: " + this.j0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.i0 != null) {
            str2 = "id: " + this.i0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.U);
        sb.append(", ");
        sb.append(this.V);
        sb.append(") - (");
        sb.append(this.Q);
        sb.append(" x ");
        sb.append(this.R);
        sb.append(")");
        return sb.toString();
    }

    public float u() {
        return this.S;
    }

    public void u0(int i) {
        if (i < 0) {
            this.c0 = 0;
        } else {
            this.c0 = i;
        }
    }

    public int v() {
        return this.T;
    }

    public void v0(int i) {
        if (i < 0) {
            this.b0 = 0;
        } else {
            this.b0 = i;
        }
    }

    public int w() {
        if (this.h0 == 8) {
            return 0;
        }
        return this.R;
    }

    public void w0(int i, int i2) {
        this.U = i;
        this.V = i2;
    }

    public float x() {
        return this.d0;
    }

    public void x0(o50 o50Var) {
        this.P = o50Var;
    }

    public int y() {
        return this.w0;
    }

    public void y0(float f) {
        this.e0 = f;
    }

    public b z() {
        return this.O[0];
    }

    public void z0(int i) {
        this.x0 = i;
    }
}
