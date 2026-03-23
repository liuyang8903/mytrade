package androidx.work;

import android.os.Build;
import defpackage.ae0;
import defpackage.ao1;
import defpackage.db0;
import defpackage.jk0;
import defpackage.l62;
import defpackage.ll2;
import defpackage.p43;
import defpackage.s00;
import defpackage.sa0;
import defpackage.t50;
import defpackage.u40;
import defpackage.v11;
import defpackage.xb0;
import defpackage.yq2;
import defpackage.z01;
import defpackage.z70;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a {
    public static final b u = new b(null);
    private final Executor a;
    private final z70 b;
    private final Executor c;
    private final s00 d;
    private final p43 e;
    private final z01 f;
    private final l62 g;
    private final t50 h;
    private final t50 i;
    private final t50 j;
    private final t50 k;
    private final String l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final boolean r;
    private final boolean s;
    private final yq2 t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public static final class C0054a {
        private Executor a;
        private z70 b;
        private p43 c;
        private z01 d;
        private Executor e;
        private s00 f;
        private l62 g;
        private t50 h;
        private t50 i;
        private t50 j;
        private t50 k;
        private String l;
        private int n;
        private yq2 s;
        private int m = 4;
        private int o = Integer.MAX_VALUE;
        private int p = 20;
        private int q = 8;
        private boolean r = true;

        public final a a() {
            return new a(this);
        }

        public final s00 b() {
            return this.f;
        }

        public final int c() {
            return this.q;
        }

        public final String d() {
            return this.l;
        }

        public final Executor e() {
            return this.a;
        }

        public final t50 f() {
            return this.h;
        }

        public final z01 g() {
            return this.d;
        }

        public final int h() {
            return this.m;
        }

        public final boolean i() {
            return this.r;
        }

        public final int j() {
            return this.o;
        }

        public final int k() {
            return this.p;
        }

        public final int l() {
            return this.n;
        }

        public final l62 m() {
            return this.g;
        }

        public final t50 n() {
            return this.i;
        }

        public final Executor o() {
            return this.e;
        }

        public final yq2 p() {
            return this.s;
        }

        public final z70 q() {
            return this.b;
        }

        public final t50 r() {
            return this.k;
        }

        public final p43 s() {
            return this.c;
        }

        public final t50 t() {
            return this.j;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    public a(C0054a c0054a) {
        v11.e(c0054a, "builder");
        z70 q = c0054a.q();
        Executor e = c0054a.e();
        if (e == null) {
            e = q != null ? u40.d(q) : null;
            if (e == null) {
                e = u40.e(false);
            }
        }
        this.a = e;
        this.b = q == null ? c0054a.e() != null ? jk0.b(e) : ae0.a() : q;
        this.r = c0054a.o() == null;
        Executor o = c0054a.o();
        this.c = o == null ? u40.e(true) : o;
        s00 b2 = c0054a.b();
        this.d = b2 == null ? new ll2() : b2;
        p43 s = c0054a.s();
        this.e = s == null ? xb0.a : s;
        z01 g = c0054a.g();
        this.f = g == null ? ao1.a : g;
        l62 m = c0054a.m();
        this.g = m == null ? new db0() : m;
        this.m = c0054a.h();
        this.n = c0054a.l();
        this.o = c0054a.j();
        this.q = Build.VERSION.SDK_INT == 23 ? c0054a.k() / 2 : c0054a.k();
        this.h = c0054a.f();
        this.i = c0054a.n();
        this.j = c0054a.t();
        this.k = c0054a.r();
        this.l = c0054a.d();
        this.p = c0054a.c();
        this.s = c0054a.i();
        yq2 p = c0054a.p();
        this.t = p == null ? u40.f() : p;
    }

    public final s00 a() {
        return this.d;
    }

    public final int b() {
        return this.p;
    }

    public final String c() {
        return this.l;
    }

    public final Executor d() {
        return this.a;
    }

    public final t50 e() {
        return this.h;
    }

    public final z01 f() {
        return this.f;
    }

    public final int g() {
        return this.o;
    }

    public final int h() {
        return this.q;
    }

    public final int i() {
        return this.n;
    }

    public final int j() {
        return this.m;
    }

    public final l62 k() {
        return this.g;
    }

    public final t50 l() {
        return this.i;
    }

    public final Executor m() {
        return this.c;
    }

    public final yq2 n() {
        return this.t;
    }

    public final z70 o() {
        return this.b;
    }

    public final t50 p() {
        return this.k;
    }

    public final p43 q() {
        return this.e;
    }

    public final t50 r() {
        return this.j;
    }

    public final boolean s() {
        return this.s;
    }
}
