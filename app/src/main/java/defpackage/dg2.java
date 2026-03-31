package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dg2 {
    public static final a e = new a(null);
    private final List a;
    private final float b;
    private final float c;
    private final List d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dg2(List list, float f, float f2) {
        List list2;
        List list3;
        na0 na0Var;
        List a2;
        k61.e(list, "features");
        this.a = list;
        this.b = f;
        this.c = f2;
        List c = j20.c();
        int i = 0;
        na0 na0Var2 = null;
        if (list.size() <= 0 || ((so0) list.get(0)).a().size() != 3) {
            list2 = null;
            list3 = null;
        } else {
            i12 m = ((na0) ((so0) list.get(0)).a().get(1)).m(0.5f);
            na0 na0Var3 = (na0) m.a();
            na0 na0Var4 = (na0) m.b();
            list3 = j20.o(((so0) list.get(0)).a().get(0), na0Var3);
            list2 = j20.o(na0Var4, ((so0) list.get(0)).a().get(2));
        }
        int size = list.size();
        if (size >= 0) {
            int i2 = 0;
            na0 na0Var5 = null;
            while (true) {
                if (i2 == 0 && list2 != null) {
                    a2 = list2;
                } else if (i2 != this.a.size()) {
                    a2 = ((so0) this.a.get(i2)).a();
                } else if (list3 == null) {
                    break;
                } else {
                    a2 = list3;
                }
                int size2 = a2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    na0 na0Var6 = (na0) a2.get(i3);
                    if (!na0Var6.p()) {
                        if (na0Var5 != null) {
                            c.add(na0Var5);
                        }
                        if (na0Var2 == null) {
                            na0Var2 = na0Var6;
                            na0Var5 = na0Var2;
                        } else {
                            na0Var5 = na0Var6;
                        }
                    } else if (na0Var5 != null) {
                        na0Var5.j()[6] = na0Var6.d();
                        na0Var5.j()[7] = na0Var6.e();
                    }
                }
                if (i2 == size) {
                    break;
                } else {
                    i2++;
                }
            }
            na0Var = na0Var2;
            na0Var2 = na0Var5;
        } else {
            na0Var = null;
        }
        if (na0Var2 != null && na0Var != null) {
            c.add(oa0.a(na0Var2.b(), na0Var2.c(), na0Var2.f(), na0Var2.g(), na0Var2.h(), na0Var2.i(), na0Var.b(), na0Var.c()));
        }
        List a3 = j20.a(c);
        this.d = a3;
        Object obj = a3.get(a3.size() - 1);
        int size3 = a3.size();
        while (i < size3) {
            na0 na0Var7 = (na0) this.d.get(i);
            na0 na0Var8 = (na0) obj;
            if (Math.abs(na0Var7.b() - na0Var8.d()) > 1.0E-4f || Math.abs(na0Var7.c() - na0Var8.e()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i++;
            obj = na0Var7;
        }
    }

    public static /* synthetic */ float[] c(dg2 dg2Var, float[] fArr, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            fArr = new float[4];
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return dg2Var.b(fArr, z);
    }

    public final float[] a(float[] fArr) {
        k61.e(fArr, "bounds");
        return c(this, fArr, false, 2, null);
    }

    public final float[] b(float[] fArr, boolean z) {
        k61.e(fArr, "bounds");
        if (fArr.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.d.size();
        float f = Float.MIN_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            ((na0) this.d.get(i)).a(fArr, z);
            f2 = Math.min(f2, fArr[0]);
            f3 = Math.min(f3, fArr[1]);
            f = Math.max(f, fArr[2]);
            f4 = Math.max(f4, fArr[3]);
        }
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f;
        fArr[3] = f4;
        return fArr;
    }

    public final float[] d(float[] fArr) {
        k61.e(fArr, "bounds");
        if (fArr.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.d.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            na0 na0Var = (na0) this.d.get(i);
            float e2 = da3.e(na0Var.b() - this.b, na0Var.c() - this.c);
            long k = na0Var.k(0.5f);
            f = Math.max(f, Math.max(e2, da3.e(a32.g(k) - this.b, a32.h(k) - this.c)));
        }
        float sqrt = (float) Math.sqrt(f);
        float f2 = this.b;
        fArr[0] = f2 - sqrt;
        float f3 = this.c;
        fArr[1] = f3 - sqrt;
        fArr[2] = f2 + sqrt;
        fArr[3] = f3 + sqrt;
        return fArr;
    }

    public final float e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dg2) {
            return k61.a(this.a, ((dg2) obj).a);
        }
        return false;
    }

    public final float f() {
        return this.c;
    }

    public final List g() {
        return this.a;
    }

    public final dg2 h(b32 b32Var) {
        k61.e(b32Var, "f");
        long m = a32.m(br0.b(this.b, this.c), b32Var);
        List c = j20.c();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            c.add(((so0) this.a.get(i)).b(b32Var));
        }
        return new dg2(j20.a(c), a32.g(m), a32.h(m));
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "[RoundedPolygon. Cubics = " + j20.c0(this.d, null, null, null, 0, null, null, 63, null) + " || Features = " + j20.c0(this.a, null, null, null, 0, null, null, 63, null) + " || Center = (" + this.b + ", " + this.c + ")]";
    }
}
