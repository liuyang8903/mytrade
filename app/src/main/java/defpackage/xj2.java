package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.m2;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xj2 extends ActionMode {
    final Context a;
    final m2 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a implements m2.a {
        final ActionMode.Callback a;
        final Context b;
        final ArrayList c = new ArrayList();
        final uf2 d = new uf2();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            de1 de1Var = new de1(this.b, (zj2) menu);
            this.d.put(menu, de1Var);
            return de1Var;
        }

        @Override // m2.a
        public boolean a(m2 m2Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(m2Var), new ae1(this.b, (bk2) menuItem));
        }

        @Override // m2.a
        public void b(m2 m2Var) {
            this.a.onDestroyActionMode(e(m2Var));
        }

        @Override // m2.a
        public boolean c(m2 m2Var, Menu menu) {
            return this.a.onCreateActionMode(e(m2Var), f(menu));
        }

        @Override // m2.a
        public boolean d(m2 m2Var, Menu menu) {
            return this.a.onPrepareActionMode(e(m2Var), f(menu));
        }

        public ActionMode e(m2 m2Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                xj2 xj2Var = (xj2) this.c.get(i);
                if (xj2Var != null && xj2Var.b == m2Var) {
                    return xj2Var;
                }
            }
            xj2 xj2Var2 = new xj2(this.b, m2Var);
            this.c.add(xj2Var2);
            return xj2Var2;
        }
    }

    public xj2(Context context, m2 m2Var) {
        this.a = context;
        this.b = m2Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new de1(this.a, (zj2) this.b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.s(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.q(i);
    }
}
