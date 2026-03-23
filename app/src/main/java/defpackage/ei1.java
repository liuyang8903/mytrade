package defpackage;

import defpackage.v71;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ei1 {
    private final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    private final ji1 b;
    private final oh2 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        final /* synthetic */ x71 o;
        final /* synthetic */ x71 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x71 x71Var, x71 x71Var2) {
            super(1);
            this.o = x71Var;
            this.p = x71Var2;
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e20 g(e20 e20Var) {
            return ei1.this.d(e20Var, this.o, this.p);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        final /* synthetic */ boolean n;
        final /* synthetic */ y71 o;
        final /* synthetic */ v71 p;
        final /* synthetic */ ei1 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, y71 y71Var, v71 v71Var, ei1 ei1Var) {
            super(1);
            this.n = z;
            this.o = y71Var;
            this.p = v71Var;
            this.q = ei1Var;
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e20 g(e20 e20Var) {
            x71 a;
            if (e20Var == null || (a = e20Var.e()) == null) {
                a = x71.f.a();
            }
            x71 b = e20Var != null ? e20Var.b() : null;
            if (this.n) {
                b = x71.f.a().i(this.o, this.p);
            } else {
                a = a.i(this.o, this.p);
            }
            return this.q.d(e20Var, a, b);
        }
    }

    public ei1() {
        ji1 a2 = qh2.a(null);
        this.b = a2;
        this.c = bo0.b(a2);
    }

    private final v71 c(v71 v71Var, v71 v71Var2, v71 v71Var3, v71 v71Var4) {
        return v71Var4 == null ? v71Var3 : v71Var instanceof v71.b ? ((v71Var2 instanceof v71.c) && (v71Var4 instanceof v71.c)) ? v71Var4 : v71Var4 instanceof v71.a ? v71Var4 : v71Var : v71Var4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e20 d(e20 e20Var, x71 x71Var, x71 x71Var2) {
        v71 b2;
        v71 b3;
        v71 b4;
        if (e20Var == null || (b2 = e20Var.d()) == null) {
            b2 = v71.c.b.b();
        }
        v71 c = c(b2, x71Var.f(), x71Var.f(), x71Var2 != null ? x71Var2.f() : null);
        if (e20Var == null || (b3 = e20Var.c()) == null) {
            b3 = v71.c.b.b();
        }
        v71 c2 = c(b3, x71Var.f(), x71Var.e(), x71Var2 != null ? x71Var2.e() : null);
        if (e20Var == null || (b4 = e20Var.a()) == null) {
            b4 = v71.c.b.b();
        }
        return new e20(c, c2, c(b4, x71Var.f(), x71Var.d(), x71Var2 != null ? x71Var2.d() : null), x71Var, x71Var2);
    }

    private final void e(lr0 lr0Var) {
        Object value;
        e20 e20Var;
        ji1 ji1Var = this.b;
        do {
            value = ji1Var.getValue();
            e20 e20Var2 = (e20) value;
            e20Var = (e20) lr0Var.g(e20Var2);
            if (v11.a(e20Var2, e20Var)) {
                return;
            }
        } while (!ji1Var.d(value, e20Var));
        if (e20Var != null) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((lr0) it.next()).g(e20Var);
            }
        }
    }

    public final void b(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.a.add(lr0Var);
        e20 e20Var = (e20) this.b.getValue();
        if (e20Var != null) {
            lr0Var.g(e20Var);
        }
    }

    public final oh2 f() {
        return this.c;
    }

    public final void g(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.a.remove(lr0Var);
    }

    public final void h(x71 x71Var, x71 x71Var2) {
        v11.e(x71Var, "sourceLoadStates");
        e(new a(x71Var, x71Var2));
    }

    public final void i(y71 y71Var, boolean z, v71 v71Var) {
        v11.e(y71Var, "type");
        v11.e(v71Var, "state");
        e(new b(z, y71Var, v71Var, this));
    }
}
