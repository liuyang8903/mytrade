package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qr3 extends vr3 {
    private static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* synthetic */ qr3(or3 or3Var) {
        super(null);
    }

    @Override // defpackage.vr3
    final void a(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) qt3.k(obj, j);
        if (list instanceof nr3) {
            unmodifiableList = ((nr3) list).g();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ts3) && (list instanceof hr3)) {
                hr3 hr3Var = (hr3) list;
                if (hr3Var.c()) {
                    hr3Var.b();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        qt3.x(obj, j, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vr3
    final void b(Object obj, Object obj2, long j) {
        mr3 mr3Var;
        List list = (List) qt3.k(obj2, j);
        int size = list.size();
        List list2 = (List) qt3.k(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof nr3 ? new mr3(size) : ((list2 instanceof ts3) && (list2 instanceof hr3)) ? ((hr3) list2).j(size) : new ArrayList(size);
            qt3.x(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                qt3.x(obj, j, arrayList);
                mr3Var = arrayList;
            } else if (list2 instanceof lt3) {
                mr3 mr3Var2 = new mr3(list2.size() + size);
                mr3Var2.addAll(mr3Var2.size(), (lt3) list2);
                qt3.x(obj, j, mr3Var2);
                mr3Var = mr3Var2;
            } else if ((list2 instanceof ts3) && (list2 instanceof hr3)) {
                hr3 hr3Var = (hr3) list2;
                if (!hr3Var.c()) {
                    list2 = hr3Var.j(list2.size() + size);
                    qt3.x(obj, j, list2);
                }
            }
            list2 = mr3Var;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        qt3.x(obj, j, list);
    }
}
