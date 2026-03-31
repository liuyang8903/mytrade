package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.i;
import defpackage.k61;
import defpackage.ob1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c0 {
    private final n a;
    private final Handler b;
    private a c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Runnable {
        private final n m;
        private final i.a n;
        private boolean o;

        public a(n nVar, i.a aVar) {
            k61.e(nVar, "registry");
            k61.e(aVar, "event");
            this.m = nVar;
            this.n = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o) {
                return;
            }
            this.m.i(this.n);
            this.o = true;
        }
    }

    public c0(ob1 ob1Var) {
        k61.e(ob1Var, "provider");
        this.a = new n(ob1Var);
        this.b = new Handler();
    }

    private final void f(i.a aVar) {
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.a, aVar);
        this.c = aVar3;
        Handler handler = this.b;
        k61.b(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public i a() {
        return this.a;
    }

    public void b() {
        f(i.a.ON_START);
    }

    public void c() {
        f(i.a.ON_CREATE);
    }

    public void d() {
        f(i.a.ON_STOP);
        f(i.a.ON_DESTROY);
    }

    public void e() {
        f(i.a.ON_START);
    }
}
