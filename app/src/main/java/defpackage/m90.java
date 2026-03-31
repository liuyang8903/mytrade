package defpackage;

import defpackage.f90;
import defpackage.m90;
import defpackage.v80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class m90 extends h implements v80 {
    public static final a n = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends i {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m90 d(f90.b bVar) {
            if (bVar instanceof m90) {
                return (m90) bVar;
            }
            return null;
        }

        private a() {
            super(v80.b, new nv0() { // from class: l90
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    m90 d;
                    d = m90.a.d((f90.b) obj);
                    return d;
                }
            });
        }
    }

    public m90() {
        super(v80.b);
    }

    public static /* synthetic */ m90 r0(m90 m90Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return m90Var.q0(i, str);
    }

    @Override // defpackage.h, defpackage.f90
    public f90 A(f90.c cVar) {
        return v80.a.b(this, cVar);
    }

    @Override // defpackage.v80
    public final s80 B(s80 s80Var) {
        return new xf0(this, s80Var);
    }

    @Override // defpackage.h, f90.b, defpackage.f90
    public f90.b c(f90.c cVar) {
        return v80.a.a(this, cVar);
    }

    public abstract void m0(f90 f90Var, Runnable runnable);

    public void n0(f90 f90Var, Runnable runnable) {
        m0(f90Var, runnable);
    }

    public boolean o0(f90 f90Var) {
        return true;
    }

    public /* synthetic */ m90 p0(int i) {
        return q0(i, null);
    }

    @Override // defpackage.v80
    public final void q(s80 s80Var) {
        k61.c(s80Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((xf0) s80Var).t();
    }

    public m90 q0(int i, String str) {
        tb1.a(i);
        return new sb1(this, i, str);
    }

    public String toString() {
        return kc0.a(this) + '@' + kc0.b(this);
    }
}
