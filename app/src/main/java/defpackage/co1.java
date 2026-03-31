package defpackage;

import defpackage.yc1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class co1 {
    private final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    private final mo1 b;
    private final lt2 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        final /* synthetic */ ad1 n;
        final /* synthetic */ ad1 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ad1 ad1Var, ad1 ad1Var2) {
            super(1);
            this.n = ad1Var;
            this.o = ad1Var2;
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e30 invoke(e30 e30Var) {
            return co1.this.d(e30Var, this.n, this.o);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements nv0 {
        final /* synthetic */ boolean m;
        final /* synthetic */ bd1 n;
        final /* synthetic */ yc1 o;
        final /* synthetic */ co1 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, bd1 bd1Var, yc1 yc1Var, co1 co1Var) {
            super(1);
            this.m = z;
            this.n = bd1Var;
            this.o = yc1Var;
            this.p = co1Var;
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e30 invoke(e30 e30Var) {
            ad1 a;
            if (e30Var == null || (a = e30Var.e()) == null) {
                a = ad1.f.a();
            }
            ad1 b = e30Var != null ? e30Var.b() : null;
            if (this.m) {
                b = ad1.f.a().i(this.n, this.o);
            } else {
                a = a.i(this.n, this.o);
            }
            return this.p.d(e30Var, a, b);
        }
    }

    public co1() {
        mo1 a2 = nt2.a(null);
        this.b = a2;
        this.c = tr0.b(a2);
    }

    private final yc1 c(yc1 yc1Var, yc1 yc1Var2, yc1 yc1Var3, yc1 yc1Var4) {
        return yc1Var4 == null ? yc1Var3 : yc1Var instanceof yc1.b ? ((yc1Var2 instanceof yc1.c) && (yc1Var4 instanceof yc1.c)) ? yc1Var4 : yc1Var4 instanceof yc1.a ? yc1Var4 : yc1Var : yc1Var4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e30 d(e30 e30Var, ad1 ad1Var, ad1 ad1Var2) {
        yc1 b2;
        yc1 b3;
        yc1 b4;
        if (e30Var == null || (b2 = e30Var.d()) == null) {
            b2 = yc1.c.b.b();
        }
        yc1 c = c(b2, ad1Var.f(), ad1Var.f(), ad1Var2 != null ? ad1Var2.f() : null);
        if (e30Var == null || (b3 = e30Var.c()) == null) {
            b3 = yc1.c.b.b();
        }
        yc1 c2 = c(b3, ad1Var.f(), ad1Var.e(), ad1Var2 != null ? ad1Var2.e() : null);
        if (e30Var == null || (b4 = e30Var.a()) == null) {
            b4 = yc1.c.b.b();
        }
        return new e30(c, c2, c(b4, ad1Var.f(), ad1Var.d(), ad1Var2 != null ? ad1Var2.d() : null), ad1Var, ad1Var2);
    }

    private final void e(nv0 nv0Var) {
        Object value;
        e30 e30Var;
        mo1 mo1Var = this.b;
        do {
            value = mo1Var.getValue();
            e30 e30Var2 = (e30) value;
            e30Var = (e30) nv0Var.invoke(e30Var2);
            if (k61.a(e30Var2, e30Var)) {
                return;
            }
        } while (!mo1Var.c(value, e30Var));
        if (e30Var != null) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((nv0) it.next()).invoke(e30Var);
            }
        }
    }

    public final void b(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.a.add(nv0Var);
        e30 e30Var = (e30) this.b.getValue();
        if (e30Var != null) {
            nv0Var.invoke(e30Var);
        }
    }

    public final lt2 f() {
        return this.c;
    }

    public final void g(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.a.remove(nv0Var);
    }

    public final void h(ad1 ad1Var, ad1 ad1Var2) {
        k61.e(ad1Var, "sourceLoadStates");
        e(new a(ad1Var, ad1Var2));
    }

    public final void i(bd1 bd1Var, boolean z, yc1 yc1Var) {
        k61.e(bd1Var, "type");
        k61.e(yc1Var, "state");
        e(new b(z, bd1Var, yc1Var, this));
    }
}
