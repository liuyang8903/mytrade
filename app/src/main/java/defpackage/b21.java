package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b21 {
    private final lr0 a;
    private final jr0 b;
    private final ReentrantLock c;
    private final List d;
    private boolean e;

    public b21(lr0 lr0Var, jr0 jr0Var) {
        v11.e(lr0Var, "callbackInvoker");
        this.a = lr0Var;
        this.b = jr0Var;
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
            List o0 = j10.o0(this.d);
            this.d.clear();
            reentrantLock.unlock();
            lr0 lr0Var = this.a;
            Iterator it = o0.iterator();
            while (it.hasNext()) {
                lr0Var.g(it.next());
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(Object obj) {
        jr0 jr0Var = this.b;
        boolean z = true;
        if (jr0Var != null && ((Boolean) jr0Var.b()).booleanValue()) {
            b();
        }
        if (this.e) {
            this.a.g(obj);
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
                this.a.g(obj);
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

    public /* synthetic */ b21(lr0 lr0Var, jr0 jr0Var, int i, sa0 sa0Var) {
        this(lr0Var, (i & 2) != 0 ? null : jr0Var);
    }
}
