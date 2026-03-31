package defpackage;

import defpackage.v60;
import defpackage.zc;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class w60 extends wd3 {
    private int W0;
    int a1;
    int b1;
    int c1;
    int d1;
    zc U0 = new zc(this);
    public se0 V0 = new se0(this);
    protected zc.b X0 = null;
    private boolean Y0 = false;
    protected xb1 Z0 = new xb1();
    public int e1 = 0;
    public int f1 = 0;
    ak[] g1 = new ak[4];
    ak[] h1 = new ak[4];
    public boolean i1 = false;
    public boolean j1 = false;
    public boolean k1 = false;
    public int l1 = 0;
    public int m1 = 0;
    private int n1 = 257;
    public boolean o1 = false;
    private boolean p1 = false;
    private boolean q1 = false;
    int r1 = 0;
    private WeakReference s1 = null;
    private WeakReference t1 = null;
    private WeakReference u1 = null;
    private WeakReference v1 = null;
    HashSet w1 = new HashSet();
    public zc.a x1 = new zc.a();

    public static boolean N1(int i, v60 v60Var, zc.b bVar, zc.a aVar, int i2) {
        int i3;
        int i4;
        if (bVar == null) {
            return false;
        }
        if (v60Var.T() == 8 || (v60Var instanceof ry0) || (v60Var instanceof xb)) {
            aVar.e = 0;
            aVar.f = 0;
            return false;
        }
        aVar.a = v60Var.B();
        aVar.b = v60Var.R();
        aVar.c = v60Var.U();
        aVar.d = v60Var.y();
        aVar.i = false;
        aVar.j = i2;
        v60.b bVar2 = aVar.a;
        v60.b bVar3 = v60.b.MATCH_CONSTRAINT;
        boolean z = bVar2 == bVar3;
        boolean z2 = aVar.b == bVar3;
        boolean z3 = z && v60Var.e0 > 0.0f;
        boolean z4 = z2 && v60Var.e0 > 0.0f;
        if (z && v60Var.Y(0) && v60Var.v == 0 && !z3) {
            aVar.a = v60.b.WRAP_CONTENT;
            if (z2 && v60Var.w == 0) {
                aVar.a = v60.b.FIXED;
            }
            z = false;
        }
        if (z2 && v60Var.Y(1) && v60Var.w == 0 && !z4) {
            aVar.b = v60.b.WRAP_CONTENT;
            if (z && v60Var.v == 0) {
                aVar.b = v60.b.FIXED;
            }
            z2 = false;
        }
        if (v60Var.l0()) {
            aVar.a = v60.b.FIXED;
            z = false;
        }
        if (v60Var.m0()) {
            aVar.b = v60.b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (v60Var.x[0] == 4) {
                aVar.a = v60.b.FIXED;
            } else if (!z2) {
                v60.b bVar4 = aVar.b;
                v60.b bVar5 = v60.b.FIXED;
                if (bVar4 == bVar5) {
                    i4 = aVar.d;
                } else {
                    aVar.a = v60.b.WRAP_CONTENT;
                    bVar.b(v60Var, aVar);
                    i4 = aVar.f;
                }
                aVar.a = bVar5;
                aVar.c = (int) (v60Var.w() * i4);
            }
        }
        if (z4) {
            if (v60Var.x[1] == 4) {
                aVar.b = v60.b.FIXED;
            } else if (!z) {
                v60.b bVar6 = aVar.a;
                v60.b bVar7 = v60.b.FIXED;
                if (bVar6 == bVar7) {
                    i3 = aVar.c;
                } else {
                    aVar.b = v60.b.WRAP_CONTENT;
                    bVar.b(v60Var, aVar);
                    i3 = aVar.e;
                }
                aVar.b = bVar7;
                if (v60Var.x() == -1) {
                    aVar.d = (int) (i3 / v60Var.w());
                } else {
                    aVar.d = (int) (v60Var.w() * i3);
                }
            }
        }
        bVar.b(v60Var, aVar);
        v60Var.f1(aVar.e);
        v60Var.G0(aVar.f);
        v60Var.F0(aVar.h);
        v60Var.v0(aVar.g);
        aVar.j = zc.a.k;
        return aVar.i;
    }

    private void P1() {
        this.e1 = 0;
        this.f1 = 0;
    }

    private void s1(v60 v60Var) {
        int i = this.e1 + 1;
        ak[] akVarArr = this.h1;
        if (i >= akVarArr.length) {
            this.h1 = (ak[]) Arrays.copyOf(akVarArr, akVarArr.length * 2);
        }
        this.h1[this.e1] = new ak(v60Var, 0, K1());
        this.e1++;
    }

    private void v1(o60 o60Var, xr2 xr2Var) {
        this.Z0.h(xr2Var, this.Z0.q(o60Var), 0, 5);
    }

    private void w1(o60 o60Var, xr2 xr2Var) {
        this.Z0.h(this.Z0.q(o60Var), xr2Var, 0, 5);
    }

    private void x1(v60 v60Var) {
        int i = this.f1 + 1;
        ak[] akVarArr = this.g1;
        if (i >= akVarArr.length) {
            this.g1 = (ak[]) Arrays.copyOf(akVarArr, akVarArr.length * 2);
        }
        this.g1[this.f1] = new ak(v60Var, 1, K1());
        this.f1++;
    }

    public boolean A1(boolean z) {
        return this.V0.f(z);
    }

    public boolean B1(boolean z) {
        return this.V0.g(z);
    }

    public boolean C1(boolean z, int i) {
        return this.V0.h(z, i);
    }

    public zc.b D1() {
        return this.X0;
    }

    public int E1() {
        return this.n1;
    }

    public xb1 F1() {
        return this.Z0;
    }

    public boolean G1() {
        return false;
    }

    public void H1() {
        this.V0.j();
    }

    public void I1() {
        this.V0.k();
    }

    public boolean J1() {
        return this.q1;
    }

    public boolean K1() {
        return this.Y0;
    }

    public boolean L1() {
        return this.p1;
    }

    public long M1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.a1 = i8;
        this.b1 = i9;
        return this.U0.d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    public boolean O1(int i) {
        return (this.n1 & i) == i;
    }

    public void Q1(zc.b bVar) {
        this.X0 = bVar;
        this.V0.n(bVar);
    }

    public void R1(int i) {
        this.n1 = i;
        xb1.r = O1(ChatMessage.OVERRIDE);
    }

    public void S1(int i) {
        this.W0 = i;
    }

    public void T1(boolean z) {
        this.Y0 = z;
    }

    public boolean U1(xb1 xb1Var, boolean[] zArr) {
        zArr[2] = false;
        boolean O1 = O1(64);
        l1(xb1Var, O1);
        int size = this.T0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            v60 v60Var = (v60) this.T0.get(i);
            v60Var.l1(xb1Var, O1);
            if (v60Var.a0()) {
                z = true;
            }
        }
        return z;
    }

    public void V1() {
        this.U0.e(this);
    }

    @Override // defpackage.v60
    public void k1(boolean z, boolean z2) {
        super.k1(z, z2);
        int size = this.T0.size();
        for (int i = 0; i < size; i++) {
            ((v60) this.T0.get(i)).k1(z, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0214  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n1() {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w60.n1():void");
    }

    void q1(v60 v60Var, int i) {
        if (i == 0) {
            s1(v60Var);
        } else if (i == 1) {
            x1(v60Var);
        }
    }

    @Override // defpackage.wd3, defpackage.v60
    public void r0() {
        this.Z0.D();
        this.a1 = 0;
        this.c1 = 0;
        this.b1 = 0;
        this.d1 = 0;
        this.o1 = false;
        super.r0();
    }

    public boolean r1(xb1 xb1Var) {
        w60 w60Var;
        xb1 xb1Var2;
        boolean O1 = O1(64);
        g(xb1Var, O1);
        int size = this.T0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            v60 v60Var = (v60) this.T0.get(i);
            v60Var.N0(0, false);
            v60Var.N0(1, false);
            if (v60Var instanceof xb) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                v60 v60Var2 = (v60) this.T0.get(i2);
                if (v60Var2 instanceof xb) {
                    ((xb) v60Var2).t1();
                }
            }
        }
        this.w1.clear();
        for (int i3 = 0; i3 < size; i3++) {
            v60 v60Var3 = (v60) this.T0.get(i3);
            if (v60Var3.f()) {
                if (v60Var3 instanceof id3) {
                    this.w1.add(v60Var3);
                } else {
                    v60Var3.g(xb1Var, O1);
                }
            }
        }
        while (this.w1.size() > 0) {
            int size2 = this.w1.size();
            Iterator it = this.w1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                id3 id3Var = (id3) ((v60) it.next());
                if (id3Var.q1(this.w1)) {
                    id3Var.g(xb1Var, O1);
                    this.w1.remove(id3Var);
                    break;
                }
            }
            if (size2 == this.w1.size()) {
                Iterator it2 = this.w1.iterator();
                while (it2.hasNext()) {
                    ((v60) it2.next()).g(xb1Var, O1);
                }
                this.w1.clear();
            }
        }
        if (xb1.r) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < size; i4++) {
                v60 v60Var4 = (v60) this.T0.get(i4);
                if (!v60Var4.f()) {
                    hashSet.add(v60Var4);
                }
            }
            w60Var = this;
            xb1Var2 = xb1Var;
            w60Var.e(this, xb1Var2, hashSet, B() == v60.b.WRAP_CONTENT ? 0 : 1, false);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                v60 v60Var5 = (v60) it3.next();
                wz1.a(this, xb1Var2, v60Var5);
                v60Var5.g(xb1Var2, O1);
            }
        } else {
            w60Var = this;
            xb1Var2 = xb1Var;
            for (int i5 = 0; i5 < size; i5++) {
                v60 v60Var6 = (v60) w60Var.T0.get(i5);
                if (v60Var6 instanceof w60) {
                    v60.b[] bVarArr = v60Var6.a0;
                    v60.b bVar = bVarArr[0];
                    v60.b bVar2 = bVarArr[1];
                    v60.b bVar3 = v60.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        v60Var6.K0(v60.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        v60Var6.b1(v60.b.FIXED);
                    }
                    v60Var6.g(xb1Var2, O1);
                    if (bVar == bVar3) {
                        v60Var6.K0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        v60Var6.b1(bVar2);
                    }
                } else {
                    wz1.a(this, xb1Var2, v60Var6);
                    if (!v60Var6.f()) {
                        v60Var6.g(xb1Var2, O1);
                    }
                }
            }
        }
        if (w60Var.e1 > 0) {
            zj.b(this, xb1Var2, null, 0);
        }
        if (w60Var.f1 > 0) {
            zj.b(this, xb1Var2, null, 1);
        }
        return true;
    }

    public void t1(o60 o60Var) {
        WeakReference weakReference = this.v1;
        if (weakReference == null || weakReference.get() == null || o60Var.e() > ((o60) this.v1.get()).e()) {
            this.v1 = new WeakReference(o60Var);
        }
    }

    public void u1(o60 o60Var) {
        WeakReference weakReference = this.t1;
        if (weakReference == null || weakReference.get() == null || o60Var.e() > ((o60) this.t1.get()).e()) {
            this.t1 = new WeakReference(o60Var);
        }
    }

    void y1(o60 o60Var) {
        WeakReference weakReference = this.u1;
        if (weakReference == null || weakReference.get() == null || o60Var.e() > ((o60) this.u1.get()).e()) {
            this.u1 = new WeakReference(o60Var);
        }
    }

    void z1(o60 o60Var) {
        WeakReference weakReference = this.s1;
        if (weakReference == null || weakReference.get() == null || o60Var.e() > ((o60) this.s1.get()).e()) {
            this.s1 = new WeakReference(o60Var);
        }
    }
}
