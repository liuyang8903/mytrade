package net.metaquotes.channels;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import defpackage.dm1;
import defpackage.hh0;
import defpackage.k61;
import defpackage.qc0;
import defpackage.s80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class DownloadEnrichWorker extends CoroutineWorker {
    public static final a g = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEnrichWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "context");
        k61.e(workerParameters, "params");
    }

    @Override // androidx.work.CoroutineWorker
    public Object o(s80 s80Var) {
        String f = e().f("PARAM_URL");
        byte[] c = e().c("PARAM_MINIATURE_ID");
        int d = e().d("PARAM_MINIATURE_WIDTH", 0);
        int d2 = e().d("PARAM_MINIATURE_HEIGHT", 0);
        if (f == null || f.length() == 0 || c == null || d == 0 || d2 == 0) {
            c.a a2 = c.a.a();
            k61.d(a2, "failure(...)");
            return a2;
        }
        byte[] e = new hh0().e(f);
        if (e == null) {
            if (f() < 2) {
                c.a b = c.a.b();
                k61.b(b);
                return b;
            }
            c.a a3 = c.a.a();
            k61.b(a3);
            return a3;
        }
        if (new MiniatureBase().a(dm1.Enrichment, c, e, d, d2)) {
            c.a c2 = c.a.c();
            k61.d(c2, "success(...)");
            return c2;
        }
        if (f() < 2) {
            c.a b2 = c.a.b();
            k61.d(b2, "retry(...)");
            return b2;
        }
        c.a a4 = c.a.a();
        k61.d(a4, "failure(...)");
        return a4;
    }
}
