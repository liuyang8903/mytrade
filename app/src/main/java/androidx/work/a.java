package androidx.work;

import android.os.Build;
import defpackage.a70;
import defpackage.bd0;
import defpackage.dg0;
import defpackage.f90;
import defpackage.k33;
import defpackage.k51;
import defpackage.k61;
import defpackage.l10;
import defpackage.nx2;
import defpackage.qc0;
import defpackage.s50;
import defpackage.sg2;
import defpackage.tk3;
import defpackage.vd0;
import defpackage.xv1;
import defpackage.ym0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a {
    public static final b v = new b(null);
    private final Executor a;
    private final f90 b;
    private final Executor c;
    private final l10 d;
    private final tk3 e;
    private final k51 f;
    private final sg2 g;
    private final a70 h;
    private final a70 i;
    private final a70 j;
    private final a70 k;
    private final String l;
    private final long m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final boolean s;
    private final boolean t;
    private final k33 u;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public static final class C0053a {
        private Executor a;
        private f90 b;
        private tk3 c;
        private k51 d;
        private Executor e;
        private l10 f;
        private sg2 g;
        private a70 h;
        private a70 i;
        private a70 j;
        private a70 k;
        private String l;
        private int o;
        private k33 t;
        private long m = 600000;
        private int n = 4;
        private int p = Integer.MAX_VALUE;
        private int q = 20;
        private int r = 8;
        private boolean s = true;

        public final a a() {
            return new a(this);
        }

        public final l10 b() {
            return this.f;
        }

        public final int c() {
            return this.r;
        }

        public final String d() {
            return this.l;
        }

        public final Executor e() {
            return this.a;
        }

        public final a70 f() {
            return this.h;
        }

        public final k51 g() {
            return this.d;
        }

        public final int h() {
            return this.n;
        }

        public final boolean i() {
            return this.s;
        }

        public final int j() {
            return this.p;
        }

        public final int k() {
            return this.q;
        }

        public final int l() {
            return this.o;
        }

        public final long m() {
            return this.m;
        }

        public final sg2 n() {
            return this.g;
        }

        public final a70 o() {
            return this.i;
        }

        public final Executor p() {
            return this.e;
        }

        public final k33 q() {
            return this.t;
        }

        public final f90 r() {
            return this.b;
        }

        public final a70 s() {
            return this.k;
        }

        public final tk3 t() {
            return this.c;
        }

        public final a70 u() {
            return this.j;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    public a(C0053a c0053a) {
        k61.e(c0053a, "builder");
        f90 r = c0053a.r();
        Executor e = c0053a.e();
        if (e == null) {
            e = r != null ? s50.d(r) : null;
            if (e == null) {
                e = s50.e(false);
            }
        }
        this.a = e;
        this.b = r == null ? c0053a.e() != null ? ym0.b(e) : dg0.a() : r;
        this.s = c0053a.p() == null;
        Executor p = c0053a.p();
        this.c = p == null ? s50.e(true) : p;
        l10 b2 = c0053a.b();
        this.d = b2 == null ? new nx2() : b2;
        tk3 t = c0053a.t();
        this.e = t == null ? vd0.a : t;
        k51 g = c0053a.g();
        this.f = g == null ? xv1.a : g;
        sg2 n = c0053a.n();
        this.g = n == null ? new bd0() : n;
        this.n = c0053a.h();
        this.o = c0053a.l();
        this.p = c0053a.j();
        this.r = Build.VERSION.SDK_INT == 23 ? c0053a.k() / 2 : c0053a.k();
        this.h = c0053a.f();
        this.i = c0053a.o();
        this.j = c0053a.u();
        this.k = c0053a.s();
        this.l = c0053a.d();
        this.m = c0053a.m();
        this.q = c0053a.c();
        this.t = c0053a.i();
        k33 q = c0053a.q();
        this.u = q == null ? s50.f() : q;
    }

    public final l10 a() {
        return this.d;
    }

    public final int b() {
        return this.q;
    }

    public final String c() {
        return this.l;
    }

    public final Executor d() {
        return this.a;
    }

    public final a70 e() {
        return this.h;
    }

    public final k51 f() {
        return this.f;
    }

    public final int g() {
        return this.p;
    }

    public final int h() {
        return this.r;
    }

    public final int i() {
        return this.o;
    }

    public final int j() {
        return this.n;
    }

    public final sg2 k() {
        return this.g;
    }

    public final a70 l() {
        return this.i;
    }

    public final Executor m() {
        return this.c;
    }

    public final k33 n() {
        return this.u;
    }

    public final f90 o() {
        return this.b;
    }

    public final a70 p() {
        return this.k;
    }

    public final tk3 q() {
        return this.e;
    }

    public final a70 r() {
        return this.j;
    }

    public final boolean s() {
        return this.t;
    }
}
