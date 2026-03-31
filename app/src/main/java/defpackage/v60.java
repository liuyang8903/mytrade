package defpackage;

import defpackage.o60;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v60 {
    public static float S0 = 0.5f;
    boolean A0;
    boolean B0;
    boolean C0;
    boolean D0;
    public boolean E;
    boolean E0;
    public boolean F;
    boolean F0;
    boolean G0;
    int H0;
    int I0;
    boolean J0;
    boolean K0;
    private boolean L;
    public float[] L0;
    protected v60[] M0;
    protected v60[] N0;
    v60 O0;
    v60 P0;
    public int Q0;
    public int R0;
    public o60 W;
    public o60[] X;
    protected ArrayList Y;
    private boolean[] Z;
    public b[] a0;
    public v60 b0;
    public bk c;
    int c0;
    public bk d;
    int d0;
    public float e0;
    protected int f0;
    protected int g0;
    protected int h0;
    int i0;
    int j0;
    protected int k0;
    protected int l0;
    int m0;
    protected int n0;
    protected int o0;
    float p0;
    float q0;
    private Object r0;
    private int s0;
    private int t0;
    private String u0;
    private String v0;
    int w0;
    int x0;
    int y0;
    int z0;
    public boolean a = false;
    public zd3[] b = new zd3[2];
    public c11 e = null;
    public xa3 f = null;
    public boolean[] g = {true, true};
    boolean h = false;
    private boolean i = true;
    private boolean j = false;
    private boolean k = true;
    private int l = -1;
    private int m = -1;
    public xd3 n = new xd3(this);
    private boolean o = false;
    private boolean p = false;
    private boolean q = false;
    private boolean r = false;
    public int s = -1;
    public int t = -1;
    private int u = 0;
    public int v = 0;
    public int w = 0;
    public int[] x = new int[2];
    public int y = 0;
    public int z = 0;
    public float A = 1.0f;
    public int B = 0;
    public int C = 0;
    public float D = 1.0f;
    int G = -1;
    float H = 1.0f;
    private int[] I = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float J = 0.0f;
    private boolean K = false;
    private boolean M = false;
    private int N = 0;
    private int O = 0;
    public o60 P = new o60(this, o60.b.LEFT);
    public o60 Q = new o60(this, o60.b.TOP);
    public o60 R = new o60(this, o60.b.RIGHT);
    public o60 S = new o60(this, o60.b.BOTTOM);
    public o60 T = new o60(this, o60.b.BASELINE);
    o60 U = new o60(this, o60.b.CENTER_X);
    o60 V = new o60(this, o60.b.CENTER_Y);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            int[] iArr2 = new int[o60.b.values().length];
            a = iArr2;
            try {
                iArr2[o60.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[o60.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[o60.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[o60.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[o60.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[o60.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[o60.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[o60.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[o60.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public v60() {
        o60 o60Var = new o60(this, o60.b.CENTER);
        this.W = o60Var;
        this.X = new o60[]{this.P, this.R, this.Q, this.S, this.T, o60Var};
        this.Y = new ArrayList();
        this.Z = new boolean[2];
        b bVar = b.FIXED;
        this.a0 = new b[]{bVar, bVar};
        this.b0 = null;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0.0f;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        float f = S0;
        this.p0 = f;
        this.q0 = f;
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = null;
        this.v0 = null;
        this.G0 = false;
        this.H0 = 0;
        this.I0 = 0;
        this.L0 = new float[]{-1.0f, -1.0f};
        this.M0 = new v60[]{null, null};
        this.N0 = new v60[]{null, null};
        this.O0 = null;
        this.P0 = null;
        this.Q0 = -1;
        this.R0 = -1;
        d();
    }

    private void d() {
        this.Y.add(this.P);
        this.Y.add(this.Q);
        this.Y.add(this.R);
        this.Y.add(this.S);
        this.Y.add(this.U);
        this.Y.add(this.V);
        this.Y.add(this.W);
        this.Y.add(this.T);
    }

    private boolean d0(int i) {
        o60 o60Var;
        o60 o60Var2;
        int i2 = i * 2;
        o60[] o60VarArr = this.X;
        o60 o60Var3 = o60VarArr[i2];
        o60 o60Var4 = o60Var3.f;
        return (o60Var4 == null || o60Var4.f == o60Var3 || (o60Var2 = (o60Var = o60VarArr[i2 + 1]).f) == null || o60Var2.f != o60Var) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x051f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(defpackage.xb1 r31, boolean r32, boolean r33, boolean r34, boolean r35, defpackage.xr2 r36, defpackage.xr2 r37, v60.b r38, boolean r39, defpackage.o60 r40, defpackage.o60 r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, boolean r51, int r52, int r53, int r54, int r55, float r56, boolean r57) {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v60.i(xb1, boolean, boolean, boolean, boolean, xr2, xr2, v60$b, boolean, o60, o60, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public int A() {
        return this.H0;
    }

    public void A0(int i, int i2) {
        if (this.o) {
            return;
        }
        this.P.t(i);
        this.R.t(i2);
        this.g0 = i;
        this.c0 = i2 - i;
        this.o = true;
    }

    public b B() {
        return this.a0[0];
    }

    public void B0(int i) {
        this.P.t(i);
        this.g0 = i;
    }

    public int C() {
        o60 o60Var = this.P;
        int i = o60Var != null ? o60Var.g : 0;
        o60 o60Var2 = this.R;
        return o60Var2 != null ? i + o60Var2.g : i;
    }

    public void C0(int i) {
        this.Q.t(i);
        this.h0 = i;
    }

    public int D() {
        return this.N;
    }

    public void D0(int i, int i2) {
        if (this.p) {
            return;
        }
        this.Q.t(i);
        this.S.t(i2);
        this.h0 = i;
        this.d0 = i2 - i;
        if (this.K) {
            this.T.t(i + this.m0);
        }
        this.p = true;
    }

    public int E() {
        return this.O;
    }

    public void E0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.g0 = i;
        this.h0 = i2;
        if (this.t0 == 8) {
            this.c0 = 0;
            this.d0 = 0;
            return;
        }
        b[] bVarArr = this.a0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.c0)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.d0)) {
            i8 = i5;
        }
        this.c0 = i7;
        this.d0 = i8;
        int i9 = this.o0;
        if (i8 < i9) {
            this.d0 = i9;
        }
        int i10 = this.n0;
        if (i7 < i10) {
            this.c0 = i10;
        }
        int i11 = this.z;
        if (i11 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.c0 = Math.min(this.c0, i11);
        }
        int i12 = this.C;
        if (i12 > 0 && this.a0[1] == b.MATCH_CONSTRAINT) {
            this.d0 = Math.min(this.d0, i12);
        }
        int i13 = this.c0;
        if (i7 != i13) {
            this.l = i13;
        }
        int i14 = this.d0;
        if (i8 != i14) {
            this.m = i14;
        }
    }

    public int F(int i) {
        if (i == 0) {
            return U();
        }
        if (i == 1) {
            return y();
        }
        return 0;
    }

    public void F0(boolean z) {
        this.K = z;
    }

    public int G() {
        return this.I[1];
    }

    public void G0(int i) {
        this.d0 = i;
        int i2 = this.o0;
        if (i < i2) {
            this.d0 = i2;
        }
    }

    public int H() {
        return this.I[0];
    }

    public void H0(float f) {
        this.p0 = f;
    }

    public int I() {
        return this.o0;
    }

    public void I0(int i) {
        this.H0 = i;
    }

    public int J() {
        return this.n0;
    }

    public void J0(int i, int i2) {
        this.g0 = i;
        int i3 = i2 - i;
        this.c0 = i3;
        int i4 = this.n0;
        if (i3 < i4) {
            this.c0 = i4;
        }
    }

    public v60 K(int i) {
        o60 o60Var;
        o60 o60Var2;
        if (i != 0) {
            if (i == 1 && (o60Var2 = (o60Var = this.S).f) != null && o60Var2.f == o60Var) {
                return o60Var2.d;
            }
            return null;
        }
        o60 o60Var3 = this.R;
        o60 o60Var4 = o60Var3.f;
        if (o60Var4 == null || o60Var4.f != o60Var3) {
            return null;
        }
        return o60Var4.d;
    }

    public void K0(b bVar) {
        this.a0[0] = bVar;
    }

    public v60 L() {
        return this.b0;
    }

    public void L0(int i, int i2, int i3, float f) {
        this.v = i;
        this.y = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.z = i3;
        this.A = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.v = 2;
    }

    public v60 M(int i) {
        o60 o60Var;
        o60 o60Var2;
        if (i != 0) {
            if (i == 1 && (o60Var2 = (o60Var = this.Q).f) != null && o60Var2.f == o60Var) {
                return o60Var2.d;
            }
            return null;
        }
        o60 o60Var3 = this.P;
        o60 o60Var4 = o60Var3.f;
        if (o60Var4 == null || o60Var4.f != o60Var3) {
            return null;
        }
        return o60Var4.d;
    }

    public void M0(float f) {
        this.L0[0] = f;
    }

    public int N() {
        return V() + this.c0;
    }

    protected void N0(int i, boolean z) {
        this.Z[i] = z;
    }

    public zd3 O(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void O0(boolean z) {
        this.L = z;
    }

    public float P() {
        return this.q0;
    }

    public void P0(boolean z) {
        this.M = z;
    }

    public int Q() {
        return this.I0;
    }

    public void Q0(int i, int i2) {
        this.N = i;
        this.O = i2;
        T0(false);
    }

    public b R() {
        return this.a0[1];
    }

    public void R0(int i) {
        this.I[1] = i;
    }

    public int S() {
        int i = this.P != null ? this.Q.g : 0;
        return this.R != null ? i + this.S.g : i;
    }

    public void S0(int i) {
        this.I[0] = i;
    }

    public int T() {
        return this.t0;
    }

    public void T0(boolean z) {
        this.i = z;
    }

    public int U() {
        if (this.t0 == 8) {
            return 0;
        }
        return this.c0;
    }

    public void U0(int i) {
        if (i < 0) {
            this.o0 = 0;
        } else {
            this.o0 = i;
        }
    }

    public int V() {
        v60 v60Var = this.b0;
        return (v60Var == null || !(v60Var instanceof w60)) ? this.g0 : ((w60) v60Var).a1 + this.g0;
    }

    public void V0(int i) {
        if (i < 0) {
            this.n0 = 0;
        } else {
            this.n0 = i;
        }
    }

    public int W() {
        v60 v60Var = this.b0;
        return (v60Var == null || !(v60Var instanceof w60)) ? this.h0 : ((w60) v60Var).b1 + this.h0;
    }

    public void W0(int i, int i2) {
        this.g0 = i;
        this.h0 = i2;
    }

    public boolean X() {
        return this.K;
    }

    public void X0(v60 v60Var) {
        this.b0 = v60Var;
    }

    public boolean Y(int i) {
        if (i == 0) {
            return (this.P.f != null ? 1 : 0) + (this.R.f != null ? 1 : 0) < 2;
        }
        return ((this.Q.f != null ? 1 : 0) + (this.S.f != null ? 1 : 0)) + (this.T.f != null ? 1 : 0) < 2;
    }

    public void Y0(float f) {
        this.q0 = f;
    }

    public boolean Z() {
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            if (((o60) this.Y.get(i)).m()) {
                return true;
            }
        }
        return false;
    }

    public void Z0(int i) {
        this.I0 = i;
    }

    public boolean a0() {
        return (this.l == -1 && this.m == -1) ? false : true;
    }

    public void a1(int i, int i2) {
        this.h0 = i;
        int i3 = i2 - i;
        this.d0 = i3;
        int i4 = this.o0;
        if (i3 < i4) {
            this.d0 = i4;
        }
    }

    public boolean b0(int i, int i2) {
        o60 o60Var;
        o60 o60Var2;
        if (i == 0) {
            o60 o60Var3 = this.P.f;
            return o60Var3 != null && o60Var3.n() && (o60Var2 = this.R.f) != null && o60Var2.n() && (this.R.f.e() - this.R.f()) - (this.P.f.e() + this.P.f()) >= i2;
        }
        o60 o60Var4 = this.Q.f;
        if (o60Var4 != null && o60Var4.n() && (o60Var = this.S.f) != null && o60Var.n() && (this.S.f.e() - this.S.f()) - (this.Q.f.e() + this.Q.f()) >= i2) {
            return true;
        }
        return false;
    }

    public void b1(b bVar) {
        this.a0[1] = bVar;
    }

    public void c0(o60.b bVar, v60 v60Var, o60.b bVar2, int i, int i2) {
        p(bVar).b(v60Var.p(bVar2), i, i2, true);
    }

    public void c1(int i, int i2, int i3, float f) {
        this.w = i;
        this.B = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.C = i3;
        this.D = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.w = 2;
    }

    public void d1(float f) {
        this.L0[1] = f;
    }

    public void e(w60 w60Var, xb1 xb1Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            wz1.a(w60Var, xb1Var, this);
            hashSet.remove(this);
            g(xb1Var, w60Var.O1(64));
        }
        if (i == 0) {
            HashSet d = this.P.d();
            if (d != null) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ((o60) it.next()).d.e(w60Var, xb1Var, hashSet, i, true);
                }
            }
            HashSet d2 = this.R.d();
            if (d2 != null) {
                Iterator it2 = d2.iterator();
                while (it2.hasNext()) {
                    ((o60) it2.next()).d.e(w60Var, xb1Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet d3 = this.Q.d();
        if (d3 != null) {
            Iterator it3 = d3.iterator();
            while (it3.hasNext()) {
                ((o60) it3.next()).d.e(w60Var, xb1Var, hashSet, i, true);
            }
        }
        HashSet d4 = this.S.d();
        if (d4 != null) {
            Iterator it4 = d4.iterator();
            while (it4.hasNext()) {
                ((o60) it4.next()).d.e(w60Var, xb1Var, hashSet, i, true);
            }
        }
        HashSet d5 = this.T.d();
        if (d5 != null) {
            Iterator it5 = d5.iterator();
            while (it5.hasNext()) {
                ((o60) it5.next()).d.e(w60Var, xb1Var, hashSet, i, true);
            }
        }
    }

    public boolean e0() {
        return this.q;
    }

    public void e1(int i) {
        this.t0 = i;
    }

    boolean f() {
        return (this instanceof id3) || (this instanceof ry0);
    }

    public boolean f0(int i) {
        return this.Z[i];
    }

    public void f1(int i) {
        this.c0 = i;
        int i2 = this.n0;
        if (i < i2) {
            this.c0 = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r13 != 3) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0217  */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(defpackage.xb1 r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v60.g(xb1, boolean):void");
    }

    public boolean g0() {
        o60 o60Var = this.P;
        o60 o60Var2 = o60Var.f;
        if (o60Var2 != null && o60Var2.f == o60Var) {
            return true;
        }
        o60 o60Var3 = this.R;
        o60 o60Var4 = o60Var3.f;
        return o60Var4 != null && o60Var4.f == o60Var3;
    }

    public void g1(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.u = i;
    }

    public boolean h() {
        return this.t0 != 8;
    }

    public boolean h0() {
        return this.L;
    }

    public void h1(int i) {
        this.g0 = i;
    }

    public boolean i0() {
        o60 o60Var = this.Q;
        o60 o60Var2 = o60Var.f;
        if (o60Var2 != null && o60Var2.f == o60Var) {
            return true;
        }
        o60 o60Var3 = this.S;
        o60 o60Var4 = o60Var3.f;
        return o60Var4 != null && o60Var4.f == o60Var3;
    }

    public void i1(int i) {
        this.h0 = i;
    }

    public void j(o60.b bVar, v60 v60Var, o60.b bVar2, int i) {
        o60.b bVar3;
        o60.b bVar4;
        boolean z;
        o60.b bVar5 = o60.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                o60.b bVar6 = o60.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == o60.b.RIGHT) {
                    j(bVar6, v60Var, bVar2, 0);
                    j(o60.b.RIGHT, v60Var, bVar2, 0);
                    p(bVar5).a(v60Var.p(bVar2), 0);
                    return;
                }
                o60.b bVar7 = o60.b.TOP;
                if (bVar2 == bVar7 || bVar2 == o60.b.BOTTOM) {
                    j(bVar7, v60Var, bVar2, 0);
                    j(o60.b.BOTTOM, v60Var, bVar2, 0);
                    p(bVar5).a(v60Var.p(bVar2), 0);
                    return;
                }
                return;
            }
            o60.b bVar8 = o60.b.LEFT;
            o60 p = p(bVar8);
            o60.b bVar9 = o60.b.RIGHT;
            o60 p2 = p(bVar9);
            o60.b bVar10 = o60.b.TOP;
            o60 p3 = p(bVar10);
            o60.b bVar11 = o60.b.BOTTOM;
            o60 p4 = p(bVar11);
            boolean z2 = true;
            if ((p == null || !p.o()) && (p2 == null || !p2.o())) {
                j(bVar8, v60Var, bVar8, 0);
                j(bVar9, v60Var, bVar9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((p3 == null || !p3.o()) && (p4 == null || !p4.o())) {
                j(bVar10, v60Var, bVar10, 0);
                j(bVar11, v60Var, bVar11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                p(bVar5).a(v60Var.p(bVar5), 0);
                return;
            }
            if (z) {
                o60.b bVar12 = o60.b.CENTER_X;
                p(bVar12).a(v60Var.p(bVar12), 0);
                return;
            } else {
                if (z2) {
                    o60.b bVar13 = o60.b.CENTER_Y;
                    p(bVar13).a(v60Var.p(bVar13), 0);
                    return;
                }
                return;
            }
        }
        o60.b bVar14 = o60.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = o60.b.LEFT) || bVar2 == o60.b.RIGHT)) {
            o60 p5 = p(bVar4);
            o60 p6 = v60Var.p(bVar2);
            o60 p7 = p(o60.b.RIGHT);
            p5.a(p6, 0);
            p7.a(p6, 0);
            p(bVar14).a(p6, 0);
            return;
        }
        o60.b bVar15 = o60.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = o60.b.TOP) || bVar2 == o60.b.BOTTOM)) {
            o60 p8 = v60Var.p(bVar2);
            p(bVar3).a(p8, 0);
            p(o60.b.BOTTOM).a(p8, 0);
            p(bVar15).a(p8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            o60.b bVar16 = o60.b.LEFT;
            p(bVar16).a(v60Var.p(bVar16), 0);
            o60.b bVar17 = o60.b.RIGHT;
            p(bVar17).a(v60Var.p(bVar17), 0);
            p(bVar14).a(v60Var.p(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            o60.b bVar18 = o60.b.TOP;
            p(bVar18).a(v60Var.p(bVar18), 0);
            o60.b bVar19 = o60.b.BOTTOM;
            p(bVar19).a(v60Var.p(bVar19), 0);
            p(bVar15).a(v60Var.p(bVar2), 0);
            return;
        }
        o60 p9 = p(bVar);
        o60 p10 = v60Var.p(bVar2);
        if (p9.p(p10)) {
            o60.b bVar20 = o60.b.BASELINE;
            if (bVar == bVar20) {
                o60 p11 = p(o60.b.TOP);
                o60 p12 = p(o60.b.BOTTOM);
                if (p11 != null) {
                    p11.q();
                }
                if (p12 != null) {
                    p12.q();
                }
            } else if (bVar == o60.b.TOP || bVar == o60.b.BOTTOM) {
                o60 p13 = p(bVar20);
                if (p13 != null) {
                    p13.q();
                }
                o60 p14 = p(bVar5);
                if (p14.j() != p10) {
                    p14.q();
                }
                o60 g = p(bVar).g();
                o60 p15 = p(bVar15);
                if (p15.o()) {
                    g.q();
                    p15.q();
                }
            } else if (bVar == o60.b.LEFT || bVar == o60.b.RIGHT) {
                o60 p16 = p(bVar5);
                if (p16.j() != p10) {
                    p16.q();
                }
                o60 g2 = p(bVar).g();
                o60 p17 = p(bVar14);
                if (p17.o()) {
                    g2.q();
                    p17.q();
                }
            }
            p9.a(p10, i);
        }
    }

    public boolean j0() {
        return this.M;
    }

    public void j1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.G == -1) {
            if (z3 && !z4) {
                this.G = 0;
            } else if (!z3 && z4) {
                this.G = 1;
                if (this.f0 == -1) {
                    this.H = 1.0f / this.H;
                }
            }
        }
        if (this.G == 0 && (!this.Q.o() || !this.S.o())) {
            this.G = 1;
        } else if (this.G == 1 && (!this.P.o() || !this.R.o())) {
            this.G = 0;
        }
        if (this.G == -1 && (!this.Q.o() || !this.S.o() || !this.P.o() || !this.R.o())) {
            if (this.Q.o() && this.S.o()) {
                this.G = 0;
            } else if (this.P.o() && this.R.o()) {
                this.H = 1.0f / this.H;
                this.G = 1;
            }
        }
        if (this.G == -1) {
            int i = this.y;
            if (i > 0 && this.B == 0) {
                this.G = 0;
            } else {
                if (i != 0 || this.B <= 0) {
                    return;
                }
                this.H = 1.0f / this.H;
                this.G = 1;
            }
        }
    }

    public void k(o60 o60Var, o60 o60Var2, int i) {
        if (o60Var.h() == this) {
            j(o60Var.k(), o60Var2.h(), o60Var2.k(), i);
        }
    }

    public boolean k0() {
        return this.i && this.t0 != 8;
    }

    public void k1(boolean z, boolean z2) {
        int i;
        int i2;
        boolean k = z & this.e.k();
        boolean k2 = z2 & this.f.k();
        c11 c11Var = this.e;
        int i3 = c11Var.h.g;
        xa3 xa3Var = this.f;
        int i4 = xa3Var.h.g;
        int i5 = c11Var.i.g;
        int i6 = xa3Var.i.g;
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
            this.g0 = i3;
        }
        if (k2) {
            this.h0 = i4;
        }
        if (this.t0 == 8) {
            this.c0 = 0;
            this.d0 = 0;
            return;
        }
        if (k) {
            if (this.a0[0] == b.FIXED && i8 < (i2 = this.c0)) {
                i8 = i2;
            }
            this.c0 = i8;
            int i10 = this.n0;
            if (i8 < i10) {
                this.c0 = i10;
            }
        }
        if (k2) {
            if (this.a0[1] == b.FIXED && i9 < (i = this.d0)) {
                i9 = i;
            }
            this.d0 = i9;
            int i11 = this.o0;
            if (i9 < i11) {
                this.d0 = i11;
            }
        }
    }

    public void l(v60 v60Var, float f, int i) {
        o60.b bVar = o60.b.CENTER;
        c0(bVar, v60Var, bVar, i, 0);
        this.J = f;
    }

    public boolean l0() {
        if (this.o) {
            return true;
        }
        return this.P.n() && this.R.n();
    }

    public void l1(xb1 xb1Var, boolean z) {
        xa3 xa3Var;
        c11 c11Var;
        int x = xb1Var.x(this.P);
        int x2 = xb1Var.x(this.Q);
        int x3 = xb1Var.x(this.R);
        int x4 = xb1Var.x(this.S);
        if (z && (c11Var = this.e) != null) {
            te0 te0Var = c11Var.h;
            if (te0Var.j) {
                te0 te0Var2 = c11Var.i;
                if (te0Var2.j) {
                    x = te0Var.g;
                    x3 = te0Var2.g;
                }
            }
        }
        if (z && (xa3Var = this.f) != null) {
            te0 te0Var3 = xa3Var.h;
            if (te0Var3.j) {
                te0 te0Var4 = xa3Var.i;
                if (te0Var4.j) {
                    x2 = te0Var3.g;
                    x4 = te0Var4.g;
                }
            }
        }
        int i = x4 - x2;
        if (x3 - x < 0 || i < 0 || x == Integer.MIN_VALUE || x == Integer.MAX_VALUE || x2 == Integer.MIN_VALUE || x2 == Integer.MAX_VALUE || x3 == Integer.MIN_VALUE || x3 == Integer.MAX_VALUE || x4 == Integer.MIN_VALUE || x4 == Integer.MAX_VALUE) {
            x = 0;
            x4 = 0;
            x2 = 0;
            x3 = 0;
        }
        E0(x, x2, x3, x4);
    }

    public void m(v60 v60Var, HashMap hashMap) {
        this.s = v60Var.s;
        this.t = v60Var.t;
        this.v = v60Var.v;
        this.w = v60Var.w;
        int[] iArr = this.x;
        int[] iArr2 = v60Var.x;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.y = v60Var.y;
        this.z = v60Var.z;
        this.B = v60Var.B;
        this.C = v60Var.C;
        this.D = v60Var.D;
        this.E = v60Var.E;
        this.F = v60Var.F;
        this.G = v60Var.G;
        this.H = v60Var.H;
        int[] iArr3 = v60Var.I;
        this.I = Arrays.copyOf(iArr3, iArr3.length);
        this.J = v60Var.J;
        this.K = v60Var.K;
        this.L = v60Var.L;
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.a0 = (b[]) Arrays.copyOf(this.a0, 2);
        this.b0 = this.b0 == null ? null : (v60) hashMap.get(v60Var.b0);
        this.c0 = v60Var.c0;
        this.d0 = v60Var.d0;
        this.e0 = v60Var.e0;
        this.f0 = v60Var.f0;
        this.g0 = v60Var.g0;
        this.h0 = v60Var.h0;
        this.i0 = v60Var.i0;
        this.j0 = v60Var.j0;
        this.k0 = v60Var.k0;
        this.l0 = v60Var.l0;
        this.m0 = v60Var.m0;
        this.n0 = v60Var.n0;
        this.o0 = v60Var.o0;
        this.p0 = v60Var.p0;
        this.q0 = v60Var.q0;
        this.r0 = v60Var.r0;
        this.s0 = v60Var.s0;
        this.t0 = v60Var.t0;
        this.u0 = v60Var.u0;
        this.v0 = v60Var.v0;
        this.w0 = v60Var.w0;
        this.x0 = v60Var.x0;
        this.y0 = v60Var.y0;
        this.z0 = v60Var.z0;
        this.A0 = v60Var.A0;
        this.B0 = v60Var.B0;
        this.C0 = v60Var.C0;
        this.D0 = v60Var.D0;
        this.E0 = v60Var.E0;
        this.F0 = v60Var.F0;
        this.H0 = v60Var.H0;
        this.I0 = v60Var.I0;
        this.J0 = v60Var.J0;
        this.K0 = v60Var.K0;
        float[] fArr = this.L0;
        float[] fArr2 = v60Var.L0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        v60[] v60VarArr = this.M0;
        v60[] v60VarArr2 = v60Var.M0;
        v60VarArr[0] = v60VarArr2[0];
        v60VarArr[1] = v60VarArr2[1];
        v60[] v60VarArr3 = this.N0;
        v60[] v60VarArr4 = v60Var.N0;
        v60VarArr3[0] = v60VarArr4[0];
        v60VarArr3[1] = v60VarArr4[1];
        v60 v60Var2 = v60Var.O0;
        this.O0 = v60Var2 == null ? null : (v60) hashMap.get(v60Var2);
        v60 v60Var3 = v60Var.P0;
        this.P0 = v60Var3 != null ? (v60) hashMap.get(v60Var3) : null;
    }

    public boolean m0() {
        if (this.p) {
            return true;
        }
        return this.Q.n() && this.S.n();
    }

    public void n(xb1 xb1Var) {
        xb1Var.q(this.P);
        xb1Var.q(this.Q);
        xb1Var.q(this.R);
        xb1Var.q(this.S);
        if (this.m0 > 0) {
            xb1Var.q(this.T);
        }
    }

    public boolean n0() {
        return this.r;
    }

    public void o() {
        if (this.e == null) {
            this.e = new c11(this);
        }
        if (this.f == null) {
            this.f = new xa3(this);
        }
    }

    public void o0() {
        this.q = true;
    }

    public o60 p(o60.b bVar) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return this.P;
            case 2:
                return this.Q;
            case 3:
                return this.R;
            case 4:
                return this.S;
            case 5:
                return this.T;
            case 6:
                return this.W;
            case 7:
                return this.U;
            case 8:
                return this.V;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void p0() {
        this.r = true;
    }

    public int q() {
        return this.m0;
    }

    public boolean q0() {
        b[] bVarArr = this.a0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public float r(int i) {
        if (i == 0) {
            return this.p0;
        }
        if (i == 1) {
            return this.q0;
        }
        return -1.0f;
    }

    public void r0() {
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.b0 = null;
        this.J = 0.0f;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0.0f;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = 0;
        float f = S0;
        this.p0 = f;
        this.q0 = f;
        b[] bVarArr = this.a0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.r0 = null;
        this.s0 = 0;
        this.t0 = 0;
        this.v0 = null;
        this.E0 = false;
        this.F0 = false;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = false;
        this.K0 = false;
        float[] fArr = this.L0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.s = -1;
        this.t = -1;
        int[] iArr = this.I;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.v = 0;
        this.w = 0;
        this.A = 1.0f;
        this.D = 1.0f;
        this.z = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.y = 0;
        this.B = 0;
        this.h = false;
        this.G = -1;
        this.H = 1.0f;
        this.G0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.M = false;
        boolean[] zArr2 = this.Z;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
        int[] iArr2 = this.x;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.l = -1;
        this.m = -1;
    }

    public int s() {
        return W() + this.d0;
    }

    public void s0() {
        v60 L = L();
        if (L != null && (L instanceof w60) && ((w60) L()).G1()) {
            return;
        }
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            ((o60) this.Y.get(i)).q();
        }
    }

    public Object t() {
        return this.r0;
    }

    public void t0() {
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            ((o60) this.Y.get(i)).r();
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.v0 != null) {
            str = "type: " + this.v0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.u0 != null) {
            str2 = "id: " + this.u0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.g0);
        sb.append(", ");
        sb.append(this.h0);
        sb.append(") - (");
        sb.append(this.c0);
        sb.append(" x ");
        sb.append(this.d0);
        sb.append(")");
        return sb.toString();
    }

    public String u() {
        return this.u0;
    }

    public void u0(qi qiVar) {
        this.P.s(qiVar);
        this.Q.s(qiVar);
        this.R.s(qiVar);
        this.S.s(qiVar);
        this.T.s(qiVar);
        this.W.s(qiVar);
        this.U.s(qiVar);
        this.V.s(qiVar);
    }

    public b v(int i) {
        if (i == 0) {
            return B();
        }
        if (i == 1) {
            return R();
        }
        return null;
    }

    public void v0(int i) {
        this.m0 = i;
        this.K = i > 0;
    }

    public float w() {
        return this.e0;
    }

    public void w0(Object obj) {
        this.r0 = obj;
    }

    public int x() {
        return this.f0;
    }

    public void x0(String str) {
        this.u0 = str;
    }

    public int y() {
        if (this.t0 == 8) {
            return 0;
        }
        return this.d0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0086 -> B:31:0x0087). Please report as a decompilation issue!!! */
    public void y0(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.e0 = 0.0f;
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
            f = i;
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
            f = i;
        }
        i = (f > i ? 1 : (f == i ? 0 : -1));
        if (i > 0) {
            this.e0 = f;
            this.f0 = i2;
        }
    }

    public float z() {
        return this.p0;
    }

    public void z0(int i) {
        if (this.K) {
            int i2 = i - this.m0;
            int i3 = this.d0 + i2;
            this.h0 = i2;
            this.Q.t(i2);
            this.S.t(i3);
            this.T.t(i);
            this.p = true;
        }
    }
}
