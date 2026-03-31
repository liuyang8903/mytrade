package defpackage;

import defpackage.xa;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ce1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract ce1 a();

        public abstract a b(d10 d10Var);

        public abstract a c(List list);

        abstract a d(Integer num);

        abstract a e(String str);

        public abstract a f(b92 b92Var);

        public abstract a g(long j);

        public abstract a h(long j);

        public a i(int i) {
            return d(Integer.valueOf(i));
        }

        public a j(String str) {
            return e(str);
        }
    }

    public static a a() {
        return new xa.b();
    }

    public abstract d10 b();

    public abstract List c();

    public abstract Integer d();

    public abstract String e();

    public abstract b92 f();

    public abstract long g();

    public abstract long h();
}
