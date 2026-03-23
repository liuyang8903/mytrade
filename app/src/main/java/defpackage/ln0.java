package defpackage;

import defpackage.ps1;
import defpackage.v71;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ln0 {
    private int a;
    private int b;
    private final y7 c = new y7();
    private final hi1 d = new hi1();
    private x71 e;
    private boolean f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final void c(ps1.b bVar) {
        this.d.b(bVar.k());
        this.e = bVar.g();
        int i = a.a[bVar.f().ordinal()];
        if (i == 1) {
            this.a = bVar.j();
            Iterator it = z22.h(bVar.h().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.c.addFirst(bVar.h().get(((o11) it).nextInt()));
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

    private final void d(ps1.c cVar) {
        this.d.b(cVar.d());
        this.e = cVar.c();
    }

    private final void e(ps1.a aVar) {
        this.d.c(aVar.c(), v71.c.b.b());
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

    public final void a(ps1 ps1Var) {
        v11.e(ps1Var, "event");
        this.f = true;
        if (ps1Var instanceof ps1.b) {
            c((ps1.b) ps1Var);
        } else if (ps1Var instanceof ps1.a) {
            e((ps1.a) ps1Var);
        } else if (ps1Var instanceof ps1.c) {
            d((ps1.c) ps1Var);
        }
    }

    public final List b() {
        if (!this.f) {
            return j10.h();
        }
        ArrayList arrayList = new ArrayList();
        x71 d = this.d.d();
        if (this.c.isEmpty()) {
            arrayList.add(new ps1.c(d, this.e));
            return arrayList;
        }
        arrayList.add(ps1.b.g.c(j10.o0(this.c), this.a, this.b, d, this.e));
        return arrayList;
    }
}
