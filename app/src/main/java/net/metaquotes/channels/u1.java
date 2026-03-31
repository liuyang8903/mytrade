package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.l83;
import defpackage.vt0;
import defpackage.wy;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class u1 extends i {
    private ContextWrapper Q0;
    private boolean R0 = false;
    private boolean S0 = false;

    u1() {
    }

    private void D2() {
        if (this.Q0 == null) {
            this.Q0 = vt0.b(super.N(), this);
            this.R0 = xt0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.g1
    protected void E2() {
        if (this.S0) {
            return;
        }
        this.S0 = true;
        ((wy) ((zw0) l83.a(this)).e()).C((ChatPropertiesFragment) l83.a(this));
    }

    @Override // net.metaquotes.channels.g1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.Q0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        D2();
        E2();
    }

    @Override // net.metaquotes.channels.g1, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        D2();
        E2();
    }

    @Override // net.metaquotes.channels.g1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.R0) {
            return null;
        }
        D2();
        return this.Q0;
    }

    @Override // net.metaquotes.channels.g1, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }
}
