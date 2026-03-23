package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class oc {
    final Context m;
    private uf2 n;
    private uf2 o;

    oc(Context context) {
        this.m = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof bk2)) {
            return menuItem;
        }
        bk2 bk2Var = (bk2) menuItem;
        if (this.n == null) {
            this.n = new uf2();
        }
        MenuItem menuItem2 = (MenuItem) this.n.get(bk2Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ae1 ae1Var = new ae1(this.m, bk2Var);
        this.n.put(bk2Var, ae1Var);
        return ae1Var;
    }

    final void e() {
        uf2 uf2Var = this.n;
        if (uf2Var != null) {
            uf2Var.clear();
        }
        uf2 uf2Var2 = this.o;
        if (uf2Var2 != null) {
            uf2Var2.clear();
        }
    }

    final void f(int i) {
        if (this.n == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.n.size()) {
            if (((bk2) this.n.i(i2)).getGroupId() == i) {
                this.n.k(i2);
                i2--;
            }
            i2++;
        }
    }

    final void g(int i) {
        if (this.n == null) {
            return;
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            if (((bk2) this.n.i(i2)).getItemId() == i) {
                this.n.k(i2);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
