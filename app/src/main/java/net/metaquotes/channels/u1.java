package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.mw1;
import defpackage.qy;
import defpackage.xp0;
import defpackage.xs0;
import defpackage.xu2;
import defpackage.zp0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class u1 extends ChatFragmentOld {
    private ContextWrapper Y1;
    private boolean Z1 = false;
    private boolean a2 = false;

    u1() {
    }

    private void m2() {
        if (this.Y1 == null) {
            this.Y1 = xp0.b(super.N(), this);
            this.Z1 = zp0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.p1, net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.Y1;
        mw1.d(contextWrapper == null || xp0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.p1, net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.p1, net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.Z1) {
            return null;
        }
        m2();
        return this.Y1;
    }

    @Override // net.metaquotes.channels.p1, net.metaquotes.channels.g1, net.metaquotes.channels.h1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(xp0.c(X0, this));
    }

    @Override // net.metaquotes.channels.p1, net.metaquotes.channels.g1, net.metaquotes.channels.h1
    protected void n2() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        ((qy) ((xs0) xu2.a(this)).e()).E((ChatSearchFragment) xu2.a(this));
    }
}
