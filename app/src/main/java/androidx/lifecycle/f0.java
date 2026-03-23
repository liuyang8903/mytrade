package androidx.lifecycle;

import android.app.Application;
import defpackage.a41;
import defpackage.by2;
import defpackage.c41;
import defpackage.d5;
import defpackage.dy2;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.sa0;
import defpackage.tx2;
import defpackage.v11;
import defpackage.wb0;
import defpackage.z31;
import defpackage.z80;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f0 {
    public static final b b = new b(null);
    public static final z80.c c;
    private final by2 a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        public static /* synthetic */ f0 c(b bVar, fy2 fy2Var, c cVar, z80 z80Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = wb0.a;
            }
            if ((i & 4) != 0) {
                z80Var = z80.b.c;
            }
            return bVar.a(fy2Var, cVar, z80Var);
        }

        public static /* synthetic */ f0 d(b bVar, gy2 gy2Var, c cVar, z80 z80Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = dy2.a.d(gy2Var);
            }
            if ((i & 4) != 0) {
                z80Var = dy2.a.c(gy2Var);
            }
            return bVar.b(gy2Var, cVar, z80Var);
        }

        public final f0 a(fy2 fy2Var, c cVar, z80 z80Var) {
            v11.e(fy2Var, "store");
            v11.e(cVar, "factory");
            v11.e(z80Var, "extras");
            return new f0(fy2Var, cVar, z80Var);
        }

        public final f0 b(gy2 gy2Var, c cVar, z80 z80Var) {
            v11.e(gy2Var, "owner");
            v11.e(cVar, "factory");
            v11.e(z80Var, "extras");
            return new f0(gy2Var.r(), cVar, z80Var);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        tx2 a(Class cls);

        tx2 b(Class cls, z80 z80Var);

        tx2 c(c41 c41Var, z80 z80Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class d implements c {
        private static d b;
        public static final a a = new a(null);
        public static final z80.c c = f0.c;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public /* synthetic */ a(sa0 sa0Var) {
                this();
            }

            public final d a() {
                if (d.b == null) {
                    d.b = new d();
                }
                d dVar = d.b;
                v11.b(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 a(Class cls) {
            v11.e(cls, "modelClass");
            return a41.a.a(cls);
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 b(Class cls, z80 z80Var) {
            v11.e(cls, "modelClass");
            v11.e(z80Var, "extras");
            return a(cls);
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 c(c41 c41Var, z80 z80Var) {
            v11.e(c41Var, "modelClass");
            v11.e(z80Var, "extras");
            return b(z31.a(c41Var), z80Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class e {
        public abstract void d(tx2 tx2Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f implements z80.c {
    }

    static {
        z80.a aVar = z80.b;
        c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(fy2 fy2Var, c cVar) {
        this(fy2Var, cVar, null, 4, null);
        v11.e(fy2Var, "store");
        v11.e(cVar, "factory");
    }

    public final tx2 a(c41 c41Var) {
        v11.e(c41Var, "modelClass");
        return by2.e(this.a, c41Var, null, 2, null);
    }

    public tx2 b(Class cls) {
        v11.e(cls, "modelClass");
        return a(z31.c(cls));
    }

    public final tx2 c(String str, c41 c41Var) {
        v11.e(str, "key");
        v11.e(c41Var, "modelClass");
        return this.a.d(c41Var, str);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends d {
        public static final C0025a e = new C0025a(null);
        private static a f;
        public static final z80.c g;
        private final Application d;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.lifecycle.f0$a$a, reason: collision with other inner class name */
        public static final class C0025a {
            public /* synthetic */ C0025a(sa0 sa0Var) {
                this();
            }

            public final a a(Application application) {
                v11.e(application, "application");
                if (a.f == null) {
                    a.f = new a(application);
                }
                a aVar = a.f;
                v11.b(aVar);
                return aVar;
            }

            private C0025a() {
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b implements z80.c {
        }

        static {
            z80.a aVar = z80.b;
            g = new b();
        }

        private a(Application application, int i) {
            this.d = application;
        }

        private final tx2 h(Class cls, Application application) {
            if (!d5.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                tx2 tx2Var = (tx2) cls.getConstructor(Application.class).newInstance(application);
                v11.b(tx2Var);
                return tx2Var;
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            }
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.c
        public tx2 a(Class cls) {
            v11.e(cls, "modelClass");
            Application application = this.d;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.c
        public tx2 b(Class cls, z80 z80Var) {
            v11.e(cls, "modelClass");
            v11.e(z80Var, "extras");
            if (this.d != null) {
                return a(cls);
            }
            Application application = (Application) z80Var.a(g);
            if (application != null) {
                return h(cls, application);
            }
            if (d5.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            v11.e(application, "application");
        }
    }

    private f0(by2 by2Var) {
        this.a = by2Var;
    }

    public /* synthetic */ f0(fy2 fy2Var, c cVar, z80 z80Var, int i, sa0 sa0Var) {
        this(fy2Var, cVar, (i & 4) != 0 ? z80.b.c : z80Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(fy2 fy2Var, c cVar, z80 z80Var) {
        this(new by2(fy2Var, cVar, z80Var));
        v11.e(fy2Var, "store");
        v11.e(cVar, "factory");
        v11.e(z80Var, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f0(defpackage.gy2 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "owner"
            defpackage.v11.e(r4, r0)
            fy2 r0 = r4.r()
            dy2 r1 = defpackage.dy2.a
            androidx.lifecycle.f0$c r2 = r1.d(r4)
            z80 r4 = r1.c(r4)
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.f0.<init>(gy2):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(gy2 gy2Var, c cVar) {
        this(gy2Var.r(), cVar, dy2.a.c(gy2Var));
        v11.e(gy2Var, "owner");
        v11.e(cVar, "factory");
    }
}
