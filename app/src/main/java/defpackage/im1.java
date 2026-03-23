package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class im1 {
    private final gl2 a = new gl2();
    private final ji1 b;
    private final ji1 c;
    private boolean d;
    private final oh2 e;
    private final oh2 f;

    public im1() {
        ji1 a = qh2.a(j10.h());
        this.b = a;
        ji1 a2 = qh2.a(sd2.d());
        this.c = a2;
        this.e = bo0.b(a);
        this.f = bo0.b(a2);
    }

    public abstract ui1 b(sk1 sk1Var, Bundle bundle);

    public final oh2 c() {
        return this.e;
    }

    public final oh2 d() {
        return this.f;
    }

    public final boolean e() {
        return this.d;
    }

    public void f(ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        ji1 ji1Var = this.c;
        ji1Var.setValue(sd2.h((Set) ji1Var.getValue(), ui1Var));
    }

    public void g(ui1 ui1Var) {
        int i;
        v11.e(ui1Var, "backStackEntry");
        synchronized (this.a) {
            try {
                List r0 = j10.r0((Collection) c().getValue());
                ListIterator listIterator = r0.listIterator(r0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        i = -1;
                        break;
                    } else if (v11.a(((ui1) listIterator.previous()).g(), ui1Var.g())) {
                        i = listIterator.nextIndex();
                        break;
                    }
                }
                r0.set(i, ui1Var);
                this.b.setValue(r0);
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        List list = (List) this.e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            ui1 ui1Var2 = (ui1) listIterator.previous();
            if (v11.a(ui1Var2.g(), ui1Var.g())) {
                ji1 ji1Var = this.c;
                ji1Var.setValue(sd2.i(sd2.i((Set) ji1Var.getValue(), ui1Var2), ui1Var));
                g(ui1Var);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void i(ui1 ui1Var, boolean z) {
        v11.e(ui1Var, "popUpTo");
        synchronized (this.a) {
            try {
                ji1 ji1Var = this.b;
                Iterable iterable = (Iterable) this.b.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (v11.a((ui1) obj, ui1Var)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                ji1Var.setValue(arrayList);
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(ui1 ui1Var, boolean z) {
        Object obj;
        v11.e(ui1Var, "popUpTo");
        Iterable iterable = (Iterable) this.c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ui1) it.next()) == ui1Var) {
                    Iterable iterable2 = (Iterable) this.e.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((ui1) it2.next()) == ui1Var) {
                        }
                    }
                    return;
                }
            }
        }
        ji1 ji1Var = this.c;
        ji1Var.setValue(sd2.i((Set) ji1Var.getValue(), ui1Var));
        List list = (List) this.e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            ui1 ui1Var2 = (ui1) obj;
            if (!v11.a(ui1Var2, ui1Var) && ((List) this.e.getValue()).lastIndexOf(ui1Var2) < ((List) this.e.getValue()).lastIndexOf(ui1Var)) {
                break;
            }
        }
        ui1 ui1Var3 = (ui1) obj;
        if (ui1Var3 != null) {
            ji1 ji1Var2 = this.c;
            ji1Var2.setValue(sd2.i((Set) ji1Var2.getValue(), ui1Var3));
        }
        i(ui1Var, z);
    }

    public void k(ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        ji1 ji1Var = this.c;
        ji1Var.setValue(sd2.i((Set) ji1Var.getValue(), ui1Var));
    }

    public void l(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        synchronized (this.a) {
            this.b.setValue(j10.d0((Collection) this.b.getValue(), ui1Var));
            qu2 qu2Var = qu2.a;
        }
    }

    public void m(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        Iterable iterable = (Iterable) this.c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ui1) it.next()) == ui1Var) {
                    Iterable iterable2 = (Iterable) this.e.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((ui1) it2.next()) == ui1Var) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        ui1 ui1Var2 = (ui1) j10.Z((List) this.e.getValue());
        if (ui1Var2 != null) {
            ji1 ji1Var = this.c;
            ji1Var.setValue(sd2.i((Set) ji1Var.getValue(), ui1Var2));
        }
        ji1 ji1Var2 = this.c;
        ji1Var2.setValue(sd2.i((Set) ji1Var2.getValue(), ui1Var));
        l(ui1Var);
    }

    public final void n(boolean z) {
        this.d = z;
    }
}
