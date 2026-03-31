package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class h84 implements b94 {
    private static final n84 b = new f84();
    private final n84 a;

    public h84() {
        n84 n84Var;
        y64 c = y64.c();
        try {
            n84Var = (n84) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            n84Var = b;
        }
        g84 g84Var = new g84(c, n84Var);
        l74.f(g84Var, "messageInfoFactory");
        this.a = g84Var;
    }

    private static boolean b(m84 m84Var) {
        return m84Var.c() == 1;
    }

    @Override // defpackage.b94
    public final a94 a(Class cls) {
        c94.g(cls);
        m84 a = this.a.a(cls);
        return a.b() ? e74.class.isAssignableFrom(cls) ? t84.j(c94.b(), t64.b(), a.a()) : t84.j(c94.b0(), t64.a(), a.a()) : e74.class.isAssignableFrom(cls) ? b(a) ? s84.F(cls, a, v84.b(), y74.d(), c94.b(), t64.b(), l84.b()) : s84.F(cls, a, v84.b(), y74.d(), c94.b(), null, l84.b()) : b(a) ? s84.F(cls, a, v84.a(), y74.c(), c94.b0(), t64.a(), l84.a()) : s84.F(cls, a, v84.a(), y74.c(), c94.a(), null, l84.a());
    }
}
