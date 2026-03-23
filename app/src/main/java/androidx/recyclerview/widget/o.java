package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class o extends s {
    private n d;
    private n e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends l {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.RecyclerView.z
        protected void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            o oVar = o.this;
            int[] c = oVar.c(oVar.a.getLayoutManager(), view);
            int i = c[0];
            int i2 = c[1];
            int w = w(Math.max(Math.abs(i), Math.abs(i2)));
            if (w > 0) {
                aVar.d(i, i2, w, this.j);
            }
        }

        @Override // androidx.recyclerview.widget.l
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.l
        protected int x(int i) {
            return Math.min(100, super.x(i));
        }
    }

    private int k(View view, n nVar) {
        return (nVar.g(view) + (nVar.e(view) / 2)) - (nVar.m() + (nVar.n() / 2));
    }

    private View l(RecyclerView.p pVar, n nVar) {
        int P = pVar.P();
        View view = null;
        if (P == 0) {
            return null;
        }
        int m = nVar.m() + (nVar.n() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < P; i2++) {
            View O = pVar.O(i2);
            int abs = Math.abs((nVar.g(O) + (nVar.e(O) / 2)) - m);
            if (abs < i) {
                view = O;
                i = abs;
            }
        }
        return view;
    }

    private n m(RecyclerView.p pVar) {
        n nVar = this.e;
        if (nVar == null || nVar.a != pVar) {
            this.e = n.a(pVar);
        }
        return this.e;
    }

    private n n(RecyclerView.p pVar) {
        if (pVar.r()) {
            return o(pVar);
        }
        if (pVar.q()) {
            return m(pVar);
        }
        return null;
    }

    private n o(RecyclerView.p pVar) {
        n nVar = this.d;
        if (nVar == null || nVar.a != pVar) {
            this.d = n.c(pVar);
        }
        return this.d;
    }

    private boolean p(RecyclerView.p pVar, int i, int i2) {
        return pVar.q() ? i > 0 : i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean q(RecyclerView.p pVar) {
        PointF d;
        int a2 = pVar.a();
        if (!(pVar instanceof RecyclerView.z.b) || (d = ((RecyclerView.z.b) pVar).d(a2 - 1)) == null) {
            return false;
        }
        return d.x < 0.0f || d.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.s
    public int[] c(RecyclerView.p pVar, View view) {
        int[] iArr = new int[2];
        if (pVar.q()) {
            iArr[0] = k(view, m(pVar));
        } else {
            iArr[0] = 0;
        }
        if (pVar.r()) {
            iArr[1] = k(view, o(pVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.s
    protected RecyclerView.z d(RecyclerView.p pVar) {
        if (pVar instanceof RecyclerView.z.b) {
            return new a(this.a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.s
    public View f(RecyclerView.p pVar) {
        if (pVar.r()) {
            return l(pVar, o(pVar));
        }
        if (pVar.q()) {
            return l(pVar, m(pVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.s
    public int g(RecyclerView.p pVar, int i, int i2) {
        n n;
        int a2 = pVar.a();
        if (a2 == 0 || (n = n(pVar)) == null) {
            return -1;
        }
        int P = pVar.P();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < P; i5++) {
            View O = pVar.O(i5);
            if (O != null) {
                int k = k(O, n);
                if (k <= 0 && k > i3) {
                    view2 = O;
                    i3 = k;
                }
                if (k >= 0 && k < i4) {
                    view = O;
                    i4 = k;
                }
            }
        }
        boolean p = p(pVar, i, i2);
        if (p && view != null) {
            return pVar.m0(view);
        }
        if (!p && view2 != null) {
            return pVar.m0(view2);
        }
        if (p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int m0 = pVar.m0(view) + (q(pVar) == p ? -1 : 1);
        if (m0 < 0 || m0 >= a2) {
            return -1;
        }
        return m0;
    }
}
