package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.dg0;
import defpackage.f90;
import defpackage.k61;
import defpackage.l61;
import defpackage.lb1;
import defpackage.nw2;
import defpackage.ob1;
import defpackage.s80;
import defpackage.w90;
import defpackage.y71;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j extends lb1 implements l {
    private final i m;
    private final f90 n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = j.this.new a(s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            w90 w90Var = (w90) this.o;
            if (j.this.a().b().compareTo(i.b.n) >= 0) {
                j.this.a().a(j.this);
            } else {
                y71.d(w90Var.E(), null, 1, null);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public j(i iVar, f90 f90Var) {
        k61.e(iVar, "lifecycle");
        k61.e(f90Var, "coroutineContext");
        this.m = iVar;
        this.n = f90Var;
        if (a().b() == i.b.m) {
            y71.d(E(), null, 1, null);
        }
    }

    @Override // defpackage.w90
    public f90 E() {
        return this.n;
    }

    public i a() {
        return this.m;
    }

    @Override // androidx.lifecycle.l
    public void b(ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        if (a().b().compareTo(i.b.m) <= 0) {
            a().d(this);
            y71.d(E(), null, 1, null);
        }
    }

    public final void d() {
        ci.b(this, dg0.c().s0(), null, new a(null), 2, null);
    }
}
