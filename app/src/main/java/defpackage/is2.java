package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class is2 implements es2 {
    private static volatile js2 e;
    private final p00 a;
    private final p00 b;
    private final a92 c;
    private final nv2 d;

    is2(p00 p00Var, p00 p00Var2, a92 a92Var, nv2 nv2Var, c33 c33Var) {
        this.a = p00Var;
        this.b = p00Var2;
        this.c = a92Var;
        this.d = nv2Var;
        c33Var.c();
    }

    private kj0 b(sb2 sb2Var) {
        return kj0.a().i(this.a.a()).k(this.b.a()).j(sb2Var.g()).h(new di0(sb2Var.b(), sb2Var.d())).g(sb2Var.c().a()).d();
    }

    public static is2 c() {
        js2 js2Var = e;
        if (js2Var != null) {
            return js2Var.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(wc0 wc0Var) {
        return wc0Var instanceof ci0 ? Collections.unmodifiableSet(((ci0) wc0Var).a()) : Collections.singleton(gi0.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (is2.class) {
                try {
                    if (e == null) {
                        e = u90.c().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.es2
    public void a(sb2 sb2Var, ls2 ls2Var) {
        this.c.a(sb2Var.f().f(sb2Var.c().c()), b(sb2Var), ls2Var);
    }

    public nv2 e() {
        return this.d;
    }

    public as2 g(wc0 wc0Var) {
        return new bs2(d(wc0Var), zr2.a().b(wc0Var.getName()).c(wc0Var.getExtras()).a(), this);
    }
}
