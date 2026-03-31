package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wp3 extends t8 implements xq2 {
    private final Semaphore o;
    private final Set p;

    public wp3(Context context, Set set) {
        super(context);
        this.o = new Semaphore(0);
        this.p = set;
    }

    @Override // defpackage.t8
    public final /* bridge */ /* synthetic */ Object C() {
        Iterator it = this.p.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((yx0) it.next()).d(this)) {
                i++;
            }
        }
        try {
            this.o.tryAcquire(i, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // defpackage.cd1
    protected final void p() {
        this.o.drainPermits();
        h();
    }
}
