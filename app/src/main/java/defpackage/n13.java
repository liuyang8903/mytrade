package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n13 implements m13 {
    private static final TimeUnit b = TimeUnit.SECONDS;
    private static final BlockingQueue c = new LinkedBlockingQueue();
    private final ThreadPoolExecutor a = new ThreadPoolExecutor(12, 12, 120, b, c);

    @Override // defpackage.m13
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
