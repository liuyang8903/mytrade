package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wr implements mr {
    private final e2 a;
    private final NotificationsBase b;
    private final ir c;
    private final m13 d;
    private final Map e = new HashMap();
    private List f;
    private boolean g;

    public wr(e2 e2Var, NotificationsBase notificationsBase, ir irVar, m13 m13Var) {
        this.a = e2Var;
        this.b = notificationsBase;
        this.c = irVar;
        this.d = m13Var;
    }

    public static /* synthetic */ void d(e21 e21Var, List list) {
        if (e21Var != null) {
            if (list != null) {
                e21Var.a(le2.i(list));
            } else {
                e21Var.a(le2.a());
            }
        }
    }

    public static /* synthetic */ void i(e21 e21Var, List list) {
        if (e21Var != null) {
            if (list != null) {
                e21Var.a(le2.i(list));
            } else {
                e21Var.a(le2.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(int i, e21 e21Var, List list) {
        List list2 = (List) this.e.get(Integer.valueOf(i));
        if (list2 == null) {
            return;
        }
        this.f = list;
        if (list != null) {
            list2.addAll(list);
        }
        if (this.f == null || e21Var == null) {
            return;
        }
        e21Var.a(le2.i(list2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(final int i, boolean z, final e21 e21Var, boolean z2) {
        List r = r(i);
        this.e.put(Integer.valueOf(i), r);
        if ((!r.isEmpty() || !z) && e21Var != null) {
            e21Var.a(le2.i(r));
        }
        if (z2) {
            s(r, new e21() { // from class: vr
                @Override // defpackage.e21
                public final void a(Object obj) {
                    wr.this.m(i, e21Var, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(List list, e21 e21Var, ChatDialog[] chatDialogArr) {
        if (chatDialogArr != null && chatDialogArr.length > 0) {
            List c = this.c.c(chatDialogArr, list);
            if (e21Var != null) {
                e21Var.a(c);
            }
        } else if (e21Var != null) {
            e21Var.a(null);
        }
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i, String str, boolean z, final e21 e21Var) {
        if (i == 1) {
            u(str, i, z, new e21() { // from class: pr
                @Override // defpackage.e21
                public final void a(Object obj) {
                    qg1.a().c(new Runnable() { // from class: tr
                        @Override // java.lang.Runnable
                        public final void run() {
                            wr.i(e21.this, r2);
                        }
                    });
                }
            });
        } else {
            t(str, i, z, new e21() { // from class: qr
                @Override // defpackage.e21
                public final void a(Object obj) {
                    qg1.a().c(new Runnable() { // from class: rr
                        @Override // java.lang.Runnable
                        public final void run() {
                            wr.d(e21.this, r2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(List list, int i, List list2, e21 e21Var, List list3) {
        if (list3 != null) {
            list.addAll(this.c.e(list3, i));
        }
        this.c.f(list);
        list2.addAll(list);
        if (e21Var != null) {
            e21Var.a(list2);
        }
    }

    private List r(int i) {
        List f0 = this.a.f0(i == -1);
        return !f0.isEmpty() ? this.c.a(f0, i) : f0;
    }

    private void s(final List list, final e21 e21Var) {
        List list2 = this.f;
        if (list2 != null) {
            e21Var.a(list2);
        } else {
            if (this.g) {
                return;
            }
            this.g = true;
            this.a.m0(Locale.getDefault(), new af2() { // from class: nr
                @Override // defpackage.af2
                public final void a(Object obj) {
                    wr.this.o(list, e21Var, (ChatDialog[]) obj);
                }

                @Override // defpackage.af2
                public /* synthetic */ void b(Exception exc) {
                    ye2.a(this, exc);
                }
            });
        }
    }

    private void t(String str, final int i, boolean z, final e21 e21Var) {
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        if (this.a.R(str, arrayList2)) {
            arrayList.addAll(this.c.e(arrayList2, i));
            if (z) {
                ArrayList arrayList4 = new ArrayList();
                if (this.b.searchGroups(str, arrayList4)) {
                    arrayList.addAll(arrayList4);
                }
            }
            this.c.f(arrayList);
            if (!arrayList.isEmpty() && e21Var != null) {
                e21Var.a(arrayList);
            }
        }
        this.a.v(str, new af2() { // from class: sr
            @Override // defpackage.af2
            public final void a(Object obj) {
                wr.this.q(arrayList3, i, arrayList, e21Var, (List) obj);
            }

            @Override // defpackage.af2
            public /* synthetic */ void b(Exception exc) {
                ye2.a(this, exc);
            }
        });
    }

    private void u(String str, int i, boolean z, e21 e21Var) {
        ArrayList arrayList = new ArrayList();
        List O0 = this.a.O0(str, true);
        if (!O0.isEmpty()) {
            arrayList.addAll(this.c.b(O0, i));
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            if (this.b.searchMessages(str, arrayList2) && !arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
                this.c.d(arrayList);
            }
        }
        if (e21Var != null) {
            e21Var.a(arrayList);
        }
    }

    @Override // defpackage.mr
    public void a(final int i, final boolean z, final boolean z2, final e21 e21Var) {
        if (e21Var != null) {
            if (this.e.containsKey(Integer.valueOf(i))) {
                List list = (List) this.e.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    e21Var.a(le2.i(list));
                }
            } else {
                e21Var.a(le2.g());
            }
        }
        this.e.put(Integer.valueOf(i), new ArrayList());
        this.d.execute(new Runnable() { // from class: ur
            @Override // java.lang.Runnable
            public final void run() {
                wr.this.n(i, z, e21Var, z2);
            }
        });
    }

    @Override // defpackage.mr
    public void b() {
        this.e.clear();
        this.f = null;
    }

    @Override // defpackage.mr
    public void c(final String str, final int i, final boolean z, final e21 e21Var) {
        if (e21Var != null) {
            e21Var.a(le2.g());
        }
        this.d.execute(new Runnable() { // from class: or
            @Override // java.lang.Runnable
            public final void run() {
                wr.this.p(i, str, z, e21Var);
            }
        });
    }
}
