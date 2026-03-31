package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r61 {
    private final nv0 a;
    private final lv0 b;
    private final ReentrantLock c;
    private final List d;
    private boolean e;

    public r61(nv0 nv0Var, lv0 lv0Var) {
        k61.e(nv0Var, "callbackInvoker");
        this.a = nv0Var;
        this.b = lv0Var;
        this.c = new ReentrantLock();
        this.d = new ArrayList();
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        if (this.e) {
            return false;
        }
        ReentrantLock reentrantLock = this.c;
        try {
            reentrantLock.lock();
            if (this.e) {
                return false;
            }
            this.e = true;
            List v0 = j20.v0(this.d);
            this.d.clear();
            reentrantLock.unlock();
            nv0 nv0Var = this.a;
            Iterator it = v0.iterator();
            while (it.hasNext()) {
                nv0Var.invoke(it.next());
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(Object obj) {
        lv0 lv0Var = this.b;
        boolean z = true;
        if (lv0Var != null && ((Boolean) lv0Var.invoke()).booleanValue()) {
            b();
        }
        if (this.e) {
            this.a.invoke(obj);
            return;
        }
        ReentrantLock reentrantLock = this.c;
        try {
            reentrantLock.lock();
            if (!this.e) {
                this.d.add(obj);
                z = false;
            }
            if (z) {
                this.a.invoke(obj);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(Object obj) {
        ReentrantLock reentrantLock = this.c;
        try {
            reentrantLock.lock();
            this.d.remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ r61(nv0 nv0Var, lv0 lv0Var, int i, qc0 qc0Var) {
        this(nv0Var, (i & 2) != 0 ? null : lv0Var);
    }
}
