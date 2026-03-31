package defpackage;

import defpackage.gd3;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r01 {
    private final b a = new b();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a {
        private gd3 a;
        private final lo1 b = wp2.b(1, 0, th.n, 2, null);

        public a() {
        }

        public final nr0 a() {
            return this.b;
        }

        public final gd3 b() {
            return this.a;
        }

        public final void c(gd3 gd3Var) {
            this.a = gd3Var;
            if (gd3Var != null) {
                this.b.g(gd3Var);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class b {
        private final a a;
        private final a b;
        private gd3.a c;
        private final ReentrantLock d = new ReentrantLock();

        public b() {
            this.a = r01.this.new a();
            this.b = r01.this.new a();
        }

        public final nr0 a() {
            return this.b.a();
        }

        public final gd3.a b() {
            return this.c;
        }

        public final nr0 c() {
            return this.a.a();
        }

        public final void d(gd3.a aVar, bw0 bw0Var) {
            k61.e(bw0Var, "block");
            ReentrantLock reentrantLock = this.d;
            try {
                reentrantLock.lock();
                if (aVar != null) {
                    this.c = aVar;
                }
                bw0Var.invoke(this.a, this.b);
                b83 b83Var = b83.a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class c {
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
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends x91 implements bw0 {
        final /* synthetic */ bd1 m;
        final /* synthetic */ gd3 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(bd1 bd1Var, gd3 gd3Var) {
            super(2);
            this.m = bd1Var;
            this.n = gd3Var;
        }

        public final void a(a aVar, a aVar2) {
            k61.e(aVar, "prependHint");
            k61.e(aVar2, "appendHint");
            if (this.m == bd1.PREPEND) {
                aVar.c(this.n);
            } else {
                aVar2.c(this.n);
            }
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends x91 implements bw0 {
        final /* synthetic */ gd3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(gd3 gd3Var) {
            super(2);
            this.m = gd3Var;
        }

        public final void a(a aVar, a aVar2) {
            k61.e(aVar, "prependHint");
            k61.e(aVar2, "appendHint");
            if (s01.a(this.m, aVar.b(), bd1.PREPEND)) {
                aVar.c(this.m);
            }
            if (s01.a(this.m, aVar2.b(), bd1.APPEND)) {
                aVar2.c(this.m);
            }
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return b83.a;
        }
    }

    public final void a(bd1 bd1Var, gd3 gd3Var) {
        k61.e(bd1Var, "loadType");
        k61.e(gd3Var, "viewportHint");
        if (bd1Var == bd1.PREPEND || bd1Var == bd1.APPEND) {
            this.a.d(null, new d(bd1Var, gd3Var));
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + bd1Var).toString());
    }

    public final gd3.a b() {
        return this.a.b();
    }

    public final nr0 c(bd1 bd1Var) {
        k61.e(bd1Var, "loadType");
        int i = c.a[bd1Var.ordinal()];
        if (i == 1) {
            return this.a.c();
        }
        if (i == 2) {
            return this.a.a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void d(gd3 gd3Var) {
        k61.e(gd3Var, "viewportHint");
        this.a.d(gd3Var instanceof gd3.a ? (gd3.a) gd3Var : null, new e(gd3Var));
    }
}
