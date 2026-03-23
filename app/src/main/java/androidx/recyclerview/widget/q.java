package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class q {
    static int a(RecyclerView.a0 a0Var, n nVar, View view, View view2, RecyclerView.p pVar, boolean z) {
        if (pVar.P() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(pVar.m0(view) - pVar.m0(view2)) + 1;
        }
        return Math.min(nVar.n(), nVar.d(view2) - nVar.g(view));
    }

    static int b(RecyclerView.a0 a0Var, n nVar, View view, View view2, RecyclerView.p pVar, boolean z, boolean z2) {
        if (pVar.P() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (a0Var.b() - Math.max(pVar.m0(view), pVar.m0(view2))) - 1) : Math.max(0, Math.min(pVar.m0(view), pVar.m0(view2)));
        if (z) {
            return Math.round((max * (Math.abs(nVar.d(view2) - nVar.g(view)) / (Math.abs(pVar.m0(view) - pVar.m0(view2)) + 1))) + (nVar.m() - nVar.g(view)));
        }
        return max;
    }

    static int c(RecyclerView.a0 a0Var, n nVar, View view, View view2, RecyclerView.p pVar, boolean z) {
        if (pVar.P() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return a0Var.b();
        }
        return (int) (((nVar.d(view2) - nVar.g(view)) / (Math.abs(pVar.m0(view) - pVar.m0(view2)) + 1)) * a0Var.b());
    }
}
