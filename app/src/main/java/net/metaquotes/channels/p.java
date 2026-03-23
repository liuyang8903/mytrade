package net.metaquotes.channels;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.c12;
import defpackage.c21;
import defpackage.gi1;
import defpackage.u02;
import defpackage.v10;
import defpackage.x12;
import java.util.HashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class p extends n {
    protected final gi1 I0;
    public volatile boolean J0;
    private ActionMode K0;
    private ActionMode.Callback L0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ActionMode.Callback {
        a() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            if (menuItem != null && actionMode != null) {
                int itemId = menuItem.getItemId();
                if (itemId == c12.c) {
                    p.this.Q2();
                    actionMode.finish();
                    return true;
                }
                if (itemId == c12.e) {
                    p.this.U2();
                    p pVar = p.this;
                    pVar.X2(pVar.R2());
                    actionMode.invalidate();
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            v10 v10Var = new v10(p.this.N());
            MenuItem add = menu.add(0, c12.e, 0, x12.O1);
            add.setShowAsAction(2);
            add.setIcon(v10Var.a(p.this.T2() ? u02.N : u02.O));
            MenuItem add2 = menu.add(0, c12.c, 0, x12.M0);
            add2.setShowAsAction(2);
            add2.setIcon(v10Var.a(u02.p));
            p pVar = p.this;
            pVar.X2(pVar.R2());
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            p.this.W2(false);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            MenuItem findItem = menu.findItem(c12.e);
            if (findItem == null) {
                return false;
            }
            findItem.setIcon(new v10(p.this.N()).a(p.this.T2() ? u02.N : u02.O));
            return false;
        }
    }

    public p() {
        this.I0 = new gi1();
        this.J0 = false;
        this.L0 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R2() {
        HashSet hashSet = (HashSet) this.I0.f();
        if (hashSet == null) {
            return 0;
        }
        return hashSet.size();
    }

    private ActionMode V2(View view) {
        if (view != null) {
            return view.startActionMode(this.L0);
        }
        return null;
    }

    @Override // net.metaquotes.channels.n
    public void D2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, c12.n2, 1, o0(x12.M0));
        add.setIcon(new v10(N()).c(u02.x));
        add.setShowAsAction(6);
        add.setEnabled(!S2());
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(x12.G0));
        }
    }

    protected abstract void Q2();

    public boolean S2() {
        return this.J0;
    }

    protected abstract boolean T2();

    protected boolean W2(boolean z) {
        if (s0() == null || this.J0 == z) {
            return false;
        }
        this.J0 = z;
        if (this.J0) {
            this.K0 = V2(t2());
        } else {
            ActionMode actionMode = this.K0;
            if (actionMode != null) {
                this.K0 = null;
                actionMode.finish();
            }
        }
        new c21().a(H(), this);
        return true;
    }

    protected void X2(int i) {
        ActionMode actionMode;
        if (s0() == null || (actionMode = this.K0) == null) {
            return;
        }
        if (i > 0) {
            actionMode.setTitle(Integer.toString(i));
        } else {
            actionMode.setTitle((CharSequence) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null) {
            return false;
        }
        if (menuItem.getItemId() != c12.n2) {
            return super.c1(menuItem);
        }
        W2(true);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        W2(false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.I0.q(new HashSet());
        this.J0 = false;
    }

    public p(int i) {
        super(i);
        this.I0 = new gi1();
        this.J0 = false;
        this.L0 = new a();
    }

    protected void U2() {
    }
}
