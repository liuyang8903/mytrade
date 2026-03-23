package androidx.work;

import android.content.Context;
import defpackage.j71;
import defpackage.p43;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c {
    private Context a;
    private WorkerParameters b;
    private final AtomicInteger c = new AtomicInteger(-256);
    private boolean d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        public static final class C0056a extends a {
            private final androidx.work.b a;

            public C0056a() {
                this(androidx.work.b.c);
            }

            public androidx.work.b e() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0056a.class != obj.getClass()) {
                    return false;
                }
                return this.a.equals(((C0056a) obj).a);
            }

            public int hashCode() {
                return (C0056a.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.a + '}';
            }

            public C0056a(androidx.work.b bVar) {
                this.a = bVar;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        public static final class C0057c extends a {
            private final androidx.work.b a;

            public C0057c() {
                this(androidx.work.b.c);
            }

            public androidx.work.b e() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0057c.class != obj.getClass()) {
                    return false;
                }
                return this.a.equals(((C0057c) obj).a);
            }

            public int hashCode() {
                return (C0057c.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.a + '}';
            }

            public C0057c(androidx.work.b bVar) {
                this.a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0056a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new C0057c();
        }

        public static a d(androidx.work.b bVar) {
            return new C0057c(bVar);
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.a = context;
        this.b = workerParameters;
    }

    public final Context a() {
        return this.a;
    }

    public Executor b() {
        return this.b.a();
    }

    public abstract j71 c();

    public final UUID d() {
        return this.b.c();
    }

    public final b e() {
        return this.b.d();
    }

    public final int f() {
        return this.b.e();
    }

    public final int g() {
        return this.c.get();
    }

    public p43 h() {
        return this.b.h();
    }

    public final boolean i() {
        return this.c.get() != -256;
    }

    public final boolean j() {
        return this.d;
    }

    public final void l() {
        this.d = true;
    }

    public abstract j71 m();

    public final void n(int i) {
        if (this.c.compareAndSet(-256, i)) {
            k();
        }
    }

    public void k() {
    }
}
