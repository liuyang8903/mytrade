package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.i;
import defpackage.p61;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c0 {
    private final n a;
    private final Handler b;
    private a c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Runnable {
        private final n m;
        private final i.a n;
        private boolean o;

        public a(n nVar, i.a aVar) {
            v11.e(nVar, "registry");
            v11.e(aVar, "event");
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

    public c0(p61 p61Var) {
        v11.e(p61Var, "provider");
        this.a = new n(p61Var);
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
        v11.b(aVar3);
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
