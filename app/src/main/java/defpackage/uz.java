package defpackage;

import defpackage.dl0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class uz implements sz {
    private dl0 f(dl0.a aVar, int i) {
        dl0 dl0Var = new dl0();
        dl0Var.h(1);
        dl0Var.f(aVar);
        dl0Var.g(i);
        return dl0Var;
    }

    private dl0.a g(dl0 dl0Var) {
        int i = dl0Var.a()[0];
        return i != 1 ? i != 3 ? i != 7 ? dl0.a.READER : dl0.a.ADMIN : dl0.a.MODERATOR : dl0.a.WRITER;
    }

    private void h(List list) {
        Collections.sort(list, new Comparator() { // from class: tz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = Integer.compare(((dl0) obj2).a()[0], ((dl0) obj).a()[0]);
                return compare;
            }
        });
    }

    @Override // defpackage.sz
    public List a(List list, dl0.a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatUser chatUser = (ChatUser) it.next();
            if (chatUser != null) {
                dl0 dl0Var = new dl0(chatUser);
                dl0Var.f(aVar);
                arrayList.add(dl0Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.sz
    public void b(List list, dl0.a aVar) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            dl0 dl0Var = (dl0) listIterator.next();
            if (dl0Var.d() != 2 || dl0Var.b() != aVar) {
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.sz
    public List c(List list) {
        h(list);
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            dl0 dl0Var = (dl0) it.next();
            if (g(dl0Var) == dl0.a.ADMIN) {
                i++;
            } else if (g(dl0Var) == dl0.a.MODERATOR) {
                i2++;
            } else if (g(dl0Var) == dl0.a.WRITER) {
                i3++;
            } else {
                i4++;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(f(dl0.a.ADMIN, i));
        arrayList.add(f(dl0.a.MODERATOR, i2));
        arrayList.add(f(dl0.a.WRITER, i3));
        arrayList.add(f(dl0.a.READER, i4));
        for (int size = list.size() - 1; size >= 0; size--) {
            dl0 dl0Var2 = (dl0) list.get(size);
            dl0Var2.f(g(dl0Var2));
            if (i4 > 0) {
                arrayList.add(4, dl0Var2);
                i4--;
            } else if (i3 > 0) {
                arrayList.add(3, dl0Var2);
                i3--;
            } else if (i2 > 0) {
                arrayList.add(2, dl0Var2);
                i2--;
            } else if (i > 0) {
                arrayList.add(1, dl0Var2);
                i--;
            }
        }
        return arrayList;
    }

    @Override // defpackage.sz
    public List d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f(dl0.a.ADMIN, 0));
        arrayList.add(f(dl0.a.MODERATOR, 0));
        arrayList.add(f(dl0.a.WRITER, 0));
        arrayList.add(f(dl0.a.READER, 0));
        return arrayList;
    }
}
