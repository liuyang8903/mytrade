package defpackage;

import defpackage.v60;
import defpackage.zc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class se0 {
    private w60 a;
    private w60 d;
    private boolean b = true;
    private boolean c = true;
    private ArrayList e = new ArrayList();
    private ArrayList f = new ArrayList();
    private zc.b g = null;
    private zc.a h = new zc.a();
    ArrayList i = new ArrayList();

    public se0(w60 w60Var) {
        this.a = w60Var;
        this.d = w60Var;
    }

    private void a(te0 te0Var, int i, int i2, te0 te0Var2, ArrayList arrayList, og2 og2Var) {
        int i3;
        te0 te0Var3;
        ArrayList arrayList2;
        zd3 zd3Var = te0Var.d;
        if (zd3Var.c == null) {
            w60 w60Var = this.a;
            if (zd3Var == w60Var.e || zd3Var == w60Var.f) {
                return;
            }
            if (og2Var == null) {
                og2Var = new og2(zd3Var, i2);
                arrayList.add(og2Var);
            }
            og2 og2Var2 = og2Var;
            zd3Var.c = og2Var2;
            og2Var2.a(zd3Var);
            for (je0 je0Var : zd3Var.h.k) {
                if (je0Var instanceof te0) {
                    i3 = i;
                    te0Var3 = te0Var2;
                    arrayList2 = arrayList;
                    a((te0) je0Var, i3, 0, te0Var3, arrayList2, og2Var2);
                } else {
                    i3 = i;
                    te0Var3 = te0Var2;
                    arrayList2 = arrayList;
                }
                i = i3;
                te0Var2 = te0Var3;
                arrayList = arrayList2;
            }
            int i4 = i;
            te0 te0Var4 = te0Var2;
            ArrayList arrayList3 = arrayList;
            for (je0 je0Var2 : zd3Var.i.k) {
                if (je0Var2 instanceof te0) {
                    a((te0) je0Var2, i4, 1, te0Var4, arrayList3, og2Var2);
                }
            }
            if (i4 == 1 && (zd3Var instanceof xa3)) {
                for (je0 je0Var3 : ((xa3) zd3Var).k.k) {
                    if (je0Var3 instanceof te0) {
                        a((te0) je0Var3, i4, 2, te0Var4, arrayList3, og2Var2);
                    }
                }
            }
            for (te0 te0Var5 : zd3Var.h.l) {
                if (te0Var5 == te0Var4) {
                    og2Var2.b = true;
                }
                a(te0Var5, i4, 0, te0Var4, arrayList3, og2Var2);
            }
            for (te0 te0Var6 : zd3Var.i.l) {
                if (te0Var6 == te0Var4) {
                    og2Var2.b = true;
                }
                a(te0Var6, i4, 1, te0Var4, arrayList3, og2Var2);
            }
            if (i4 == 1 && (zd3Var instanceof xa3)) {
                Iterator it = ((xa3) zd3Var).k.l.iterator();
                while (it.hasNext()) {
                    a((te0) it.next(), i4, 2, te0Var4, arrayList3, og2Var2);
                }
            }
        }
    }

    private boolean b(w60 w60Var) {
        v60.b bVar;
        int i;
        v60.b bVar2;
        float f;
        float f2;
        v60.b bVar3;
        v60.b bVar4;
        v60.b bVar5;
        ArrayList arrayList = w60Var.T0;
        int size = arrayList.size();
        byte b = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v60 v60Var = (v60) obj;
            v60.b[] bVarArr = v60Var.a0;
            v60.b bVar6 = bVarArr[b == true ? 1 : 0];
            v60.b bVar7 = bVarArr[1];
            if (v60Var.T() == 8) {
                v60Var.a = true;
            } else {
                if (v60Var.A < 1.0f && bVar6 == v60.b.MATCH_CONSTRAINT) {
                    v60Var.v = 2;
                }
                if (v60Var.D < 1.0f && bVar7 == v60.b.MATCH_CONSTRAINT) {
                    v60Var.w = 2;
                }
                if (v60Var.w() > 0.0f) {
                    v60.b bVar8 = v60.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == v60.b.WRAP_CONTENT || bVar7 == v60.b.FIXED)) {
                        v60Var.v = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == v60.b.WRAP_CONTENT || bVar6 == v60.b.FIXED)) {
                        v60Var.w = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (v60Var.v == 0) {
                            v60Var.v = 3;
                        }
                        if (v60Var.w == 0) {
                            v60Var.w = 3;
                        }
                    }
                }
                v60.b bVar9 = v60.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && v60Var.v == 1 && (v60Var.P.f == null || v60Var.R.f == null)) {
                    bVar6 = v60.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && v60Var.w == 1 && (v60Var.Q.f == null || v60Var.S.f == null)) {
                    bVar7 = v60.b.WRAP_CONTENT;
                }
                c11 c11Var = v60Var.e;
                c11Var.d = bVar6;
                int i3 = v60Var.v;
                c11Var.a = i3;
                xa3 xa3Var = v60Var.f;
                xa3Var.d = bVar7;
                int i4 = v60Var.w;
                xa3Var.a = i4;
                v60.b bVar10 = v60.b.MATCH_PARENT;
                byte b2 = b == true ? 1 : 0;
                if ((bVar6 == bVar10 || bVar6 == v60.b.FIXED || bVar6 == v60.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == v60.b.FIXED || bVar7 == v60.b.WRAP_CONTENT)) {
                    v60.b bVar11 = bVar7;
                    v60.b bVar12 = bVar6;
                    int U = v60Var.U();
                    if (bVar12 == bVar10) {
                        U = (w60Var.U() - v60Var.P.g) - v60Var.R.g;
                        bVar12 = v60.b.FIXED;
                    }
                    int i5 = U;
                    int y = v60Var.y();
                    if (bVar11 == bVar10) {
                        y = (w60Var.y() - v60Var.Q.g) - v60Var.S.g;
                        bVar11 = v60.b.FIXED;
                    }
                    l(v60Var, bVar12, i5, bVar11, y);
                    v60Var.e.e.d(v60Var.U());
                    v60Var.f.e.d(v60Var.y());
                    v60Var.a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        f2 = 0.5f;
                        v60.b bVar13 = v60.b.WRAP_CONTENT;
                        f = 1.0f;
                        if (bVar7 != bVar13 && bVar7 != v60.b.FIXED) {
                            bVar = bVar7;
                            i = 3;
                        } else if (i3 == 3) {
                            if (bVar7 == bVar13) {
                                l(v60Var, bVar13, 0, bVar13, 0);
                            }
                            int y2 = v60Var.y();
                            int i6 = (int) ((y2 * v60Var.e0) + 0.5f);
                            v60.b bVar14 = v60.b.FIXED;
                            l(v60Var, bVar14, i6, bVar14, y2);
                            v60Var.e.e.d(v60Var.U());
                            v60Var.f.e.d(v60Var.y());
                            v60Var.a = true;
                        } else if (i3 == 1) {
                            l(v60Var, bVar13, 0, bVar7, 0);
                            v60Var.e.e.m = v60Var.U();
                        } else {
                            bVar = bVar7;
                            i = 3;
                            if (i3 == 2) {
                                v60.b bVar15 = w60Var.a0[b2];
                                v60.b bVar16 = v60.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(v60Var, bVar16, (int) ((v60Var.A * w60Var.U()) + 0.5f), bVar, v60Var.y());
                                    v60Var.e.e.d(v60Var.U());
                                    v60Var.f.e.d(v60Var.y());
                                    v60Var.a = true;
                                }
                            } else {
                                o60[] o60VarArr = v60Var.X;
                                if (o60VarArr[b2].f == null || o60VarArr[1].f == null) {
                                    l(v60Var, bVar13, 0, bVar, 0);
                                    v60Var.e.e.d(v60Var.U());
                                    v60Var.f.e.d(v60Var.y());
                                    v60Var.a = true;
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i = 3;
                        bVar2 = bVar9;
                        f = 1.0f;
                        f2 = 0.5f;
                    }
                    if (bVar != bVar2 || (bVar6 != (bVar4 = v60.b.WRAP_CONTENT) && bVar6 != v60.b.FIXED)) {
                        bVar3 = bVar6;
                    } else if (i4 == i) {
                        if (bVar6 == bVar4) {
                            l(v60Var, bVar4, 0, bVar4, 0);
                        }
                        int U2 = v60Var.U();
                        float f3 = v60Var.e0;
                        if (v60Var.x() == -1) {
                            f3 = f / f3;
                        }
                        v60.b bVar17 = v60.b.FIXED;
                        l(v60Var, bVar17, U2, bVar17, (int) ((U2 * f3) + f2));
                        v60Var.e.e.d(v60Var.U());
                        v60Var.f.e.d(v60Var.y());
                        v60Var.a = true;
                    } else if (i4 == 1) {
                        l(v60Var, bVar6, 0, bVar4, 0);
                        v60Var.f.e.m = v60Var.y();
                    } else {
                        bVar3 = bVar6;
                        if (i4 == 2) {
                            v60.b bVar18 = w60Var.a0[1];
                            bVar5 = bVar;
                            v60.b bVar19 = v60.b.FIXED;
                            if (bVar18 == bVar19 || bVar18 == bVar10) {
                                l(v60Var, bVar3, v60Var.U(), bVar19, (int) ((v60Var.D * w60Var.y()) + f2));
                                v60Var.e.e.d(v60Var.U());
                                v60Var.f.e.d(v60Var.y());
                                v60Var.a = true;
                            }
                            bVar = bVar5;
                        } else {
                            bVar5 = bVar;
                            o60[] o60VarArr2 = v60Var.X;
                            if (o60VarArr2[2].f == null || o60VarArr2[i].f == null) {
                                l(v60Var, bVar4, 0, bVar5, 0);
                                v60Var.e.e.d(v60Var.U());
                                v60Var.f.e.d(v60Var.y());
                                v60Var.a = true;
                            }
                            bVar = bVar5;
                        }
                    }
                    if (bVar3 == bVar2 && bVar == bVar2) {
                        if (i3 == 1 || i4 == 1) {
                            v60.b bVar20 = v60.b.WRAP_CONTENT;
                            l(v60Var, bVar20, 0, bVar20, 0);
                            v60Var.e.e.m = v60Var.U();
                            v60Var.f.e.m = v60Var.y();
                        } else if (i4 == 2 && i3 == 2) {
                            v60.b[] bVarArr2 = w60Var.a0;
                            v60.b bVar21 = bVarArr2[b2];
                            v60.b bVar22 = v60.b.FIXED;
                            if (bVar21 == bVar22 && bVarArr2[1] == bVar22) {
                                l(v60Var, bVar22, (int) ((v60Var.A * w60Var.U()) + f2), bVar22, (int) ((v60Var.D * w60Var.y()) + f2));
                                v60Var.e.e.d(v60Var.U());
                                v60Var.f.e.d(v60Var.y());
                                v60Var.a = true;
                            }
                        }
                    }
                }
                b = b2;
            }
        }
        return b == true ? 1 : 0;
    }

    private int e(w60 w60Var, int i) {
        int size = this.i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, ((og2) this.i.get(i2)).b(w60Var, i));
        }
        return (int) j;
    }

    private void i(zd3 zd3Var, int i, ArrayList arrayList) {
        for (je0 je0Var : zd3Var.h.k) {
            if (je0Var instanceof te0) {
                a((te0) je0Var, i, 0, zd3Var.i, arrayList, null);
            } else if (je0Var instanceof zd3) {
                a(((zd3) je0Var).h, i, 0, zd3Var.i, arrayList, null);
            }
        }
        for (je0 je0Var2 : zd3Var.i.k) {
            if (je0Var2 instanceof te0) {
                a((te0) je0Var2, i, 1, zd3Var.h, arrayList, null);
            } else if (je0Var2 instanceof zd3) {
                a(((zd3) je0Var2).i, i, 1, zd3Var.h, arrayList, null);
            }
        }
        int i2 = i;
        if (i2 == 1) {
            for (je0 je0Var3 : ((xa3) zd3Var).k.k) {
                if (je0Var3 instanceof te0) {
                    a((te0) je0Var3, i2, 2, null, arrayList, null);
                }
                i2 = i;
            }
        }
    }

    private void l(v60 v60Var, v60.b bVar, int i, v60.b bVar2, int i2) {
        zc.a aVar = this.h;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.g.b(v60Var, aVar);
        v60Var.f1(this.h.e);
        v60Var.G0(this.h.f);
        v60Var.F0(this.h.h);
        v60Var.v0(this.h.g);
    }

    public void c() {
        d(this.e);
        this.i.clear();
        og2.h = 0;
        i(this.a.e, 0, this.i);
        i(this.a.f, 1, this.i);
        this.b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.d.e.f();
        this.d.f.f();
        arrayList.add(this.d.e);
        arrayList.add(this.d.f);
        ArrayList arrayList2 = this.d.T0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            v60 v60Var = (v60) obj;
            if (v60Var instanceof ry0) {
                arrayList.add(new sy0(v60Var));
            } else {
                if (v60Var.g0()) {
                    if (v60Var.c == null) {
                        v60Var.c = new bk(v60Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(v60Var.c);
                } else {
                    arrayList.add(v60Var.e);
                }
                if (v60Var.i0()) {
                    if (v60Var.d == null) {
                        v60Var.d = new bk(v60Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(v60Var.d);
                } else {
                    arrayList.add(v60Var.f);
                }
                if (v60Var instanceof yz0) {
                    arrayList.add(new xz0(v60Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ((zd3) obj2).f();
        }
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            zd3 zd3Var = (zd3) obj3;
            if (zd3Var.b != this.d) {
                zd3Var.d();
            }
        }
    }

    public boolean f(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.b || this.c) {
            ArrayList arrayList = this.a.T0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v60 v60Var = (v60) obj;
                v60Var.o();
                v60Var.a = false;
                v60Var.e.r();
                v60Var.f.q();
            }
            this.a.o();
            w60 w60Var = this.a;
            w60Var.a = false;
            w60Var.e.r();
            this.a.f.q();
            this.c = false;
        }
        if (b(this.d)) {
            return false;
        }
        this.a.h1(0);
        this.a.i1(0);
        v60.b v = this.a.v(0);
        v60.b v2 = this.a.v(1);
        if (this.b) {
            c();
        }
        int V = this.a.V();
        int W = this.a.W();
        this.a.e.h.d(V);
        this.a.f.h.d(W);
        m();
        v60.b bVar = v60.b.WRAP_CONTENT;
        if (v == bVar || v2 == bVar) {
            if (z) {
                ArrayList arrayList2 = this.e;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (!((zd3) obj2).m()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && v == v60.b.WRAP_CONTENT) {
                this.a.K0(v60.b.FIXED);
                w60 w60Var2 = this.a;
                w60Var2.f1(e(w60Var2, 0));
                w60 w60Var3 = this.a;
                w60Var3.e.e.d(w60Var3.U());
            }
            if (z && v2 == v60.b.WRAP_CONTENT) {
                this.a.b1(v60.b.FIXED);
                w60 w60Var4 = this.a;
                w60Var4.G0(e(w60Var4, 1));
                w60 w60Var5 = this.a;
                w60Var5.f.e.d(w60Var5.y());
            }
        }
        w60 w60Var6 = this.a;
        v60.b bVar2 = w60Var6.a0[0];
        v60.b bVar3 = v60.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == v60.b.MATCH_PARENT) {
            int U = w60Var6.U() + V;
            this.a.e.i.d(U);
            this.a.e.e.d(U - V);
            m();
            w60 w60Var7 = this.a;
            v60.b bVar4 = w60Var7.a0[1];
            if (bVar4 == bVar3 || bVar4 == v60.b.MATCH_PARENT) {
                int y = w60Var7.y() + W;
                this.a.f.i.d(y);
                this.a.f.e.d(y - W);
            }
            m();
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            zd3 zd3Var = (zd3) obj3;
            if (zd3Var.b != this.a || zd3Var.g) {
                zd3Var.e();
            }
        }
        ArrayList arrayList4 = this.e;
        int size4 = arrayList4.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                z3 = true;
                break;
            }
            Object obj4 = arrayList4.get(i4);
            i4++;
            zd3 zd3Var2 = (zd3) obj4;
            if (z2 || zd3Var2.b != this.a) {
                if (!zd3Var2.h.j) {
                    break;
                }
                if (!zd3Var2.i.j) {
                    if (!(zd3Var2 instanceof sy0)) {
                        break;
                    }
                }
                if (!zd3Var2.e.j && !(zd3Var2 instanceof bk) && !(zd3Var2 instanceof sy0)) {
                    break;
                }
            }
        }
        this.a.K0(v);
        this.a.b1(v2);
        return z3;
    }

    public boolean g(boolean z) {
        if (this.b) {
            ArrayList arrayList = this.a.T0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v60 v60Var = (v60) obj;
                v60Var.o();
                v60Var.a = false;
                c11 c11Var = v60Var.e;
                c11Var.e.j = false;
                c11Var.g = false;
                c11Var.r();
                xa3 xa3Var = v60Var.f;
                xa3Var.e.j = false;
                xa3Var.g = false;
                xa3Var.q();
            }
            this.a.o();
            w60 w60Var = this.a;
            w60Var.a = false;
            c11 c11Var2 = w60Var.e;
            c11Var2.e.j = false;
            c11Var2.g = false;
            c11Var2.r();
            xa3 xa3Var2 = this.a.f;
            xa3Var2.e.j = false;
            xa3Var2.g = false;
            xa3Var2.q();
            c();
        }
        if (b(this.d)) {
            return false;
        }
        this.a.h1(0);
        this.a.i1(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    public boolean h(boolean z, int i) {
        boolean z2;
        v60.b bVar;
        boolean z3 = false;
        v60.b v = this.a.v(0);
        v60.b v2 = this.a.v(1);
        int V = this.a.V();
        int W = this.a.W();
        if (z && (v == (bVar = v60.b.WRAP_CONTENT) || v2 == bVar)) {
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                zd3 zd3Var = (zd3) obj;
                if (zd3Var.f == i && !zd3Var.m()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && v == v60.b.WRAP_CONTENT) {
                    this.a.K0(v60.b.FIXED);
                    w60 w60Var = this.a;
                    w60Var.f1(e(w60Var, 0));
                    w60 w60Var2 = this.a;
                    w60Var2.e.e.d(w60Var2.U());
                }
            } else if (z && v2 == v60.b.WRAP_CONTENT) {
                this.a.b1(v60.b.FIXED);
                w60 w60Var3 = this.a;
                w60Var3.G0(e(w60Var3, 1));
                w60 w60Var4 = this.a;
                w60Var4.f.e.d(w60Var4.y());
            }
        }
        if (i == 0) {
            w60 w60Var5 = this.a;
            v60.b bVar2 = w60Var5.a0[0];
            if (bVar2 == v60.b.FIXED || bVar2 == v60.b.MATCH_PARENT) {
                int U = w60Var5.U() + V;
                this.a.e.i.d(U);
                this.a.e.e.d(U - V);
                z2 = true;
            }
            z2 = false;
        } else {
            w60 w60Var6 = this.a;
            v60.b bVar3 = w60Var6.a0[1];
            if (bVar3 == v60.b.FIXED || bVar3 == v60.b.MATCH_PARENT) {
                int y = w60Var6.y() + W;
                this.a.f.i.d(y);
                this.a.f.e.d(y - W);
                z2 = true;
            }
            z2 = false;
        }
        m();
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            zd3 zd3Var2 = (zd3) obj2;
            if (zd3Var2.f == i && (zd3Var2.b != this.a || zd3Var2.g)) {
                zd3Var2.e();
            }
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                z3 = true;
                break;
            }
            Object obj3 = arrayList3.get(i4);
            i4++;
            zd3 zd3Var3 = (zd3) obj3;
            if (zd3Var3.f == i && (z2 || zd3Var3.b != this.a)) {
                if (!zd3Var3.h.j) {
                    break;
                }
                if (!zd3Var3.i.j) {
                    break;
                }
                if (!(zd3Var3 instanceof bk) && !zd3Var3.e.j) {
                    break;
                }
            }
        }
        this.a.K0(v);
        this.a.b1(v2);
        return z3;
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public void m() {
        rf0 rf0Var;
        ArrayList arrayList = this.a.T0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v60 v60Var = (v60) obj;
            if (!v60Var.a) {
                v60.b[] bVarArr = v60Var.a0;
                v60.b bVar = bVarArr[0];
                v60.b bVar2 = bVarArr[1];
                int i2 = v60Var.v;
                int i3 = v60Var.w;
                v60.b bVar3 = v60.b.WRAP_CONTENT;
                boolean z = bVar == bVar3 || (bVar == v60.b.MATCH_CONSTRAINT && i2 == 1);
                boolean z2 = bVar2 == bVar3 || (bVar2 == v60.b.MATCH_CONSTRAINT && i3 == 1);
                rf0 rf0Var2 = v60Var.e.e;
                boolean z3 = rf0Var2.j;
                rf0 rf0Var3 = v60Var.f.e;
                boolean z4 = rf0Var3.j;
                if (z3 && z4) {
                    v60.b bVar4 = v60.b.FIXED;
                    l(v60Var, bVar4, rf0Var2.g, bVar4, rf0Var3.g);
                    v60Var.a = true;
                } else if (z3 && z2) {
                    l(v60Var, v60.b.FIXED, rf0Var2.g, bVar3, rf0Var3.g);
                    if (bVar2 == v60.b.MATCH_CONSTRAINT) {
                        v60Var.f.e.m = v60Var.y();
                    } else {
                        v60Var.f.e.d(v60Var.y());
                        v60Var.a = true;
                    }
                } else if (z4 && z) {
                    l(v60Var, bVar3, rf0Var2.g, v60.b.FIXED, rf0Var3.g);
                    if (bVar == v60.b.MATCH_CONSTRAINT) {
                        v60Var.e.e.m = v60Var.U();
                    } else {
                        v60Var.e.e.d(v60Var.U());
                        v60Var.a = true;
                    }
                }
                if (v60Var.a && (rf0Var = v60Var.f.l) != null) {
                    rf0Var.d(v60Var.q());
                }
            }
        }
    }

    public void n(zc.b bVar) {
        this.g = bVar;
    }
}
