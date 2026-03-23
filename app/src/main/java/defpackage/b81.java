package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.f0;
import defpackage.a81;
import defpackage.z71;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class b81 extends a81 {
    static boolean c = false;
    private final p61 a;
    private final c b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends gi1 implements z71.a {
        private final int l;
        private final Bundle m;
        private final z71 n;
        private p61 o;
        private b p;
        private z71 q;

        a(int i, Bundle bundle, z71 z71Var, z71 z71Var2) {
            this.l = i;
            this.m = bundle;
            this.n = z71Var;
            this.q = z71Var2;
            z71Var.r(i, this);
        }

        @Override // z71.a
        public void a(z71 z71Var, Object obj) {
            if (b81.c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                q(obj);
                return;
            }
            if (b81.c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            n(obj);
        }

        @Override // androidx.lifecycle.q
        protected void l() {
            if (b81.c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.n.u();
        }

        @Override // androidx.lifecycle.q
        protected void m() {
            if (b81.c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.n.v();
        }

        @Override // androidx.lifecycle.q
        public void o(yp1 yp1Var) {
            super.o(yp1Var);
            this.o = null;
            this.p = null;
        }

        @Override // defpackage.gi1, androidx.lifecycle.q
        public void q(Object obj) {
            super.q(obj);
            z71 z71Var = this.q;
            if (z71Var != null) {
                z71Var.s();
                this.q = null;
            }
        }

        z71 r(boolean z) {
            if (b81.c) {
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

        z71 t() {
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
            p61 p61Var = this.o;
            b bVar = this.p;
            if (p61Var == null || bVar == null) {
                return;
            }
            super.o(bVar);
            j(p61Var, bVar);
        }

        z71 v(p61 p61Var, a81.a aVar) {
            b bVar = new b(this.n, aVar);
            j(p61Var, bVar);
            yp1 yp1Var = this.p;
            if (yp1Var != null) {
                o(yp1Var);
            }
            this.o = p61Var;
            this.p = bVar;
            return this.n;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b implements yp1 {
        private final z71 m;
        private final a81.a n;
        private boolean o = false;

        b(z71 z71Var, a81.a aVar) {
            this.m = z71Var;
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
                if (b81.c) {
                    Log.v("LoaderManager", "  Resetting: " + this.m);
                }
                this.n.a(this.m);
            }
        }

        @Override // defpackage.yp1
        public void d(Object obj) {
            if (b81.c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.m + ": " + this.m.d(obj));
            }
            this.o = true;
            this.n.b(this.m, obj);
        }

        public String toString() {
            return this.n.toString();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c extends tx2 {
        private static final f0.c p = new a();
        private ug2 n = new ug2();
        private boolean o = false;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static class a implements f0.c {
            a() {
            }

            @Override // androidx.lifecycle.f0.c
            public tx2 a(Class cls) {
                return new c();
            }

            @Override // androidx.lifecycle.f0.c
            public /* synthetic */ tx2 b(Class cls, z80 z80Var) {
                return ay2.c(this, cls, z80Var);
            }

            @Override // androidx.lifecycle.f0.c
            public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
                return ay2.a(this, c41Var, z80Var);
            }
        }

        c() {
        }

        static c p(fy2 fy2Var) {
            return (c) new f0(fy2Var, p).b(c.class);
        }

        @Override // defpackage.tx2
        protected void l() {
            super.l();
            int r = this.n.r();
            for (int i = 0; i < r; i++) {
                ((a) this.n.s(i)).r(true);
            }
            this.n.d();
        }

        public void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.n.r() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.n.r(); i++) {
                    a aVar = (a) this.n.s(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.n.n(i));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.s(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void o() {
            this.o = false;
        }

        a q(int i) {
            return (a) this.n.g(i);
        }

        boolean r() {
            return this.o;
        }

        void s() {
            int r = this.n.r();
            for (int i = 0; i < r; i++) {
                ((a) this.n.s(i)).u();
            }
        }

        void t(int i, a aVar) {
            this.n.o(i, aVar);
        }

        void u() {
            this.o = true;
        }
    }

    b81(p61 p61Var, fy2 fy2Var) {
        this.a = p61Var;
        this.b = c.p(fy2Var);
    }

    private z71 e(int i, Bundle bundle, a81.a aVar, z71 z71Var) {
        try {
            this.b.u();
            z71 c2 = aVar.c(i, bundle);
            if (c2 == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (c2.getClass().isMemberClass() && !Modifier.isStatic(c2.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c2);
            }
            a aVar2 = new a(i, bundle, c2, z71Var);
            if (c) {
                Log.v("LoaderManager", "  Created new loader " + aVar2);
            }
            this.b.t(i, aVar2);
            this.b.o();
            return aVar2.v(this.a, aVar);
        } catch (Throwable th) {
            this.b.o();
            throw th;
        }
    }

    @Override // defpackage.a81
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.m(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.a81
    public z71 c(int i, Bundle bundle, a81.a aVar) {
        if (this.b.r()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a q = this.b.q(i);
        if (c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (q == null) {
            return e(i, bundle, aVar, null);
        }
        if (c) {
            Log.v("LoaderManager", "  Re-using existing loader " + q);
        }
        return q.v(this.a, aVar);
    }

    @Override // defpackage.a81
    public void d() {
        this.b.s();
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
