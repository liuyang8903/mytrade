package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.aj0;
import defpackage.gc0;
import defpackage.ic3;
import defpackage.is2;
import defpackage.jc3;
import defpackage.k91;
import defpackage.kc3;
import defpackage.p91;
import defpackage.ra0;
import defpackage.sa3;
import defpackage.zb3;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class g {
    private HashMap A;
    private HashMap B;
    private HashMap C;
    private p91[] D;
    private int E;
    private int F;
    private View G;
    private int H;
    private float I;
    private Interpolator J;
    private boolean K;
    View b;
    int c;
    String d;
    private ra0[] j;
    private ra0 k;
    float o;
    float p;
    private int[] q;
    private double[] r;
    private double[] s;
    private String[] t;
    private int[] u;
    Rect a = new Rect();
    private int e = -1;
    private h f = new h();
    private h g = new h();
    private f h = new f();
    private f i = new f();
    float l = Float.NaN;
    float m = 0.0f;
    float n = 1.0f;
    private int v = 4;
    private float[] w = new float[4];
    private ArrayList x = new ArrayList();
    private float[] y = new float[1];
    private ArrayList z = new ArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Interpolator {
        final /* synthetic */ aj0 a;

        a(aj0 aj0Var) {
            this.a = aj0Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    g(View view) {
        int i = androidx.constraintlayout.motion.widget.a.f;
        this.E = i;
        this.F = i;
        this.G = null;
        this.H = i;
        this.I = Float.NaN;
        this.J = null;
        this.K = false;
        G(view);
    }

    private float g(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.n;
            if (f3 != 1.0d) {
                float f4 = this.m;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        aj0 aj0Var = this.f.m;
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        float f5 = Float.NaN;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h hVar = (h) obj;
            aj0 aj0Var2 = hVar.m;
            if (aj0Var2 != null) {
                float f6 = hVar.o;
                if (f6 < f) {
                    aj0Var = aj0Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = hVar.o;
                }
            }
        }
        if (aj0Var != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) aj0Var.a(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) aj0Var.b(d);
            }
        }
        return f;
    }

    private static Interpolator p(Context context, int i, String str, int i2) {
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        if (i == -1) {
            return new a(aj0.c(str));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    private float s() {
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        float f2 = 0.0f;
        while (i < 100) {
            float f3 = i * f;
            double d3 = f3;
            aj0 aj0Var = this.f.m;
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            float f4 = Float.NaN;
            int i2 = 0;
            float f5 = 0.0f;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                float f6 = f;
                h hVar = (h) obj;
                int i3 = i;
                aj0 aj0Var2 = hVar.m;
                if (aj0Var2 != null) {
                    float f7 = hVar.o;
                    if (f7 < f3) {
                        f5 = f7;
                        aj0Var = aj0Var2;
                    } else if (Float.isNaN(f4)) {
                        f4 = hVar.o;
                    }
                }
                i = i3;
                f = f6;
            }
            float f8 = f;
            int i4 = i;
            if (aj0Var != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                d3 = (((float) aj0Var.a((f3 - f5) / r16)) * (f4 - f5)) + f5;
            }
            this.j[0].d(d3, this.r);
            float f9 = f2;
            this.f.j(d3, this.q, this.r, fArr, 0);
            f2 = i4 > 0 ? (float) (f9 + Math.hypot(d2 - fArr[1], d - fArr[0])) : f9;
            d = fArr[0];
            d2 = fArr[1];
            i = i4 + 1;
            f = f8;
        }
        return f2;
    }

    private void w(h hVar) {
        if (Collections.binarySearch(this.x, hVar) == 0) {
            Log.e("MotionController", " KeyPath position \"" + hVar.p + "\" outside of range");
        }
        this.x.add((-r0) - 1, hVar);
    }

    private void y(h hVar) {
        hVar.t((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    void A(View view) {
        h hVar = this.f;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        this.K = true;
        hVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.g.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.m(view);
        this.i.m(view);
    }

    void B(Rect rect, androidx.constraintlayout.widget.c cVar, int i, int i2) {
        g gVar;
        int i3 = cVar.d;
        if (i3 != 0) {
            gVar = this;
            gVar.z(rect, this.a, i3, i, i2);
            rect = gVar.a;
        } else {
            gVar = this;
        }
        h hVar = gVar.g;
        hVar.o = 1.0f;
        hVar.p = 1.0f;
        y(hVar);
        gVar.g.t(rect.left, rect.top, rect.width(), rect.height());
        gVar.g.d(cVar.y(gVar.c));
        gVar.i.l(rect, cVar, i3, gVar.c);
    }

    public void C(int i) {
        this.E = i;
    }

    void D(View view) {
        h hVar = this.f;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        hVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.m(view);
    }

    public void E(jc3 jc3Var, View view, int i, int i2, int i3) {
        h hVar = this.f;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        Rect rect = new Rect();
        if (i == 1) {
            throw null;
        }
        if (i == 2) {
            throw null;
        }
        this.f.t(rect.left, rect.top, rect.width(), rect.height());
        throw null;
    }

    void F(Rect rect, androidx.constraintlayout.widget.c cVar, int i, int i2) {
        g gVar;
        Rect rect2;
        int i3 = cVar.d;
        if (i3 != 0) {
            gVar = this;
            rect2 = rect;
            gVar.z(rect2, this.a, i3, i, i2);
        } else {
            gVar = this;
            rect2 = rect;
        }
        h hVar = gVar.f;
        hVar.o = 0.0f;
        hVar.p = 0.0f;
        y(hVar);
        gVar.f.t(rect2.left, rect2.top, rect2.width(), rect2.height());
        c.a y = cVar.y(gVar.c);
        gVar.f.d(y);
        gVar.l = y.d.g;
        gVar.h.l(rect2, cVar, i3, gVar.c);
        gVar.F = y.f.i;
        c.C0014c c0014c = y.d;
        gVar.H = c0014c.k;
        gVar.I = c0014c.j;
        Context context = gVar.b.getContext();
        c.C0014c c0014c2 = y.d;
        gVar.J = p(context, c0014c2.m, c0014c2.l, c0014c2.n);
    }

    public void G(View view) {
        this.b = view;
        this.c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.d = ((ConstraintLayout.LayoutParams) layoutParams).a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H(int i, int i2, float f, long j) {
        int i3;
        String[] strArr;
        int i4;
        int i5;
        int i6;
        androidx.constraintlayout.widget.a aVar;
        kc3 g;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        int i7;
        ic3 g2;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i8 = this.E;
        if (i8 != androidx.constraintlayout.motion.widget.a.f) {
            this.f.w = i8;
        }
        this.h.j(this.i, hashSet2);
        ArrayList arrayList = this.z;
        if (arrayList != null) {
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                androidx.constraintlayout.motion.widget.a aVar4 = (androidx.constraintlayout.motion.widget.a) obj;
                if (aVar4 instanceof d) {
                    d dVar = (d) aVar4;
                    w(new h(i, i2, dVar, this.f, this.g));
                    int i10 = dVar.g;
                    if (i10 != androidx.constraintlayout.motion.widget.a.f) {
                        this.e = i10;
                    }
                } else {
                    aVar4.h(hashMap);
                    aVar4.d(hashSet2);
                }
            }
        }
        int i11 = 1;
        if (hashSet2.isEmpty()) {
            i3 = 1;
        } else {
            this.B = new HashMap();
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[i11];
                    ArrayList arrayList2 = this.z;
                    int size2 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        int i13 = i11;
                        androidx.constraintlayout.motion.widget.a aVar5 = (androidx.constraintlayout.motion.widget.a) obj2;
                        HashMap hashMap2 = aVar5.e;
                        if (hashMap2 != null && (aVar3 = (androidx.constraintlayout.widget.a) hashMap2.get(str2)) != null) {
                            sparseArray.append(aVar5.a, aVar3);
                        }
                        i11 = i13;
                    }
                    i7 = i11;
                    g2 = ic3.f(str, sparseArray);
                } else {
                    i7 = i11;
                    g2 = ic3.g(str);
                }
                if (g2 != null) {
                    g2.d(str);
                    this.B.put(str, g2);
                }
                i11 = i7;
            }
            i3 = i11;
            ArrayList arrayList3 = this.z;
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i14 = 0;
                while (i14 < size3) {
                    Object obj3 = arrayList3.get(i14);
                    i14++;
                    androidx.constraintlayout.motion.widget.a aVar6 = (androidx.constraintlayout.motion.widget.a) obj3;
                    if (aVar6 instanceof b) {
                        aVar6.a(this.B);
                    }
                }
            }
            this.h.d(this.B, 0);
            this.i.d(this.B, 100);
            for (String str3 : this.B.keySet()) {
                int intValue = (!hashMap.containsKey(str3) || (num = (Integer) hashMap.get(str3)) == null) ? 0 : num.intValue();
                is2 is2Var = (is2) this.B.get(str3);
                if (is2Var != null) {
                    is2Var.e(intValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.A == null) {
                this.A = new HashMap();
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                String str4 = (String) it2.next();
                if (!this.A.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[i3];
                        ArrayList arrayList4 = this.z;
                        int size4 = arrayList4.size();
                        int i15 = 0;
                        while (i15 < size4) {
                            Object obj4 = arrayList4.get(i15);
                            i15++;
                            androidx.constraintlayout.motion.widget.a aVar7 = (androidx.constraintlayout.motion.widget.a) obj4;
                            HashMap hashMap3 = aVar7.e;
                            if (hashMap3 != null && (aVar2 = (androidx.constraintlayout.widget.a) hashMap3.get(str5)) != null) {
                                sparseArray2.append(aVar7.a, aVar2);
                            }
                        }
                        g = kc3.f(str4, sparseArray2);
                    } else {
                        g = kc3.g(str4, j);
                    }
                    if (g != null) {
                        g.c(str4);
                        this.A.put(str4, g);
                    }
                }
            }
            ArrayList arrayList5 = this.z;
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i16 = 0;
                while (i16 < size5) {
                    Object obj5 = arrayList5.get(i16);
                    i16++;
                }
            }
            for (String str6 : this.A.keySet()) {
                ((kc3) this.A.get(str6)).d(hashMap.containsKey(str6) ? ((Integer) hashMap.get(str6)).intValue() : 0);
            }
        }
        int size6 = this.x.size();
        int i17 = size6 + 2;
        h[] hVarArr = new h[i17];
        hVarArr[0] = this.f;
        hVarArr[size6 + 1] = this.g;
        if (this.x.size() > 0 && this.e == -1) {
            this.e = 0;
        }
        ArrayList arrayList6 = this.x;
        int size7 = arrayList6.size();
        int i18 = i3;
        int i19 = 0;
        while (i19 < size7) {
            Object obj6 = arrayList6.get(i19);
            i19++;
            hVarArr[i18] = (h) obj6;
            i18++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.g.A.keySet()) {
            if (this.f.A.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.t = strArr2;
        this.u = new int[strArr2.length];
        int i20 = 0;
        while (true) {
            strArr = this.t;
            if (i20 >= strArr.length) {
                break;
            }
            String str8 = strArr[i20];
            this.u[i20] = 0;
            int i21 = 0;
            while (true) {
                if (i21 >= i17) {
                    break;
                }
                if (hVarArr[i21].A.containsKey(str8) && (aVar = (androidx.constraintlayout.widget.a) hVarArr[i21].A.get(str8)) != null) {
                    int[] iArr = this.u;
                    iArr[i20] = iArr[i20] + aVar.f();
                    break;
                }
                i21++;
            }
            i20++;
        }
        boolean z = hVarArr[0].w != androidx.constraintlayout.motion.widget.a.f ? i3 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i22 = i3; i22 < i17; i22++) {
            hVarArr[i22].g(hVarArr[i22 - 1], zArr, this.t, z);
        }
        int i23 = 0;
        for (int i24 = i3; i24 < length; i24++) {
            if (zArr[i24]) {
                i23++;
            }
        }
        this.q = new int[i23];
        int i25 = 2;
        int max = Math.max(2, i23);
        this.r = new double[max];
        this.s = new double[max];
        int i26 = 0;
        for (int i27 = i3; i27 < length; i27++) {
            if (zArr[i27]) {
                this.q[i26] = i27;
                i26++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i3] = this.q.length;
        iArr2[0] = i17;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i17];
        for (int i28 = 0; i28 < i17; i28++) {
            hVarArr[i28].i(dArr[i28], this.q);
            dArr2[i28] = hVarArr[i28].o;
        }
        int i29 = 0;
        while (true) {
            int[] iArr3 = this.q;
            if (i29 >= iArr3.length) {
                break;
            }
            if (iArr3[i29] < h.F.length) {
                String str9 = h.F[this.q[i29]] + " [";
                for (int i30 = 0; i30 < i17; i30++) {
                    str9 = str9 + dArr[i30][i29];
                }
            }
            i29++;
        }
        this.j = new ra0[this.t.length + 1];
        int i31 = 0;
        while (true) {
            String[] strArr3 = this.t;
            if (i31 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i31];
            double[] dArr3 = null;
            double[][] dArr4 = null;
            int i32 = 0;
            int i33 = 0;
            while (i32 < i17) {
                if (hVarArr[i32].o(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i17];
                        int[] iArr4 = new int[i25];
                        iArr4[i3] = hVarArr[i32].m(str10);
                        i6 = 0;
                        iArr4[0] = i17;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i6 = 0;
                    }
                    h hVar = hVarArr[i32];
                    i5 = i31;
                    dArr3[i33] = hVar.o;
                    hVar.l(str10, dArr4[i33], i6);
                    i33++;
                } else {
                    i5 = i31;
                }
                i32++;
                i31 = i5;
                i25 = 2;
            }
            int i34 = i31 + 1;
            this.j[i34] = ra0.a(this.e, Arrays.copyOf(dArr3, i33), (double[][]) Arrays.copyOf(dArr4, i33));
            i31 = i34;
            i25 = 2;
        }
        this.j[0] = ra0.a(this.e, dArr2, dArr);
        if (hVarArr[0].w != androidx.constraintlayout.motion.widget.a.f) {
            int[] iArr5 = new int[i17];
            double[] dArr5 = new double[i17];
            int[] iArr6 = new int[2];
            iArr6[i3] = 2;
            iArr6[0] = i17;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i35 = 0; i35 < i17; i35++) {
                iArr5[i35] = hVarArr[i35].w;
                dArr5[i35] = r7.o;
                double[] dArr7 = dArr6[i35];
                dArr7[0] = r7.q;
                dArr7[i3] = r7.r;
            }
            i4 = 0;
            this.k = ra0.b(iArr5, dArr5, dArr6);
        } else {
            i4 = 0;
        }
        this.C = new HashMap();
        if (this.z != null) {
            Iterator it3 = hashSet3.iterator();
            float f2 = Float.NaN;
            while (it3.hasNext()) {
                String str11 = (String) it3.next();
                zb3 f3 = zb3.f(str11);
                if (f3 != null) {
                    if (f3.e() && Float.isNaN(f2)) {
                        f2 = s();
                    }
                    f3.c(str11);
                    this.C.put(str11, f3);
                }
            }
            ArrayList arrayList7 = this.z;
            int size8 = arrayList7.size();
            int i36 = i4;
            while (i36 < size8) {
                Object obj7 = arrayList7.get(i36);
                i36++;
            }
            Iterator it4 = this.C.values().iterator();
            while (it4.hasNext()) {
                ((zb3) it4.next()).d(f2);
            }
        }
    }

    public void I(g gVar) {
        this.f.w(gVar, gVar.f);
        this.g.w(gVar, gVar.g);
    }

    public void a(androidx.constraintlayout.motion.widget.a aVar) {
        this.z.add(aVar);
    }

    void b(ArrayList arrayList) {
        this.z.addAll(arrayList);
    }

    int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h = this.j[0].h();
        if (iArr != null) {
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                iArr[i] = ((h) obj).B;
                i++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < h.length; i4++) {
            this.j[0].d(h[i4], this.r);
            this.f.j(h[i4], this.q, this.r, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    void d(float[] fArr, int i) {
        int i2 = i;
        float f = 1.0f;
        float f2 = 1.0f / (i2 - 1);
        HashMap hashMap = this.B;
        is2 is2Var = hashMap == null ? null : (is2) hashMap.get("translationX");
        HashMap hashMap2 = this.B;
        is2 is2Var2 = hashMap2 == null ? null : (is2) hashMap2.get("translationY");
        HashMap hashMap3 = this.C;
        zb3 zb3Var = hashMap3 == null ? null : (zb3) hashMap3.get("translationX");
        HashMap hashMap4 = this.C;
        zb3 zb3Var2 = hashMap4 != null ? (zb3) hashMap4.get("translationY") : null;
        int i3 = 0;
        while (i3 < i2) {
            float f3 = i3 * f2;
            float f4 = this.n;
            float f5 = 0.0f;
            if (f4 != f) {
                float f6 = this.m;
                if (f3 < f6) {
                    f3 = 0.0f;
                }
                if (f3 > f6 && f3 < 1.0d) {
                    f3 = Math.min((f3 - f6) * f4, f);
                }
            }
            double d = f3;
            aj0 aj0Var = this.f.m;
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            float f7 = Float.NaN;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                h hVar = (h) obj;
                float f8 = f2;
                aj0 aj0Var2 = hVar.m;
                if (aj0Var2 != null) {
                    float f9 = hVar.o;
                    if (f9 < f3) {
                        f5 = f9;
                        aj0Var = aj0Var2;
                    } else if (Float.isNaN(f7)) {
                        f7 = hVar.o;
                    }
                }
                f2 = f8;
            }
            float f10 = f2;
            if (aj0Var != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d = (((float) aj0Var.a((f3 - f5) / r17)) * (f7 - f5)) + f5;
            }
            this.j[0].d(d, this.r);
            ra0 ra0Var = this.k;
            if (ra0Var != null) {
                double[] dArr = this.r;
                if (dArr.length > 0) {
                    ra0Var.d(d, dArr);
                }
            }
            int i5 = i3 * 2;
            this.f.j(d, this.q, this.r, fArr, i5);
            if (zb3Var != null) {
                fArr[i5] = fArr[i5] + zb3Var.a(f3);
            } else if (is2Var != null) {
                fArr[i5] = fArr[i5] + is2Var.a(f3);
            }
            if (zb3Var2 != null) {
                int i6 = i5 + 1;
                fArr[i6] = fArr[i6] + zb3Var2.a(f3);
            } else if (is2Var2 != null) {
                int i7 = i5 + 1;
                fArr[i7] = fArr[i7] + is2Var2.a(f3);
            }
            i3++;
            i2 = i;
            f2 = f10;
            f = 1.0f;
        }
    }

    void e(float f, float[] fArr, int i) {
        this.j[0].d(g(f, null), this.r);
        this.f.n(this.q, this.r, fArr, i);
    }

    void f(boolean z) {
        p91[] p91VarArr;
        if (!"button".equals(gc0.d(this.b)) || (p91VarArr = this.D) == null || p91VarArr.length <= 0) {
            return;
        }
        p91 p91Var = p91VarArr[0];
        throw null;
    }

    public int h() {
        return this.f.x;
    }

    public void i(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.j[0].d(d, dArr);
        this.j[0].g(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f.k(d, this.q, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.o;
    }

    public float k() {
        return this.p;
    }

    void l(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float g = g(f, this.y);
        ra0[] ra0VarArr = this.j;
        int i = 0;
        if (ra0VarArr == null) {
            h hVar = this.g;
            float f4 = hVar.q;
            h hVar2 = this.f;
            float f5 = f4 - hVar2.q;
            float f6 = hVar.r - hVar2.r;
            float f7 = (hVar.s - hVar2.s) + f5;
            float f8 = (hVar.t - hVar2.t) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = g;
        ra0VarArr[0].g(d, this.s);
        this.j[0].d(d, this.r);
        float f9 = this.y[0];
        while (true) {
            dArr = this.s;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * f9;
            i++;
        }
        ra0 ra0Var = this.k;
        if (ra0Var == null) {
            this.f.u(f2, f3, fArr, this.q, dArr, this.r);
            return;
        }
        double[] dArr2 = this.r;
        if (dArr2.length > 0) {
            ra0Var.d(d, dArr2);
            this.k.g(d, this.s);
            this.f.u(f2, f3, fArr, this.q, this.s, this.r);
        }
    }

    public int m() {
        int i = this.f.n;
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i = Math.max(i, ((h) obj).n);
        }
        return Math.max(i, this.g.n);
    }

    public float n() {
        return this.g.q;
    }

    public float o() {
        return this.g.r;
    }

    h q(int i) {
        return (h) this.x.get(i);
    }

    void r(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float g = g(f, this.y);
        HashMap hashMap = this.B;
        is2 is2Var = hashMap == null ? null : (is2) hashMap.get("translationX");
        HashMap hashMap2 = this.B;
        is2 is2Var2 = hashMap2 == null ? null : (is2) hashMap2.get("translationY");
        HashMap hashMap3 = this.B;
        is2 is2Var3 = hashMap3 == null ? null : (is2) hashMap3.get("rotation");
        HashMap hashMap4 = this.B;
        is2 is2Var4 = hashMap4 == null ? null : (is2) hashMap4.get("scaleX");
        HashMap hashMap5 = this.B;
        is2 is2Var5 = hashMap5 == null ? null : (is2) hashMap5.get("scaleY");
        HashMap hashMap6 = this.C;
        zb3 zb3Var = hashMap6 == null ? null : (zb3) hashMap6.get("translationX");
        HashMap hashMap7 = this.C;
        zb3 zb3Var2 = hashMap7 == null ? null : (zb3) hashMap7.get("translationY");
        HashMap hashMap8 = this.C;
        zb3 zb3Var3 = hashMap8 == null ? null : (zb3) hashMap8.get("rotation");
        HashMap hashMap9 = this.C;
        zb3 zb3Var4 = hashMap9 == null ? null : (zb3) hashMap9.get("scaleX");
        HashMap hashMap10 = this.C;
        zb3 zb3Var5 = hashMap10 != null ? (zb3) hashMap10.get("scaleY") : null;
        sa3 sa3Var = new sa3();
        sa3Var.b();
        sa3Var.d(is2Var3, g);
        sa3Var.h(is2Var, is2Var2, g);
        sa3Var.f(is2Var4, is2Var5, g);
        sa3Var.c(zb3Var3, g);
        sa3Var.g(zb3Var, zb3Var2, g);
        sa3Var.e(zb3Var4, zb3Var5, g);
        ra0 ra0Var = this.k;
        if (ra0Var != null) {
            double[] dArr = this.r;
            if (dArr.length > 0) {
                double d = g;
                ra0Var.d(d, dArr);
                this.k.g(d, this.s);
                this.f.u(f2, f3, fArr, this.q, this.s, this.r);
            }
            sa3Var.a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.j == null) {
            h hVar = this.g;
            float f4 = hVar.q;
            h hVar2 = this.f;
            float f5 = f4 - hVar2.q;
            float f6 = hVar.r - hVar2.r;
            float f7 = (hVar.s - hVar2.s) + f5;
            float f8 = f6 + (hVar.t - hVar2.t);
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            sa3Var.b();
            sa3Var.d(is2Var3, g);
            sa3Var.h(is2Var, is2Var2, g);
            sa3Var.f(is2Var4, is2Var5, g);
            sa3Var.c(zb3Var3, g);
            sa3Var.g(zb3Var, zb3Var2, g);
            sa3Var.e(zb3Var4, zb3Var5, g);
            sa3Var.a(f2, f3, i, i2, fArr);
            return;
        }
        double g2 = g(g, this.y);
        this.j[0].g(g2, this.s);
        this.j[0].d(g2, this.r);
        float f9 = this.y[0];
        while (true) {
            double[] dArr2 = this.s;
            if (i3 >= dArr2.length) {
                this.f.u(f2, f3, fArr, this.q, dArr2, this.r);
                sa3Var.a(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * f9;
                i3++;
            }
        }
    }

    public float t() {
        return this.f.q;
    }

    public String toString() {
        return " start: x: " + this.f.q + " y: " + this.f.r + " end: x: " + this.g.q + " y: " + this.g.r;
    }

    public float u() {
        return this.f.r;
    }

    public View v() {
        return this.b;
    }

    boolean x(View view, float f, long j, k91 k91Var) {
        kc3.d dVar;
        boolean z;
        View view2;
        int i;
        View view3;
        Throwable th;
        float f2;
        double d;
        View view4 = view;
        float g = g(f, null);
        int i2 = this.H;
        if (i2 != androidx.constraintlayout.motion.widget.a.f) {
            float f3 = 1.0f / i2;
            float floor = ((float) Math.floor(g / f3)) * f3;
            float f4 = (g % f3) / f3;
            if (!Float.isNaN(this.I)) {
                f4 = (f4 + this.I) % 1.0f;
            }
            Interpolator interpolator = this.J;
            g = ((interpolator != null ? interpolator.getInterpolation(f4) : ((double) f4) > 0.5d ? 1.0f : 0.0f) * f3) + floor;
        }
        float f5 = g;
        HashMap hashMap = this.B;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((ic3) it.next()).h(view4, f5);
            }
        }
        HashMap hashMap2 = this.A;
        if (hashMap2 != null) {
            dVar = null;
            boolean z2 = false;
            for (kc3 kc3Var : hashMap2.values()) {
                if (kc3Var instanceof kc3.d) {
                    dVar = (kc3.d) kc3Var;
                } else {
                    z2 |= kc3Var.h(view4, f5, j, k91Var);
                    view4 = view;
                }
            }
            z = z2;
        } else {
            dVar = null;
            z = false;
        }
        ra0[] ra0VarArr = this.j;
        if (ra0VarArr != null) {
            double d2 = f5;
            ra0VarArr[0].d(d2, this.r);
            this.j[0].g(d2, this.s);
            ra0 ra0Var = this.k;
            if (ra0Var != null) {
                double[] dArr = this.r;
                if (dArr.length > 0) {
                    ra0Var.d(d2, dArr);
                    this.k.g(d2, this.s);
                }
            }
            if (this.K) {
                view3 = view;
                th = null;
                f2 = 0.0f;
                d = d2;
            } else {
                th = null;
                d = d2;
                f2 = 0.0f;
                this.f.v(f5, view, this.q, this.r, this.s, null);
                f5 = f5;
                view3 = view;
            }
            if (this.F != androidx.constraintlayout.motion.widget.a.f) {
                if (this.G == null) {
                    this.G = ((View) view3.getParent()).findViewById(this.F);
                }
                if (this.G != null) {
                    float top = (r1.getTop() + this.G.getBottom()) / 2.0f;
                    float left = (this.G.getLeft() + this.G.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        view3.setPivotX(left - view3.getLeft());
                        view3.setPivotY(top - view3.getTop());
                    }
                }
            }
            HashMap hashMap3 = this.B;
            if (hashMap3 != null) {
                for (is2 is2Var : hashMap3.values()) {
                    if (is2Var instanceof ic3.d) {
                        double[] dArr2 = this.s;
                        if (dArr2.length > 1) {
                            ((ic3.d) is2Var).i(view3, f5, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.s;
                view2 = view;
                i = 1;
                float f6 = f5;
                f5 = f6;
                z |= dVar.i(view2, k91Var, f6, j, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
                i = 1;
            }
            int i3 = i;
            while (true) {
                ra0[] ra0VarArr2 = this.j;
                if (i3 >= ra0VarArr2.length) {
                    break;
                }
                ra0VarArr2[i3].e(d, this.w);
                ((androidx.constraintlayout.widget.a) this.f.A.get(this.t[i3 - 1])).i(view2, this.w);
                i3++;
            }
            f fVar = this.h;
            if (fVar.n == 0) {
                if (f5 <= f2) {
                    view2.setVisibility(fVar.o);
                } else if (f5 >= 1.0f) {
                    view2.setVisibility(this.i.o);
                } else if (this.i.o != fVar.o) {
                    view2.setVisibility(0);
                }
            }
            p91[] p91VarArr = this.D;
            if (p91VarArr != null && p91VarArr.length > 0) {
                p91 p91Var = p91VarArr[0];
                throw th;
            }
        } else {
            view2 = view;
            i = 1;
            h hVar = this.f;
            float f7 = hVar.q;
            h hVar2 = this.g;
            float f8 = f7 + ((hVar2.q - f7) * f5);
            float f9 = hVar.r;
            float f10 = f9 + ((hVar2.r - f9) * f5);
            float f11 = hVar.s;
            float f12 = hVar2.s;
            float f13 = hVar.t;
            float f14 = hVar2.t;
            float f15 = f8 + 0.5f;
            int i4 = (int) f15;
            float f16 = f10 + 0.5f;
            int i5 = (int) f16;
            int i6 = (int) (f15 + ((f12 - f11) * f5) + f11);
            int i7 = (int) (f16 + ((f14 - f13) * f5) + f13);
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if (f12 != f11 || f14 != f13) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
            }
            view2.layout(i4, i5, i6, i7);
        }
        HashMap hashMap4 = this.C;
        if (hashMap4 != null) {
            for (zb3 zb3Var : hashMap4.values()) {
                if (zb3Var instanceof zb3.d) {
                    double[] dArr4 = this.s;
                    ((zb3.d) zb3Var).h(view2, f5, dArr4[0], dArr4[i]);
                } else {
                    zb3Var.g(view2, f5);
                }
            }
        }
        return z;
    }

    void z(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i3 - ((i4 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 2) {
            int i5 = rect.left + rect.right;
            rect2.left = i2 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 3) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i6 / 2);
            rect2.top = i3 - ((i6 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = i2 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i7 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }
}
