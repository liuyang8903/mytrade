package net.metaquotes.metatrader4.ui.eula;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.f;
import androidx.lifecycle.f0;
import defpackage.gz1;
import defpackage.l83;
import defpackage.sd0;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c extends f implements zw0 {
    private ContextWrapper F0;
    private volatile vt0 H0;
    private boolean G0 = false;
    private final Object I0 = new Object();
    private boolean J0 = false;

    c() {
    }

    private void D2() {
        if (this.F0 == null) {
            this.F0 = vt0.b(super.N(), this);
            this.G0 = xt0.a(super.N());
        }
    }

    public final vt0 B2() {
        if (this.H0 == null) {
            synchronized (this.I0) {
                try {
                    if (this.H0 == null) {
                        this.H0 = C2();
                    }
                } finally {
                }
            }
        }
        return this.H0;
    }

    protected vt0 C2() {
        return new vt0(this);
    }

    protected void E2() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        ((gz1) e()).l0((OpenAccountFragment) l83.a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.F0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        D2();
        E2();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        D2();
        E2();
    }

    @Override // androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.G0) {
            return null;
        }
        D2();
        return this.F0;
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return B2().e();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.g
    public f0.c i() {
        return sd0.b(this, super.i());
    }
}
