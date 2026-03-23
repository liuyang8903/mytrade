package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.b0;
import defpackage.ix2;
import defpackage.j1;
import defpackage.k1;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class p extends b0 {
    final RecyclerView d;
    private final a e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends b0 {
        final p d;
        private Map e = new WeakHashMap();

        public a(p pVar) {
            this.d = pVar;
        }

        @Override // defpackage.b0
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            b0 b0Var = (b0) this.e.get(view);
            return b0Var != null ? b0Var.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // defpackage.b0
        public k1 b(View view) {
            b0 b0Var = (b0) this.e.get(view);
            return b0Var != null ? b0Var.b(view) : super.b(view);
        }

        @Override // defpackage.b0
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                b0Var.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                super.g(view, j1Var);
                return;
            }
            this.d.d.getLayoutManager().U0(view, j1Var);
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                b0Var.g(view, j1Var);
            } else {
                super.g(view, j1Var);
            }
        }

        @Override // defpackage.b0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                b0Var.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // defpackage.b0
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            b0 b0Var = (b0) this.e.get(viewGroup);
            return b0Var != null ? b0Var.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.b0
        public boolean j(View view, int i, Bundle bundle) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                return super.j(view, i, bundle);
            }
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                if (b0Var.j(view, i, bundle)) {
                    return true;
                }
            } else if (super.j(view, i, bundle)) {
                return true;
            }
            return this.d.d.getLayoutManager().o1(view, i, bundle);
        }

        @Override // defpackage.b0
        public void l(View view, int i) {
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                b0Var.l(view, i);
            } else {
                super.l(view, i);
            }
        }

        @Override // defpackage.b0
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            b0 b0Var = (b0) this.e.get(view);
            if (b0Var != null) {
                b0Var.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        b0 n(View view) {
            return (b0) this.e.remove(view);
        }

        void o(View view) {
            b0 n = ix2.n(view);
            if (n == null || n == this) {
                return;
            }
            this.e.put(view, n);
        }
    }

    public p(RecyclerView recyclerView) {
        this.d = recyclerView;
        b0 n = n();
        if (n == null || !(n instanceof a)) {
            this.e = new a(this);
        } else {
            this.e = (a) n;
        }
    }

    @Override // defpackage.b0
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().Q0(accessibilityEvent);
        }
    }

    @Override // defpackage.b0
    public void g(View view, j1 j1Var) {
        super.g(view, j1Var);
        if (o() || this.d.getLayoutManager() == null) {
            return;
        }
        this.d.getLayoutManager().S0(j1Var);
    }

    @Override // defpackage.b0
    public boolean j(View view, int i, Bundle bundle) {
        if (super.j(view, i, bundle)) {
            return true;
        }
        if (o() || this.d.getLayoutManager() == null) {
            return false;
        }
        return this.d.getLayoutManager().m1(i, bundle);
    }

    public b0 n() {
        return this.e;
    }

    boolean o() {
        return this.d.p0();
    }
}
