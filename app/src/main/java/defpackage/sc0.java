package defpackage;

import defpackage.o50;
import defpackage.rc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sc0 {
    private p50 a;
    private p50 d;
    private boolean b = true;
    private boolean c = true;
    private ArrayList e = new ArrayList();
    private ArrayList f = new ArrayList();
    private rc.b g = null;
    private rc.a h = new rc.a();
    ArrayList i = new ArrayList();

    public sc0(p50 p50Var) {
        this.a = p50Var;
        this.d = p50Var;
    }

    private void a(tc0 tc0Var, int i, int i2, tc0 tc0Var2, ArrayList arrayList, i62 i62Var) {
        int i3;
        tc0 tc0Var3;
        ArrayList arrayList2;
        c03 c03Var = tc0Var.d;
        if (c03Var.c == null) {
            p50 p50Var = this.a;
            if (c03Var == p50Var.e || c03Var == p50Var.f) {
                return;
            }
            if (i62Var == null) {
                i62Var = new i62(c03Var, i2);
                arrayList.add(i62Var);
            }
            i62 i62Var2 = i62Var;
            c03Var.c = i62Var2;
            i62Var2.a(c03Var);
            for (nc0 nc0Var : c03Var.h.k) {
                if (nc0Var instanceof tc0) {
                    i3 = i;
                    tc0Var3 = tc0Var2;
                    arrayList2 = arrayList;
                    a((tc0) nc0Var, i3, 0, tc0Var3, arrayList2, i62Var2);
                } else {
                    i3 = i;
                    tc0Var3 = tc0Var2;
                    arrayList2 = arrayList;
                }
                i = i3;
                tc0Var2 = tc0Var3;
                arrayList = arrayList2;
            }
            int i4 = i;
            tc0 tc0Var4 = tc0Var2;
            ArrayList arrayList3 = arrayList;
            for (nc0 nc0Var2 : c03Var.i.k) {
                if (nc0Var2 instanceof tc0) {
                    a((tc0) nc0Var2, i4, 1, tc0Var4, arrayList3, i62Var2);
                }
            }
            if (i4 == 1 && (c03Var instanceof fx2)) {
                for (nc0 nc0Var3 : ((fx2) c03Var).k.k) {
                    if (nc0Var3 instanceof tc0) {
                        a((tc0) nc0Var3, i4, 2, tc0Var4, arrayList3, i62Var2);
                    }
                }
            }
            for (tc0 tc0Var5 : c03Var.h.l) {
                if (tc0Var5 == tc0Var4) {
                    i62Var2.b = true;
                }
                a(tc0Var5, i4, 0, tc0Var4, arrayList3, i62Var2);
            }
            for (tc0 tc0Var6 : c03Var.i.l) {
                if (tc0Var6 == tc0Var4) {
                    i62Var2.b = true;
                }
                a(tc0Var6, i4, 1, tc0Var4, arrayList3, i62Var2);
            }
            if (i4 == 1 && (c03Var instanceof fx2)) {
                Iterator it = ((fx2) c03Var).k.l.iterator();
                while (it.hasNext()) {
                    a((tc0) it.next(), i4, 2, tc0Var4, arrayList3, i62Var2);
                }
            }
        }
    }

    private boolean b(p50 p50Var) {
        float f;
        o50.b bVar;
        o50.b[] bVarArr;
        o50.b bVar2;
        o50.b bVar3;
        o50.b bVar4;
        o50.b bVar5;
        o50.b bVar6;
        ArrayList arrayList = p50Var.G0;
        int size = arrayList.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o50 o50Var = (o50) obj;
            o50.b[] bVarArr2 = o50Var.O;
            o50.b bVar7 = bVarArr2[c];
            o50.b bVar8 = bVarArr2[1];
            if (o50Var.P() == 8) {
                o50Var.a = true;
            } else {
                if (o50Var.q < 1.0f && bVar7 == o50.b.MATCH_CONSTRAINT) {
                    o50Var.l = 2;
                }
                if (o50Var.t < 1.0f && bVar8 == o50.b.MATCH_CONSTRAINT) {
                    o50Var.m = 2;
                }
                if (o50Var.u() > 0.0f) {
                    o50.b bVar9 = o50.b.MATCH_CONSTRAINT;
                    if (bVar7 == bVar9 && (bVar8 == o50.b.WRAP_CONTENT || bVar8 == o50.b.FIXED)) {
                        o50Var.l = 3;
                    } else if (bVar8 == bVar9 && (bVar7 == o50.b.WRAP_CONTENT || bVar7 == o50.b.FIXED)) {
                        o50Var.m = 3;
                    } else if (bVar7 == bVar9 && bVar8 == bVar9) {
                        if (o50Var.l == 0) {
                            o50Var.l = 3;
                        }
                        if (o50Var.m == 0) {
                            o50Var.m = 3;
                        }
                    }
                }
                o50.b bVar10 = o50.b.MATCH_CONSTRAINT;
                if (bVar7 == bVar10 && o50Var.l == 1 && (o50Var.D.d == null || o50Var.F.d == null)) {
                    bVar7 = o50.b.WRAP_CONTENT;
                }
                if (bVar8 == bVar10 && o50Var.m == 1 && (o50Var.E.d == null || o50Var.G.d == null)) {
                    bVar8 = o50.b.WRAP_CONTENT;
                }
                o50.b bVar11 = bVar8;
                pw0 pw0Var = o50Var.e;
                pw0Var.d = bVar7;
                int i2 = o50Var.l;
                pw0Var.a = i2;
                fx2 fx2Var = o50Var.f;
                fx2Var.d = bVar11;
                int i3 = o50Var.m;
                fx2Var.a = i3;
                o50.b bVar12 = o50.b.MATCH_PARENT;
                if ((bVar7 == bVar12 || bVar7 == o50.b.FIXED || bVar7 == o50.b.WRAP_CONTENT) && (bVar11 == bVar12 || bVar11 == o50.b.FIXED || bVar11 == o50.b.WRAP_CONTENT)) {
                    o50.b bVar13 = bVar7;
                    int Q = o50Var.Q();
                    if (bVar13 == bVar12) {
                        Q = (p50Var.Q() - o50Var.D.e) - o50Var.F.e;
                        bVar13 = o50.b.FIXED;
                    }
                    int i4 = Q;
                    int w = o50Var.w();
                    if (bVar11 == bVar12) {
                        w = (p50Var.w() - o50Var.E.e) - o50Var.G.e;
                        bVar11 = o50.b.FIXED;
                    }
                    l(o50Var, bVar13, i4, bVar11, w);
                    o50Var.e.e.d(o50Var.Q());
                    o50Var.f.e.d(o50Var.w());
                    o50Var.a = true;
                } else {
                    if (bVar7 == bVar10) {
                        o50.b bVar14 = o50.b.WRAP_CONTENT;
                        f = 1.0f;
                        if (bVar11 == bVar14 || bVar11 == o50.b.FIXED) {
                            if (i2 == 3) {
                                if (bVar11 == bVar14) {
                                    l(o50Var, bVar14, 0, bVar14, 0);
                                }
                                int w2 = o50Var.w();
                                int i5 = (int) ((w2 * o50Var.S) + 0.5f);
                                o50.b bVar15 = o50.b.FIXED;
                                l(o50Var, bVar15, i5, bVar15, w2);
                                o50Var.e.e.d(o50Var.Q());
                                o50Var.f.e.d(o50Var.w());
                                o50Var.a = true;
                            } else if (i2 == 1) {
                                l(o50Var, bVar14, 0, bVar11, 0);
                                o50Var.e.e.m = o50Var.Q();
                            } else if (i2 == 2) {
                                o50.b bVar16 = p50Var.O[0];
                                o50.b bVar17 = o50.b.FIXED;
                                if (bVar16 == bVar17 || bVar16 == bVar12) {
                                    l(o50Var, bVar17, (int) ((o50Var.q * p50Var.Q()) + 0.5f), bVar11, o50Var.w());
                                    o50Var.e.e.d(o50Var.Q());
                                    o50Var.f.e.d(o50Var.w());
                                    o50Var.a = true;
                                }
                            } else {
                                h50[] h50VarArr = o50Var.L;
                                if (h50VarArr[0].d == null || h50VarArr[1].d == null) {
                                    l(o50Var, bVar14, 0, bVar11, 0);
                                    o50Var.e.e.d(o50Var.Q());
                                    o50Var.f.e.d(o50Var.w());
                                    o50Var.a = true;
                                }
                            }
                        }
                    } else {
                        f = 1.0f;
                    }
                    if (bVar11 != bVar10 || (bVar7 != (bVar5 = o50.b.WRAP_CONTENT) && bVar7 != o50.b.FIXED)) {
                        bVar = bVar7;
                    } else if (i3 == 3) {
                        if (bVar7 == bVar5) {
                            l(o50Var, bVar5, 0, bVar5, 0);
                        }
                        int Q2 = o50Var.Q();
                        float f2 = o50Var.S;
                        if (o50Var.v() == -1) {
                            f2 = f / f2;
                        }
                        o50.b bVar18 = o50.b.FIXED;
                        l(o50Var, bVar18, Q2, bVar18, (int) ((Q2 * f2) + 0.5f));
                        o50Var.e.e.d(o50Var.Q());
                        o50Var.f.e.d(o50Var.w());
                        o50Var.a = true;
                    } else if (i3 == 1) {
                        l(o50Var, bVar7, 0, bVar5, 0);
                        o50Var.f.e.m = o50Var.w();
                    } else {
                        bVar = bVar7;
                        if (i3 == 2) {
                            o50.b bVar19 = p50Var.O[1];
                            bVar6 = bVar11;
                            o50.b bVar20 = o50.b.FIXED;
                            if (bVar19 == bVar20 || bVar19 == bVar12) {
                                l(o50Var, bVar, o50Var.Q(), bVar20, (int) ((o50Var.t * p50Var.w()) + 0.5f));
                                o50Var.e.e.d(o50Var.Q());
                                o50Var.f.e.d(o50Var.w());
                                o50Var.a = true;
                            }
                            bVar11 = bVar6;
                        } else {
                            bVar6 = bVar11;
                            h50[] h50VarArr2 = o50Var.L;
                            if (h50VarArr2[2].d == null || h50VarArr2[3].d == null) {
                                l(o50Var, bVar5, 0, bVar6, 0);
                                o50Var.e.e.d(o50Var.Q());
                                o50Var.f.e.d(o50Var.w());
                                o50Var.a = true;
                            }
                            bVar11 = bVar6;
                        }
                    }
                    if (bVar == bVar10 && bVar11 == bVar10) {
                        if (i2 == 1 || i3 == 1) {
                            o50.b bVar21 = o50.b.WRAP_CONTENT;
                            l(o50Var, bVar21, 0, bVar21, 0);
                            o50Var.e.e.m = o50Var.Q();
                            o50Var.f.e.m = o50Var.w();
                        } else if (i3 == 2 && i2 == 2 && (((bVar2 = (bVarArr = p50Var.O)[0]) == (bVar3 = o50.b.FIXED) || bVar2 == bVar3) && ((bVar4 = bVarArr[1]) == bVar3 || bVar4 == bVar3))) {
                            l(o50Var, bVar3, (int) ((o50Var.q * p50Var.Q()) + 0.5f), bVar3, (int) ((o50Var.t * p50Var.w()) + 0.5f));
                            o50Var.e.e.d(o50Var.Q());
                            o50Var.f.e.d(o50Var.w());
                            o50Var.a = true;
                        }
                    }
                }
                c = 0;
            }
        }
        return false;
    }

    private int e(p50 p50Var, int i) {
        int size = this.i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, ((i62) this.i.get(i2)).b(p50Var, i));
        }
        return (int) j;
    }

    private void i(c03 c03Var, int i, ArrayList arrayList) {
        for (nc0 nc0Var : c03Var.h.k) {
            if (nc0Var instanceof tc0) {
                a((tc0) nc0Var, i, 0, c03Var.i, arrayList, null);
            } else if (nc0Var instanceof c03) {
                a(((c03) nc0Var).h, i, 0, c03Var.i, arrayList, null);
            }
        }
        for (nc0 nc0Var2 : c03Var.i.k) {
            if (nc0Var2 instanceof tc0) {
                a((tc0) nc0Var2, i, 1, c03Var.h, arrayList, null);
            } else if (nc0Var2 instanceof c03) {
                a(((c03) nc0Var2).i, i, 1, c03Var.h, arrayList, null);
            }
        }
        int i2 = i;
        if (i2 == 1) {
            for (nc0 nc0Var3 : ((fx2) c03Var).k.k) {
                if (nc0Var3 instanceof tc0) {
                    a((tc0) nc0Var3, i2, 2, null, arrayList, null);
                }
                i2 = i;
            }
        }
    }

    private void l(o50 o50Var, o50.b bVar, int i, o50.b bVar2, int i2) {
        rc.a aVar = this.h;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.g.b(o50Var, aVar);
        o50Var.F0(this.h.e);
        o50Var.i0(this.h.f);
        o50Var.h0(this.h.h);
        o50Var.c0(this.h.g);
    }

    public void c() {
        d(this.e);
        this.i.clear();
        i62.h = 0;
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
        ArrayList arrayList2 = this.d.G0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            o50 o50Var = (o50) obj;
            if (o50Var instanceof mu0) {
                arrayList.add(new nu0(o50Var));
            } else {
                if (o50Var.W()) {
                    if (o50Var.c == null) {
                        o50Var.c = new jj(o50Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(o50Var.c);
                } else {
                    arrayList.add(o50Var.e);
                }
                if (o50Var.Y()) {
                    if (o50Var.d == null) {
                        o50Var.d = new jj(o50Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(o50Var.d);
                } else {
                    arrayList.add(o50Var.f);
                }
                if (o50Var instanceof lv0) {
                    arrayList.add(new kv0(o50Var));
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
            ((c03) obj2).f();
        }
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            c03 c03Var = (c03) obj3;
            if (c03Var.b != this.d) {
                c03Var.d();
            }
        }
    }

    public boolean f(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.b || this.c) {
            ArrayList arrayList = this.a.G0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o50 o50Var = (o50) obj;
                o50Var.a = false;
                o50Var.e.r();
                o50Var.f.q();
            }
            p50 p50Var = this.a;
            p50Var.a = false;
            p50Var.e.r();
            this.a.f.q();
            this.c = false;
        }
        if (b(this.d)) {
            return false;
        }
        this.a.G0(0);
        this.a.H0(0);
        o50.b t = this.a.t(0);
        o50.b t2 = this.a.t(1);
        if (this.b) {
            c();
        }
        int R = this.a.R();
        int S = this.a.S();
        this.a.e.h.d(R);
        this.a.f.h.d(S);
        m();
        o50.b bVar = o50.b.WRAP_CONTENT;
        if (t == bVar || t2 == bVar) {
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
                    if (!((c03) obj2).m()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && t == o50.b.WRAP_CONTENT) {
                this.a.m0(o50.b.FIXED);
                p50 p50Var2 = this.a;
                p50Var2.F0(e(p50Var2, 0));
                p50 p50Var3 = this.a;
                p50Var3.e.e.d(p50Var3.Q());
            }
            if (z && t2 == o50.b.WRAP_CONTENT) {
                this.a.B0(o50.b.FIXED);
                p50 p50Var4 = this.a;
                p50Var4.i0(e(p50Var4, 1));
                p50 p50Var5 = this.a;
                p50Var5.f.e.d(p50Var5.w());
            }
        }
        p50 p50Var6 = this.a;
        o50.b bVar2 = p50Var6.O[0];
        o50.b bVar3 = o50.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == o50.b.MATCH_PARENT) {
            int Q = p50Var6.Q() + R;
            this.a.e.i.d(Q);
            this.a.e.e.d(Q - R);
            m();
            p50 p50Var7 = this.a;
            o50.b bVar4 = p50Var7.O[1];
            if (bVar4 == bVar3 || bVar4 == o50.b.MATCH_PARENT) {
                int w = p50Var7.w() + S;
                this.a.f.i.d(w);
                this.a.f.e.d(w - S);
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
            c03 c03Var = (c03) obj3;
            if (c03Var.b != this.a || c03Var.g) {
                c03Var.e();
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
            c03 c03Var2 = (c03) obj4;
            if (z2 || c03Var2.b != this.a) {
                if (!c03Var2.h.j) {
                    break;
                }
                if (!c03Var2.i.j) {
                    if (!(c03Var2 instanceof nu0)) {
                        break;
                    }
                }
                if (!c03Var2.e.j && !(c03Var2 instanceof jj) && !(c03Var2 instanceof nu0)) {
                    break;
                }
            }
        }
        this.a.m0(t);
        this.a.B0(t2);
        return z3;
    }

    public boolean g(boolean z) {
        if (this.b) {
            ArrayList arrayList = this.a.G0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o50 o50Var = (o50) obj;
                o50Var.a = false;
                pw0 pw0Var = o50Var.e;
                pw0Var.e.j = false;
                pw0Var.g = false;
                pw0Var.r();
                fx2 fx2Var = o50Var.f;
                fx2Var.e.j = false;
                fx2Var.g = false;
                fx2Var.q();
            }
            p50 p50Var = this.a;
            p50Var.a = false;
            pw0 pw0Var2 = p50Var.e;
            pw0Var2.e.j = false;
            pw0Var2.g = false;
            pw0Var2.r();
            fx2 fx2Var2 = this.a.f;
            fx2Var2.e.j = false;
            fx2Var2.g = false;
            fx2Var2.q();
            c();
        }
        if (b(this.d)) {
            return false;
        }
        this.a.G0(0);
        this.a.H0(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    public boolean h(boolean z, int i) {
        boolean z2;
        o50.b bVar;
        boolean z3 = false;
        o50.b t = this.a.t(0);
        o50.b t2 = this.a.t(1);
        int R = this.a.R();
        int S = this.a.S();
        if (z && (t == (bVar = o50.b.WRAP_CONTENT) || t2 == bVar)) {
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                c03 c03Var = (c03) obj;
                if (c03Var.f == i && !c03Var.m()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && t == o50.b.WRAP_CONTENT) {
                    this.a.m0(o50.b.FIXED);
                    p50 p50Var = this.a;
                    p50Var.F0(e(p50Var, 0));
                    p50 p50Var2 = this.a;
                    p50Var2.e.e.d(p50Var2.Q());
                }
            } else if (z && t2 == o50.b.WRAP_CONTENT) {
                this.a.B0(o50.b.FIXED);
                p50 p50Var3 = this.a;
                p50Var3.i0(e(p50Var3, 1));
                p50 p50Var4 = this.a;
                p50Var4.f.e.d(p50Var4.w());
            }
        }
        if (i == 0) {
            p50 p50Var5 = this.a;
            o50.b bVar2 = p50Var5.O[0];
            if (bVar2 == o50.b.FIXED || bVar2 == o50.b.MATCH_PARENT) {
                int Q = p50Var5.Q() + R;
                this.a.e.i.d(Q);
                this.a.e.e.d(Q - R);
                z2 = true;
            }
            z2 = false;
        } else {
            p50 p50Var6 = this.a;
            o50.b bVar3 = p50Var6.O[1];
            if (bVar3 == o50.b.FIXED || bVar3 == o50.b.MATCH_PARENT) {
                int w = p50Var6.w() + S;
                this.a.f.i.d(w);
                this.a.f.e.d(w - S);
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
            c03 c03Var2 = (c03) obj2;
            if (c03Var2.f == i && (c03Var2.b != this.a || c03Var2.g)) {
                c03Var2.e();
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
            c03 c03Var3 = (c03) obj3;
            if (c03Var3.f == i && (z2 || c03Var3.b != this.a)) {
                if (!c03Var3.h.j) {
                    break;
                }
                if (!c03Var3.i.j) {
                    break;
                }
                if (!(c03Var3 instanceof jj) && !c03Var3.e.j) {
                    break;
                }
            }
        }
        this.a.m0(t);
        this.a.B0(t2);
        return z3;
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public void m() {
        pd0 pd0Var;
        ArrayList arrayList = this.a.G0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o50 o50Var = (o50) obj;
            if (!o50Var.a) {
                o50.b[] bVarArr = o50Var.O;
                o50.b bVar = bVarArr[0];
                o50.b bVar2 = bVarArr[1];
                int i2 = o50Var.l;
                int i3 = o50Var.m;
                o50.b bVar3 = o50.b.WRAP_CONTENT;
                boolean z = bVar == bVar3 || (bVar == o50.b.MATCH_CONSTRAINT && i2 == 1);
                boolean z2 = bVar2 == bVar3 || (bVar2 == o50.b.MATCH_CONSTRAINT && i3 == 1);
                pd0 pd0Var2 = o50Var.e.e;
                boolean z3 = pd0Var2.j;
                pd0 pd0Var3 = o50Var.f.e;
                boolean z4 = pd0Var3.j;
                if (z3 && z4) {
                    o50.b bVar4 = o50.b.FIXED;
                    l(o50Var, bVar4, pd0Var2.g, bVar4, pd0Var3.g);
                    o50Var.a = true;
                } else if (z3 && z2) {
                    l(o50Var, o50.b.FIXED, pd0Var2.g, bVar3, pd0Var3.g);
                    if (bVar2 == o50.b.MATCH_CONSTRAINT) {
                        o50Var.f.e.m = o50Var.w();
                    } else {
                        o50Var.f.e.d(o50Var.w());
                        o50Var.a = true;
                    }
                } else if (z4 && z) {
                    l(o50Var, bVar3, pd0Var2.g, o50.b.FIXED, pd0Var3.g);
                    if (bVar == o50.b.MATCH_CONSTRAINT) {
                        o50Var.e.e.m = o50Var.Q();
                    } else {
                        o50Var.e.e.d(o50Var.Q());
                        o50Var.a = true;
                    }
                }
                if (o50Var.a && (pd0Var = o50Var.f.l) != null) {
                    pd0Var.d(o50Var.o());
                }
            }
        }
    }

    public void n(rc.b bVar) {
        this.g = bVar;
    }
}
