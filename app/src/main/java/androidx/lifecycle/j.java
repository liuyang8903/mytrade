package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.ae0;
import defpackage.e31;
import defpackage.g52;
import defpackage.l80;
import defpackage.m61;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.p61;
import defpackage.qu2;
import defpackage.v11;
import defpackage.w11;
import defpackage.z70;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class j extends m61 implements l {
    private final i m;
    private final z70 n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;

        a(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = j.this.new a(n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            l80 l80Var = (l80) this.r;
            if (j.this.a().b().compareTo(i.b.n) >= 0) {
                j.this.a().a(j.this);
            } else {
                e31.d(l80Var.L(), null, 1, null);
            }
            return qu2.a;
        }
    }

    public j(i iVar, z70 z70Var) {
        v11.e(iVar, "lifecycle");
        v11.e(z70Var, "coroutineContext");
        this.m = iVar;
        this.n = z70Var;
        if (a().b() == i.b.m) {
            e31.d(L(), null, 1, null);
        }
    }

    @Override // defpackage.l80
    public z70 L() {
        return this.n;
    }

    public i a() {
        return this.m;
    }

    @Override // androidx.lifecycle.l
    public void b(p61 p61Var, i.a aVar) {
        v11.e(p61Var, "source");
        v11.e(aVar, "event");
        if (a().b().compareTo(i.b.m) <= 0) {
            a().d(this);
            e31.d(L(), null, 1, null);
        }
    }

    public final void f() {
        oh.b(this, ae0.c().j0(), null, new a(null), 2, null);
    }
}
