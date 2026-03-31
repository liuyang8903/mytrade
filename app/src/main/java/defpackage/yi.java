package defpackage;

import android.graphics.Typeface;
import defpackage.ts0;
import defpackage.ys0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class yi {
    private final ys0.c a;
    private final Executor b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ ys0.c m;
        final /* synthetic */ Typeface n;

        a(ys0.c cVar, Typeface typeface) {
            this.m = cVar;
            this.n = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.b(this.n);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        final /* synthetic */ ys0.c m;
        final /* synthetic */ int n;

        b(ys0.c cVar, int i) {
            this.m = cVar;
            this.n = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.a(this.n);
        }
    }

    yi(ys0.c cVar, Executor executor) {
        this.a = cVar;
        this.b = executor;
    }

    private void a(int i) {
        this.b.execute(new b(this.a, i));
    }

    private void c(Typeface typeface) {
        this.b.execute(new a(this.a, typeface));
    }

    void b(ts0.e eVar) {
        if (eVar.a()) {
            c(eVar.a);
        } else {
            a(eVar.b);
        }
    }
}
