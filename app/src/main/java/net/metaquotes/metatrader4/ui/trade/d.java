package net.metaquotes.metatrader4.ui.trade;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import defpackage.c02;
import defpackage.l83;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.z42;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class d extends a {
    private ContextWrapper O0;
    private boolean P0 = false;
    private boolean Q0 = false;

    d() {
    }

    private void m2() {
        if (this.O0 == null) {
            this.O0 = vt0.b(super.N(), this);
            this.P0 = xt0.a(super.N());
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.c, defpackage.i01, androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.O0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m2();
        n2();
    }

    @Override // net.metaquotes.metatrader4.ui.trade.c, defpackage.i01, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        m2();
        n2();
    }

    @Override // net.metaquotes.metatrader4.ui.trade.c, defpackage.i01, androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.P0) {
            return null;
        }
        m2();
        return this.O0;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.c, defpackage.i01, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // net.metaquotes.metatrader4.ui.trade.c, defpackage.i01
    protected void n2() {
        if (this.Q0) {
            return;
        }
        this.Q0 = true;
        ((c02) ((zw0) l83.a(this)).e()).T((OrderFragment) l83.a(this));
    }
}
