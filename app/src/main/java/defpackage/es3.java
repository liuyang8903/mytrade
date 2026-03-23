package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class es3 implements ys3 {
    private static final ks3 b = new cs3();
    private final ks3 a;

    public es3() {
        ks3 ks3Var;
        vq3 c = vq3.c();
        try {
            ks3Var = (ks3) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            ks3Var = b;
        }
        ds3 ds3Var = new ds3(c, ks3Var);
        ir3.f(ds3Var, "messageInfoFactory");
        this.a = ds3Var;
    }

    private static boolean b(js3 js3Var) {
        return js3Var.c() == 1;
    }

    @Override // defpackage.ys3
    public final xs3 a(Class cls) {
        zs3.g(cls);
        js3 a = this.a.a(cls);
        return a.b() ? br3.class.isAssignableFrom(cls) ? qs3.j(zs3.b(), qq3.b(), a.a()) : qs3.j(zs3.b0(), qq3.a(), a.a()) : br3.class.isAssignableFrom(cls) ? b(a) ? ps3.F(cls, a, ss3.b(), vr3.d(), zs3.b(), qq3.b(), is3.b()) : ps3.F(cls, a, ss3.b(), vr3.d(), zs3.b(), null, is3.b()) : b(a) ? ps3.F(cls, a, ss3.a(), vr3.c(), zs3.b0(), qq3.a(), is3.a()) : ps3.F(cls, a, ss3.a(), vr3.c(), zs3.a(), null, is3.a());
    }
}
