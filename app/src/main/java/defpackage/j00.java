package defpackage;

import android.view.View;
import android.view.ViewGroup;
import defpackage.ni1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class j00 {
    private final Map a = new HashMap();
    private final Set b = new HashSet();
    private b c;
    private boolean d;
    private boolean e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ni1.a {
        a() {
        }

        @Override // ni1.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ni1 ni1Var, boolean z) {
            if (!z) {
                j00 j00Var = j00.this;
                if (!j00Var.r(ni1Var, j00Var.e)) {
                    return;
                }
            } else if (!j00.this.g(ni1Var)) {
                return;
            }
            j00.this.m();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a(Set set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(ni1 ni1Var) {
        int id = ni1Var.getId();
        if (this.b.contains(Integer.valueOf(id))) {
            return false;
        }
        ni1 ni1Var2 = (ni1) this.a.get(Integer.valueOf(k()));
        if (ni1Var2 != null) {
            r(ni1Var2, false);
        }
        boolean add = this.b.add(Integer.valueOf(id));
        if (!ni1Var.isChecked()) {
            ni1Var.setChecked(true);
        }
        return add;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(ni1 ni1Var, boolean z) {
        int id = ni1Var.getId();
        if (!this.b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && this.b.size() == 1 && this.b.contains(Integer.valueOf(id))) {
            ni1Var.setChecked(true);
            return false;
        }
        boolean remove = this.b.remove(Integer.valueOf(id));
        if (ni1Var.isChecked()) {
            ni1Var.setChecked(false);
        }
        return remove;
    }

    public void e(ni1 ni1Var) {
        this.a.put(Integer.valueOf(ni1Var.getId()), ni1Var);
        if (ni1Var.isChecked()) {
            g(ni1Var);
        }
        ni1Var.setInternalOnCheckedChangeListener(new a());
    }

    public void f(int i) {
        ni1 ni1Var = (ni1) this.a.get(Integer.valueOf(i));
        if (ni1Var != null && g(ni1Var)) {
            m();
        }
    }

    public void h() {
        boolean isEmpty = this.b.isEmpty();
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            r((ni1) it.next(), false);
        }
        if (isEmpty) {
            return;
        }
        m();
    }

    public Set i() {
        return new HashSet(this.b);
    }

    public List j(ViewGroup viewGroup) {
        Set i = i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof ni1) && i.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int k() {
        if (!this.d || this.b.isEmpty()) {
            return -1;
        }
        return ((Integer) this.b.iterator().next()).intValue();
    }

    public boolean l() {
        return this.d;
    }

    public void n(ni1 ni1Var) {
        ni1Var.setInternalOnCheckedChangeListener(null);
        this.a.remove(Integer.valueOf(ni1Var.getId()));
        this.b.remove(Integer.valueOf(ni1Var.getId()));
    }

    public void o(b bVar) {
        this.c = bVar;
    }

    public void p(boolean z) {
        this.e = z;
    }

    public void q(boolean z) {
        if (this.d != z) {
            this.d = z;
            h();
        }
    }
}
