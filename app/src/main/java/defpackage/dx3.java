package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dx3 {
    final k04 a;
    v14 b;
    final sr3 c;
    private final zd4 d;

    public dx3() {
        k04 k04Var = new k04();
        this.a = k04Var;
        this.b = k04Var.b.a();
        this.c = new sr3();
        this.d = new zd4();
        k04Var.d.a("internal.registerCallback", new Callable() { // from class: yq3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return dx3.this.b();
            }
        });
        k04Var.d.a("internal.eventLogger", new Callable() { // from class: bv3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new z64(dx3.this.c);
            }
        });
    }

    public final sr3 a() {
        return this.c;
    }

    final /* synthetic */ ws3 b() {
        return new od4(this.d);
    }

    public final void c(s24 s24Var) {
        ws3 ws3Var;
        try {
            this.b = this.a.b.a();
            if (this.a.a(this.b, (b34[]) s24Var.B().toArray(new b34[0])) instanceof ns3) {
                throw new IllegalStateException("Program loading failed");
            }
            for (q24 q24Var : s24Var.z().C()) {
                List B = q24Var.B();
                String A = q24Var.A();
                Iterator it = B.iterator();
                while (it.hasNext()) {
                    rt3 a = this.a.a(this.b, (b34) it.next());
                    if (!(a instanceof jt3)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    v14 v14Var = this.b;
                    if (v14Var.h(A)) {
                        rt3 d = v14Var.d(A);
                        if (!(d instanceof ws3)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(A)));
                        }
                        ws3Var = (ws3) d;
                    } else {
                        ws3Var = null;
                    }
                    if (ws3Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(A)));
                    }
                    ws3Var.b(this.b, Collections.singletonList(a));
                }
            }
        } catch (Throwable th) {
            throw new by3(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(pr3 pr3Var) {
        try {
            this.c.d(pr3Var);
            this.a.c.g("runtime.counter", new ss3(Double.valueOf(0.0d)));
            this.d.b(this.b.a(), this.c);
            if (g()) {
                return true;
            }
            return f();
        } catch (Throwable th) {
            throw new by3(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        sr3 sr3Var = this.c;
        return !sr3Var.b().equals(sr3Var.a());
    }
}
