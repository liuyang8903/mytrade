package com.google.firebase;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.c92;
import defpackage.ie0;
import defpackage.j20;
import defpackage.j73;
import defpackage.k61;
import defpackage.l40;
import defpackage.m90;
import defpackage.pb;
import defpackage.pf;
import defpackage.r40;
import defpackage.rb1;
import defpackage.x40;
import defpackage.ym0;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements x40 {
        public static final a a = new a();

        @Override // defpackage.x40
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final m90 a(r40 r40Var) {
            Object g = r40Var.g(c92.a(pb.class, Executor.class));
            k61.d(g, "get(...)");
            return ym0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements x40 {
        public static final b a = new b();

        @Override // defpackage.x40
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final m90 a(r40 r40Var) {
            Object g = r40Var.g(c92.a(rb1.class, Executor.class));
            k61.d(g, "get(...)");
            return ym0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements x40 {
        public static final c a = new c();

        @Override // defpackage.x40
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final m90 a(r40 r40Var) {
            Object g = r40Var.g(c92.a(pf.class, Executor.class));
            k61.d(g, "get(...)");
            return ym0.b((Executor) g);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements x40 {
        public static final d a = new d();

        @Override // defpackage.x40
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final m90 a(r40 r40Var) {
            Object g = r40Var.g(c92.a(j73.class, Executor.class));
            k61.d(g, "get(...)");
            return ym0.b((Executor) g);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<l40> getComponents() {
        l40 d2 = l40.c(c92.a(pb.class, m90.class)).b(ie0.j(c92.a(pb.class, Executor.class))).f(a.a).d();
        k61.d(d2, "build(...)");
        l40 d3 = l40.c(c92.a(rb1.class, m90.class)).b(ie0.j(c92.a(rb1.class, Executor.class))).f(b.a).d();
        k61.d(d3, "build(...)");
        l40 d4 = l40.c(c92.a(pf.class, m90.class)).b(ie0.j(c92.a(pf.class, Executor.class))).f(c.a).d();
        k61.d(d4, "build(...)");
        l40 d5 = l40.c(c92.a(j73.class, m90.class)).b(ie0.j(c92.a(j73.class, Executor.class))).f(d.a).d();
        k61.d(d5, "build(...)");
        return j20.m(d2, d3, d4, d5);
    }
}
