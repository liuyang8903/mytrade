package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import defpackage.dg2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class aj1 {
    private static final b90 a = new b90(0.15f, 0.0f);
    private static final b90 b = new b90(0.2f, 0.0f);
    private static final b90 c = new b90(0.3f, 0.0f);
    private static final b90 d = new b90(0.5f, 0.0f);
    private static final b90 e = new b90(1.0f, 0.0f);
    public static final dg2 f = P(i(), true);
    public static final dg2 g = P(K(), true);
    public static final dg2 h = P(H(), true);
    public static final dg2 i = P(d(), true);
    public static final dg2 j = P(s(), true);
    public static final dg2 k = P(e(), true);
    public static final dg2 l = P(G(), true);
    public static final dg2 m = P(z(-45.0f), true);
    public static final dg2 n = P(B(), true);
    public static final dg2 o = P(N(-90.0f), true);
    public static final dg2 p = P(r(), true);
    public static final dg2 q = P(j(), true);
    public static final dg2 r = P(A(), true);
    public static final dg2 s = P(v(-90.0f), true);
    public static final dg2 t = P(L(), true);
    public static final dg2 u = P(O(), true);
    public static final dg2 v = P(n(), true);
    public static final dg2 w = P(o(), true);
    public static final dg2 x = P(p(), true);
    public static final dg2 y = P(q(), true);
    public static final dg2 z = P(m(), true);
    public static final dg2 A = P(w(), true);
    public static final dg2 B = P(k(), true);
    public static final dg2 C = P(l(), true);
    public static final dg2 D = P(h(), true);
    public static final dg2 E = P(J(), true);
    public static final dg2 F = P(f(), true);
    public static final dg2 G = P(I(), true);
    public static final dg2 H = P(t(), true);
    public static final dg2 I = P(E(), true);
    public static final dg2 J = P(F(), true);
    public static final dg2 K = P(C(), true);
    public static final dg2 L = P(D(), true);
    public static final dg2 M = P(g(), true);
    public static final dg2 N = P(x(), true);

    private static dg2 A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, -0.009f), new b90(0.172f, 0.0f)));
        return c(arrayList, 5, 0.5f, 0.5f, false);
    }

    private static dg2 B() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.961f, 0.039f), new b90(0.426f, 0.0f)));
        arrayList.add(new b(new PointF(1.001f, 0.428f)));
        arrayList.add(new b(new PointF(1.0f, 0.609f), e));
        return c(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static dg2 C() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.0f)));
        arrayList.add(new b(new PointF(0.704f, 0.0f)));
        arrayList.add(new b(new PointF(0.704f, 0.065f)));
        arrayList.add(new b(new PointF(0.843f, 0.065f)));
        arrayList.add(new b(new PointF(0.843f, 0.148f)));
        arrayList.add(new b(new PointF(0.926f, 0.148f)));
        arrayList.add(new b(new PointF(0.926f, 0.296f)));
        arrayList.add(new b(new PointF(1.0f, 0.296f)));
        return c(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static dg2 D() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.11f, 0.5f)));
        arrayList.add(new b(new PointF(0.113f, 0.0f)));
        arrayList.add(new b(new PointF(0.287f, 0.0f)));
        arrayList.add(new b(new PointF(0.287f, 0.087f)));
        arrayList.add(new b(new PointF(0.421f, 0.087f)));
        arrayList.add(new b(new PointF(0.421f, 0.17f)));
        arrayList.add(new b(new PointF(0.56f, 0.17f)));
        arrayList.add(new b(new PointF(0.56f, 0.265f)));
        arrayList.add(new b(new PointF(0.674f, 0.265f)));
        arrayList.add(new b(new PointF(0.675f, 0.344f)));
        arrayList.add(new b(new PointF(0.789f, 0.344f)));
        arrayList.add(new b(new PointF(0.789f, 0.439f)));
        arrayList.add(new b(new PointF(0.888f, 0.439f)));
        return c(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static dg2 E() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.053f)));
        arrayList.add(new b(new PointF(0.545f, -0.04f), new b90(0.405f, 0.0f)));
        arrayList.add(new b(new PointF(0.67f, -0.035f), new b90(0.426f, 0.0f)));
        arrayList.add(new b(new PointF(0.717f, 0.066f), new b90(0.574f, 0.0f)));
        arrayList.add(new b(new PointF(0.722f, 0.128f)));
        arrayList.add(new b(new PointF(0.777f, 0.002f), new b90(0.36f, 0.0f)));
        arrayList.add(new b(new PointF(0.914f, 0.149f), new b90(0.66f, 0.0f)));
        arrayList.add(new b(new PointF(0.926f, 0.289f), new b90(0.66f, 0.0f)));
        arrayList.add(new b(new PointF(0.881f, 0.346f)));
        arrayList.add(new b(new PointF(0.94f, 0.344f), new b90(0.126f, 0.0f)));
        arrayList.add(new b(new PointF(1.003f, 0.437f), new b90(0.255f, 0.0f)));
        return rp2.c(c(arrayList, 2, 0.5f, 0.5f, true), b(1.0f, 0.742f));
    }

    private static dg2 F() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.87f, 0.13f), new b90(0.146f, 0.0f)));
        arrayList.add(new b(new PointF(0.818f, 0.357f)));
        arrayList.add(new b(new PointF(1.0f, 0.332f), new b90(0.853f, 0.0f)));
        return c(arrayList, 4, 0.5f, 0.5f, true);
    }

    private static dg2 G() {
        dg2.a aVar = dg2.e;
        b90 b90Var = b90.d;
        b90 b90Var2 = b;
        b90 b90Var3 = e;
        return qp2.e(aVar, 1.6f, 1.0f, b90Var, Arrays.asList(b90Var2, b90Var2, b90Var3, b90Var3), 0.0f, 0.0f);
    }

    private static dg2 H() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.926f, 0.97f), new b90(0.189f, 0.811f)));
        arrayList.add(new b(new PointF(-0.021f, 0.967f), new b90(0.187f, 0.057f)));
        return c(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static dg2 I() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.733f, 0.454f)));
        arrayList.add(new b(new PointF(0.839f, 0.437f), new b90(0.532f, 0.0f)));
        arrayList.add(new b(new PointF(0.949f, 0.449f), new b90(0.439f, 1.0f)));
        arrayList.add(new b(new PointF(0.998f, 0.478f), new b90(0.174f, 0.0f)));
        return c(arrayList, 16, 0.5f, 0.5f, true);
    }

    private static dg2 J() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.193f, 0.277f), new b90(0.053f, 0.0f)));
        arrayList.add(new b(new PointF(0.176f, 0.055f), new b90(0.053f, 0.0f)));
        return c(arrayList, 10, 0.5f, 0.5f, false);
    }

    private static dg2 K() {
        return qp2.e(dg2.e, 1.0f, 1.0f, c, null, 0.0f, 0.0f);
    }

    private static dg2 L() {
        return qp2.f(dg2.e, 8, 1.0f, 0.8f, a);
    }

    private static dg2 M() {
        return eg2.a(3, 1.0f, 0.0f, 0.0f, b);
    }

    private static dg2 N(float f2) {
        return rp2.c(M(), a(f2));
    }

    private static dg2 O() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 1.08f), new b90(0.085f, 0.0f)));
        arrayList.add(new b(new PointF(0.358f, 0.843f), new b90(0.085f, 0.0f)));
        return c(arrayList, 8, 0.5f, 0.5f, false);
    }

    public static dg2 P(dg2 dg2Var, boolean z2) {
        return Q(dg2Var, z2, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
    }

    public static dg2 Q(dg2 dg2Var, boolean z2, RectF rectF) {
        float[] fArr = new float[4];
        if (z2) {
            dg2Var.d(fArr);
        } else {
            dg2Var.a(fArr);
        }
        RectF rectF2 = new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
        float min = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        Matrix b2 = b(min, min);
        b2.preTranslate(-rectF2.centerX(), -rectF2.centerY());
        b2.postTranslate(rectF.centerX(), rectF.centerY());
        return rp2.c(dg2Var, b2);
    }

    private static void R(List list, List list2, int i2, float f2, float f3, boolean z2) {
        list2.clear();
        T(list, f2, f3);
        float f4 = (float) (6.283185307179586d / i2);
        if (z2) {
            int i3 = i2 * 2;
            float f5 = f4 / 2.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < list.size(); i5++) {
                    boolean z3 = i4 % 2 != 0;
                    int size = z3 ? (list.size() - 1) - i5 : i5;
                    b bVar = (b) list.get(size);
                    if (size > 0 || !z3) {
                        list2.add(new b(new PointF((i4 * f5) + (z3 ? (f5 - bVar.a.x) + (((b) list.get(0)).a.x * 2.0f) : bVar.a.x), bVar.a.y), bVar.b));
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < i2; i6++) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b bVar2 = (b) it.next();
                    list2.add(new b(new PointF((i6 * f4) + bVar2.a.x, bVar2.a.y), bVar2.b));
                }
            }
        }
        S(list2, f2, f3);
    }

    private static void S(List list, float f2, float f3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((b) it.next()).e(f2, f3);
        }
    }

    private static void T(List list, float f2, float f3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((b) it.next()).f(f2, f3);
        }
    }

    private static List U(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(((b) list.get(i2)).b);
        }
        return arrayList;
    }

    private static float[] V(List list) {
        float[] fArr = new float[list.size() * 2];
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = i2 * 2;
            fArr[i3] = ((b) list.get(i2)).a.x;
            fArr[i3 + 1] = ((b) list.get(i2)).a.y;
        }
        return fArr;
    }

    static Matrix a(float f2) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f2);
        return matrix;
    }

    static Matrix b(float f2, float f3) {
        Matrix matrix = new Matrix();
        matrix.setScale(f2, f3);
        return matrix;
    }

    private static dg2 c(List list, int i2, float f2, float f3, boolean z2) {
        ArrayList arrayList = new ArrayList();
        R(list, arrayList, i2, f2, f3, z2);
        return eg2.c(V(arrayList), b90.d, U(arrayList), f2, f3);
    }

    private static dg2 d() {
        b90 b90Var = b90.d;
        b90 b90Var2 = e;
        b90 b90Var3 = b;
        return rp2.c(eg2.b(4, 1.0f, 0.0f, 0.0f, b90Var, Arrays.asList(b90Var2, b90Var2, b90Var3, b90Var3)), a(-135.0f));
    }

    private static dg2 e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.892f), new b90(0.313f, 0.0f)));
        arrayList.add(new b(new PointF(-0.216f, 1.05f), new b90(0.207f, 0.0f)));
        arrayList.add(new b(new PointF(0.499f, -0.16f), new b90(0.215f, 1.0f)));
        arrayList.add(new b(new PointF(1.225f, 1.06f), new b90(0.211f, 0.0f)));
        return c(arrayList, 1, 0.5f, 0.5f, false);
    }

    private static dg2 f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.457f, 0.296f), new b90(0.007f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, -0.051f), new b90(0.007f, 0.0f)));
        return c(arrayList, 15, 0.5f, 0.5f, false);
    }

    private static dg2 g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.796f, 0.5f)));
        PointF pointF = new PointF(0.853f, 0.518f);
        b90 b90Var = e;
        arrayList.add(new b(pointF, b90Var));
        arrayList.add(new b(new PointF(0.992f, 0.631f), b90Var));
        arrayList.add(new b(new PointF(0.968f, 1.0f), b90Var));
        return c(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static dg2 h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, -0.006f), new b90(0.006f, 0.0f)));
        arrayList.add(new b(new PointF(0.592f, 0.158f), new b90(0.006f, 0.0f)));
        return c(arrayList, 12, 0.5f, 0.5f, false);
    }

    private static dg2 i() {
        return qp2.b(dg2.e, 10);
    }

    private static dg2 j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.171f, 0.841f), new b90(0.159f, 0.0f)));
        arrayList.add(new b(new PointF(-0.02f, 0.5f), new b90(0.14f, 0.0f)));
        arrayList.add(new b(new PointF(0.17f, 0.159f), new b90(0.159f, 0.0f)));
        return c(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static dg2 k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.074f)));
        arrayList.add(new b(new PointF(0.725f, -0.099f), new b90(0.476f, 0.0f)));
        return c(arrayList, 4, 0.5f, 0.5f, true);
    }

    private static dg2 l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.036f)));
        arrayList.add(new b(new PointF(0.758f, -0.101f), new b90(0.209f, 0.0f)));
        return c(arrayList, 8, 0.5f, 0.5f, false);
    }

    private static dg2 m() {
        return rp2.c(qp2.f(dg2.e, 12, 1.0f, 0.8f, d), a(-90.0f));
    }

    private static dg2 n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(1.237f, 1.236f), new b90(0.258f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, 0.918f), new b90(0.233f, 0.0f)));
        return c(arrayList, 4, 0.5f, 0.5f, false);
    }

    private static dg2 o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.723f, 0.884f), new b90(0.394f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, 1.099f), new b90(0.398f, 0.0f)));
        return c(arrayList, 6, 0.5f, 0.5f, false);
    }

    private static dg2 p() {
        return rp2.c(qp2.f(dg2.e, 7, 1.0f, 0.75f, d), a(-90.0f));
    }

    private static dg2 q() {
        return rp2.c(qp2.f(dg2.e, 9, 1.0f, 0.8f, d), a(-90.0f));
    }

    private static dg2 r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 1.096f), new b90(0.151f, 0.524f)));
        arrayList.add(new b(new PointF(0.04f, 0.5f), new b90(0.159f, 0.0f)));
        return c(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static dg2 s() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(1.0f, 1.0f), new b90(0.148f, 0.417f)));
        arrayList.add(new b(new PointF(0.0f, 1.0f), new b90(0.151f, 0.0f)));
        arrayList.add(new b(new PointF(0.0f, 0.0f), new b90(0.148f, 0.0f)));
        arrayList.add(new b(new PointF(0.978f, 0.02f), new b90(0.803f, 0.0f)));
        return c(arrayList, 1, 0.5f, 0.5f, false);
    }

    private static dg2 t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.37f, 0.187f)));
        arrayList.add(new b(new PointF(0.416f, 0.049f), new b90(0.381f, 0.0f)));
        arrayList.add(new b(new PointF(0.479f, 0.0f), new b90(0.095f, 0.0f)));
        return c(arrayList, 8, 0.5f, 0.5f, true);
    }

    private static dg2 u() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.499f, 1.023f), new b90(0.241f, 0.778f)));
        arrayList.add(new b(new PointF(-0.005f, 0.792f), new b90(0.208f, 0.0f)));
        arrayList.add(new b(new PointF(0.073f, 0.258f), new b90(0.228f, 0.0f)));
        arrayList.add(new b(new PointF(0.433f, -0.0f), new b90(0.491f, 0.0f)));
        return c(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static dg2 v(float f2) {
        return rp2.c(u(), a(f2));
    }

    private static dg2 w() {
        ArrayList arrayList = new ArrayList();
        PointF pointF = new PointF(0.5f, 0.0f);
        b90 b90Var = e;
        arrayList.add(new b(pointF, b90Var));
        arrayList.add(new b(new PointF(1.0f, 0.0f), b90Var));
        arrayList.add(new b(new PointF(1.0f, 1.14f), new b90(0.254f, 0.106f)));
        arrayList.add(new b(new PointF(0.575f, 0.906f), new b90(0.253f, 0.0f)));
        return c(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static dg2 x() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.268f), new b90(0.016f, 0.0f)));
        arrayList.add(new b(new PointF(0.792f, -0.066f), new b90(0.958f, 0.0f)));
        arrayList.add(new b(new PointF(1.064f, 0.276f), e));
        arrayList.add(new b(new PointF(0.501f, 0.946f), new b90(0.129f, 0.0f)));
        return c(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static dg2 y() {
        return rp2.c(qp2.a(dg2.e), b(1.0f, 0.64f));
    }

    private static dg2 z(float f2) {
        return rp2.c(y(), a(f2));
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b {
        private PointF a;
        private b90 b;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(float f, float f2) {
            PointF pointF = this.a;
            float cos = (float) ((pointF.y * Math.cos(pointF.x)) + f);
            PointF pointF2 = this.a;
            float sin = (float) ((pointF2.y * Math.sin(pointF2.x)) + f2);
            PointF pointF3 = this.a;
            pointF3.x = cos;
            pointF3.y = sin;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(float f, float f2) {
            this.a.offset(-f, -f2);
            PointF pointF = this.a;
            float atan2 = (float) Math.atan2(pointF.y, pointF.x);
            PointF pointF2 = this.a;
            float hypot = (float) Math.hypot(pointF2.x, pointF2.y);
            PointF pointF3 = this.a;
            pointF3.x = atan2;
            pointF3.y = hypot;
        }

        private b(PointF pointF) {
            this(pointF, b90.d);
        }

        private b(PointF pointF, b90 b90Var) {
            this.a = pointF;
            this.b = b90Var;
        }
    }
}
