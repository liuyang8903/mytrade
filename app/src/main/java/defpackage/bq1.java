package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class bq1 {
    private boolean a;
    private final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    private jr0 c;

    public bq1(boolean z) {
        this.a = z;
    }

    public final void a(vi viVar) {
        v11.e(viVar, "cancellable");
        this.b.add(viVar);
    }

    public final jr0 b() {
        return this.c;
    }

    public abstract void d();

    public void e(gb gbVar) {
        v11.e(gbVar, "backEvent");
    }

    public void f(gb gbVar) {
        v11.e(gbVar, "backEvent");
    }

    public final boolean g() {
        return this.a;
    }

    public final void h() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((vi) it.next()).cancel();
        }
    }

    public final void i(vi viVar) {
        v11.e(viVar, "cancellable");
        this.b.remove(viVar);
    }

    public final void j(boolean z) {
        this.a = z;
        jr0 jr0Var = this.c;
        if (jr0Var != null) {
            jr0Var.b();
        }
    }

    public final void k(jr0 jr0Var) {
        this.c = jr0Var;
    }

    public void c() {
    }
}
