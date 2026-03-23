package net.metaquotes.metatrader4.ui.news.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.jc;
import defpackage.mw1;
import defpackage.tn1;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class a extends jc {
    private ContextWrapper G0;
    private boolean H0;
    private boolean I0;

    a(int i) {
        super(i);
        this.H0 = false;
        this.I0 = false;
    }

    private void m2() {
        if (this.G0 == null) {
            this.G0 = xp0.b(super.N(), this);
            this.H0 = zp0.a(super.N());
        }
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.G0;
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
        if (super.N() == null && !this.H0) {
            return null;
        }
        m2();
        return this.G0;
    }

    @Override // defpackage.vv0, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // defpackage.vv0
    protected void n2() {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        ((tn1) ((xs0) xu2.a(this)).e()).y((NewsCategoriesFragment) xu2.a(this));
    }
}
