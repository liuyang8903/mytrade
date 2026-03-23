package defpackage;

import defpackage.lz2;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ew0 {
    private final b a = new b();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a {
        private lz2 a;
        private final ii1 b = te2.b(1, 0, jh.DROP_OLDEST, 2, null);

        public a() {
        }

        public final vn0 a() {
            return this.b;
        }

        public final lz2 b() {
            return this.a;
        }

        public final void c(lz2 lz2Var) {
            this.a = lz2Var;
            if (lz2Var != null) {
                this.b.l(lz2Var);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class b {
        private final a a;
        private final a b;
        private lz2.a c;
        private final ReentrantLock d = new ReentrantLock();

        public b() {
            this.a = ew0.this.new a();
            this.b = ew0.this.new a();
        }

        public final vn0 a() {
            return this.b.a();
        }

        public final lz2.a b() {
            return this.c;
        }

        public final vn0 c() {
            return this.a.a();
        }

        public final void d(lz2.a aVar, zr0 zr0Var) {
            v11.e(zr0Var, "block");
            ReentrantLock reentrantLock = this.d;
            try {
                reentrantLock.lock();
                if (aVar != null) {
                    this.c = aVar;
                }
                zr0Var.r(this.a, this.b);
                qu2 qu2Var = qu2.a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class c {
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
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends z41 implements zr0 {
        final /* synthetic */ y71 n;
        final /* synthetic */ lz2 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(y71 y71Var, lz2 lz2Var) {
            super(2);
            this.n = y71Var;
            this.o = lz2Var;
        }

        public final void a(a aVar, a aVar2) {
            v11.e(aVar, "prependHint");
            v11.e(aVar2, "appendHint");
            if (this.n == y71.PREPEND) {
                aVar.c(this.o);
            } else {
                aVar2.c(this.o);
            }
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends z41 implements zr0 {
        final /* synthetic */ lz2 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(lz2 lz2Var) {
            super(2);
            this.n = lz2Var;
        }

        public final void a(a aVar, a aVar2) {
            v11.e(aVar, "prependHint");
            v11.e(aVar2, "appendHint");
            if (fw0.a(this.n, aVar.b(), y71.PREPEND)) {
                aVar.c(this.n);
            }
            if (fw0.a(this.n, aVar2.b(), y71.APPEND)) {
                aVar2.c(this.n);
            }
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return qu2.a;
        }
    }

    public final void a(y71 y71Var, lz2 lz2Var) {
        v11.e(y71Var, "loadType");
        v11.e(lz2Var, "viewportHint");
        if (y71Var == y71.PREPEND || y71Var == y71.APPEND) {
            this.a.d(null, new d(y71Var, lz2Var));
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + y71Var).toString());
    }

    public final lz2.a b() {
        return this.a.b();
    }

    public final vn0 c(y71 y71Var) {
        v11.e(y71Var, "loadType");
        int i = c.a[y71Var.ordinal()];
        if (i == 1) {
            return this.a.c();
        }
        if (i == 2) {
            return this.a.a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void d(lz2 lz2Var) {
        v11.e(lz2Var, "viewportHint");
        this.a.d(lz2Var instanceof lz2.a ? (lz2.a) lz2Var : null, new e(lz2Var));
    }
}
