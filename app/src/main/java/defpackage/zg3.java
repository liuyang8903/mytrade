package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zg3 {
    final gk3 a;
    rl3 b;
    final ob3 c;
    private final wx3 d;

    public zg3() {
        gk3 gk3Var = new gk3();
        this.a = gk3Var;
        this.b = gk3Var.b.a();
        this.c = new ob3();
        this.d = new wx3();
        gk3Var.d.a("internal.registerCallback", new Callable() { // from class: ua3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zg3.this.b();
            }
        });
        gk3Var.d.a("internal.eventLogger", new Callable() { // from class: xe3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new wq3(zg3.this.c);
            }
        });
    }

    public final ob3 a() {
        return this.c;
    }

    final /* synthetic */ sc3 b() {
        return new lx3(this.d);
    }

    public final void c(om3 om3Var) {
        sc3 sc3Var;
        try {
            this.b = this.a.b.a();
            if (this.a.a(this.b, (xm3[]) om3Var.B().toArray(new xm3[0])) instanceof jc3) {
                throw new IllegalStateException("Program loading failed");
            }
            for (mm3 mm3Var : om3Var.z().C()) {
                List B = mm3Var.B();
                String A = mm3Var.A();
                Iterator it = B.iterator();
                while (it.hasNext()) {
                    nd3 a = this.a.a(this.b, (xm3) it.next());
                    if (!(a instanceof fd3)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    rl3 rl3Var = this.b;
                    if (rl3Var.h(A)) {
                        nd3 d = rl3Var.d(A);
                        if (!(d instanceof sc3)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(A)));
                        }
                        sc3Var = (sc3) d;
                    } else {
                        sc3Var = null;
                    }
                    if (sc3Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(A)));
                    }
                    sc3Var.a(this.b, Collections.singletonList(a));
                }
            }
        } catch (Throwable th) {
            throw new xh3(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(lb3 lb3Var) {
        try {
            this.c.d(lb3Var);
            this.a.c.g("runtime.counter", new oc3(Double.valueOf(0.0d)));
            this.d.b(this.b.a(), this.c);
            if (g()) {
                return true;
            }
            return f();
        } catch (Throwable th) {
            throw new xh3(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        ob3 ob3Var = this.c;
        return !ob3Var.b().equals(ob3Var.a());
    }
}
