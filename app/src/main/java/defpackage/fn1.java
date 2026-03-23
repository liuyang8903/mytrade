package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import defpackage.kb2;
import defpackage.s50;
import defpackage.t21;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fn1 implements i50 {
    private final ConnectivityManager a;
    private final long b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ q50 s;
        final /* synthetic */ fn1 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: fn1$a$a, reason: collision with other inner class name */
        static final class C0097a extends z41 implements jr0 {
            final /* synthetic */ jr0 n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0097a(jr0 jr0Var) {
                super(0);
                this.n = jr0Var;
            }

            public final void a() {
                this.n.b();
            }

            @Override // defpackage.jr0
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends z41 implements lr0 {
            final /* synthetic */ t21 n;
            final /* synthetic */ px1 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(t21 t21Var, px1 px1Var) {
                super(1);
                this.n = t21Var;
                this.o = px1Var;
            }

            public final void a(s50 s50Var) {
                v11.e(s50Var, "it");
                t21.a.a(this.n, null, 1, null);
                this.o.y(s50Var);
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((s50) obj);
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class c extends mk2 implements zr0 {
            int q;
            final /* synthetic */ fn1 r;
            final /* synthetic */ px1 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(fn1 fn1Var, px1 px1Var, n70 n70Var) {
                super(2, n70Var);
                this.r = fn1Var;
                this.s = px1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((c) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new c(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                String str;
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    long j = this.r.b;
                    this.q = 1;
                    if (bc0.b(j, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                e91 e = e91.e();
                str = m23.a;
                e.a(str, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.r.b + " ms");
                this.s.y(new s50.b(7));
                return qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q50 q50Var, fn1 fn1Var, n70 n70Var) {
            super(2, n70Var);
            this.s = q50Var;
            this.t = fn1Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(px1 px1Var, n70 n70Var) {
            return ((a) s(px1Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, this.t, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            t21 b2;
            Object c2 = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                px1 px1Var = (px1) this.r;
                NetworkRequest d = this.s.d();
                if (d == null) {
                    kb2.a.a(px1Var.x(), null, 1, null);
                    return qu2.a;
                }
                b2 = oh.b(px1Var, null, null, new c(this.t, px1Var, null), 3, null);
                b bVar = new b(b2, px1Var);
                C0097a c0097a = new C0097a(Build.VERSION.SDK_INT >= 30 ? ye2.a.c(this.t.a, d, bVar) : n01.b.a(this.t.a, d, bVar));
                this.q = 1;
                if (nx1.a(px1Var, c0097a, this) == c2) {
                    return c2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public fn1(ConnectivityManager connectivityManager, long j) {
        v11.e(connectivityManager, "connManager");
        this.a = connectivityManager;
        this.b = j;
    }

    @Override // defpackage.i50
    public boolean a(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        if (c(a43Var)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // defpackage.i50
    public vn0 b(q50 q50Var) {
        v11.e(q50Var, "constraints");
        return bo0.e(new a(q50Var, this, null));
    }

    @Override // defpackage.i50
    public boolean c(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        return a43Var.j.d() != null;
    }

    public /* synthetic */ fn1(ConnectivityManager connectivityManager, long j, int i, sa0 sa0Var) {
        this(connectivityManager, (i & 2) != 0 ? 1000L : j);
    }
}
