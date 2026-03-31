package net.metaquotes.metatrader4.ui.charts;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import defpackage.l83;
import defpackage.sd0;
import defpackage.ty2;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class f extends Fragment implements zw0 {
    private ContextWrapper p0;
    private volatile vt0 r0;
    private boolean q0 = false;
    private final Object s0 = new Object();
    private boolean t0 = false;

    f() {
    }

    private void m2() {
        if (this.p0 == null) {
            this.p0 = vt0.b(super.N(), this);
            this.q0 = xt0.a(super.N());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.p0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.q0) {
            return null;
        }
        m2();
        return this.p0;
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return k2().e();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.g
    public f0.c i() {
        return sd0.b(this, super.i());
    }

    public final vt0 k2() {
        if (this.r0 == null) {
            synchronized (this.s0) {
                try {
                    if (this.r0 == null) {
                        this.r0 = l2();
                    }
                } finally {
                }
            }
        }
        return this.r0;
    }

    protected vt0 l2() {
        return new vt0(this);
    }

    protected void n2() {
        if (this.t0) {
            return;
        }
        this.t0 = true;
        ((ty2) e()).a0((TabletChartsFragment) l83.a(this));
    }
}
