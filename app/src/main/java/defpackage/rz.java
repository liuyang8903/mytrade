package defpackage;

import android.view.View;
import android.view.ViewGroup;
import defpackage.ed1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class rz {
    private final Map a = new HashMap();
    private final Set b = new HashSet();
    private b c;
    private boolean d;
    private boolean e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ed1.a {
        a() {
        }

        @Override // ed1.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ed1 ed1Var, boolean z) {
            if (!z) {
                rz rzVar = rz.this;
                if (!rzVar.r(ed1Var, rzVar.e)) {
                    return;
                }
            } else if (!rz.this.g(ed1Var)) {
                return;
            }
            rz.this.m();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void a(Set set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(ed1 ed1Var) {
        int id = ed1Var.getId();
        if (this.b.contains(Integer.valueOf(id))) {
            return false;
        }
        ed1 ed1Var2 = (ed1) this.a.get(Integer.valueOf(k()));
        if (ed1Var2 != null) {
            r(ed1Var2, false);
        }
        boolean add = this.b.add(Integer.valueOf(id));
        if (!ed1Var.isChecked()) {
            ed1Var.setChecked(true);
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
    public boolean r(ed1 ed1Var, boolean z) {
        int id = ed1Var.getId();
        if (!this.b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && this.b.size() == 1 && this.b.contains(Integer.valueOf(id))) {
            ed1Var.setChecked(true);
            return false;
        }
        boolean remove = this.b.remove(Integer.valueOf(id));
        if (ed1Var.isChecked()) {
            ed1Var.setChecked(false);
        }
        return remove;
    }

    public void e(ed1 ed1Var) {
        this.a.put(Integer.valueOf(ed1Var.getId()), ed1Var);
        if (ed1Var.isChecked()) {
            g(ed1Var);
        }
        ed1Var.setInternalOnCheckedChangeListener(new a());
    }

    public void f(int i) {
        ed1 ed1Var = (ed1) this.a.get(Integer.valueOf(i));
        if (ed1Var != null && g(ed1Var)) {
            m();
        }
    }

    public void h() {
        boolean isEmpty = this.b.isEmpty();
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            r((ed1) it.next(), false);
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
            if ((childAt instanceof ed1) && i.contains(Integer.valueOf(childAt.getId()))) {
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

    public void n(ed1 ed1Var) {
        ed1Var.setInternalOnCheckedChangeListener(null);
        this.a.remove(Integer.valueOf(ed1Var.getId()));
        this.b.remove(Integer.valueOf(ed1Var.getId()));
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
