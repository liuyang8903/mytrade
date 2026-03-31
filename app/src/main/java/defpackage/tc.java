package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class tc {
    final Context m;
    private br2 n;
    private br2 o;

    tc(Context context) {
        this.m = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof aw2)) {
            return menuItem;
        }
        aw2 aw2Var = (aw2) menuItem;
        if (this.n == null) {
            this.n = new br2();
        }
        MenuItem menuItem2 = (MenuItem) this.n.get(aw2Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        qj1 qj1Var = new qj1(this.m, aw2Var);
        this.n.put(aw2Var, qj1Var);
        return qj1Var;
    }

    final void e() {
        br2 br2Var = this.n;
        if (br2Var != null) {
            br2Var.clear();
        }
        br2 br2Var2 = this.o;
        if (br2Var2 != null) {
            br2Var2.clear();
        }
    }

    final void f(int i) {
        if (this.n == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.n.size()) {
            if (((aw2) this.n.i(i2)).getGroupId() == i) {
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
            if (((aw2) this.n.i(i2)).getItemId() == i) {
                this.n.k(i2);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
