package net.metaquotes.metatrader4.ui.charts;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import defpackage.mw1;
import defpackage.om2;
import defpackage.ub0;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class f extends Fragment implements xs0 {
    private ContextWrapper p0;
    private volatile xp0 r0;
    private boolean q0 = false;
    private final Object s0 = new Object();
    private boolean t0 = false;

    f() {
    }

    private void m2() {
        if (this.p0 == null) {
            this.p0 = xp0.b(super.N(), this);
            this.q0 = zp0.a(super.N());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.p0;
        mw1.d(contextWrapper == null || xp0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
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
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // defpackage.ws0
    public final Object e() {
        return k2().e();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.g
    public f0.c i() {
        return ub0.b(this, super.i());
    }

    public final xp0 k2() {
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

    protected xp0 l2() {
        return new xp0(this);
    }

    protected void n2() {
        if (this.t0) {
            return;
        }
        this.t0 = true;
        ((om2) e()).a0((TabletChartsFragment) xu2.a(this));
    }
}
