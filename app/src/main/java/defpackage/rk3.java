package defpackage;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rk3 {
    private final String a;
    private final WorkerParameters b;
    private final Throwable c;

    public rk3(String str, WorkerParameters workerParameters, Throwable th) {
        k61.e(str, "workerClassName");
        k61.e(workerParameters, "workerParameters");
        k61.e(th, "throwable");
        this.a = str;
        this.b = workerParameters;
        this.c = th;
    }
}
