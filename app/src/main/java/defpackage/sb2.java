package defpackage;

import defpackage.ab;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class sb2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public abstract sb2 a();

        abstract a b(gi0 gi0Var);

        abstract a c(gj0 gj0Var);

        abstract a d(rr2 rr2Var);

        public abstract a e(zr2 zr2Var);

        public abstract a f(String str);
    }

    sb2() {
    }

    public static a a() {
        return new ab.b();
    }

    public abstract gi0 b();

    abstract gj0 c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    abstract rr2 e();

    public abstract zr2 f();

    public abstract String g();
}
