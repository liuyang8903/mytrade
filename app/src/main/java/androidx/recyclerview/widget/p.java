package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ab3;
import defpackage.c1;
import defpackage.d1;
import defpackage.e0;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p extends e0 {
    final RecyclerView d;
    private final a e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends e0 {
        final p d;
        private Map e = new WeakHashMap();

        public a(p pVar) {
            this.d = pVar;
        }

        @Override // defpackage.e0
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            e0 e0Var = (e0) this.e.get(view);
            return e0Var != null ? e0Var.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // defpackage.e0
        public d1 b(View view) {
            e0 e0Var = (e0) this.e.get(view);
            return e0Var != null ? e0Var.b(view) : super.b(view);
        }

        @Override // defpackage.e0
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                e0Var.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                super.g(view, c1Var);
                return;
            }
            this.d.d.getLayoutManager().U0(view, c1Var);
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                e0Var.g(view, c1Var);
            } else {
                super.g(view, c1Var);
            }
        }

        @Override // defpackage.e0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                e0Var.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // defpackage.e0
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            e0 e0Var = (e0) this.e.get(viewGroup);
            return e0Var != null ? e0Var.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.e0
        public boolean j(View view, int i, Bundle bundle) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                return super.j(view, i, bundle);
            }
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                if (e0Var.j(view, i, bundle)) {
                    return true;
                }
            } else if (super.j(view, i, bundle)) {
                return true;
            }
            return this.d.d.getLayoutManager().o1(view, i, bundle);
        }

        @Override // defpackage.e0
        public void l(View view, int i) {
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                e0Var.l(view, i);
            } else {
                super.l(view, i);
            }
        }

        @Override // defpackage.e0
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            e0 e0Var = (e0) this.e.get(view);
            if (e0Var != null) {
                e0Var.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        e0 n(View view) {
            return (e0) this.e.remove(view);
        }

        void o(View view) {
            e0 l = ab3.l(view);
            if (l == null || l == this) {
                return;
            }
            this.e.put(view, l);
        }
    }

    public p(RecyclerView recyclerView) {
        this.d = recyclerView;
        e0 n = n();
        if (n == null || !(n instanceof a)) {
            this.e = new a(this);
        } else {
            this.e = (a) n;
        }
    }

    @Override // defpackage.e0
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

    @Override // defpackage.e0
    public void g(View view, c1 c1Var) {
        super.g(view, c1Var);
        if (o() || this.d.getLayoutManager() == null) {
            return;
        }
        this.d.getLayoutManager().S0(c1Var);
    }

    @Override // defpackage.e0
    public boolean j(View view, int i, Bundle bundle) {
        if (super.j(view, i, bundle)) {
            return true;
        }
        if (o() || this.d.getLayoutManager() == null) {
            return false;
        }
        return this.d.getLayoutManager().m1(i, bundle);
    }

    public e0 n() {
        return this.e;
    }

    boolean o() {
        return this.d.p0();
    }
}
