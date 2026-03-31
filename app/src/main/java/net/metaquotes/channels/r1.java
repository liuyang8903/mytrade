package net.metaquotes.channels;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.hu;
import defpackage.l83;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class r1 extends n {
    private ContextWrapper I0;
    private boolean J0;
    private boolean K0;

    r1(int i) {
        super(i);
        this.J0 = false;
        this.K0 = false;
    }

    private void m2() {
        if (this.I0 == null) {
            this.I0 = vt0.b(super.N(), this);
            this.J0 = xt0.a(super.N());
        }
    }

    @Override // net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.I0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.J0) {
            return null;
        }
        m2();
        return this.I0;
    }

    @Override // net.metaquotes.channels.i1, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // net.metaquotes.channels.i1
    protected void n2() {
        if (this.K0) {
            return;
        }
        this.K0 = true;
        ((hu) ((zw0) l83.a(this)).e()).t((ChatGroupConstructor) l83.a(this));
    }
}
