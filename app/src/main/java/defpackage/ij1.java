package defpackage;

import defpackage.so0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ij1 extends l {
    public static final a p = new a(null);
    private final jj1 m;
    private final List n;
    private final List o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final ij1 a(jj1 jj1Var, dg2 dg2Var) {
            List list;
            String unused;
            k61.e(jj1Var, "measurer");
            k61.e(dg2Var, "polygon");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = dg2Var.g().size();
            for (int i = 0; i < size; i++) {
                so0 so0Var = (so0) dg2Var.g().get(i);
                int size2 = so0Var.a().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if ((so0Var instanceof so0.a) && i2 == so0Var.a().size() / 2) {
                        arrayList2.add(f53.a(so0Var, Integer.valueOf(arrayList.size())));
                    }
                    arrayList.add(so0Var.a().get(i2));
                }
            }
            Float valueOf = Float.valueOf(0.0f);
            int t = j20.t(arrayList, 9);
            if (t == 0) {
                list = j20.d(valueOf);
            } else {
                ArrayList arrayList3 = new ArrayList(t + 1);
                arrayList3.add(valueOf);
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    float floatValue = valueOf.floatValue();
                    float b = jj1Var.b((na0) obj);
                    if (b < 0.0f) {
                        throw new IllegalArgumentException("Measured cubic is expected to be greater or equal to zero");
                    }
                    b83 b83Var = b83.a;
                    valueOf = Float.valueOf(floatValue + b);
                    arrayList3.add(valueOf);
                }
                list = arrayList3;
            }
            float floatValue2 = ((Number) j20.e0(list)).floatValue();
            fo1 fo1Var = new fo1(list.size());
            int size4 = list.size();
            for (int i4 = 0; i4 < size4; i4++) {
                fo1Var.h(((Number) list.get(i4)).floatValue() / floatValue2);
            }
            unused = d32.a;
            List c = j20.c();
            int size5 = arrayList2.size();
            for (int i5 = 0; i5 < size5; i5++) {
                int intValue = ((Number) ((i12) arrayList2.get(i5)).d()).intValue();
                c.add(new b72((fo1Var.b(intValue) + fo1Var.b(intValue + 1)) / 2, (so0) ((i12) arrayList2.get(i5)).c()));
            }
            return new ij1(jj1Var, j20.a(c), arrayList, fo1Var, null);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class b {
        private final na0 a;
        private final float b;
        private float c;
        private float d;
        final /* synthetic */ ij1 e;

        public b(ij1 ij1Var, na0 na0Var, float f, float f2) {
            k61.e(na0Var, "cubic");
            this.e = ij1Var;
            this.a = na0Var;
            if (f2 < f) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.b = ij1Var.m.b(na0Var);
            this.c = f;
            this.d = f2;
        }

        public static /* synthetic */ void f(b bVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = bVar.c;
            }
            if ((i & 2) != 0) {
                f2 = bVar.d;
            }
            bVar.e(f, f2);
        }

        public final i12 a(float f) {
            String unused;
            float e = jc2.e(f, this.c, this.d);
            float f2 = this.d;
            float f3 = this.c;
            float a = this.e.m.a(this.a, ((e - f3) / (f2 - f3)) * this.b);
            if (0.0f > a || a > 1.0f) {
                throw new IllegalArgumentException("Cubic cut point is expected to be between 0 and 1");
            }
            unused = d32.a;
            i12 m = this.a.m(a);
            return f53.a(new b(this.e, (na0) m.a(), this.c, e), new b(this.e, (na0) m.b(), e, this.d));
        }

        public final na0 b() {
            return this.a;
        }

        public final float c() {
            return this.d;
        }

        public final float d() {
            return this.c;
        }

        public final void e(float f, float f2) {
            if (f2 < f) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.c = f;
            this.d = f2;
        }

        public String toString() {
            return "MeasuredCubic(outlineProgress=[" + this.c + " .. " + this.d + "], size=" + this.b + ", cubic=" + this.a + ')';
        }
    }

    public /* synthetic */ ij1(jj1 jj1Var, List list, List list2, dr0 dr0Var, qc0 qc0Var) {
        this(jj1Var, list, list2, dr0Var);
    }

    @Override // defpackage.e, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof b) {
            return i((b) obj);
        }
        return false;
    }

    @Override // defpackage.e
    public int getSize() {
        return this.n.size();
    }

    public /* bridge */ boolean i(b bVar) {
        return super.contains(bVar);
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof b) {
            return o((b) obj);
        }
        return -1;
    }

    public final ij1 k(float f) {
        String unused;
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException("Cutting point is expected to be between 0 and 1");
        }
        if (f < 1.0E-4f) {
            return this;
        }
        Iterator it = this.n.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            b bVar = (b) it.next();
            float d = bVar.d();
            if (f <= bVar.c() && d <= f) {
                break;
            }
            i++;
        }
        i12 a2 = ((b) this.n.get(i)).a(f);
        b bVar2 = (b) a2.a();
        b bVar3 = (b) a2.b();
        unused = d32.a;
        List o = j20.o(bVar3.b());
        int size = this.n.size();
        for (int i2 = 1; i2 < size; i2++) {
            List list = this.n;
            o.add(((b) list.get((i2 + i) % list.size())).b());
        }
        o.add(bVar2.b());
        fo1 fo1Var = new fo1(this.n.size() + 2);
        int size2 = this.n.size() + 2;
        int i3 = 0;
        while (i3 < size2) {
            fo1Var.h(i3 == 0 ? 0.0f : i3 == this.n.size() + 1 ? 1.0f : da3.j(((b) this.n.get(((i + i3) - 1) % this.n.size())).c() - f, 1.0f));
            i3++;
        }
        List c = j20.c();
        int size3 = this.o.size();
        for (int i4 = 0; i4 < size3; i4++) {
            c.add(new b72(da3.j(((b72) this.o.get(i4)).b() - f, 1.0f), ((b72) this.o.get(i4)).a()));
        }
        return new ij1(this.m, j20.a(c), o, fo1Var);
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof b) {
            return p((b) obj);
        }
        return -1;
    }

    @Override // defpackage.l, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public b get(int i) {
        return (b) this.n.get(i);
    }

    public final List n() {
        return this.o;
    }

    public /* bridge */ int o(b bVar) {
        return super.indexOf(bVar);
    }

    public /* bridge */ int p(b bVar) {
        return super.lastIndexOf(bVar);
    }

    private ij1(jj1 jj1Var, List list, List list2, dr0 dr0Var) {
        if (dr0Var.c() != list2.size() + 1) {
            throw new IllegalArgumentException("Outline progress size is expected to be the cubics size + 1");
        }
        if (dr0Var.a() != 0.0f) {
            throw new IllegalArgumentException("First outline progress value is expected to be zero");
        }
        if (dr0Var.g() != 1.0f) {
            throw new IllegalArgumentException("Last outline progress value is expected to be one");
        }
        this.m = jj1Var;
        this.o = list;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i = 0;
        float f = 0.0f;
        while (i < size) {
            int i2 = i + 1;
            if (dr0Var.b(i2) - dr0Var.b(i) > 1.0E-4f) {
                arrayList.add(new b(this, (na0) list2.get(i), f, dr0Var.b(i2)));
                f = dr0Var.b(i2);
            }
            i = i2;
        }
        b.f((b) arrayList.get(j20.l(arrayList)), 0.0f, 1.0f, 1, null);
        this.n = arrayList;
    }
}
