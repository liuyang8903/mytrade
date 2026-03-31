package defpackage;

import defpackage.fb;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class rm2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract rm2 a();

        abstract a b(tk0 tk0Var);

        abstract a c(tl0 tl0Var);

        abstract a d(i43 i43Var);

        public abstract a e(p43 p43Var);

        public abstract a f(String str);
    }

    rm2() {
    }

    public static a a() {
        return new fb.b();
    }

    public abstract tk0 b();

    abstract tl0 c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    abstract i43 e();

    public abstract p43 f();

    public abstract String g();
}
