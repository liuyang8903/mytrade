package net.metaquotes.channels;

import defpackage.bb0;
import defpackage.cb0;
import defpackage.dz;
import defpackage.f52;
import defpackage.gi1;
import defpackage.p61;
import defpackage.qi0;
import defpackage.sx0;
import defpackage.tx2;
import defpackage.ty;
import defpackage.ty1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a1 extends tx2 implements cb0 {
    private d2 n;
    private dz o;
    private long s;
    private qi0.a t;
    private List p = new ArrayList();
    private List q = new ArrayList();
    private List r = new ArrayList();
    private gi1 u = new gi1();
    private final ty1 v = new ty1() { // from class: iz
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            a1.this.B(i, i2, obj);
        }
    };
    f52 w = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f52 {
        a() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            a1.this.G(new ArrayList());
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            a1.this.G(list);
        }
    }

    public a1(d2 d2Var, dz dzVar) {
        this.n = d2Var;
        this.o = dzVar;
    }

    private void A(List list) {
        if (this.n.J(this.s) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qi0 qi0Var = (qi0) it.next();
            this.n.r0(this.s, qi0Var, ty.c(qi0Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(int i, int i2, Object obj) {
        if (i == 16) {
            if (i2 < 0) {
                if (i2 != -9 || !(obj instanceof ChatUser)) {
                    this.u.q(v.a(v.a.INVITE_FAIL_BANNED));
                    return;
                }
                ChatUser chatUser = (ChatUser) obj;
                ChatDialog J = this.n.J(this.s);
                if (J == null) {
                    return;
                }
                if (J.isGroup()) {
                    this.u.q(v.b(v.a.INVITE_TO_GROUP_FAIL, chatUser.name));
                    return;
                } else {
                    this.u.q(v.b(v.a.INVITE_TO_CHANNEL_FAIL, chatUser.name));
                    return;
                }
            }
            return;
        }
        if (i == 13) {
            if (i2 == -14 || i2 == -9) {
                this.u.q(v.a(v.a.CREATE_CHAT_BANNED));
                return;
            }
            return;
        }
        if (i == 14) {
            D();
            return;
        }
        if (i == 38) {
            if (i2 < 0) {
                this.u.q(v.a(v.a.ACCESS_SET_BANNED));
                return;
            } else {
                D();
                return;
            }
        }
        if ((obj instanceof Long) && ((Long) obj).longValue() == this.s && i == 37) {
            F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(List list) {
        this.q = new ArrayList(list);
        this.p = new ArrayList(list);
        this.u.q(v.b(v.a.USERS_LOADED, this.q));
    }

    private void F() {
        this.o.e(this.s, new sx0() { // from class: jz
            @Override // defpackage.sx0
            public final void a(Object obj) {
                a1.this.C((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(List list) {
        this.u.q(v.b(v.a.SEARCH_USERS_LOADED, this.o.a(list, this.t)));
    }

    private void s(qi0 qi0Var) {
        if (this.r.contains(qi0Var)) {
            this.r.remove(qi0Var);
        } else {
            this.r.add(qi0Var);
        }
        this.u.q(v.b(v.a.USERS_TO_ADD_COUNT_CHANGED, Boolean.valueOf(this.r.size() - qi0.a.values().length > 5)));
    }

    private void v(List list) {
        ChatDialog J = this.n.J(this.s);
        if (J == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.n.G(J, (qi0) it.next());
        }
    }

    public void D() {
        ChatDialog J = this.n.J(this.s);
        if (J == null || J.isPreSubscribe() || J.isPrivate() || !J.hasPermissionAdmin()) {
            return;
        }
        this.u.q(v.a(v.a.LOADING));
        this.n.N(this.s);
    }

    public List E() {
        ArrayList arrayList = new ArrayList();
        for (qi0 qi0Var : this.q) {
            if (qi0Var.d() == 2) {
                Iterator it = this.p.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(qi0Var);
                        break;
                    }
                    if (qi0Var.id == ((qi0) it.next()).id) {
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (qi0 qi0Var2 : this.p) {
            if (qi0Var2.d() == 2) {
                Iterator it2 = this.q.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList2.add(qi0Var2);
                        break;
                    }
                    if (qi0Var2.id == ((qi0) it2.next()).id) {
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (qi0 qi0Var3 : this.p) {
            if (!arrayList2.contains(qi0Var3)) {
                arrayList3.add(qi0Var3);
            }
        }
        for (qi0 qi0Var4 : this.q) {
            if (!arrayList3.contains(qi0Var4)) {
                arrayList3.add(qi0Var4);
            }
        }
        return arrayList3;
    }

    public void H(qi0 qi0Var) {
        ListIterator listIterator = this.q.listIterator();
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            } else if (((qi0) listIterator.next()).id == qi0Var.id) {
                listIterator.remove();
                break;
            }
        }
        this.u.q(v.b(v.a.USERS_CHANGED, this.q));
        s(qi0Var);
    }

    public void I() {
        ArrayList arrayList = new ArrayList();
        for (qi0 qi0Var : this.q) {
            if (qi0Var.d() == 2) {
                Iterator it = this.p.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (qi0Var.id == ((qi0) it.next()).id) {
                            break;
                        }
                    } else {
                        arrayList.add(qi0Var);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (qi0 qi0Var2 : this.p) {
            if (qi0Var2.d() == 2) {
                Iterator it2 = this.q.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (qi0Var2.id == ((qi0) it2.next()).id) {
                            break;
                        }
                    } else {
                        arrayList2.add(qi0Var2);
                        break;
                    }
                }
            }
        }
        v(arrayList2);
        A(arrayList);
    }

    public void J(String str) {
        this.o.d(str, this.w);
    }

    public a1 K(long j) {
        this.s = j;
        return this;
    }

    public a1 L(qi0.a aVar) {
        this.t = aVar;
        return this;
    }

    public a1 M(List list) {
        this.p = new ArrayList(list);
        this.q = new ArrayList(list);
        this.r = new ArrayList(list);
        this.u.q(v.b(v.a.USERS_LOADED, this.q));
        return this;
    }

    @Override // defpackage.cb0
    public void c(p61 p61Var) {
        bb0.f(this, p61Var);
        Publisher.unsubscribe(1020, this.v);
    }

    @Override // defpackage.cb0
    public void d(p61 p61Var) {
        bb0.e(this, p61Var);
        Publisher.subscribe(1020, this.v);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void e(p61 p61Var) {
        bb0.c(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void g(p61 p61Var) {
        bb0.b(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void j(p61 p61Var) {
        bb0.d(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void n(p61 p61Var) {
        bb0.a(this, p61Var);
    }

    public void q(qi0 qi0Var) {
        this.q.add(qi0Var);
        this.u.q(v.b(v.a.USERS_CHANGED, this.q));
        s(qi0Var);
    }

    public boolean r(qi0 qi0Var) {
        ChatDialog J = this.n.J(this.s);
        if (J == null || !J.hasPermissionModerator() || qi0Var.id == this.n.D()) {
            return false;
        }
        if ((qi0Var.a()[0] & 4) == 0 || J.hasPermissionAdmin()) {
            return (qi0Var.a()[0] & 2) == 0 || J.hasPermissionAdmin();
        }
        return false;
    }

    public boolean t(qi0 qi0Var) {
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            if (qi0Var.id == ((qi0) it.next()).id) {
                return true;
            }
        }
        return false;
    }

    public void u(qi0 qi0Var) {
        this.n.R0(qi0Var);
    }

    public void w(List list, qi0.a aVar) {
        this.o.b(list, aVar);
        this.o.b(this.p, aVar);
    }

    public List x() {
        return this.q;
    }

    public String y(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            qi0 qi0Var = (qi0) list.get(i);
            sb.append(i != 0 ? ", " + qi0Var.name : qi0Var.name);
        }
        return sb.toString();
    }

    public androidx.lifecycle.q z() {
        return this.u;
    }
}
