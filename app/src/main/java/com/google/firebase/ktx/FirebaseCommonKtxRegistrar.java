package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.bu2;
import defpackage.c80;
import defpackage.gf;
import defpackage.j10;
import defpackage.jk0;
import defpackage.lb;
import defpackage.mc0;
import defpackage.n30;
import defpackage.s61;
import defpackage.sz1;
import defpackage.t30;
import defpackage.v11;
import defpackage.z30;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements z30 {
        public static final a a = new a();

        @Override // defpackage.z30
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final c80 a(t30 t30Var) {
            Object g = t30Var.g(sz1.a(lb.class, Executor.class));
            v11.d(g, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return jk0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements z30 {
        public static final b a = new b();

        @Override // defpackage.z30
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final c80 a(t30 t30Var) {
            Object g = t30Var.g(sz1.a(s61.class, Executor.class));
            v11.d(g, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return jk0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements z30 {
        public static final c a = new c();

        @Override // defpackage.z30
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final c80 a(t30 t30Var) {
            Object g = t30Var.g(sz1.a(gf.class, Executor.class));
            v11.d(g, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return jk0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements z30 {
        public static final d a = new d();

        @Override // defpackage.z30
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final c80 a(t30 t30Var) {
            Object g = t30Var.g(sz1.a(bu2.class, Executor.class));
            v11.d(g, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return jk0.b((Executor) g);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<n30> getComponents() {
        n30 d2 = n30.c(sz1.a(lb.class, c80.class)).b(mc0.j(sz1.a(lb.class, Executor.class))).f(a.a).d();
        v11.d(d2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        n30 d3 = n30.c(sz1.a(s61.class, c80.class)).b(mc0.j(sz1.a(s61.class, Executor.class))).f(b.a).d();
        v11.d(d3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        n30 d4 = n30.c(sz1.a(gf.class, c80.class)).b(mc0.j(sz1.a(gf.class, Executor.class))).f(c.a).d();
        v11.d(d4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        n30 d5 = n30.c(sz1.a(bu2.class, c80.class)).b(mc0.j(sz1.a(bu2.class, Executor.class))).f(d.a).d();
        v11.d(d5, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return j10.k(d2, d3, d4, d5);
    }
}
