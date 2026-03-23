package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.mw1;
import defpackage.ps;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class n1 extends c0 {
    private ContextWrapper h1;
    private boolean i1;
    private boolean j1;

    n1(int i) {
        super(i);
        this.i1 = false;
        this.j1 = false;
    }

    private void m2() {
        if (this.h1 == null) {
            this.h1 = xp0.b(super.N(), this);
            this.i1 = zp0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.m1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.h1;
        mw1.d(contextWrapper == null || xp0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.m1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.m1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.i1) {
            return null;
        }
        m2();
        return this.h1;
    }

    @Override // net.metaquotes.channels.m1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // net.metaquotes.channels.m1, net.metaquotes.channels.h1
    protected void n2() {
        if (this.j1) {
            return;
        }
        this.j1 = true;
        ((ps) ((xs0) xu2.a(this)).e()).A((ChatDialogsFragmentChannels) xu2.a(this));
    }
}
