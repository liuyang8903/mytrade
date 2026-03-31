package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.a92;
import defpackage.l83;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class y1 extends l {
    private ContextWrapper g1;
    private boolean h1 = false;
    private boolean i1 = false;

    y1() {
    }

    private void m2() {
        if (this.g1 == null) {
            this.g1 = vt0.b(super.N(), this);
            this.h1 = xt0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.g1;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.h1) {
            return null;
        }
        m2();
        return this.g1;
    }

    @Override // net.metaquotes.channels.h1, net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // net.metaquotes.channels.h1, net.metaquotes.channels.i1
    protected void n2() {
        if (this.i1) {
            return;
        }
        this.i1 = true;
        ((a92) ((zw0) l83.a(this)).e()).q0((PushMessagesFragment) l83.a(this));
    }
}
