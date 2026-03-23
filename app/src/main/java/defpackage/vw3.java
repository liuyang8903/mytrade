package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class vw3 {
    private final Object a = new Object();
    private Queue b;
    private boolean c;

    vw3() {
    }

    public final void a(rw3 rw3Var) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(rw3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(bn2 bn2Var) {
        rw3 rw3Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            rw3Var = (rw3) this.b.poll();
                            if (rw3Var == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    rw3Var.b(bn2Var);
                }
            }
        }
    }
}
