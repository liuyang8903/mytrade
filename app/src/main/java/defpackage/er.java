package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class er implements uq {
    private final d2 a;
    private final NotificationsBase b;
    private final qq c;
    private final dp2 d;
    private final Map e = new HashMap();
    private List f;
    private boolean g;

    public er(d2 d2Var, NotificationsBase notificationsBase, qq qqVar, dp2 dp2Var) {
        this.a = d2Var;
        this.b = notificationsBase;
        this.c = qqVar;
        this.d = dp2Var;
    }

    public static /* synthetic */ void d(sx0 sx0Var, List list) {
        if (sx0Var != null) {
            if (list != null) {
                sx0Var.a(r42.i(list));
            } else {
                sx0Var.a(r42.a());
            }
        }
    }

    public static /* synthetic */ void i(sx0 sx0Var, List list) {
        if (sx0Var != null) {
            if (list != null) {
                sx0Var.a(r42.i(list));
            } else {
                sx0Var.a(r42.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(int i, sx0 sx0Var, List list) {
        List list2 = (List) this.e.get(Integer.valueOf(i));
        if (list2 == null) {
            return;
        }
        this.f = list;
        if (list != null) {
            list2.addAll(list);
        }
        if (this.f == null || sx0Var == null) {
            return;
        }
        sx0Var.a(r42.i(list2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(final int i, boolean z, final sx0 sx0Var, boolean z2) {
        List r = r(i);
        this.e.put(Integer.valueOf(i), r);
        if ((!r.isEmpty() || !z) && sx0Var != null) {
            sx0Var.a(r42.i(r));
        }
        if (z2) {
            s(r, new sx0() { // from class: cr
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    er.this.m(i, sx0Var, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(List list, sx0 sx0Var, ChatDialog[] chatDialogArr) {
        if (chatDialogArr != null && chatDialogArr.length > 0) {
            List c = this.c.c(chatDialogArr, list);
            if (sx0Var != null) {
                sx0Var.a(c);
            }
        } else if (sx0Var != null) {
            sx0Var.a(null);
        }
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i, String str, boolean z, final sx0 sx0Var) {
        if (i == 1) {
            u(str, i, z, new sx0() { // from class: wq
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    ob1.a().c(new Runnable() { // from class: ar
                        @Override // java.lang.Runnable
                        public final void run() {
                            er.i(sx0.this, r2);
                        }
                    });
                }
            });
        } else {
            t(str, i, z, new sx0() { // from class: xq
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    ob1.a().c(new Runnable() { // from class: yq
                        @Override // java.lang.Runnable
                        public final void run() {
                            er.d(sx0.this, r2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(List list, int i, List list2, sx0 sx0Var, List list3) {
        if (list3 != null) {
            list.addAll(this.c.e(list3, i));
        }
        this.c.f(list);
        list2.addAll(list);
        if (sx0Var != null) {
            sx0Var.a(list2);
        }
    }

    private List r(int i) {
        List f0 = this.a.f0(i == -1);
        return !f0.isEmpty() ? this.c.a(f0, i) : f0;
    }

    private void s(final List list, final sx0 sx0Var) {
        List list2 = this.f;
        if (list2 != null) {
            sx0Var.a(list2);
        } else {
            if (this.g) {
                return;
            }
            this.g = true;
            this.a.m0(Locale.getDefault(), new f52() { // from class: dr
                @Override // defpackage.f52
                public final void a(Object obj) {
                    er.this.o(list, sx0Var, (ChatDialog[]) obj);
                }

                @Override // defpackage.f52
                public /* synthetic */ void b(Exception exc) {
                    d52.a(this, exc);
                }
            });
        }
    }

    private void t(String str, final int i, boolean z, final sx0 sx0Var) {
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
            if (!arrayList.isEmpty() && sx0Var != null) {
                sx0Var.a(arrayList);
            }
        }
        this.a.v(str, new f52() { // from class: zq
            @Override // defpackage.f52
            public final void a(Object obj) {
                er.this.q(arrayList3, i, arrayList, sx0Var, (List) obj);
            }

            @Override // defpackage.f52
            public /* synthetic */ void b(Exception exc) {
                d52.a(this, exc);
            }
        });
    }

    private void u(String str, int i, boolean z, sx0 sx0Var) {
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
        if (sx0Var != null) {
            sx0Var.a(arrayList);
        }
    }

    @Override // defpackage.uq
    public void a(final int i, final boolean z, final boolean z2, final sx0 sx0Var) {
        if (sx0Var != null) {
            if (this.e.containsKey(Integer.valueOf(i))) {
                List list = (List) this.e.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    sx0Var.a(r42.i(list));
                }
            } else {
                sx0Var.a(r42.g());
            }
        }
        this.e.put(Integer.valueOf(i), new ArrayList());
        this.d.execute(new Runnable() { // from class: br
            @Override // java.lang.Runnable
            public final void run() {
                er.this.n(i, z, sx0Var, z2);
            }
        });
    }

    @Override // defpackage.uq
    public void b() {
        this.e.clear();
        this.f = null;
    }

    @Override // defpackage.uq
    public void c(final String str, final int i, final boolean z, final sx0 sx0Var) {
        if (sx0Var != null) {
            sx0Var.a(r42.g());
        }
        this.d.execute(new Runnable() { // from class: vq
            @Override // java.lang.Runnable
            public final void run() {
                er.this.p(i, str, z, sx0Var);
            }
        });
    }
}
