package androidx.lifecycle;

import android.app.Application;
import defpackage.k61;
import defpackage.la0;
import defpackage.lb3;
import defpackage.qc0;
import defpackage.t81;
import defpackage.tb3;
import defpackage.u81;
import defpackage.ud0;
import defpackage.vb3;
import defpackage.w81;
import defpackage.xb3;
import defpackage.y4;
import defpackage.yb3;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f0 {
    public static final b b = new b(null);
    public static final la0.c c;
    private final tb3 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public static /* synthetic */ f0 c(b bVar, xb3 xb3Var, c cVar, la0 la0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = ud0.a;
            }
            if ((i & 4) != 0) {
                la0Var = la0.b.c;
            }
            return bVar.a(xb3Var, cVar, la0Var);
        }

        public static /* synthetic */ f0 d(b bVar, yb3 yb3Var, c cVar, la0 la0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = vb3.a.d(yb3Var);
            }
            if ((i & 4) != 0) {
                la0Var = vb3.a.c(yb3Var);
            }
            return bVar.b(yb3Var, cVar, la0Var);
        }

        public final f0 a(xb3 xb3Var, c cVar, la0 la0Var) {
            k61.e(xb3Var, "store");
            k61.e(cVar, "factory");
            k61.e(la0Var, "extras");
            return new f0(xb3Var, cVar, la0Var);
        }

        public final f0 b(yb3 yb3Var, c cVar, la0 la0Var) {
            k61.e(yb3Var, "owner");
            k61.e(cVar, "factory");
            k61.e(la0Var, "extras");
            return new f0(yb3Var.r(), cVar, la0Var);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        lb3 a(Class cls);

        lb3 b(Class cls, la0 la0Var);

        lb3 c(w81 w81Var, la0 la0Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class d implements c {
        private static d b;
        public static final a a = new a(null);
        public static final la0.c c = f0.c;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            public final d a() {
                if (d.b == null) {
                    d.b = new d();
                }
                d dVar = d.b;
                k61.b(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 a(Class cls) {
            k61.e(cls, "modelClass");
            return u81.a.a(cls);
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 b(Class cls, la0 la0Var) {
            k61.e(cls, "modelClass");
            k61.e(la0Var, "extras");
            return a(cls);
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 c(w81 w81Var, la0 la0Var) {
            k61.e(w81Var, "modelClass");
            k61.e(la0Var, "extras");
            return b(t81.a(w81Var), la0Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class e {
        public abstract void d(lb3 lb3Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f implements la0.c {
    }

    static {
        la0.a aVar = la0.b;
        c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(xb3 xb3Var, c cVar) {
        this(xb3Var, cVar, null, 4, null);
        k61.e(xb3Var, "store");
        k61.e(cVar, "factory");
    }

    public final lb3 a(w81 w81Var) {
        k61.e(w81Var, "modelClass");
        return tb3.e(this.a, w81Var, null, 2, null);
    }

    public lb3 b(Class cls) {
        k61.e(cls, "modelClass");
        return a(t81.c(cls));
    }

    public final lb3 c(String str, w81 w81Var) {
        k61.e(str, "key");
        k61.e(w81Var, "modelClass");
        return this.a.d(w81Var, str);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends d {
        public static final C0024a e = new C0024a(null);
        private static a f;
        public static final la0.c g;
        private final Application d;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.lifecycle.f0$a$a, reason: collision with other inner class name */
        public static final class C0024a {
            public /* synthetic */ C0024a(qc0 qc0Var) {
                this();
            }

            public final a a(Application application) {
                k61.e(application, "application");
                if (a.f == null) {
                    a.f = new a(application);
                }
                a aVar = a.f;
                k61.b(aVar);
                return aVar;
            }

            private C0024a() {
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b implements la0.c {
        }

        static {
            la0.a aVar = la0.b;
            g = new b();
        }

        private a(Application application, int i) {
            this.d = application;
        }

        private final lb3 h(Class cls, Application application) {
            if (!y4.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                lb3 lb3Var = (lb3) cls.getConstructor(Application.class).newInstance(application);
                k61.b(lb3Var);
                return lb3Var;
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
        public lb3 a(Class cls) {
            k61.e(cls, "modelClass");
            Application application = this.d;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.c
        public lb3 b(Class cls, la0 la0Var) {
            k61.e(cls, "modelClass");
            k61.e(la0Var, "extras");
            if (this.d != null) {
                return a(cls);
            }
            Application application = (Application) la0Var.a(g);
            if (application != null) {
                return h(cls, application);
            }
            if (y4.class.isAssignableFrom(cls)) {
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
            k61.e(application, "application");
        }
    }

    private f0(tb3 tb3Var) {
        this.a = tb3Var;
    }

    public /* synthetic */ f0(xb3 xb3Var, c cVar, la0 la0Var, int i, qc0 qc0Var) {
        this(xb3Var, cVar, (i & 4) != 0 ? la0.b.c : la0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(xb3 xb3Var, c cVar, la0 la0Var) {
        this(new tb3(xb3Var, cVar, la0Var));
        k61.e(xb3Var, "store");
        k61.e(cVar, "factory");
        k61.e(la0Var, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f0(defpackage.yb3 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "owner"
            defpackage.k61.e(r4, r0)
            xb3 r0 = r4.r()
            vb3 r1 = defpackage.vb3.a
            androidx.lifecycle.f0$c r2 = r1.d(r4)
            la0 r4 = r1.c(r4)
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.f0.<init>(yb3):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(yb3 yb3Var, c cVar) {
        this(yb3Var.r(), cVar, vb3.a.c(yb3Var));
        k61.e(yb3Var, "owner");
        k61.e(cVar, "factory");
    }
}
