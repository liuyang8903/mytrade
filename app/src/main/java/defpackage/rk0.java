package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface rk0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static k50 a(rk0 rk0Var, gn2 gn2Var, int i) {
            k61.e(gn2Var, "descriptor");
            return rk0Var.m(gn2Var);
        }

        public static void b(rk0 rk0Var, tn2 tn2Var, Object obj) {
            k61.e(tn2Var, "serializer");
            tn2Var.c(rk0Var, obj);
        }
    }

    void a(double d);

    void b(short s);

    void e(byte b);

    void f(boolean z);

    void h(float f);

    xn2 k();

    void l(char c);

    k50 m(gn2 gn2Var);

    void n(gn2 gn2Var, int i);

    void q(int i);

    void s(long j);

    void v(String str);

    k50 x(gn2 gn2Var, int i);
}
