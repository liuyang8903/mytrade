package com.google.android.gms.measurement.internal;

import android.os.Process;
import defpackage.x42;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k4 extends Thread {
    private final Object m;
    private final BlockingQueue n;
    private boolean o = false;
    final /* synthetic */ l4 p;

    public k4(l4 l4Var, String str, BlockingQueue blockingQueue) {
        this.p = l4Var;
        x42.l(str);
        x42.l(blockingQueue);
        this.m = new Object();
        this.n = blockingQueue;
        setName(str);
    }

    private final void b() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        k4 k4Var;
        k4 k4Var2;
        obj = this.p.i;
        synchronized (obj) {
            try {
                if (!this.o) {
                    semaphore = this.p.j;
                    semaphore.release();
                    obj2 = this.p.i;
                    obj2.notifyAll();
                    l4 l4Var = this.p;
                    k4Var = l4Var.c;
                    if (this == k4Var) {
                        l4Var.c = null;
                    } else {
                        k4Var2 = l4Var.d;
                        if (this == k4Var2) {
                            l4Var.d = null;
                        } else {
                            l4Var.a.b().r().a("Current scheduler thread is neither worker nor network");
                        }
                    }
                    this.o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.p.a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.m) {
            this.m.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Semaphore semaphore;
        Object obj;
        boolean z = false;
        while (!z) {
            try {
                semaphore = this.p.j;
                semaphore.acquire();
                z = true;
            } catch (InterruptedException e) {
                c(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                j4 j4Var = (j4) this.n.poll();
                if (j4Var != null) {
                    Process.setThreadPriority(true != j4Var.n ? 10 : threadPriority);
                    j4Var.run();
                } else {
                    synchronized (this.m) {
                        if (this.n.peek() == null) {
                            l4.B(this.p);
                            try {
                                this.m.wait(30000L);
                            } catch (InterruptedException e2) {
                                c(e2);
                            }
                        }
                    }
                    obj = this.p.i;
                    synchronized (obj) {
                        if (this.n.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
