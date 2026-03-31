package net.metaquotes.channels;

import defpackage.af2;
import defpackage.dl0;
import defpackage.e21;
import defpackage.e82;
import defpackage.ho1;
import defpackage.lb3;
import defpackage.lz;
import defpackage.vz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a1 extends lb3 {
    private e2 b;
    private vz c;
    private long g;
    private dl0.a h;
    private List d = new ArrayList();
    private List e = new ArrayList();
    private List f = new ArrayList();
    private ho1 i = new ho1();
    private final e82 j = new e82() { // from class: a00
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            a1.this.u(i, i2, obj);
        }
    };
    af2 k = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements af2 {
        a() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            a1.this.z(new ArrayList());
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            a1.this.z(list);
        }
    }

    public a1(e2 e2Var, vz vzVar) {
        this.b = e2Var;
        this.c = vzVar;
    }

    private void l(dl0 dl0Var) {
        if (this.f.contains(dl0Var)) {
            this.f.remove(dl0Var);
        } else {
            this.f.add(dl0Var);
        }
        this.i.q(v.b(v.a.USERS_TO_ADD_COUNT_CHANGED, Boolean.valueOf(this.f.size() - dl0.a.values().length > 5)));
    }

    private void o(List list) {
        ChatDialog J = this.b.J(this.g);
        if (J == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.b.G(J, (dl0) it.next());
        }
    }

    private void t(List list) {
        if (this.b.J(this.g) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dl0 dl0Var = (dl0) it.next();
            this.b.r0(this.g, dl0Var, lz.c(dl0Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, int i2, Object obj) {
        if (i == 16) {
            if (i2 < 0) {
                if (i2 != -9 || !(obj instanceof ChatUser)) {
                    this.i.q(v.a(v.a.INVITE_FAIL_BANNED));
                    return;
                }
                ChatUser chatUser = (ChatUser) obj;
                ChatDialog J = this.b.J(this.g);
                if (J == null) {
                    return;
                }
                if (J.isGroup()) {
                    this.i.q(v.b(v.a.INVITE_TO_GROUP_FAIL, chatUser.name));
                    return;
                } else {
                    this.i.q(v.b(v.a.INVITE_TO_CHANNEL_FAIL, chatUser.name));
                    return;
                }
            }
            return;
        }
        if (i == 13) {
            if (i2 == -14 || i2 == -9) {
                this.i.q(v.a(v.a.CREATE_CHAT_BANNED));
                return;
            }
            return;
        }
        if (i == 14) {
            w();
            return;
        }
        if (i == 38) {
            if (i2 < 0) {
                this.i.q(v.a(v.a.ACCESS_SET_BANNED));
                return;
            } else {
                w();
                return;
            }
        }
        if ((obj instanceof Long) && ((Long) obj).longValue() == this.g && i == 37) {
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(List list) {
        this.e = new ArrayList(list);
        this.d = new ArrayList(list);
        this.i.q(v.b(v.a.USERS_LOADED, this.e));
    }

    private void y() {
        this.c.e(this.g, new e21() { // from class: b00
            @Override // defpackage.e21
            public final void a(Object obj) {
                a1.this.v((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(List list) {
        this.i.q(v.b(v.a.SEARCH_USERS_LOADED, this.c.a(list, this.h)));
    }

    public void A(dl0 dl0Var) {
        ListIterator listIterator = this.e.listIterator();
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            } else if (((dl0) listIterator.next()).id == dl0Var.id) {
                listIterator.remove();
                break;
            }
        }
        this.i.q(v.b(v.a.USERS_CHANGED, this.e));
        l(dl0Var);
    }

    public void B() {
        ArrayList arrayList = new ArrayList();
        for (dl0 dl0Var : this.e) {
            if (dl0Var.d() == 2) {
                Iterator it = this.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (dl0Var.id == ((dl0) it.next()).id) {
                            break;
                        }
                    } else {
                        arrayList.add(dl0Var);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (dl0 dl0Var2 : this.d) {
            if (dl0Var2.d() == 2) {
                Iterator it2 = this.e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (dl0Var2.id == ((dl0) it2.next()).id) {
                            break;
                        }
                    } else {
                        arrayList2.add(dl0Var2);
                        break;
                    }
                }
            }
        }
        o(arrayList2);
        t(arrayList);
    }

    public void C(String str) {
        this.c.d(str, this.k);
    }

    public a1 D(long j) {
        this.g = j;
        return this;
    }

    public a1 E(dl0.a aVar) {
        this.h = aVar;
        return this;
    }

    public a1 F(List list) {
        this.d = new ArrayList(list);
        this.e = new ArrayList(list);
        this.f = new ArrayList(list);
        this.i.q(v.b(v.a.USERS_LOADED, this.e));
        return this;
    }

    public void G() {
        Publisher.subscribe(1020, this.j);
    }

    public void H() {
        Publisher.unsubscribe(1020, this.j);
    }

    public void j(dl0 dl0Var) {
        this.e.add(dl0Var);
        this.i.q(v.b(v.a.USERS_CHANGED, this.e));
        l(dl0Var);
    }

    public boolean k(dl0 dl0Var) {
        ChatDialog J = this.b.J(this.g);
        if (J == null || !J.hasPermissionModerator() || dl0Var.id == this.b.D()) {
            return false;
        }
        if ((dl0Var.a()[0] & 4) == 0 || J.hasPermissionAdmin()) {
            return (dl0Var.a()[0] & 2) == 0 || J.hasPermissionAdmin();
        }
        return false;
    }

    public boolean m(dl0 dl0Var) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            if (dl0Var.id == ((dl0) it.next()).id) {
                return true;
            }
        }
        return false;
    }

    public void n(dl0 dl0Var) {
        this.b.R0(dl0Var);
    }

    public void p(List list, dl0.a aVar) {
        this.c.b(list, aVar);
        this.c.b(this.d, aVar);
    }

    public List q() {
        return this.e;
    }

    public String r(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            dl0 dl0Var = (dl0) list.get(i);
            sb.append(i != 0 ? ", " + dl0Var.name : dl0Var.name);
        }
        return sb.toString();
    }

    public androidx.lifecycle.q s() {
        return this.i;
    }

    public void w() {
        ChatDialog J = this.b.J(this.g);
        if (J == null || J.isPreSubscribe() || J.isPrivate() || !J.hasPermissionAdmin()) {
            return;
        }
        this.i.q(v.a(v.a.LOADING));
        this.b.N(this.g);
    }

    public List x() {
        ArrayList arrayList = new ArrayList();
        for (dl0 dl0Var : this.e) {
            if (dl0Var.d() == 2) {
                Iterator it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(dl0Var);
                        break;
                    }
                    if (dl0Var.id == ((dl0) it.next()).id) {
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (dl0 dl0Var2 : this.d) {
            if (dl0Var2.d() == 2) {
                Iterator it2 = this.e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList2.add(dl0Var2);
                        break;
                    }
                    if (dl0Var2.id == ((dl0) it2.next()).id) {
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (dl0 dl0Var3 : this.d) {
            if (!arrayList2.contains(dl0Var3)) {
                arrayList3.add(dl0Var3);
            }
        }
        for (dl0 dl0Var4 : this.e) {
            if (!arrayList3.contains(dl0Var4)) {
                arrayList3.add(dl0Var4);
            }
        }
        return arrayList3;
    }
}
