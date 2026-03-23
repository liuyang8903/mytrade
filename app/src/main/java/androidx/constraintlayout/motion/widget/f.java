package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.c;
import defpackage.o50;
import defpackage.vg0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class f implements Comparable {
    static String[] O = {"position", "x", "y", "width", "height", "pathRotate"};
    private vg0 B;
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    int o;
    private float m = 1.0f;
    int n = 0;
    private boolean p = false;
    private float q = 0.0f;
    private float r = 0.0f;
    private float s = 0.0f;
    public float t = 0.0f;
    private float u = 1.0f;
    private float v = 1.0f;
    private float w = Float.NaN;
    private float x = Float.NaN;
    private float y = 0.0f;
    private float z = 0.0f;
    private float A = 0.0f;
    private int C = 0;
    private float I = Float.NaN;
    private float J = Float.NaN;
    LinkedHashMap K = new LinkedHashMap();
    int L = 0;
    double[] M = new double[18];
    double[] N = new double[18];

    private boolean e(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap hashMap, int i) {
        for (String str : hashMap.keySet()) {
            j jVar = (j) hashMap.get(str);
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    jVar.e(i, Float.isNaN(this.s) ? 0.0f : this.s);
                    break;
                case 1:
                    jVar.e(i, Float.isNaN(this.t) ? 0.0f : this.t);
                    break;
                case 2:
                    jVar.e(i, Float.isNaN(this.y) ? 0.0f : this.y);
                    break;
                case 3:
                    jVar.e(i, Float.isNaN(this.z) ? 0.0f : this.z);
                    break;
                case 4:
                    jVar.e(i, Float.isNaN(this.A) ? 0.0f : this.A);
                    break;
                case 5:
                    jVar.e(i, Float.isNaN(this.J) ? 0.0f : this.J);
                    break;
                case 6:
                    jVar.e(i, Float.isNaN(this.u) ? 1.0f : this.u);
                    break;
                case 7:
                    jVar.e(i, Float.isNaN(this.v) ? 1.0f : this.v);
                    break;
                case '\b':
                    jVar.e(i, Float.isNaN(this.w) ? 0.0f : this.w);
                    break;
                case '\t':
                    jVar.e(i, Float.isNaN(this.x) ? 0.0f : this.x);
                    break;
                case '\n':
                    jVar.e(i, Float.isNaN(this.r) ? 0.0f : this.r);
                    break;
                case 11:
                    jVar.e(i, Float.isNaN(this.q) ? 0.0f : this.q);
                    break;
                case '\f':
                    jVar.e(i, Float.isNaN(this.I) ? 0.0f : this.I);
                    break;
                case '\r':
                    jVar.e(i, Float.isNaN(this.m) ? 1.0f : this.m);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.K.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.K.get(str2);
                            if (jVar instanceof j.b) {
                                ((j.b) jVar).i(i, aVar);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i + ", value" + aVar.d() + jVar);
                                break;
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    public void b(View view) {
        this.o = view.getVisibility();
        this.m = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.p = false;
        this.q = view.getElevation();
        this.r = view.getRotation();
        this.s = view.getRotationX();
        this.t = view.getRotationY();
        this.u = view.getScaleX();
        this.v = view.getScaleY();
        this.w = view.getPivotX();
        this.x = view.getPivotY();
        this.y = view.getTranslationX();
        this.z = view.getTranslationY();
        this.A = view.getTranslationZ();
    }

    public void c(c.a aVar) {
        c.d dVar = aVar.b;
        int i = dVar.c;
        this.n = i;
        int i2 = dVar.b;
        this.o = i2;
        this.m = (i2 == 0 || i != 0) ? dVar.d : 0.0f;
        c.e eVar = aVar.e;
        this.p = eVar.l;
        this.q = eVar.m;
        this.r = eVar.b;
        this.s = eVar.c;
        this.t = eVar.d;
        this.u = eVar.e;
        this.v = eVar.f;
        this.w = eVar.g;
        this.x = eVar.h;
        this.y = eVar.i;
        this.z = eVar.j;
        this.A = eVar.k;
        this.B = vg0.c(aVar.c.c);
        c.C0015c c0015c = aVar.c;
        this.I = c0015c.g;
        this.C = c0015c.e;
        this.J = aVar.b.e;
        for (String str : aVar.f.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) aVar.f.get(str);
            if (aVar2.c() != a.b.STRING_TYPE) {
                this.K.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        return Float.compare(this.D, fVar.D);
    }

    void f(f fVar, HashSet hashSet) {
        if (e(this.m, fVar.m)) {
            hashSet.add("alpha");
        }
        if (e(this.q, fVar.q)) {
            hashSet.add("elevation");
        }
        int i = this.o;
        int i2 = fVar.o;
        if (i != i2 && this.n == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (e(this.r, fVar.r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.I) || !Float.isNaN(fVar.I)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.J) || !Float.isNaN(fVar.J)) {
            hashSet.add("progress");
        }
        if (e(this.s, fVar.s)) {
            hashSet.add("rotationX");
        }
        if (e(this.t, fVar.t)) {
            hashSet.add("rotationY");
        }
        if (e(this.w, fVar.w)) {
            hashSet.add("transformPivotX");
        }
        if (e(this.x, fVar.x)) {
            hashSet.add("transformPivotY");
        }
        if (e(this.u, fVar.u)) {
            hashSet.add("scaleX");
        }
        if (e(this.v, fVar.v)) {
            hashSet.add("scaleY");
        }
        if (e(this.y, fVar.y)) {
            hashSet.add("translationX");
        }
        if (e(this.z, fVar.z)) {
            hashSet.add("translationY");
        }
        if (e(this.A, fVar.A)) {
            hashSet.add("translationZ");
        }
    }

    void g(float f, float f2, float f3, float f4) {
        this.E = f;
        this.F = f2;
        this.G = f3;
        this.H = f4;
    }

    public void h(o50 o50Var, androidx.constraintlayout.widget.c cVar, int i) {
        g(o50Var.R(), o50Var.S(), o50Var.Q(), o50Var.w());
        c(cVar.r(i));
    }

    public void i(View view) {
        g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
