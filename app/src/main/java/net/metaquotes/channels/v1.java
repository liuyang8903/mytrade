package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.iz;
import defpackage.l83;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class v1 extends ChatFragmentOld {
    private ContextWrapper Y1;
    private boolean Z1 = false;
    private boolean a2 = false;

    v1() {
    }

    private void m2() {
        if (this.Y1 == null) {
            this.Y1 = vt0.b(super.N(), this);
            this.Z1 = xt0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.q1, net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.Y1;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.q1, net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.q1, net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.Z1) {
            return null;
        }
        m2();
        return this.Y1;
    }

    @Override // net.metaquotes.channels.q1, net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // net.metaquotes.channels.q1, net.metaquotes.channels.h1, net.metaquotes.channels.i1
    protected void n2() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        ((iz) ((zw0) l83.a(this)).e()).E((ChatSearchFragment) l83.a(this));
    }
}
