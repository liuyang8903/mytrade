package defpackage;

import defpackage.gd3;
import defpackage.p02;
import defpackage.z02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u02 implements k22 {
    public static final a e = new a(null);
    private static final u02 f = new u02(p02.b.g.e());
    private final List a;
    private int b;
    private int c;
    private int d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final u02 a(p02.b bVar) {
            if (bVar != null) {
                return new u02(bVar);
            }
            u02 u02Var = u02.f;
            k61.c(u02Var, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
            return u02Var;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public u02(List list, int i, int i2) {
        k61.e(list, "pages");
        this.a = j20.y0(list);
        this.b = j(list);
        this.c = i;
        this.d = i2;
    }

    private final void g(int i) {
        if (i < 0 || i >= d()) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + d());
        }
    }

    private final z02 h(p02.a aVar) {
        int i = i(new e61(aVar.e(), aVar.d()));
        this.b = a() - i;
        if (aVar.c() == bd1.PREPEND) {
            int b2 = b();
            this.c = aVar.g();
            return new z02.c(i, b(), b2);
        }
        int c = c();
        this.d = aVar.g();
        return new z02.b(b() + a(), i, aVar.g(), c);
    }

    private final int i(e61 e61Var) {
        Iterator it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            e43 e43Var = (e43) it.next();
            int[] e2 = e43Var.e();
            int length = e2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (e61Var.o(e2[i2])) {
                    i += e43Var.b().size();
                    it.remove();
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    private final int j(List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((e43) it.next()).b().size();
        }
        return i;
    }

    private final int l() {
        Integer a0 = f8.a0(((e43) j20.T(this.a)).e());
        k61.b(a0);
        return a0.intValue();
    }

    private final int m() {
        Integer Z = f8.Z(((e43) j20.e0(this.a)).e());
        k61.b(Z);
        return Z.intValue();
    }

    private final z02 o(p02.b bVar) {
        int j = j(bVar.h());
        int i = b.a[bVar.f().ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i == 2) {
            int b2 = b();
            this.a.addAll(0, bVar.h());
            this.b = a() + j;
            this.c = bVar.j();
            List h = bVar.h();
            ArrayList arrayList = new ArrayList();
            Iterator it = h.iterator();
            while (it.hasNext()) {
                j20.w(arrayList, ((e43) it.next()).b());
            }
            return new z02.d(arrayList, b(), b2);
        }
        if (i != 3) {
            throw new yv1();
        }
        int c = c();
        int a2 = a();
        List list = this.a;
        list.addAll(list.size(), bVar.h());
        this.b = a() + j;
        this.d = bVar.i();
        int b3 = b() + a2;
        List h2 = bVar.h();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = h2.iterator();
        while (it2.hasNext()) {
            j20.w(arrayList2, ((e43) it2.next()).b());
        }
        return new z02.a(b3, arrayList2, c(), c);
    }

    @Override // defpackage.k22
    public int a() {
        return this.b;
    }

    @Override // defpackage.k22
    public int b() {
        return this.c;
    }

    @Override // defpackage.k22
    public int c() {
        return this.d;
    }

    @Override // defpackage.k22
    public int d() {
        return b() + a() + c();
    }

    public final gd3.a f(int i) {
        int i2 = 0;
        int b2 = i - b();
        while (b2 >= ((e43) this.a.get(i2)).b().size() && i2 < j20.l(this.a)) {
            b2 -= ((e43) this.a.get(i2)).b().size();
            i2++;
        }
        return ((e43) this.a.get(i2)).f(b2, i - b(), ((d() - i) - c()) - 1, l(), m());
    }

    @Override // defpackage.k22
    public Object getItem(int i) {
        int size = this.a.size();
        int i2 = 0;
        while (i2 < size) {
            int size2 = ((e43) this.a.get(i2)).b().size();
            if (size2 > i) {
                break;
            }
            i -= size2;
            i2++;
        }
        return ((e43) this.a.get(i2)).b().get(i);
    }

    public final Object k(int i) {
        g(i);
        int b2 = i - b();
        if (b2 < 0 || b2 >= a()) {
            return null;
        }
        return getItem(b2);
    }

    public final gd3.b n() {
        int a2 = a() / 2;
        return new gd3.b(a2, a2, l(), m());
    }

    public final z02 p(p02 p02Var) {
        k61.e(p02Var, "pageEvent");
        if (p02Var instanceof p02.b) {
            return o((p02.b) p02Var);
        }
        if (p02Var instanceof p02.a) {
            return h((p02.a) p02Var);
        }
        throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
    }

    public String toString() {
        int a2 = a();
        ArrayList arrayList = new ArrayList(a2);
        for (int i = 0; i < a2; i++) {
            arrayList.add(getItem(i));
        }
        return "[(" + b() + " placeholders), " + j20.c0(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + c() + " placeholders)]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u02(p02.b bVar) {
        this(bVar.h(), bVar.j(), bVar.i());
        k61.e(bVar, "insertEvent");
    }
}
