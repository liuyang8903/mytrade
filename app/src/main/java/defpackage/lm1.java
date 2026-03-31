package defpackage;

import defpackage.ij1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lm1 {
    public static final a d = new a(null);
    private final dg2 a;
    private final dg2 b;
    private final List c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final List a(dg2 dg2Var, dg2 dg2Var2) {
            i12 a;
            i12 a2;
            String unused;
            String unused2;
            String unused3;
            String unused4;
            String unused5;
            k61.e(dg2Var, "p1");
            k61.e(dg2Var2, "p2");
            ij1.a aVar = ij1.p;
            ij1 a3 = aVar.a(new a5(dg2Var.e(), dg2Var.f()), dg2Var);
            ij1 a4 = aVar.a(new a5(dg2Var2.e(), dg2Var2.f()), dg2Var2);
            zg0 c = to0.c(a3.n(), a4.n());
            float a5 = c.a(0.0f);
            unused = mm1.a;
            ij1 k = a4.k(a5);
            ArrayList arrayList = new ArrayList();
            ij1.b bVar = (ij1.b) j20.W(a3, 0);
            ij1.b bVar2 = (ij1.b) j20.W(k, 0);
            int i = 1;
            int i2 = 1;
            while (bVar != null && bVar2 != null) {
                float c2 = i == a3.size() ? 1.0f : bVar.c();
                float b = i2 == k.size() ? 1.0f : c.b(da3.j(bVar2.c() + a5, 1.0f));
                float min = Math.min(c2, b);
                unused2 = mm1.a;
                float f = 1.0E-6f + min;
                if (c2 > f) {
                    unused3 = mm1.a;
                    a = bVar.a(min);
                } else {
                    a = f53.a(bVar, j20.W(a3, i));
                    i++;
                }
                ij1.b bVar3 = (ij1.b) a.a();
                bVar = (ij1.b) a.b();
                if (b > f) {
                    unused4 = mm1.a;
                    a2 = bVar2.a(da3.j(c.a(min) - a5, 1.0f));
                } else {
                    a2 = f53.a(bVar2, j20.W(k, i2));
                    i2++;
                }
                ij1.b bVar4 = (ij1.b) a2.a();
                bVar2 = (ij1.b) a2.b();
                unused5 = mm1.a;
                arrayList.add(f53.a(bVar3.b(), bVar4.b()));
            }
            if (bVar == null && bVar2 == null) {
                return arrayList;
            }
            throw new IllegalArgumentException("Expected both Polygon's Cubic to be fully matched");
        }

        private a() {
        }
    }

    public lm1(dg2 dg2Var, dg2 dg2Var2) {
        k61.e(dg2Var, "start");
        k61.e(dg2Var2, "end");
        this.a = dg2Var;
        this.b = dg2Var2;
        this.c = d.a(dg2Var, dg2Var2);
    }

    public final List a(float f) {
        List c = j20.c();
        int size = this.c.size();
        na0 na0Var = null;
        na0 na0Var2 = null;
        int i = 0;
        while (i < size) {
            float[] fArr = new float[8];
            for (int i2 = 0; i2 < 8; i2++) {
                fArr[i2] = da3.i(((na0) ((i12) this.c.get(i)).c()).j()[i2], ((na0) ((i12) this.c.get(i)).d()).j()[i2], f);
            }
            na0 na0Var3 = new na0(fArr);
            if (na0Var2 == null) {
                na0Var2 = na0Var3;
            }
            if (na0Var != null) {
                c.add(na0Var);
            }
            i++;
            na0Var = na0Var3;
        }
        if (na0Var != null && na0Var2 != null) {
            c.add(oa0.a(na0Var.b(), na0Var.c(), na0Var.f(), na0Var.g(), na0Var.h(), na0Var.i(), na0Var2.b(), na0Var2.c()));
        }
        return j20.a(c);
    }
}
