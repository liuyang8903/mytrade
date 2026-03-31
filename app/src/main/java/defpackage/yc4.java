package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class yc4 {
    private final Object a = new Object();
    private Queue b;
    private boolean c;

    yc4() {
    }

    public final void a(uc4 uc4Var) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(uc4Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(gz2 gz2Var) {
        uc4 uc4Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            uc4Var = (uc4) this.b.poll();
                            if (uc4Var == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    uc4Var.b(gz2Var);
                }
            }
        }
    }
}
