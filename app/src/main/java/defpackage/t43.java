package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t43 implements m43 {
    private final p43 a;
    private final String b;
    private final tk0 c;
    private final i43 d;
    private final u43 e;

    t43(p43 p43Var, String str, tk0 tk0Var, i43 i43Var, u43 u43Var) {
        this.a = p43Var;
        this.b = str;
        this.c = tk0Var;
        this.d = i43Var;
        this.e = u43Var;
    }

    @Override // defpackage.m43
    public void a(tl0 tl0Var) {
        c(tl0Var, new b53() { // from class: s43
            @Override // defpackage.b53
            public final void a(Exception exc) {
                t43.b(exc);
            }
        });
    }

    public void c(tl0 tl0Var, b53 b53Var) {
        this.e.a(rm2.a().e(this.a).c(tl0Var).f(this.b).d(this.d).b(this.c).a(), b53Var);
    }

    public static /* synthetic */ void b(Exception exc) {
    }
}
