package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class p23 extends n23 {
    private static final String j = e91.i("WorkContinuationImpl");
    private final l33 a;
    private final String b;
    private final uk0 c;
    private final List d;
    private final List e;
    private final List f;
    private final List g;
    private boolean h;
    private rr1 i;

    public p23(l33 l33Var, List list) {
        this(l33Var, null, uk0.KEEP, list, null);
    }

    public static /* synthetic */ qu2 d(p23 p23Var) {
        p23Var.getClass();
        li0.b(p23Var);
        return qu2.a;
    }

    private static boolean l(p23 p23Var, Set set) {
        set.addAll(p23Var.f());
        Set o = o(p23Var);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (o.contains((String) it.next())) {
                return true;
            }
        }
        List h = p23Var.h();
        if (h != null && !h.isEmpty()) {
            Iterator it2 = h.iterator();
            while (it2.hasNext()) {
                if (l((p23) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(p23Var.f());
        return false;
    }

    public static Set o(p23 p23Var) {
        HashSet hashSet = new HashSet();
        List h = p23Var.h();
        if (h != null && !h.isEmpty()) {
            Iterator it = h.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((p23) it.next()).f());
            }
        }
        return hashSet;
    }

    @Override // defpackage.n23
    public rr1 a() {
        if (this.h) {
            e91.e().k(j, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        } else {
            this.i = vr1.c(this.a.k().n(), "EnqueueRunnable_" + e().name(), this.a.s().c(), new jr0() { // from class: o23
                @Override // defpackage.jr0
                public final Object b() {
                    return p23.d(p23.this);
                }
            });
        }
        return this.i;
    }

    @Override // defpackage.n23
    public n23 c(List list) {
        return list.isEmpty() ? this : new p23(this.a, this.b, uk0.KEEP, list, Collections.singletonList(this));
    }

    public uk0 e() {
        return this.c;
    }

    public List f() {
        return this.e;
    }

    public String g() {
        return this.b;
    }

    public List h() {
        return this.g;
    }

    public List i() {
        return this.d;
    }

    public l33 j() {
        return this.a;
    }

    public boolean k() {
        return l(this, new HashSet());
    }

    public boolean m() {
        return this.h;
    }

    public void n() {
        this.h = true;
    }

    public p23(l33 l33Var, String str, uk0 uk0Var, List list, List list2) {
        this.a = l33Var;
        this.b = str;
        this.c = uk0Var;
        this.d = list;
        this.g = list2;
        this.e = new ArrayList(list.size());
        this.f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f.addAll(((p23) it.next()).f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            if (uk0Var == uk0.REPLACE && ((w33) list.get(i)).d().g() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String b = ((w33) list.get(i)).b();
            this.e.add(b);
            this.f.add(b);
        }
    }
}
