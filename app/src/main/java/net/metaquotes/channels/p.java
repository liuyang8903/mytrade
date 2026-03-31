package net.metaquotes.channels;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.ea2;
import defpackage.hb2;
import defpackage.ho1;
import defpackage.ma2;
import defpackage.s61;
import defpackage.v20;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p extends n {
    protected final ho1 I0;
    public volatile boolean J0;
    private ActionMode K0;
    private ActionMode.Callback L0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ActionMode.Callback {
        a() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            if (menuItem != null && actionMode != null) {
                int itemId = menuItem.getItemId();
                if (itemId == ma2.c) {
                    p.this.S2();
                    actionMode.finish();
                    return true;
                }
                if (itemId == ma2.e) {
                    p.this.W2();
                    p pVar = p.this;
                    pVar.Z2(pVar.T2());
                    actionMode.invalidate();
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            v20 v20Var = new v20(p.this.N());
            MenuItem add = menu.add(0, ma2.e, 0, hb2.O1);
            add.setShowAsAction(2);
            add.setIcon(v20Var.a(p.this.V2() ? ea2.M : ea2.N));
            MenuItem add2 = menu.add(0, ma2.c, 0, hb2.M0);
            add2.setShowAsAction(2);
            add2.setIcon(v20Var.a(ea2.p));
            p pVar = p.this;
            pVar.Z2(pVar.T2());
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            p.this.Y2(false);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            MenuItem findItem = menu.findItem(ma2.e);
            if (findItem == null) {
                return false;
            }
            findItem.setIcon(new v20(p.this.N()).a(p.this.V2() ? ea2.M : ea2.N));
            return false;
        }
    }

    public p() {
        this.I0 = new ho1();
        this.J0 = false;
        this.L0 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int T2() {
        HashSet hashSet = (HashSet) this.I0.f();
        if (hashSet == null) {
            return 0;
        }
        return hashSet.size();
    }

    private ActionMode X2(View view) {
        if (view != null) {
            return view.startActionMode(this.L0);
        }
        return null;
    }

    @Override // net.metaquotes.channels.n
    public void E2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, ma2.i2, 1, o0(hb2.M0));
        add.setIcon(new v20(N()).c(ea2.w));
        add.setShowAsAction(6);
        add.setEnabled(!U2());
        View actionView = add.getActionView();
        if (actionView != null) {
            actionView.setContentDescription(i0().getString(hb2.G0));
        }
    }

    protected abstract void S2();

    public boolean U2() {
        return this.J0;
    }

    protected abstract boolean V2();

    protected boolean Y2(boolean z) {
        if (s0() == null || this.J0 == z) {
            return false;
        }
        this.J0 = z;
        if (this.J0) {
            this.K0 = X2(u2());
        } else {
            ActionMode actionMode = this.K0;
            if (actionMode != null) {
                this.K0 = null;
                actionMode.finish();
            }
        }
        new s61().a(H(), this);
        return true;
    }

    protected void Z2(int i) {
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
        if (menuItem.getItemId() != ma2.i2) {
            return super.c1(menuItem);
        }
        Y2(true);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Y2(false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.I0.q(new HashSet());
        this.J0 = false;
    }

    public p(int i) {
        super(i);
        this.I0 = new ho1();
        this.J0 = false;
        this.L0 = new a();
    }

    protected void W2() {
    }
}
