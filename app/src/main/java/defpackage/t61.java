package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t61 implements lv0 {
    private final lv0 m;
    private final ReentrantLock n;
    private List o;

    public t61(lv0 lv0Var) {
        k61.e(lv0Var, "pagingSourceFactory");
        this.m = lv0Var;
        this.n = new ReentrantLock();
        this.o = j20.j();
    }

    public final void a() {
        ReentrantLock reentrantLock = this.n;
        try {
            reentrantLock.lock();
            List<f12> list = this.o;
            this.o = j20.j();
            reentrantLock.unlock();
            for (f12 f12Var : list) {
                if (!f12Var.a()) {
                    f12Var.e();
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.lv0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f12 invoke() {
        f12 f12Var = (f12) this.m.invoke();
        ReentrantLock reentrantLock = this.n;
        try {
            reentrantLock.lock();
            this.o = j20.j0(this.o, f12Var);
            b83 b83Var = b83.a;
            return f12Var;
        } finally {
            reentrantLock.unlock();
        }
    }
}
