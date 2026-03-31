package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m10 {
    private final lv0 a;
    private final AtomicInteger b;
    private final AtomicBoolean c;

    public m10(lv0 lv0Var) {
        k61.e(lv0Var, "closeAction");
        this.a = lv0Var;
        this.b = new AtomicInteger(0);
        this.c = new AtomicBoolean(false);
    }

    private final boolean b() {
        return this.c.get();
    }

    public final boolean a() {
        synchronized (this) {
            if (b()) {
                return false;
            }
            this.b.incrementAndGet();
            return true;
        }
    }

    public final void c() {
        synchronized (this) {
            this.b.decrementAndGet();
            if (this.b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            b83 b83Var = b83.a;
        }
    }
}
