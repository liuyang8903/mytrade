package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class cy1 {
    private boolean a;
    private final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    private lv0 c;

    public cy1(boolean z) {
        this.a = z;
    }

    public final void a(lj ljVar) {
        k61.e(ljVar, "cancellable");
        this.b.add(ljVar);
    }

    public final lv0 b() {
        return this.c;
    }

    public abstract void d();

    public void e(kb kbVar) {
        k61.e(kbVar, "backEvent");
    }

    public void f(kb kbVar) {
        k61.e(kbVar, "backEvent");
    }

    public final boolean g() {
        return this.a;
    }

    public final void h() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((lj) it.next()).cancel();
        }
    }

    public final void i(lj ljVar) {
        k61.e(ljVar, "cancellable");
        this.b.remove(ljVar);
    }

    public final void j(boolean z) {
        this.a = z;
        lv0 lv0Var = this.c;
        if (lv0Var != null) {
            lv0Var.invoke();
        }
    }

    public final void k(lv0 lv0Var) {
        this.c = lv0Var;
    }

    public void c() {
    }
}
