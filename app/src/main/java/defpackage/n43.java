package defpackage;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n43 {
    private final String a;
    private final WorkerParameters b;
    private final Throwable c;

    public n43(String str, WorkerParameters workerParameters, Throwable th) {
        v11.e(str, "workerClassName");
        v11.e(workerParameters, "workerParameters");
        v11.e(th, "throwable");
        this.a = str;
        this.b = workerParameters;
        this.c = th;
    }
}
