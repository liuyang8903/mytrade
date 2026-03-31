package defpackage;

import defpackage.bb;
import defpackage.e22;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class f22 {
    public static f22 a = a().a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract f22 a();

        public abstract a b(String str);

        public abstract a c(long j);

        public abstract a d(String str);

        public abstract a e(String str);

        public abstract a f(String str);

        public abstract a g(e22.a aVar);

        public abstract a h(long j);
    }

    public static a a() {
        return new bb.b().h(0L).g(e22.a.ATTEMPT_MIGRATION).c(0L);
    }

    public abstract String b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract e22.a g();

    public abstract long h();

    public boolean i() {
        return g() == e22.a.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == e22.a.NOT_GENERATED || g() == e22.a.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == e22.a.REGISTERED;
    }

    public boolean l() {
        return g() == e22.a.UNREGISTERED;
    }

    public boolean m() {
        return g() == e22.a.ATTEMPT_MIGRATION;
    }

    public abstract a n();

    public f22 o(String str, long j, long j2) {
        return n().b(str).c(j).h(j2).a();
    }

    public f22 p() {
        return n().b(null).a();
    }

    public f22 q(String str) {
        return n().e(str).g(e22.a.REGISTER_ERROR).a();
    }

    public f22 r() {
        return n().g(e22.a.NOT_GENERATED).a();
    }

    public f22 s(String str, String str2, long j, String str3, long j2) {
        return n().d(str).g(e22.a.REGISTERED).b(str3).f(str2).c(j2).h(j).a();
    }

    public f22 t(String str) {
        return n().d(str).g(e22.a.UNREGISTERED).a();
    }
}
