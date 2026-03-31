package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xx1 {
    private final ReentrantLock a = new ReentrantLock();
    private final long[] b;
    private final boolean[] c;
    private boolean d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final a m = new a("NO_OP", 0);
        public static final a n = new a("ADD", 1);
        public static final a o = new a("REMOVE", 2);
        private static final /* synthetic */ a[] p;
        private static final /* synthetic */ ll0 q;

        static {
            a[] d = d();
            p = d;
            q = ml0.a(d);
        }

        private a(String str, int i) {
        }

        private static final /* synthetic */ a[] d() {
            return new a[]{m, n, o};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) p.clone();
        }
    }

    public xx1(int i) {
        this.b = new long[i];
        this.c = new boolean[i];
    }

    public final void a() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            this.d = true;
            b83 b83Var = b83.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final a[] b() {
        a aVar;
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            if (!this.d) {
                reentrantLock.unlock();
                return null;
            }
            this.d = false;
            int length = this.b.length;
            a[] aVarArr = new a[length];
            int i = 0;
            boolean z = false;
            while (i < length) {
                boolean z2 = true;
                boolean z3 = this.b[i] > 0;
                boolean[] zArr = this.c;
                if (z3 != zArr[i]) {
                    zArr[i] = z3;
                    aVar = z3 ? a.n : a.o;
                } else {
                    z2 = z;
                    aVar = a.m;
                }
                aVarArr[i] = aVar;
                i++;
                z = z2;
            }
            a[] aVarArr2 = z ? aVarArr : null;
            reentrantLock.unlock();
            return aVarArr2;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean c(int[] iArr) {
        k61.e(iArr, "tableIds");
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.b;
                long j = jArr[i];
                jArr[i] = 1 + j;
                if (j == 0) {
                    z = true;
                    this.d = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean d(int[] iArr) {
        k61.e(iArr, "tableIds");
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.b;
                long j = jArr[i];
                jArr[i] = j - 1;
                if (j == 1) {
                    z = true;
                    this.d = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e() {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            f8.v(this.c, false, 0, 0, 6, null);
            this.d = true;
            b83 b83Var = b83.a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
