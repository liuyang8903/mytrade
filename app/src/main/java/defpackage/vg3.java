package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vg3 extends tg3 {
    private static final String j = ge1.i("WorkContinuationImpl");
    private final hi3 a;
    private final String b;
    private final in0 c;
    private final List d;
    private final List e;
    private final List f;
    private final List g;
    private boolean h;
    private rz1 i;

    public vg3(hi3 hi3Var, List list) {
        this(hi3Var, null, in0.n, list, null);
    }

    public static /* synthetic */ b83 d(vg3 vg3Var) {
        vg3Var.getClass();
        yk0.b(vg3Var);
        return b83.a;
    }

    private static boolean l(vg3 vg3Var, Set set) {
        set.addAll(vg3Var.f());
        Set o = o(vg3Var);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (o.contains((String) it.next())) {
                return true;
            }
        }
        List h = vg3Var.h();
        if (h != null && !h.isEmpty()) {
            Iterator it2 = h.iterator();
            while (it2.hasNext()) {
                if (l((vg3) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(vg3Var.f());
        return false;
    }

    public static Set o(vg3 vg3Var) {
        HashSet hashSet = new HashSet();
        List h = vg3Var.h();
        if (h != null && !h.isEmpty()) {
            Iterator it = h.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((vg3) it.next()).f());
            }
        }
        return hashSet;
    }

    @Override // defpackage.tg3
    public rz1 a() {
        if (this.h) {
            ge1.e().k(j, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        } else {
            this.i = vz1.c(this.a.k().n(), "EnqueueRunnable_" + e().name(), this.a.s().c(), new lv0() { // from class: ug3
                @Override // defpackage.lv0
                public final Object invoke() {
                    return vg3.d(vg3.this);
                }
            });
        }
        return this.i;
    }

    @Override // defpackage.tg3
    public tg3 c(List list) {
        return list.isEmpty() ? this : new vg3(this.a, this.b, in0.n, list, Collections.singletonList(this));
    }

    public in0 e() {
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

    public hi3 j() {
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

    public vg3(hi3 hi3Var, String str, in0 in0Var, List list, List list2) {
        this.a = hi3Var;
        this.b = str;
        this.c = in0Var;
        this.d = list;
        this.g = list2;
        this.e = new ArrayList(list.size());
        this.f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f.addAll(((vg3) it.next()).f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            if (in0Var == in0.m && ((wi3) list.get(i)).d().h() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String b = ((wi3) list.get(i)).b();
            this.e.add(b);
            this.f.add(b);
        }
    }
}
