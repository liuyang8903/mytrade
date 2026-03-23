package defpackage;

import defpackage.lz2;
import defpackage.ps1;
import defpackage.zs1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class us1 implements eu1 {
    public static final a e = new a(null);
    private static final us1 f = new us1(ps1.b.g.e());
    private final List a;
    private int b;
    private int c;
    private int d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final us1 a(ps1.b bVar) {
            if (bVar != null) {
                return new us1(bVar);
            }
            us1 us1Var = us1.f;
            v11.c(us1Var, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
            return us1Var;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public us1(List list, int i, int i2) {
        v11.e(list, "pages");
        this.a = j10.r0(list);
        this.b = j(list);
        this.c = i;
        this.d = i2;
    }

    private final void g(int i) {
        if (i < 0 || i >= d()) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + d());
        }
    }

    private final zs1 h(ps1.a aVar) {
        int i = i(new t11(aVar.e(), aVar.d()));
        this.b = a() - i;
        if (aVar.c() == y71.PREPEND) {
            int b2 = b();
            this.c = aVar.g();
            return new zs1.c(i, b(), b2);
        }
        int c = c();
        this.d = aVar.g();
        return new zs1.b(b() + a(), i, aVar.g(), c);
    }

    private final int i(t11 t11Var) {
        Iterator it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            nr2 nr2Var = (nr2) it.next();
            int[] e2 = nr2Var.e();
            int length = e2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (t11Var.p(e2[i2])) {
                    i += nr2Var.b().size();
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
            i += ((nr2) it.next()).b().size();
        }
        return i;
    }

    private final int l() {
        Integer Q = i8.Q(((nr2) j10.O(this.a)).e());
        v11.b(Q);
        return Q.intValue();
    }

    private final int m() {
        Integer P = i8.P(((nr2) j10.Y(this.a)).e());
        v11.b(P);
        return P.intValue();
    }

    private final zs1 o(ps1.b bVar) {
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
                j10.t(arrayList, ((nr2) it.next()).b());
            }
            return new zs1.d(arrayList, b(), b2);
        }
        if (i != 3) {
            throw new bo1();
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
            j10.t(arrayList2, ((nr2) it2.next()).b());
        }
        return new zs1.a(b3, arrayList2, c(), c);
    }

    @Override // defpackage.eu1
    public int a() {
        return this.b;
    }

    @Override // defpackage.eu1
    public int b() {
        return this.c;
    }

    @Override // defpackage.eu1
    public int c() {
        return this.d;
    }

    @Override // defpackage.eu1
    public int d() {
        return b() + a() + c();
    }

    public final lz2.a f(int i) {
        int i2 = 0;
        int b2 = i - b();
        while (b2 >= ((nr2) this.a.get(i2)).b().size() && i2 < j10.j(this.a)) {
            b2 -= ((nr2) this.a.get(i2)).b().size();
            i2++;
        }
        return ((nr2) this.a.get(i2)).f(b2, i - b(), ((d() - i) - c()) - 1, l(), m());
    }

    @Override // defpackage.eu1
    public Object getItem(int i) {
        int size = this.a.size();
        int i2 = 0;
        while (i2 < size) {
            int size2 = ((nr2) this.a.get(i2)).b().size();
            if (size2 > i) {
                break;
            }
            i -= size2;
            i2++;
        }
        return ((nr2) this.a.get(i2)).b().get(i);
    }

    public final Object k(int i) {
        g(i);
        int b2 = i - b();
        if (b2 < 0 || b2 >= a()) {
            return null;
        }
        return getItem(b2);
    }

    public final lz2.b n() {
        int a2 = a() / 2;
        return new lz2.b(a2, a2, l(), m());
    }

    public final zs1 p(ps1 ps1Var) {
        v11.e(ps1Var, "pageEvent");
        if (ps1Var instanceof ps1.b) {
            return o((ps1.b) ps1Var);
        }
        if (ps1Var instanceof ps1.a) {
            return h((ps1.a) ps1Var);
        }
        throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
    }

    public String toString() {
        int a2 = a();
        ArrayList arrayList = new ArrayList(a2);
        for (int i = 0; i < a2; i++) {
            arrayList.add(getItem(i));
        }
        return "[(" + b() + " placeholders), " + j10.X(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + c() + " placeholders)]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public us1(ps1.b bVar) {
        this(bVar.h(), bVar.j(), bVar.i());
        v11.e(bVar, "insertEvent");
    }
}
