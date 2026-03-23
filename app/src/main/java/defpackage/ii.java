package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import defpackage.bp0;
import defpackage.zo0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ii {
    private final bp0.c a;
    private final Handler b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        final /* synthetic */ bp0.c m;
        final /* synthetic */ Typeface n;

        a(bp0.c cVar, Typeface typeface) {
            this.m = cVar;
            this.n = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.b(this.n);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        final /* synthetic */ bp0.c m;
        final /* synthetic */ int n;

        b(bp0.c cVar, int i) {
            this.m = cVar;
            this.n = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.a(this.n);
        }
    }

    ii(bp0.c cVar, Handler handler) {
        this.a = cVar;
        this.b = handler;
    }

    private void a(int i) {
        this.b.post(new b(this.a, i));
    }

    private void c(Typeface typeface) {
        this.b.post(new a(this.a, typeface));
    }

    void b(zo0.e eVar) {
        if (eVar.a()) {
            c(eVar.a);
        } else {
            a(eVar.b);
        }
    }
}
