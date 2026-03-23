package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ds2 implements wr2 {
    private final zr2 a;
    private final String b;
    private final gi0 c;
    private final rr2 d;
    private final es2 e;

    ds2(zr2 zr2Var, String str, gi0 gi0Var, rr2 rr2Var, es2 es2Var) {
        this.a = zr2Var;
        this.b = str;
        this.c = gi0Var;
        this.d = rr2Var;
        this.e = es2Var;
    }

    @Override // defpackage.wr2
    public void a(gj0 gj0Var) {
        c(gj0Var, new ls2() { // from class: cs2
            @Override // defpackage.ls2
            public final void a(Exception exc) {
                ds2.b(exc);
            }
        });
    }

    public void c(gj0 gj0Var, ls2 ls2Var) {
        this.e.a(sb2.a().e(this.a).c(gj0Var).f(this.b).d(this.d).b(this.c).a(), ls2Var);
    }

    public static /* synthetic */ void b(Exception exc) {
    }
}
