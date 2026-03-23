package defpackage;

import defpackage.q70;
import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c80 extends h implements q70 {
    public static final a n = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends i {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: c80$a$a, reason: collision with other inner class name */
        static final class C0068a extends z41 implements lr0 {
            public static final C0068a n = new C0068a();

            C0068a() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c80 g(z70.b bVar) {
                if (bVar instanceof c80) {
                    return (c80) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
            super(q70.b, C0068a.n);
        }
    }

    public c80() {
        super(q70.b);
    }

    @Override // defpackage.q70
    public final n70 I(n70 n70Var) {
        return new ud0(this, n70Var);
    }

    public abstract void X(z70 z70Var, Runnable runnable);

    @Override // defpackage.h, z70.b, defpackage.z70
    public z70.b b(z70.c cVar) {
        return q70.a.a(this, cVar);
    }

    public void g0(z70 z70Var, Runnable runnable) {
        X(z70Var, runnable);
    }

    public boolean h0(z70 z70Var) {
        return true;
    }

    public c80 i0(int i) {
        u61.a(i);
        return new t61(this, i);
    }

    @Override // defpackage.q70
    public final void j(n70 n70Var) {
        v11.c(n70Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((ud0) n70Var).t();
    }

    public String toString() {
        return ma0.a(this) + '@' + ma0.b(this);
    }

    @Override // defpackage.h, defpackage.z70
    public z70 v(z70.c cVar) {
        return q70.a.b(this, cVar);
    }
}
