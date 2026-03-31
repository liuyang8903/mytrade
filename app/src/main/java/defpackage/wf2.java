package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wf2 implements xf2 {
    private final int a;
    private final String b;
    private final String c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public final boolean a;
        public final String b;

        public a(boolean z, String str) {
            this.a = z;
            this.b = str;
        }
    }

    public wf2(int i, String str, String str2) {
        k61.e(str, "identityHash");
        k61.e(str2, "legacyIdentityHash");
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public abstract void a(vg2 vg2Var);

    public abstract void b(vg2 vg2Var);

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }

    public abstract void f(vg2 vg2Var);

    public abstract void g(vg2 vg2Var);

    public abstract void h(vg2 vg2Var);

    public abstract void i(vg2 vg2Var);

    public abstract a j(vg2 vg2Var);
}
