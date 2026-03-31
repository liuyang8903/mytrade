package com.google.android.material.carousel;

import com.google.android.material.carousel.c;
import com.google.android.material.carousel.e;
import defpackage.gj1;
import defpackage.q5;
import defpackage.vj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f {
    private final e a;
    private final List b;
    private final List c;
    private final float[] d;
    private final float[] e;
    private final float f;
    private final float g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.a.values().length];
            a = iArr;
            try {
                iArr[c.a.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private f(e eVar, List list, List list2) {
        this.a = eVar;
        this.b = Collections.unmodifiableList(list);
        this.c = Collections.unmodifiableList(list2);
        float f = ((e) list.get(list.size() - 1)).d().a - eVar.d().a;
        this.f = f;
        float f2 = eVar.k().a - ((e) list2.get(list2.size() - 1)).k().a;
        this.g = f2;
        this.d = m(f, list, true);
        this.e = m(f2, list2, false);
    }

    private e a(List list, float f, float[] fArr) {
        float[] o = o(list, f, fArr);
        return o[0] >= 0.5f ? (e) list.get((int) o[2]) : (e) list.get((int) o[1]);
    }

    private static int b(e eVar, float f) {
        for (int j = eVar.j(); j < eVar.h().size(); j++) {
            if (f == ((e.c) eVar.h().get(j)).c) {
                return j;
            }
        }
        return eVar.h().size() - 1;
    }

    private static int c(e eVar) {
        for (int i = 0; i < eVar.h().size(); i++) {
            if (!((e.c) eVar.h().get(i)).e) {
                return i;
            }
        }
        return -1;
    }

    private static int d(e eVar, float f) {
        for (int c = eVar.c() - 1; c >= 0; c--) {
            if (f == ((e.c) eVar.h().get(c)).c) {
                return c;
            }
        }
        return 0;
    }

    private static int e(e eVar) {
        for (int size = eVar.h().size() - 1; size >= 0; size--) {
            if (!((e.c) eVar.h().get(size)).e) {
                return size;
            }
        }
        return -1;
    }

    static f f(vj vjVar, e eVar, float f, float f2, float f3, c.a aVar) {
        return new f(eVar, p(vjVar, eVar, f, f2, aVar), n(vjVar, eVar, f, f3, aVar));
    }

    private static float[] m(float f, List list, boolean z) {
        int size = list.size();
        float[] fArr = new float[size];
        int i = 1;
        while (i < size) {
            int i2 = i - 1;
            e eVar = (e) list.get(i2);
            e eVar2 = (e) list.get(i);
            fArr[i] = i == size + (-1) ? 1.0f : fArr[i2] + ((z ? eVar2.d().a - eVar.d().a : eVar.k().a - eVar2.k().a) / f);
            i++;
        }
        return fArr;
    }

    private static List n(vj vjVar, e eVar, float f, float f2, c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        int e = e(eVar);
        int b = vjVar.g() ? vjVar.b() : vjVar.c();
        if (!r(vjVar, eVar) && e != -1) {
            int j = e - eVar.j();
            float f3 = eVar.d().b - (eVar.d().d / 2.0f);
            if (j <= 0 && eVar.i().f > 0.0f) {
                arrayList.add(x(eVar, (f3 - eVar.i().f) - f2, b));
                return arrayList;
            }
            float f4 = 0.0f;
            int i = 0;
            while (i < j) {
                e eVar2 = (e) arrayList.get(arrayList.size() - 1);
                int i2 = e - i;
                float f5 = f4 + ((e.c) eVar.h().get(i2)).f;
                int i3 = i2 + 1;
                int i4 = b;
                e t = t(eVar2, e, i3 < eVar.h().size() ? d(eVar2, ((e.c) eVar.h().get(i3)).c) + 1 : 0, f3 - f5, eVar.c() + i + 1, eVar.j() + i + 1, i4);
                if (i == j - 1 && f2 > 0.0f) {
                    t = u(t, f2, i4, false, f, aVar);
                    i4 = i4;
                }
                arrayList.add(t);
                i++;
                b = i4;
                f4 = f5;
            }
        } else if (f2 > 0.0f) {
            arrayList.add(u(eVar, f2, b, false, f, aVar));
        }
        return arrayList;
    }

    private static float[] o(List list, float f, float[] fArr) {
        int size = list.size();
        float f2 = fArr[0];
        int i = 1;
        while (i < size) {
            float f3 = fArr[i];
            if (f <= f3) {
                return new float[]{q5.b(0.0f, 1.0f, f2, f3, f), i - 1, i};
            }
            i++;
            f2 = f3;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List p(vj vjVar, e eVar, float f, float f2, c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        int c = c(eVar);
        int b = vjVar.g() ? vjVar.b() : vjVar.c();
        if (!q(eVar) && c != -1) {
            int c2 = eVar.c() - c;
            float f3 = eVar.d().b - (eVar.d().d / 2.0f);
            if (c2 <= 0 && eVar.b().f > 0.0f) {
                arrayList.add(x(eVar, f3 + eVar.b().f + f2, b));
                return arrayList;
            }
            float f4 = 0.0f;
            for (int i = 0; i < c2; i++) {
                e eVar2 = (e) arrayList.get(arrayList.size() - 1);
                int i2 = c + i;
                int size = eVar.h().size() - 1;
                f4 += ((e.c) eVar.h().get(i2)).f;
                int i3 = i2 - 1;
                if (i3 >= 0) {
                    size = b(eVar2, ((e.c) eVar.h().get(i3)).c) - 1;
                }
                int i4 = b;
                e t = t(eVar2, c, size, f3 + f4, (eVar.c() - i) - 1, (eVar.j() - i) - 1, i4);
                b = i4;
                if (i == c2 - 1 && f2 > 0.0f) {
                    t = u(t, f2, b, true, f, aVar);
                }
                arrayList.add(t);
            }
        } else if (f2 > 0.0f) {
            arrayList.add(u(eVar, f2, b, true, f, aVar));
        }
        return arrayList;
    }

    private static boolean q(e eVar) {
        return eVar.b().b - (eVar.b().d / 2.0f) >= 0.0f && eVar.b() == eVar.e();
    }

    private static boolean r(vj vjVar, e eVar) {
        int c = vjVar.c();
        if (vjVar.g()) {
            c = vjVar.b();
        }
        return eVar.i().b + (eVar.i().d / 2.0f) <= ((float) c) && eVar.i() == eVar.l();
    }

    private static e s(List list, float f, float[] fArr) {
        float[] o = o(list, f, fArr);
        return e.o((e) list.get((int) o[1]), (e) list.get((int) o[2]), o[0]);
    }

    private static e t(e eVar, int i, int i2, float f, int i3, int i4, int i5) {
        ArrayList arrayList = new ArrayList(eVar.h());
        arrayList.add(i2, (e.c) arrayList.remove(i));
        e.b bVar = new e.b(eVar.g(), i5);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i6);
            float f2 = cVar.d;
            bVar.e(f + (f2 / 2.0f), cVar.c, f2, i6 >= i3 && i6 <= i4, cVar.e, cVar.f);
            f += cVar.d;
            i6++;
        }
        return bVar.i();
    }

    private static e u(e eVar, float f, int i, boolean z, float f2, c.a aVar) {
        return a.a[aVar.ordinal()] != 1 ? w(eVar, f, i, z) : v(eVar, f, i, z, f2);
    }

    private static e v(e eVar, float f, int i, boolean z, float f2) {
        ArrayList arrayList = new ArrayList(eVar.h());
        e.b bVar = new e.b(eVar.g(), i);
        float m = f / eVar.m();
        float f3 = z ? f : 0.0f;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i2);
            if (cVar.e) {
                bVar.e(cVar.b, cVar.c, cVar.d, false, true, cVar.f);
            } else {
                boolean z2 = i2 >= eVar.c() && i2 <= eVar.j();
                float f4 = cVar.d - m;
                float b = c.b(f4, eVar.g(), f2);
                float f5 = (f4 / 2.0f) + f3;
                float abs = Math.abs(f5 - cVar.b);
                bVar.f(f5, b, f4, z2, false, cVar.f, z ? abs : 0.0f, z ? 0.0f : abs);
                f3 += f4;
            }
            i2++;
        }
        return bVar.i();
    }

    private static e w(e eVar, float f, int i, boolean z) {
        ArrayList arrayList = new ArrayList(eVar.h());
        e.b bVar = new e.b(eVar.g(), i);
        boolean z2 = true;
        int size = z ? 0 : arrayList.size() - 1;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            e.c cVar = (e.c) arrayList.get(i2);
            if (cVar.e && i2 == size) {
                bVar.e(cVar.b, cVar.c, cVar.d, false, true, cVar.f);
            } else {
                float f2 = cVar.b;
                float f3 = z ? f2 + f : f2 - f;
                float f4 = z ? f : 0.0f;
                float f5 = z ? 0.0f : f;
                boolean z3 = (i2 < eVar.c() || i2 > eVar.j()) ? false : z2;
                float f6 = f3;
                float f7 = cVar.c;
                float f8 = cVar.d;
                bVar.f(f6, f7, f8, z3, cVar.e, Math.abs(z ? Math.max(0.0f, ((f8 / 2.0f) + f6) - i) : Math.min(0.0f, f6 - (f8 / 2.0f))), f4, f5);
            }
            i2++;
            z2 = true;
        }
        return bVar.i();
    }

    private static e x(e eVar, float f, int i) {
        return t(eVar, 0, 0, f, eVar.c(), eVar.j(), i);
    }

    e g() {
        return this.a;
    }

    e h() {
        return (e) this.c.get(r0.size() - 1);
    }

    Map i(int i, int i2, int i3, boolean z) {
        float g = this.a.g();
        HashMap hashMap = new HashMap();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= i) {
                break;
            }
            int i6 = z ? (i - i4) - 1 : i4;
            if (i6 * g * (z ? -1 : 1) > i3 - this.g || i4 >= i - this.c.size()) {
                Integer valueOf = Integer.valueOf(i6);
                List list = this.c;
                hashMap.put(valueOf, (e) list.get(gj1.b(i5, 0, list.size() - 1)));
                i5++;
            }
            i4++;
        }
        int i7 = 0;
        for (int i8 = i - 1; i8 >= 0; i8--) {
            int i9 = z ? (i - i8) - 1 : i8;
            if (i9 * g * (z ? -1 : 1) < i2 + this.f || i8 < this.b.size()) {
                Integer valueOf2 = Integer.valueOf(i9);
                List list2 = this.b;
                hashMap.put(valueOf2, (e) list2.get(gj1.b(i7, 0, list2.size() - 1)));
                i7++;
            }
        }
        return hashMap;
    }

    public e j(float f, float f2, float f3) {
        return k(f, f2, f3, false);
    }

    e k(float f, float f2, float f3, boolean z) {
        float b;
        List list;
        float[] fArr;
        float f4 = this.f + f2;
        float f5 = f3 - this.g;
        float f6 = l().b().g;
        float f7 = h().b().h;
        if (this.f == f6) {
            f4 += f6;
        }
        if (this.g == f7) {
            f5 -= f7;
        }
        if (f < f4) {
            b = q5.b(1.0f, 0.0f, f2, f4, f);
            list = this.b;
            fArr = this.d;
        } else {
            if (f <= f5) {
                return this.a;
            }
            b = q5.b(0.0f, 1.0f, f5, f3, f);
            list = this.c;
            fArr = this.e;
        }
        return z ? a(list, b, fArr) : s(list, b, fArr);
    }

    e l() {
        return (e) this.b.get(r0.size() - 1);
    }
}
