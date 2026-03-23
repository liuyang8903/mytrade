package net.metaquotes.channels;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import defpackage.bf0;
import defpackage.eg1;
import defpackage.n70;
import defpackage.sa0;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class DownloadEnrichWorker extends CoroutineWorker {
    public static final a g = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEnrichWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v11.e(context, "context");
        v11.e(workerParameters, "params");
    }

    @Override // androidx.work.CoroutineWorker
    public Object o(n70 n70Var) {
        String f = e().f("PARAM_URL");
        byte[] c = e().c("PARAM_MINIATURE_ID");
        int d = e().d("PARAM_MINIATURE_WIDTH", 0);
        int d2 = e().d("PARAM_MINIATURE_HEIGHT", 0);
        if (f == null || f.length() == 0 || c == null || d == 0 || d2 == 0) {
            c.a a2 = c.a.a();
            v11.d(a2, "failure(...)");
            return a2;
        }
        byte[] e = new bf0().e(f);
        if (e == null) {
            if (f() < 2) {
                c.a b = c.a.b();
                v11.b(b);
                return b;
            }
            c.a a3 = c.a.a();
            v11.b(a3);
            return a3;
        }
        if (new MiniatureBase().a(eg1.Enrichment, c, e, d, d2)) {
            c.a c2 = c.a.c();
            v11.d(c2, "success(...)");
            return c2;
        }
        if (f() < 2) {
            c.a b2 = c.a.b();
            v11.d(b2, "retry(...)");
            return b2;
        }
        c.a a4 = c.a.a();
        v11.d(a4, "failure(...)");
        return a4;
    }
}
