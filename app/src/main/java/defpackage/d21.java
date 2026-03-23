package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d21 implements jr0 {
    private final jr0 m;
    private final ReentrantLock n;
    private List o;

    public d21(jr0 jr0Var) {
        v11.e(jr0Var, "pagingSourceFactory");
        this.m = jr0Var;
        this.n = new ReentrantLock();
        this.o = j10.h();
    }

    public final void a() {
        ReentrantLock reentrantLock = this.n;
        try {
            reentrantLock.lock();
            List<ft1> list = this.o;
            this.o = j10.h();
            reentrantLock.unlock();
            for (ft1 ft1Var : list) {
                if (!ft1Var.a()) {
                    ft1Var.e();
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.jr0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ft1 b() {
        ft1 ft1Var = (ft1) this.m.b();
        ReentrantLock reentrantLock = this.n;
        try {
            reentrantLock.lock();
            this.o = j10.d0(this.o, ft1Var);
            qu2 qu2Var = qu2.a;
            return ft1Var;
        } finally {
            reentrantLock.unlock();
        }
    }
}
