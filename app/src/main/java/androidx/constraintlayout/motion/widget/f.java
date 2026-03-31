package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.c;
import defpackage.aj0;
import defpackage.ic3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class f implements Comparable {
    static String[] P = {"position", "x", "y", "width", "height", "pathRotate"};
    private aj0 B;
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
    private int K = -1;
    LinkedHashMap L = new LinkedHashMap();
    int M = 0;
    double[] N = new double[18];
    double[] O = new double[18];

    private boolean i(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void d(HashMap hashMap, int i) {
        for (String str : hashMap.keySet()) {
            ic3 ic3Var = (ic3) hashMap.get(str);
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
                    ic3Var.c(i, Float.isNaN(this.s) ? 0.0f : this.s);
                    break;
                case 1:
                    ic3Var.c(i, Float.isNaN(this.t) ? 0.0f : this.t);
                    break;
                case 2:
                    ic3Var.c(i, Float.isNaN(this.y) ? 0.0f : this.y);
                    break;
                case 3:
                    ic3Var.c(i, Float.isNaN(this.z) ? 0.0f : this.z);
                    break;
                case 4:
                    ic3Var.c(i, Float.isNaN(this.A) ? 0.0f : this.A);
                    break;
                case 5:
                    ic3Var.c(i, Float.isNaN(this.J) ? 0.0f : this.J);
                    break;
                case 6:
                    ic3Var.c(i, Float.isNaN(this.u) ? 1.0f : this.u);
                    break;
                case 7:
                    ic3Var.c(i, Float.isNaN(this.v) ? 1.0f : this.v);
                    break;
                case '\b':
                    ic3Var.c(i, Float.isNaN(this.w) ? 0.0f : this.w);
                    break;
                case '\t':
                    ic3Var.c(i, Float.isNaN(this.x) ? 0.0f : this.x);
                    break;
                case '\n':
                    ic3Var.c(i, Float.isNaN(this.r) ? 0.0f : this.r);
                    break;
                case 11:
                    ic3Var.c(i, Float.isNaN(this.q) ? 0.0f : this.q);
                    break;
                case '\f':
                    ic3Var.c(i, Float.isNaN(this.I) ? 0.0f : this.I);
                    break;
                case '\r':
                    ic3Var.c(i, Float.isNaN(this.m) ? 1.0f : this.m);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.L.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.L.get(str2);
                            if (ic3Var instanceof ic3.b) {
                                ((ic3.b) ic3Var).i(i, aVar);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + aVar.c() + ic3Var);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    public void e(View view) {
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

    public void f(c.a aVar) {
        c.d dVar = aVar.c;
        int i = dVar.c;
        this.n = i;
        int i2 = dVar.b;
        this.o = i2;
        this.m = (i2 == 0 || i != 0) ? dVar.d : 0.0f;
        c.e eVar = aVar.f;
        this.p = eVar.m;
        this.q = eVar.n;
        this.r = eVar.b;
        this.s = eVar.c;
        this.t = eVar.d;
        this.u = eVar.e;
        this.v = eVar.f;
        this.w = eVar.g;
        this.x = eVar.h;
        this.y = eVar.j;
        this.z = eVar.k;
        this.A = eVar.l;
        this.B = aj0.c(aVar.d.d);
        c.C0014c c0014c = aVar.d;
        this.I = c0014c.i;
        this.C = c0014c.f;
        this.K = c0014c.b;
        this.J = aVar.c.e;
        for (String str : aVar.g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) aVar.g.get(str);
            if (aVar2.e()) {
                this.L.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        return Float.compare(this.D, fVar.D);
    }

    void j(f fVar, HashSet hashSet) {
        if (i(this.m, fVar.m)) {
            hashSet.add("alpha");
        }
        if (i(this.q, fVar.q)) {
            hashSet.add("elevation");
        }
        int i = this.o;
        int i2 = fVar.o;
        if (i != i2 && this.n == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (i(this.r, fVar.r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.I) || !Float.isNaN(fVar.I)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.J) || !Float.isNaN(fVar.J)) {
            hashSet.add("progress");
        }
        if (i(this.s, fVar.s)) {
            hashSet.add("rotationX");
        }
        if (i(this.t, fVar.t)) {
            hashSet.add("rotationY");
        }
        if (i(this.w, fVar.w)) {
            hashSet.add("transformPivotX");
        }
        if (i(this.x, fVar.x)) {
            hashSet.add("transformPivotY");
        }
        if (i(this.u, fVar.u)) {
            hashSet.add("scaleX");
        }
        if (i(this.v, fVar.v)) {
            hashSet.add("scaleY");
        }
        if (i(this.y, fVar.y)) {
            hashSet.add("translationX");
        }
        if (i(this.z, fVar.z)) {
            hashSet.add("translationY");
        }
        if (i(this.A, fVar.A)) {
            hashSet.add("translationZ");
        }
    }

    void k(float f, float f2, float f3, float f4) {
        this.E = f;
        this.F = f2;
        this.G = f3;
        this.H = f4;
    }

    public void l(Rect rect, androidx.constraintlayout.widget.c cVar, int i, int i2) {
        k(rect.left, rect.top, rect.width(), rect.height());
        f(cVar.y(i2));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.r + 90.0f;
            this.r = f;
            if (f > 180.0f) {
                this.r = f - 360.0f;
                return;
            }
            return;
        }
        this.r -= 90.0f;
    }

    public void m(View view) {
        k(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        e(view);
    }
}
