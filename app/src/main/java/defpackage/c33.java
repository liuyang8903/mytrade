package defpackage;

import defpackage.el2;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c33 {
    private final Executor a;
    private final rj0 b;
    private final x33 c;
    private final el2 d;

    c33(Executor executor, rj0 rj0Var, x33 x33Var, el2 el2Var) {
        this.a = executor;
        this.b = rj0Var;
        this.c = x33Var;
        this.d = el2Var;
    }

    public static /* synthetic */ Object a(c33 c33Var) {
        Iterator it = c33Var.b.y().iterator();
        while (it.hasNext()) {
            c33Var.c.a((zr2) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: a33
            @Override // java.lang.Runnable
            public final void run() {
                r0.d.c(new el2.a() { // from class: b33
                    @Override // el2.a
                    public final Object a() {
                        return c33.a(c33.this);
                    }
                });
            }
        });
    }
}
