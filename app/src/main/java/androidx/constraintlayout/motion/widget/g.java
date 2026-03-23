package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.motion.widget.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.ax2;
import defpackage.e90;
import defpackage.g03;
import defpackage.n41;
import defpackage.o50;
import defpackage.s41;
import defpackage.vg0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g {
    private s41[] A;
    View a;
    int b;
    String c;
    private e90[] i;
    private e90 j;
    private int[] n;
    private double[] o;
    private double[] p;
    private String[] q;
    private int[] r;
    private HashMap x;
    private HashMap y;
    private HashMap z;
    private int d = -1;
    private h e = new h();
    private h f = new h();
    private f g = new f();
    private f h = new f();
    float k = Float.NaN;
    float l = 0.0f;
    float m = 1.0f;
    private int s = 4;
    private float[] t = new float[4];
    private ArrayList u = new ArrayList();
    private float[] v = new float[1];
    private ArrayList w = new ArrayList();
    private int B = n41.a;

    g(View view) {
        s(view);
    }

    private float e(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.m;
            if (f3 != 1.0d) {
                float f4 = this.l;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = (f - f4) * f3;
                }
            }
        }
        vg0 vg0Var = this.e.m;
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        float f5 = Float.NaN;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h hVar = (h) obj;
            vg0 vg0Var2 = hVar.m;
            if (vg0Var2 != null) {
                float f6 = hVar.o;
                if (f6 < f) {
                    vg0Var = vg0Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = hVar.o;
                }
            }
        }
        if (vg0Var != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) vg0Var.a(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) vg0Var.b(d);
            }
        }
        return f;
    }

    private float l() {
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        float f2 = 0.0f;
        while (i < 100) {
            float f3 = i * f;
            double d3 = f3;
            vg0 vg0Var = this.e.m;
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            float f4 = Float.NaN;
            int i2 = 0;
            float f5 = 0.0f;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                float f6 = f;
                h hVar = (h) obj;
                ArrayList arrayList2 = arrayList;
                vg0 vg0Var2 = hVar.m;
                if (vg0Var2 != null) {
                    float f7 = hVar.o;
                    if (f7 < f3) {
                        f5 = f7;
                        vg0Var = vg0Var2;
                    } else if (Float.isNaN(f4)) {
                        f4 = hVar.o;
                    }
                }
                arrayList = arrayList2;
                f = f6;
            }
            float f8 = f;
            if (vg0Var != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                d3 = (((float) vg0Var.a((f3 - f5) / r16)) * (f4 - f5)) + f5;
            }
            this.i[0].d(d3, this.o);
            this.e.f(this.n, this.o, fArr, 0);
            if (i > 0) {
                f2 = (float) (f2 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            }
            d = fArr[0];
            d2 = fArr[1];
            i++;
            f = f8;
        }
        return f2;
    }

    private void n(h hVar) {
        hVar.k((int) this.a.getX(), (int) this.a.getY(), this.a.getWidth(), this.a.getHeight());
    }

    void a(ArrayList arrayList) {
        this.w.addAll(arrayList);
    }

    int b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h = this.i[0].h();
        if (iArr != null) {
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                iArr[i] = ((h) obj).y;
                i++;
            }
        }
        int i3 = 0;
        for (double d : h) {
            this.i[0].d(d, this.o);
            this.e.f(this.n, this.o, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void c(float[] r24, int r25) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.g.c(float[], int):void");
    }

    void d(float f, float[] fArr, int i) {
        this.i[0].d(e(f, null), this.o);
        this.e.i(this.n, this.o, fArr, i);
    }

    void f(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float e = e(f, this.v);
        e90[] e90VarArr = this.i;
        int i = 0;
        if (e90VarArr == null) {
            h hVar = this.f;
            float f4 = hVar.q;
            h hVar2 = this.e;
            float f5 = f4 - hVar2.q;
            float f6 = hVar.r - hVar2.r;
            float f7 = (hVar.s - hVar2.s) + f5;
            float f8 = (hVar.t - hVar2.t) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = e;
        e90VarArr[0].g(d, this.p);
        this.i[0].d(d, this.o);
        float f9 = this.v[0];
        while (true) {
            dArr = this.p;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * f9;
            i++;
        }
        e90 e90Var = this.j;
        if (e90Var == null) {
            this.e.l(f2, f3, fArr, this.n, dArr, this.o);
            return;
        }
        double[] dArr2 = this.o;
        if (dArr2.length > 0) {
            e90Var.d(d, dArr2);
            this.j.g(d, this.p);
            this.e.l(f2, f3, fArr, this.n, this.p, this.o);
        }
    }

    public int g() {
        int i = this.e.n;
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i = Math.max(i, ((h) obj).n);
        }
        return Math.max(i, this.f.n);
    }

    float h() {
        return this.f.q;
    }

    float i() {
        return this.f.r;
    }

    h j(int i) {
        return (h) this.u.get(i);
    }

    void k(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float e = e(f, this.v);
        HashMap hashMap = this.y;
        j jVar = hashMap == null ? null : (j) hashMap.get("translationX");
        HashMap hashMap2 = this.y;
        j jVar2 = hashMap2 == null ? null : (j) hashMap2.get("translationY");
        HashMap hashMap3 = this.y;
        j jVar3 = hashMap3 == null ? null : (j) hashMap3.get("rotation");
        HashMap hashMap4 = this.y;
        j jVar4 = hashMap4 == null ? null : (j) hashMap4.get("scaleX");
        HashMap hashMap5 = this.y;
        j jVar5 = hashMap5 == null ? null : (j) hashMap5.get("scaleY");
        HashMap hashMap6 = this.z;
        c cVar = hashMap6 == null ? null : (c) hashMap6.get("translationX");
        HashMap hashMap7 = this.z;
        c cVar2 = hashMap7 == null ? null : (c) hashMap7.get("translationY");
        HashMap hashMap8 = this.z;
        c cVar3 = hashMap8 == null ? null : (c) hashMap8.get("rotation");
        HashMap hashMap9 = this.z;
        c cVar4 = hashMap9 == null ? null : (c) hashMap9.get("scaleX");
        HashMap hashMap10 = this.z;
        c cVar5 = hashMap10 != null ? (c) hashMap10.get("scaleY") : null;
        ax2 ax2Var = new ax2();
        ax2Var.b();
        ax2Var.d(jVar3, e);
        ax2Var.h(jVar, jVar2, e);
        ax2Var.f(jVar4, jVar5, e);
        ax2Var.c(cVar3, e);
        ax2Var.g(cVar, cVar2, e);
        ax2Var.e(cVar4, cVar5, e);
        e90 e90Var = this.j;
        if (e90Var != null) {
            double[] dArr = this.o;
            if (dArr.length > 0) {
                double d = e;
                e90Var.d(d, dArr);
                this.j.g(d, this.p);
                this.e.l(f2, f3, fArr, this.n, this.p, this.o);
            }
            ax2Var.a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.i == null) {
            h hVar = this.f;
            float f4 = hVar.q;
            h hVar2 = this.e;
            float f5 = f4 - hVar2.q;
            float f6 = hVar.r - hVar2.r;
            float f7 = (hVar.s - hVar2.s) + f5;
            float f8 = f6 + (hVar.t - hVar2.t);
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            ax2Var.b();
            ax2Var.d(jVar3, e);
            ax2Var.h(jVar, jVar2, e);
            ax2Var.f(jVar4, jVar5, e);
            ax2Var.c(cVar3, e);
            ax2Var.g(cVar, cVar2, e);
            ax2Var.e(cVar4, cVar5, e);
            ax2Var.a(f2, f3, i, i2, fArr);
            return;
        }
        double e2 = e(e, this.v);
        this.i[0].g(e2, this.p);
        this.i[0].d(e2, this.o);
        float f9 = this.v[0];
        while (true) {
            double[] dArr2 = this.p;
            if (i3 >= dArr2.length) {
                this.e.l(f2, f3, fArr, this.n, dArr2, this.o);
                ax2Var.a(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * f9;
                i3++;
            }
        }
    }

    boolean m(View view, float f, long j, b bVar) {
        k.d dVar;
        boolean z;
        View view2;
        float f2;
        char c;
        float f3;
        Iterator it;
        double d;
        View view3 = view;
        float e = e(f, null);
        HashMap hashMap = this.y;
        if (hashMap != null) {
            Iterator it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                ((j) it2.next()).f(view3, e);
            }
        }
        HashMap hashMap2 = this.x;
        if (hashMap2 != null) {
            dVar = null;
            boolean z2 = false;
            for (k kVar : hashMap2.values()) {
                if (kVar instanceof k.d) {
                    dVar = (k.d) kVar;
                } else {
                    z2 |= kVar.e(view3, e, j, bVar);
                    view3 = view;
                }
            }
            z = z2;
        } else {
            dVar = null;
            z = false;
        }
        float f4 = e;
        e90[] e90VarArr = this.i;
        char c2 = 1;
        if (e90VarArr != null) {
            double d2 = f4;
            e90VarArr[0].d(d2, this.o);
            this.i[0].g(d2, this.p);
            e90 e90Var = this.j;
            if (e90Var != null) {
                double[] dArr = this.o;
                if (dArr.length > 0) {
                    e90Var.d(d2, dArr);
                    this.j.g(d2, this.p);
                }
            }
            this.e.m(view, this.n, this.o, this.p, null);
            HashMap hashMap3 = this.y;
            if (hashMap3 != null) {
                Iterator it3 = hashMap3.values().iterator();
                while (it3.hasNext()) {
                    j jVar = (j) it3.next();
                    if (jVar instanceof j.d) {
                        double[] dArr2 = this.p;
                        double d3 = dArr2[0];
                        double d4 = dArr2[c2];
                        f3 = f4;
                        it = it3;
                        d = d2;
                        ((j.d) jVar).i(view, f3, d3, d4);
                    } else {
                        f3 = f4;
                        it = it3;
                        d = d2;
                    }
                    f4 = f3;
                    d2 = d;
                    it3 = it;
                    c2 = 1;
                }
            }
            double d5 = d2;
            f2 = f4;
            c = 1;
            if (dVar != null) {
                double[] dArr3 = this.p;
                view2 = view;
                boolean i = dVar.i(view2, bVar, f2, j, dArr3[0], dArr3[1]);
                f2 = f2;
                z |= i;
            } else {
                view2 = view;
            }
            int i2 = 1;
            while (true) {
                e90[] e90VarArr2 = this.i;
                if (i2 >= e90VarArr2.length) {
                    break;
                }
                e90VarArr2[i2].e(d5, this.t);
                ((androidx.constraintlayout.widget.a) this.e.x.get(this.q[i2 - 1])).i(view2, this.t);
                i2++;
            }
            f fVar = this.g;
            if (fVar.n == 0) {
                if (f2 <= 0.0f) {
                    view2.setVisibility(fVar.o);
                } else if (f2 >= 1.0f) {
                    view2.setVisibility(this.h.o);
                } else if (this.h.o != fVar.o) {
                    view2.setVisibility(0);
                }
            }
            s41[] s41VarArr = this.A;
            if (s41VarArr != null && s41VarArr.length > 0) {
                s41 s41Var = s41VarArr[0];
                throw null;
            }
        } else {
            view2 = view;
            f2 = f4;
            c = 1;
            h hVar = this.e;
            float f5 = hVar.q;
            h hVar2 = this.f;
            float f6 = f5 + ((hVar2.q - f5) * f2);
            float f7 = hVar.r;
            float f8 = f7 + ((hVar2.r - f7) * f2);
            float f9 = hVar.s;
            float f10 = hVar2.s;
            float f11 = hVar.t;
            float f12 = hVar2.t;
            float f13 = f6 + 0.5f;
            int i3 = (int) f13;
            float f14 = f8 + 0.5f;
            int i4 = (int) f14;
            int i5 = (int) (f13 + ((f10 - f9) * f2) + f9);
            int i6 = (int) (f14 + ((f12 - f11) * f2) + f11);
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (f10 != f9 || f12 != f11) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
            }
            view2.layout(i3, i4, i5, i6);
        }
        HashMap hashMap4 = this.z;
        if (hashMap4 != null) {
            for (c cVar : hashMap4.values()) {
                if (cVar instanceof c.f) {
                    double[] dArr4 = this.p;
                    ((c.f) cVar).h(view2, f2, dArr4[0], dArr4[c]);
                } else {
                    cVar.d(view2, f2);
                }
            }
        }
        return z;
    }

    void o(o50 o50Var, androidx.constraintlayout.widget.c cVar) {
        h hVar = this.f;
        hVar.o = 1.0f;
        hVar.p = 1.0f;
        n(hVar);
        this.f.k(o50Var.R(), o50Var.S(), o50Var.Q(), o50Var.w());
        this.f.a(cVar.r(this.b));
        this.h.h(o50Var, cVar, this.b);
    }

    public void p(int i) {
        this.B = i;
    }

    void q(View view) {
        h hVar = this.e;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        hVar.k(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.g.i(view);
    }

    void r(o50 o50Var, androidx.constraintlayout.widget.c cVar) {
        h hVar = this.e;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        n(hVar);
        this.e.k(o50Var.R(), o50Var.S(), o50Var.Q(), o50Var.w());
        c.a r = cVar.r(this.b);
        this.e.a(r);
        this.k = r.c.f;
        this.g.h(o50Var, cVar, this.b);
    }

    public void s(View view) {
        this.a = view;
        this.b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.c = ((ConstraintLayout.LayoutParams) layoutParams).a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    public void t(int i, int i2, float f, long j) {
        String[] strArr;
        int i3;
        k d;
        j d2;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i4 = this.B;
        if (i4 != n41.a) {
            this.e.w = i4;
        }
        this.g.f(this.h, hashSet2);
        ArrayList arrayList = this.w;
        Object obj = null;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                g03.a(it.next());
                throw null;
            }
        }
        char c = 0;
        if (!hashSet2.isEmpty()) {
            this.y = new HashMap();
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    Iterator it3 = this.w.iterator();
                    if (it3.hasNext()) {
                        g03.a(it3.next());
                        throw null;
                    }
                    d2 = j.c(str, sparseArray);
                } else {
                    d2 = j.d(str);
                }
                if (d2 != null) {
                    d2.g(str);
                    this.y.put(str, d2);
                }
            }
            ArrayList arrayList2 = this.w;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    g03.a(obj2);
                }
            }
            this.g.a(this.y, 0);
            this.h.a(this.y, 100);
            for (String str3 : this.y.keySet()) {
                ((j) this.y.get(str3)).h(hashMap.containsKey(str3) ? ((Integer) hashMap.get(str3)).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.x == null) {
                this.x = new HashMap();
            }
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                String str4 = (String) it4.next();
                if (!this.x.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        Iterator it5 = this.w.iterator();
                        if (it5.hasNext()) {
                            g03.a(it5.next());
                            throw null;
                        }
                        d = k.c(str4, sparseArray2);
                    } else {
                        d = k.d(str4, j);
                    }
                    if (d != null) {
                        d.g(str4);
                        this.x.put(str4, d);
                    }
                }
            }
            ArrayList arrayList3 = this.w;
            if (arrayList3 != null) {
                int size2 = arrayList3.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList3.get(i6);
                    i6++;
                    g03.a(obj3);
                }
            }
            for (String str6 : this.x.keySet()) {
                ((k) this.x.get(str6)).h(hashMap.containsKey(str6) ? ((Integer) hashMap.get(str6)).intValue() : 0);
            }
        }
        int size3 = this.u.size();
        int i7 = size3 + 2;
        h[] hVarArr = new h[i7];
        hVarArr[0] = this.e;
        hVarArr[size3 + 1] = this.f;
        if (this.u.size() > 0 && this.d == -1) {
            this.d = 0;
        }
        ArrayList arrayList4 = this.u;
        int size4 = arrayList4.size();
        int i8 = 1;
        int i9 = 0;
        while (i9 < size4) {
            Object obj4 = arrayList4.get(i9);
            i9++;
            hVarArr[i8] = (h) obj4;
            i8++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f.x.keySet()) {
            if (this.e.x.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.q = strArr2;
        this.r = new int[strArr2.length];
        int i10 = 0;
        while (true) {
            strArr = this.q;
            if (i10 >= strArr.length) {
                break;
            }
            String str8 = strArr[i10];
            this.r[i10] = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= i7) {
                    break;
                }
                if (hVarArr[i11].x.containsKey(str8)) {
                    int[] iArr = this.r;
                    iArr[i10] = iArr[i10] + ((androidx.constraintlayout.widget.a) hVarArr[i11].x.get(str8)).f();
                    break;
                }
                i11++;
            }
            i10++;
        }
        boolean z = hVarArr[0].w != n41.a;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i12 = 1; i12 < i7; i12++) {
            hVarArr[i12].d(hVarArr[i12 - 1], zArr, this.q, z);
        }
        int i13 = 0;
        for (int i14 = 1; i14 < length; i14++) {
            if (zArr[i14]) {
                i13++;
            }
        }
        int[] iArr2 = new int[i13];
        this.n = iArr2;
        this.o = new double[iArr2.length];
        this.p = new double[iArr2.length];
        int i15 = 0;
        for (int i16 = 1; i16 < length; i16++) {
            if (zArr[i16]) {
                this.n[i15] = i16;
                i15++;
            }
        }
        int i17 = 2;
        int[] iArr3 = {i7, this.n.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr3);
        double[] dArr2 = new double[i7];
        for (int i18 = 0; i18 < i7; i18++) {
            hVarArr[i18].e(dArr[i18], this.n);
            dArr2[i18] = hVarArr[i18].o;
        }
        int i19 = 0;
        while (true) {
            int[] iArr4 = this.n;
            if (i19 >= iArr4.length) {
                break;
            }
            if (iArr4[i19] < h.B.length) {
                String str9 = h.B[this.n[i19]] + " [";
                int i20 = 0;
                while (i20 < i7) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str9);
                    int i21 = i19;
                    sb.append(dArr[i20][i21]);
                    str9 = sb.toString();
                    i20++;
                    i19 = i21;
                }
            }
            i19++;
        }
        this.i = new e90[this.q.length + 1];
        int i22 = 0;
        while (true) {
            String[] strArr3 = this.q;
            if (i22 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i22];
            Object obj5 = obj;
            Object[] objArr = obj5;
            int i23 = 0;
            int i24 = 0;
            double[] dArr3 = obj5;
            while (i23 < i7) {
                dArr3 = dArr3;
                if (hVarArr[i23].j(str10)) {
                    if (objArr == null) {
                        int[] iArr5 = new int[i17];
                        iArr5[1] = hVarArr[i23].h(str10);
                        iArr5[c] = i7;
                        objArr = (double[][]) Array.newInstance((Class<?>) cls, iArr5);
                        dArr3 = new double[i7];
                    }
                    h hVar = hVarArr[i23];
                    i3 = i22;
                    dArr3[i24] = hVar.o;
                    hVar.g(str10, objArr[i24], 0);
                    i24++;
                } else {
                    i3 = i22;
                }
                i23++;
                i22 = i3;
                i17 = 2;
                c = 0;
                dArr3 = dArr3;
            }
            i22++;
            this.i[i22] = e90.a(this.d, Arrays.copyOf(dArr3, i24), (double[][]) Arrays.copyOf(objArr, i24));
            i17 = 2;
            obj = null;
            c = 0;
        }
        this.i[0] = e90.a(this.d, dArr2, dArr);
        if (hVarArr[0].w != n41.a) {
            int[] iArr6 = new int[i7];
            double[] dArr4 = new double[i7];
            double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i7, 2);
            for (int i25 = 0; i25 < i7; i25++) {
                iArr6[i25] = hVarArr[i25].w;
                dArr4[i25] = r7.o;
                double[] dArr6 = dArr5[i25];
                dArr6[0] = r7.q;
                dArr6[1] = r7.r;
            }
            this.j = e90.b(iArr6, dArr4, dArr5);
        }
        this.z = new HashMap();
        if (this.w != null) {
            Iterator it6 = hashSet3.iterator();
            float f2 = Float.NaN;
            while (it6.hasNext()) {
                String str11 = (String) it6.next();
                c c2 = c.c(str11);
                if (c2 != null) {
                    if (c2.g() && Float.isNaN(f2)) {
                        f2 = l();
                    }
                    c2.e(str11);
                    this.z.put(str11, c2);
                }
            }
            ArrayList arrayList5 = this.w;
            int size5 = arrayList5.size();
            int i26 = 0;
            while (i26 < size5) {
                Object obj6 = arrayList5.get(i26);
                i26++;
                g03.a(obj6);
            }
            Iterator it7 = this.z.values().iterator();
            while (it7.hasNext()) {
                ((c) it7.next()).f(f2);
            }
        }
    }

    public String toString() {
        return " start: x: " + this.e.q + " y: " + this.e.r + " end: x: " + this.f.q + " y: " + this.f.r;
    }
}
