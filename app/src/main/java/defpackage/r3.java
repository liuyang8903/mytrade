package defpackage;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r3 implements yw0 {
    private final yb3 m;
    private final Context n;
    private volatile p3 o;
    private final Object p = new Object();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements f0.c {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 a(Class cls) {
            return sb3.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 b(Class cls, la0 la0Var) {
            ti2 ti2Var = new ti2(la0Var);
            return new c(((b) hl0.a(this.a, b.class)).f().a(ti2Var).build(), ti2Var);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
            return sb3.a(this, w81Var, la0Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        q3 f();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends lb3 {
        private final p3 b;
        private final ti2 c;

        c(p3 p3Var, ti2 ti2Var) {
            this.b = p3Var;
            this.c = ti2Var;
        }

        @Override // defpackage.lb3
        protected void f() {
            super.f();
            ((ff2) ((d) il0.a(this.b, d.class)).a()).a();
        }

        p3 g() {
            return this.b;
        }

        ti2 h() {
            return this.c;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface d {
        t3 a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class e {
        static t3 a() {
            return new ff2();
        }
    }

    r3(ComponentActivity componentActivity) {
        this.m = componentActivity;
        this.n = componentActivity;
    }

    private p3 a() {
        return ((c) d(this.m, this.n).b(c.class)).g();
    }

    private f0 d(yb3 yb3Var, Context context) {
        return new f0(yb3Var, new a(context));
    }

    @Override // defpackage.yw0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p3 e() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = a();
                    }
                } finally {
                }
            }
        }
        return this.o;
    }

    public ti2 c() {
        return ((c) d(this.m, this.n).b(c.class)).h();
    }
}
