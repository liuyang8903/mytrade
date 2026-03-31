package defpackage;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.HashSet;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sc extends oc {
    protected final HashSet G0;
    public volatile boolean H0;
    private ActionMode I0;
    private final ActionMode.Callback J0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ActionMode.Callback {
        a() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            if (menuItem == null || actionMode == null) {
                return false;
            }
            int itemId = menuItem.getItemId();
            if (itemId == R.id.action_mode_close) {
                sc.this.I2();
                actionMode.finish();
                return true;
            }
            if (itemId != R.id.action_mode_select_all) {
                return false;
            }
            sc.this.M2();
            sc.this.P2();
            actionMode.invalidate();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            u20 u20Var = new u20(sc.this.R1());
            MenuItem add = menu.add(0, R.id.action_mode_select_all, 0, R.string.select_all);
            add.setShowAsAction(2);
            add.setIcon(u20Var.a(sc.this.K2() ? R.drawable.ic_select_all : R.drawable.ic_select_none));
            MenuItem add2 = menu.add(0, R.id.action_mode_close, 0, R.string.delete);
            add2.setShowAsAction(2);
            add2.setIcon(u20Var.a(R.drawable.ic_delete));
            sc.this.P2();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            sc.this.O2(false);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            MenuItem findItem = menu.findItem(R.id.action_mode_select_all);
            if (findItem == null) {
                return false;
            }
            findItem.setIcon(new u20(sc.this.R1()).a(sc.this.K2() ? R.drawable.ic_select_all : R.drawable.ic_select_none));
            return false;
        }
    }

    public sc() {
        this.G0 = new HashSet();
        this.H0 = false;
        this.J0 = new a();
    }

    protected abstract void I2();

    public boolean J2() {
        return this.H0;
    }

    protected abstract boolean K2();

    protected void L2(long j) {
        if (this.G0.contains(Long.valueOf(j))) {
            this.G0.remove(Long.valueOf(j));
        } else {
            this.G0.add(Long.valueOf(j));
        }
        P2();
        ActionMode actionMode = this.I0;
        if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    protected ActionMode N2(View view) {
        if (view != null) {
            return view.startActionMode(this.J0);
        }
        return null;
    }

    protected boolean O2(boolean z) {
        if (this.H0 == z) {
            return false;
        }
        this.H0 = z;
        if (this.H0) {
            this.I0 = N2(t2());
        } else {
            ActionMode actionMode = this.I0;
            if (actionMode != null) {
                this.I0 = null;
                actionMode.finish();
            }
        }
        v2();
        return true;
    }

    protected void P2() {
        if (s0() == null || this.I0 == null) {
            return;
        }
        if (this.G0.size() > 0) {
            this.I0.setTitle(Integer.toString(this.G0.size()));
        } else {
            this.I0.setTitle((CharSequence) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null) {
            return false;
        }
        if (menuItem.getItemId() != R.id.menu_action_delete) {
            return super.c1(menuItem);
        }
        O2(true);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        O2(false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.G0.clear();
        this.H0 = false;
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_action_delete, 1, o0(R.string.delete));
        add.setIcon(new u20(N()).d(R.drawable.ic_menu_delete));
        add.setShowAsAction(2);
        add.setEnabled(!J2());
    }

    public sc(int i) {
        super(i);
        this.G0 = new HashSet();
        this.H0 = false;
        this.J0 = new a();
    }

    protected void M2() {
    }
}
