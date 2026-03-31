package defpackage;

import defpackage.we2;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ot2 extends a0 {
    private final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.a0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(mt2 mt2Var) {
        sw2 sw2Var;
        if (q50.a(this.a) != null) {
            return false;
        }
        AtomicReference atomicReference = this.a;
        sw2Var = nt2.a;
        q50.b(atomicReference, sw2Var);
        return true;
    }

    public final Object e(s80 s80Var) {
        sw2 sw2Var;
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        AtomicReference atomicReference = this.a;
        sw2Var = nt2.a;
        if (!y8.a(atomicReference, sw2Var, ojVar)) {
            we2.a aVar = we2.n;
            ojVar.resumeWith(we2.b(b83.a));
        }
        Object x = ojVar.x();
        if (x == l61.e()) {
            jc0.c(s80Var);
        }
        return x == l61.e() ? x : b83.a;
    }

    @Override // defpackage.a0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public s80[] b(mt2 mt2Var) {
        q50.b(this.a, null);
        return z.a;
    }

    public final void g() {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        AtomicReference atomicReference = this.a;
        while (true) {
            Object a = q50.a(atomicReference);
            if (a == null) {
                return;
            }
            sw2Var = nt2.b;
            if (a == sw2Var) {
                return;
            }
            sw2Var2 = nt2.a;
            if (a == sw2Var2) {
                AtomicReference atomicReference2 = this.a;
                sw2Var3 = nt2.b;
                if (y8.a(atomicReference2, a, sw2Var3)) {
                    return;
                }
            } else {
                AtomicReference atomicReference3 = this.a;
                sw2Var4 = nt2.a;
                if (y8.a(atomicReference3, a, sw2Var4)) {
                    we2.a aVar = we2.n;
                    ((oj) a).resumeWith(we2.b(b83.a));
                    return;
                }
            }
        }
    }

    public final boolean h() {
        sw2 sw2Var;
        sw2 sw2Var2;
        AtomicReference atomicReference = this.a;
        sw2Var = nt2.a;
        Object andSet = atomicReference.getAndSet(sw2Var);
        k61.b(andSet);
        sw2Var2 = nt2.b;
        return andSet == sw2Var2;
    }
}
