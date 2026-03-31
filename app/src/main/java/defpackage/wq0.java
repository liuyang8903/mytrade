package defpackage;

import defpackage.p02;
import defpackage.yc1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wq0 {
    private int a;
    private int b;
    private final v7 c = new v7();
    private final io1 d = new io1();
    private ad1 e;
    private boolean f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final void c(p02.b bVar) {
        this.d.b(bVar.k());
        this.e = bVar.g();
        int i = a.a[bVar.f().ordinal()];
        if (i == 1) {
            this.a = bVar.j();
            Iterator it = jc2.i(bVar.h().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.c.addFirst(bVar.h().get(((z51) it).nextInt()));
            }
            return;
        }
        if (i == 2) {
            this.b = bVar.i();
            this.c.addAll(bVar.h());
        } else {
            if (i != 3) {
                return;
            }
            this.c.clear();
            this.b = bVar.i();
            this.a = bVar.j();
            this.c.addAll(bVar.h());
        }
    }

    private final void d(p02.c cVar) {
        this.d.b(cVar.d());
        this.e = cVar.c();
    }

    private final void e(p02.a aVar) {
        this.d.c(aVar.c(), yc1.c.b.b());
        int i = a.a[aVar.c().ordinal()];
        int i2 = 0;
        if (i == 1) {
            this.a = aVar.g();
            int f = aVar.f();
            while (i2 < f) {
                this.c.removeFirst();
                i2++;
            }
            return;
        }
        if (i != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.b = aVar.g();
        int f2 = aVar.f();
        while (i2 < f2) {
            this.c.removeLast();
            i2++;
        }
    }

    public final void a(p02 p02Var) {
        k61.e(p02Var, "event");
        this.f = true;
        if (p02Var instanceof p02.b) {
            c((p02.b) p02Var);
        } else if (p02Var instanceof p02.a) {
            e((p02.a) p02Var);
        } else if (p02Var instanceof p02.c) {
            d((p02.c) p02Var);
        }
    }

    public final List b() {
        if (!this.f) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList();
        ad1 d = this.d.d();
        if (this.c.isEmpty()) {
            arrayList.add(new p02.c(d, this.e));
            return arrayList;
        }
        arrayList.add(p02.b.g.c(j20.v0(this.c), this.a, this.b, d, this.e));
        return arrayList;
    }
}
