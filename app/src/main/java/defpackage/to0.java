package defpackage;

import defpackage.so0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class to0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List a(List list, List list2) {
        k61.e(list, "f1");
        k61.e(list2, "f2");
        Iterator it = j20.k(list2).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        z51 z51Var = (z51) it;
        int nextInt = z51Var.nextInt();
        if (it.hasNext()) {
            float b = b(((b72) list.get(0)).a(), ((b72) list2.get(nextInt)).a());
            do {
                int nextInt2 = z51Var.nextInt();
                float b2 = b(((b72) list.get(0)).a(), ((b72) list2.get(nextInt2)).a());
                if (Float.compare(b, b2) > 0) {
                    nextInt = nextInt2;
                    b = b2;
                }
            } while (it.hasNext());
        }
        int size = list.size();
        int size2 = list2.size();
        List o = j20.o(list2.get(nextInt));
        int i = nextInt;
        for (int i2 = 1; i2 < size; i2++) {
            int i3 = nextInt - (size - i2);
            if (i3 <= i) {
                i3 += size2;
            }
            Iterator it2 = new e61(i + 1, i3).iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            z51 z51Var2 = (z51) it2;
            int nextInt3 = z51Var2.nextInt();
            if (it2.hasNext()) {
                float b3 = b(((b72) list.get(i2)).a(), ((b72) list2.get(nextInt3 % size2)).a());
                do {
                    int nextInt4 = z51Var2.nextInt();
                    float b4 = b(((b72) list.get(i2)).a(), ((b72) list2.get(nextInt4 % size2)).a());
                    if (Float.compare(b3, b4) > 0) {
                        nextInt3 = nextInt4;
                        b3 = b4;
                    }
                } while (it2.hasNext());
            }
            i = nextInt3;
            o.add(list2.get(i % size2));
        }
        return o;
    }

    public static final float b(so0 so0Var, so0 so0Var2) {
        k61.e(so0Var, "f1");
        k61.e(so0Var2, "f2");
        if ((so0Var instanceof so0.a) && (so0Var2 instanceof so0.a) && ((so0.a) so0Var).c() != ((so0.a) so0Var2).c()) {
            return Float.MAX_VALUE;
        }
        float b = (((na0) j20.T(so0Var.a())).b() + ((na0) j20.e0(so0Var.a())).d()) / 2.0f;
        float c = (((na0) j20.T(so0Var.a())).c() + ((na0) j20.e0(so0Var.a())).e()) / 2.0f;
        float b2 = b - ((((na0) j20.T(so0Var2.a())).b() + ((na0) j20.e0(so0Var2.a())).d()) / 2.0f);
        float c2 = c - ((((na0) j20.T(so0Var2.a())).c() + ((na0) j20.e0(so0Var2.a())).e()) / 2.0f);
        return (b2 * b2) + (c2 * c2);
    }

    public static final zg0 c(List list, List list2) {
        k61.e(list, "features1");
        k61.e(list2, "features2");
        List c = j20.c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((b72) list.get(i)).a() instanceof so0.a) {
                c.add(list.get(i));
            }
        }
        List a = j20.a(c);
        List c2 = j20.c();
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((b72) list2.get(i2)).a() instanceof so0.a) {
                c2.add(list2.get(i2));
            }
        }
        List a2 = j20.a(c2);
        i12 a3 = a.size() > a2.size() ? f53.a(a(a2, a), a2) : f53.a(a, a(a, a2));
        List list3 = (List) a3.a();
        List list4 = (List) a3.b();
        List c3 = j20.c();
        int size3 = list3.size();
        for (int i3 = 0; i3 < size3 && i3 != list4.size(); i3++) {
            c3.add(f53.a(Float.valueOf(((b72) list3.get(i3)).b()), Float.valueOf(((b72) list4.get(i3)).b())));
        }
        i12[] i12VarArr = (i12[]) j20.a(c3).toArray(new i12[0]);
        return new zg0((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
    }
}
