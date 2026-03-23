package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.mw1;
import defpackage.qz1;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class x1 extends l {
    private ContextWrapper g1;
    private boolean h1 = false;
    private boolean i1 = false;

    x1() {
    }

    private void m2() {
        if (this.g1 == null) {
            this.g1 = xp0.b(super.N(), this);
            this.h1 = zp0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.g1;
        mw1.d(contextWrapper == null || xp0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.h1) {
            return null;
        }
        m2();
        return this.g1;
    }

    @Override // net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // net.metaquotes.channels.g1, net.metaquotes.channels.h1
    protected void n2() {
        if (this.i1) {
            return;
        }
        this.i1 = true;
        ((qz1) ((xs0) xu2.a(this)).e()).q0((PushMessagesFragment) xu2.a(this));
    }
}
