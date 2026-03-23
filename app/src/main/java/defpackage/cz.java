package defpackage;

import defpackage.qi0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class cz implements az {
    private qi0 f(qi0.a aVar, int i) {
        qi0 qi0Var = new qi0();
        qi0Var.h(1);
        qi0Var.f(aVar);
        qi0Var.g(i);
        return qi0Var;
    }

    private qi0.a g(qi0 qi0Var) {
        int i = qi0Var.a()[0];
        return i != 1 ? i != 3 ? i != 7 ? qi0.a.READER : qi0.a.ADMIN : qi0.a.MODERATOR : qi0.a.WRITER;
    }

    private void h(List list) {
        Collections.sort(list, new Comparator() { // from class: bz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = Integer.compare(((qi0) obj2).a()[0], ((qi0) obj).a()[0]);
                return compare;
            }
        });
    }

    @Override // defpackage.az
    public List a(List list, qi0.a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatUser chatUser = (ChatUser) it.next();
            if (chatUser != null) {
                qi0 qi0Var = new qi0(chatUser);
                qi0Var.f(aVar);
                arrayList.add(qi0Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.az
    public void b(List list, qi0.a aVar) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            qi0 qi0Var = (qi0) listIterator.next();
            if (qi0Var.d() != 2 || qi0Var.b() != aVar) {
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.az
    public List c(List list) {
        h(list);
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            qi0 qi0Var = (qi0) it.next();
            if (g(qi0Var) == qi0.a.ADMIN) {
                i++;
            } else if (g(qi0Var) == qi0.a.MODERATOR) {
                i2++;
            } else if (g(qi0Var) == qi0.a.WRITER) {
                i3++;
            } else {
                i4++;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(f(qi0.a.ADMIN, i));
        arrayList.add(f(qi0.a.MODERATOR, i2));
        arrayList.add(f(qi0.a.WRITER, i3));
        arrayList.add(f(qi0.a.READER, i4));
        for (int size = list.size() - 1; size >= 0; size--) {
            qi0 qi0Var2 = (qi0) list.get(size);
            qi0Var2.f(g(qi0Var2));
            if (i4 > 0) {
                arrayList.add(4, qi0Var2);
                i4--;
            } else if (i3 > 0) {
                arrayList.add(3, qi0Var2);
                i3--;
            } else if (i2 > 0) {
                arrayList.add(2, qi0Var2);
                i2--;
            } else if (i > 0) {
                arrayList.add(1, qi0Var2);
                i--;
            }
        }
        return arrayList;
    }

    @Override // defpackage.az
    public List d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f(qi0.a.ADMIN, 0));
        arrayList.add(f(qi0.a.MODERATOR, 0));
        arrayList.add(f(qi0.a.WRITER, 0));
        arrayList.add(f(qi0.a.READER, 0));
        return arrayList;
    }
}
