package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t74 extends y74 {
    private static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* synthetic */ t74(r74 r74Var) {
        super(null);
    }

    @Override // defpackage.y74
    final void a(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) t94.k(obj, j);
        if (list instanceof q74) {
            unmodifiableList = ((q74) list).g();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof w84) && (list instanceof k74)) {
                k74 k74Var = (k74) list;
                if (k74Var.c()) {
                    k74Var.b();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        t94.x(obj, j, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y74
    final void b(Object obj, Object obj2, long j) {
        p74 p74Var;
        List list = (List) t94.k(obj2, j);
        int size = list.size();
        List list2 = (List) t94.k(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof q74 ? new p74(size) : ((list2 instanceof w84) && (list2 instanceof k74)) ? ((k74) list2).l(size) : new ArrayList(size);
            t94.x(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                t94.x(obj, j, arrayList);
                p74Var = arrayList;
            } else if (list2 instanceof o94) {
                p74 p74Var2 = new p74(list2.size() + size);
                p74Var2.addAll(p74Var2.size(), (o94) list2);
                t94.x(obj, j, p74Var2);
                p74Var = p74Var2;
            } else if ((list2 instanceof w84) && (list2 instanceof k74)) {
                k74 k74Var = (k74) list2;
                if (!k74Var.c()) {
                    list2 = k74Var.l(list2.size() + size);
                    t94.x(obj, j, list2);
                }
            }
            list2 = p74Var;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        t94.x(obj, j, list);
    }
}
