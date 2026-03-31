package net.metaquotes.metatrader4.ui.trade;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.l83;
import defpackage.oc;
import defpackage.uc;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class c extends oc {
    private ContextWrapper G0;
    private boolean H0;
    private boolean I0;

    c(int i) {
        super(i);
        this.H0 = false;
        this.I0 = false;
    }

    private void m2() {
        if (this.G0 == null) {
            this.G0 = vt0.b(super.N(), this);
            this.H0 = xt0.a(super.N());
        }
    }

    @Override // defpackage.i01, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.G0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // defpackage.i01, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // defpackage.i01, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.H0) {
            return null;
        }
        m2();
        return this.G0;
    }

    @Override // defpackage.i01, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // defpackage.i01
    protected void n2() {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        ((uc) ((zw0) l83.a(this)).e()).B((a) l83.a(this));
    }

    c(int i, boolean z) {
        super(i, z);
        this.H0 = false;
        this.I0 = false;
    }
}
