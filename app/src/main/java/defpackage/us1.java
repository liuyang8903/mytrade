package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class us1 {
    private final ix2 a = new ix2();
    private final mo1 b;
    private final mo1 c;
    private boolean d;
    private final lt2 e;
    private final lt2 f;

    public us1() {
        mo1 a = nt2.a(j20.j());
        this.b = a;
        mo1 a2 = nt2.a(uo2.d());
        this.c = a2;
        this.e = tr0.b(a);
        this.f = tr0.b(a2);
    }

    public abstract cp1 b(ar1 ar1Var, Bundle bundle);

    public final lt2 c() {
        return this.e;
    }

    public final lt2 d() {
        return this.f;
    }

    public final boolean e() {
        return this.d;
    }

    public void f(cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        mo1 mo1Var = this.c;
        mo1Var.setValue(uo2.h((Set) mo1Var.getValue(), cp1Var));
    }

    public void g(cp1 cp1Var) {
        int i;
        k61.e(cp1Var, "backStackEntry");
        synchronized (this.a) {
            try {
                List y0 = j20.y0((Collection) c().getValue());
                ListIterator listIterator = y0.listIterator(y0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        i = -1;
                        break;
                    } else if (k61.a(((cp1) listIterator.previous()).g(), cp1Var.g())) {
                        i = listIterator.nextIndex();
                        break;
                    }
                }
                y0.set(i, cp1Var);
                this.b.setValue(y0);
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        List list = (List) this.e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            cp1 cp1Var2 = (cp1) listIterator.previous();
            if (k61.a(cp1Var2.g(), cp1Var.g())) {
                mo1 mo1Var = this.c;
                mo1Var.setValue(uo2.i(uo2.i((Set) mo1Var.getValue(), cp1Var2), cp1Var));
                g(cp1Var);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void i(cp1 cp1Var, boolean z) {
        k61.e(cp1Var, "popUpTo");
        synchronized (this.a) {
            try {
                mo1 mo1Var = this.b;
                Iterable iterable = (Iterable) this.b.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (k61.a((cp1) obj, cp1Var)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                mo1Var.setValue(arrayList);
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(cp1 cp1Var, boolean z) {
        Object obj;
        k61.e(cp1Var, "popUpTo");
        Iterable iterable = (Iterable) this.c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((cp1) it.next()) == cp1Var) {
                    Iterable iterable2 = (Iterable) this.e.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((cp1) it2.next()) == cp1Var) {
                        }
                    }
                    return;
                }
            }
        }
        mo1 mo1Var = this.c;
        mo1Var.setValue(uo2.i((Set) mo1Var.getValue(), cp1Var));
        List list = (List) this.e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            cp1 cp1Var2 = (cp1) obj;
            if (!k61.a(cp1Var2, cp1Var) && ((List) this.e.getValue()).lastIndexOf(cp1Var2) < ((List) this.e.getValue()).lastIndexOf(cp1Var)) {
                break;
            }
        }
        cp1 cp1Var3 = (cp1) obj;
        if (cp1Var3 != null) {
            mo1 mo1Var2 = this.c;
            mo1Var2.setValue(uo2.i((Set) mo1Var2.getValue(), cp1Var3));
        }
        i(cp1Var, z);
    }

    public void k(cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        mo1 mo1Var = this.c;
        mo1Var.setValue(uo2.i((Set) mo1Var.getValue(), cp1Var));
    }

    public void l(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        synchronized (this.a) {
            this.b.setValue(j20.j0((Collection) this.b.getValue(), cp1Var));
            b83 b83Var = b83.a;
        }
    }

    public void m(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        Iterable iterable = (Iterable) this.c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((cp1) it.next()) == cp1Var) {
                    Iterable iterable2 = (Iterable) this.e.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((cp1) it2.next()) == cp1Var) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        cp1 cp1Var2 = (cp1) j20.f0((List) this.e.getValue());
        if (cp1Var2 != null) {
            mo1 mo1Var = this.c;
            mo1Var.setValue(uo2.i((Set) mo1Var.getValue(), cp1Var2));
        }
        mo1 mo1Var2 = this.c;
        mo1Var2.setValue(uo2.i((Set) mo1Var2.getValue(), cp1Var));
        l(cp1Var);
    }

    public final void n(boolean z) {
        this.d = z;
    }
}
