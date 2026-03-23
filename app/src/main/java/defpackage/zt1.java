package defpackage;

import defpackage.wa;
import defpackage.yt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zt1 {
    public static zt1 a = a().a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public abstract zt1 a();

        public abstract a b(String str);

        public abstract a c(long j);

        public abstract a d(String str);

        public abstract a e(String str);

        public abstract a f(String str);

        public abstract a g(yt1.a aVar);

        public abstract a h(long j);
    }

    public static a a() {
        return new wa.b().h(0L).g(yt1.a.ATTEMPT_MIGRATION).c(0L);
    }

    public abstract String b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract yt1.a g();

    public abstract long h();

    public boolean i() {
        return g() == yt1.a.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == yt1.a.NOT_GENERATED || g() == yt1.a.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == yt1.a.REGISTERED;
    }

    public boolean l() {
        return g() == yt1.a.UNREGISTERED;
    }

    public boolean m() {
        return g() == yt1.a.ATTEMPT_MIGRATION;
    }

    public abstract a n();

    public zt1 o(String str, long j, long j2) {
        return n().b(str).c(j).h(j2).a();
    }

    public zt1 p() {
        return n().b(null).a();
    }

    public zt1 q(String str) {
        return n().e(str).g(yt1.a.REGISTER_ERROR).a();
    }

    public zt1 r() {
        return n().g(yt1.a.NOT_GENERATED).a();
    }

    public zt1 s(String str, String str2, long j, String str3, long j2) {
        return n().d(str).g(yt1.a.REGISTERED).b(str3).f(str2).c(j2).h(j).a();
    }

    public zt1 t(String str) {
        return n().d(str).g(yt1.a.UNREGISTERED).a();
    }
}
