package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a implements j {
    protected Context m;
    protected Context n;
    protected e o;
    protected LayoutInflater p;
    protected LayoutInflater q;
    private j.a r;
    private int s;
    private int t;
    protected k u;
    private int v;

    public a(Context context, int i, int i2) {
        this.m = context;
        this.p = LayoutInflater.from(context);
        this.s = i;
        this.t = i2;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z) {
        j.a aVar = this.r;
        if (aVar != null) {
            aVar.b(eVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.u;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.o;
        int i = 0;
        if (eVar != null) {
            eVar.t();
            ArrayList G = this.o.G();
            int size = G.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                g gVar = (g) G.get(i3);
                if (t(i2, gVar)) {
                    View childAt = viewGroup.getChildAt(i2);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View q = q(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        q.setPressed(false);
                        q.jumpDrawablesToCurrentState();
                    }
                    if (q != childAt) {
                        h(q, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!o(viewGroup, i)) {
                i++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.r = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.v;
    }

    protected void h(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.u).addView(view, i);
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        this.n = context;
        this.q = LayoutInflater.from(context);
        this.o = eVar;
    }

    public abstract void k(g gVar, k.a aVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        j.a aVar = this.r;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.o;
        }
        return aVar.c(mVar2);
    }

    public k.a n(ViewGroup viewGroup) {
        return (k.a) this.p.inflate(this.t, viewGroup, false);
    }

    protected boolean o(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    public j.a p() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View q(g gVar, View view, ViewGroup viewGroup) {
        k.a n = view instanceof k.a ? (k.a) view : n(viewGroup);
        k(gVar, n);
        return (View) n;
    }

    public k r(ViewGroup viewGroup) {
        if (this.u == null) {
            k kVar = (k) this.p.inflate(this.s, viewGroup, false);
            this.u = kVar;
            kVar.b(this.o);
            c(true);
        }
        return this.u;
    }

    public void s(int i) {
        this.v = i;
    }

    public abstract boolean t(int i, g gVar);
}
