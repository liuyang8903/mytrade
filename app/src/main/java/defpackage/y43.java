package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class y43 implements u43 {
    private static volatile z43 e;
    private final i10 a;
    private final i10 b;
    private final rj2 c;
    private final d93 d;

    y43(i10 i10Var, i10 i10Var2, rj2 rj2Var, d93 d93Var, yh3 yh3Var) {
        this.a = i10Var;
        this.b = i10Var2;
        this.c = rj2Var;
        this.d = d93Var;
        yh3Var.c();
    }

    private xl0 b(rm2 rm2Var) {
        return xl0.a().i(this.a.a()).k(this.b.a()).j(rm2Var.g()).h(new qk0(rm2Var.b(), rm2Var.d())).g(rm2Var.c().a()).d();
    }

    public static y43 c() {
        z43 z43Var = e;
        if (z43Var != null) {
            return z43Var.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(we0 we0Var) {
        return we0Var instanceof pk0 ? Collections.unmodifiableSet(((pk0) we0Var).a()) : Collections.singleton(tk0.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (y43.class) {
                try {
                    if (e == null) {
                        e = jb0.e().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.u43
    public void a(rm2 rm2Var, b53 b53Var) {
        this.c.a(rm2Var.f().f(rm2Var.c().c()), b(rm2Var), b53Var);
    }

    public d93 e() {
        return this.d;
    }

    public q43 g(we0 we0Var) {
        return new r43(d(we0Var), p43.a().b(we0Var.getName()).c(we0Var.getExtras()).a(), this);
    }
}
