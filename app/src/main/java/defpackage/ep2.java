package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ep2 implements dp2 {
    private static final TimeUnit b = TimeUnit.SECONDS;
    private static final BlockingQueue c = new LinkedBlockingQueue();
    private final ThreadPoolExecutor a = new ThreadPoolExecutor(12, 12, 120, b, c);

    @Override // defpackage.dp2
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
