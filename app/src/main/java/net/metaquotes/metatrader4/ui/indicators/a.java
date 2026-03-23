package net.metaquotes.metatrader4.ui.indicators;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.lz0;
import defpackage.mw1;
import defpackage.nc;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class a extends nc {
    private ContextWrapper K0;
    private boolean L0;
    private boolean M0;

    a(int i) {
        super(i);
        this.L0 = false;
        this.M0 = false;
    }

    private void m2() {
        if (this.K0 == null) {
            this.K0 = xp0.b(super.N(), this);
            this.L0 = zp0.a(super.N());
        }
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.K0;
        mw1.d(contextWrapper == null || xp0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.L0) {
            return null;
        }
        m2();
        return this.K0;
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // defpackage.vv0
    protected void n2() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        ((lz0) ((xs0) xu2.a(this)).e()).h((IndicatorLevelsFragment) xu2.a(this));
    }
}
