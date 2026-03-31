package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.f0;
import defpackage.cd1;
import defpackage.dd1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class ed1 extends dd1 {
    static boolean c = false;
    private final ob1 a;
    private final c b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends ho1 implements cd1.a {
        private final int l;
        private final Bundle m;
        private final cd1 n;
        private ob1 o;
        private b p;
        private cd1 q;

        a(int i, Bundle bundle, cd1 cd1Var, cd1 cd1Var2) {
            this.l = i;
            this.m = bundle;
            this.n = cd1Var;
            this.q = cd1Var2;
            cd1Var.r(i, this);
        }

        @Override // cd1.a
        public void a(cd1 cd1Var, Object obj) {
            if (ed1.c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                q(obj);
                return;
            }
            if (ed1.c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            n(obj);
        }

        @Override // androidx.lifecycle.q
        protected void l() {
            if (ed1.c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.n.u();
        }

        @Override // androidx.lifecycle.q
        protected void m() {
            if (ed1.c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.n.v();
        }

        @Override // androidx.lifecycle.q
        public void o(zx1 zx1Var) {
            super.o(zx1Var);
            this.o = null;
            this.p = null;
        }

        @Override // defpackage.ho1, androidx.lifecycle.q
        public void q(Object obj) {
            super.q(obj);
            cd1 cd1Var = this.q;
            if (cd1Var != null) {
                cd1Var.s();
                this.q = null;
            }
        }

        cd1 r(boolean z) {
            if (ed1.c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.n.b();
            this.n.a();
            b bVar = this.p;
            if (bVar != null) {
                o(bVar);
                if (z) {
                    bVar.c();
                }
            }
            this.n.w(this);
            if ((bVar == null || bVar.b()) && !z) {
                return this.n;
            }
            this.n.s();
            return this.q;
        }

        public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.l);
            printWriter.print(" mArgs=");
            printWriter.println(this.m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.n);
            this.n.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.p);
                this.p.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(t().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        cd1 t() {
            return this.n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            Class<?> cls = this.n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }

        void u() {
            ob1 ob1Var = this.o;
            b bVar = this.p;
            if (ob1Var == null || bVar == null) {
                return;
            }
            super.o(bVar);
            j(ob1Var, bVar);
        }

        cd1 v(ob1 ob1Var, dd1.a aVar) {
            b bVar = new b(this.n, aVar);
            j(ob1Var, bVar);
            zx1 zx1Var = this.p;
            if (zx1Var != null) {
                o(zx1Var);
            }
            this.o = ob1Var;
            this.p = bVar;
            return this.n;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b implements zx1 {
        private final cd1 m;
        private final dd1.a n;
        private boolean o = false;

        b(cd1 cd1Var, dd1.a aVar) {
            this.m = cd1Var;
            this.n = aVar;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.o);
        }

        boolean b() {
            return this.o;
        }

        void c() {
            if (this.o) {
                if (ed1.c) {
                    Log.v("LoaderManager", "  Resetting: " + this.m);
                }
                this.n.a(this.m);
            }
        }

        @Override // defpackage.zx1
        public void d(Object obj) {
            if (ed1.c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.m + ": " + this.m.d(obj));
            }
            this.o = true;
            this.n.b(this.m, obj);
        }

        public String toString() {
            return this.n.toString();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c extends lb3 {
        private static final f0.c d = new a();
        private cs2 b = new cs2();
        private boolean c = false;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static class a implements f0.c {
            a() {
            }

            @Override // androidx.lifecycle.f0.c
            public lb3 a(Class cls) {
                return new c();
            }

            @Override // androidx.lifecycle.f0.c
            public /* synthetic */ lb3 b(Class cls, la0 la0Var) {
                return sb3.c(this, cls, la0Var);
            }

            @Override // androidx.lifecycle.f0.c
            public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
                return sb3.a(this, w81Var, la0Var);
            }
        }

        c() {
        }

        static c i(xb3 xb3Var) {
            return (c) new f0(xb3Var, d).b(c.class);
        }

        @Override // defpackage.lb3
        protected void f() {
            super.f();
            int s = this.b.s();
            for (int i = 0; i < s; i++) {
                ((a) this.b.t(i)).r(true);
            }
            this.b.d();
        }

        public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.b.s() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.b.s(); i++) {
                    a aVar = (a) this.b.t(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.b.o(i));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.s(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void h() {
            this.c = false;
        }

        a j(int i) {
            return (a) this.b.g(i);
        }

        boolean k() {
            return this.c;
        }

        void l() {
            int s = this.b.s();
            for (int i = 0; i < s; i++) {
                ((a) this.b.t(i)).u();
            }
        }

        void m(int i, a aVar) {
            this.b.p(i, aVar);
        }

        void n() {
            this.c = true;
        }
    }

    ed1(ob1 ob1Var, xb3 xb3Var) {
        this.a = ob1Var;
        this.b = c.i(xb3Var);
    }

    private cd1 e(int i, Bundle bundle, dd1.a aVar, cd1 cd1Var) {
        try {
            this.b.n();
            cd1 c2 = aVar.c(i, bundle);
            if (c2 == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (c2.getClass().isMemberClass() && !Modifier.isStatic(c2.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c2);
            }
            a aVar2 = new a(i, bundle, c2, cd1Var);
            if (c) {
                Log.v("LoaderManager", "  Created new loader " + aVar2);
            }
            this.b.m(i, aVar2);
            this.b.h();
            return aVar2.v(this.a, aVar);
        } catch (Throwable th) {
            this.b.h();
            throw th;
        }
    }

    @Override // defpackage.dd1
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.g(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.dd1
    public cd1 c(int i, Bundle bundle, dd1.a aVar) {
        if (this.b.k()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a j = this.b.j(i);
        if (c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (j == null) {
            return e(i, bundle, aVar, null);
        }
        if (c) {
            Log.v("LoaderManager", "  Re-using existing loader " + j);
        }
        return j.v(this.a, aVar);
    }

    @Override // defpackage.dd1
    public void d() {
        this.b.l();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ChatMessage.IS_IMAGE);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
