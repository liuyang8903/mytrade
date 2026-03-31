package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.f0;
import defpackage.fl1;
import defpackage.l83;
import defpackage.ny1;
import defpackage.sd0;
import defpackage.t2;
import defpackage.zw0;
import net.metaquotes.common.ui.BaseActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_MetaTraderBaseActivity extends BaseActivity implements zw0 {
    private volatile t2 Q;
    private final Object R = new Object();
    private boolean S = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ny1 {
        a() {
        }

        @Override // defpackage.ny1
        public void a(Context context) {
            Hilt_MetaTraderBaseActivity.this.D0();
        }
    }

    Hilt_MetaTraderBaseActivity() {
        z0();
    }

    private void C0() {
        A0().c();
    }

    private void z0() {
        O(new a());
    }

    public final t2 A0() {
        if (this.Q == null) {
            synchronized (this.R) {
                try {
                    if (this.Q == null) {
                        this.Q = B0();
                    }
                } finally {
                }
            }
        }
        return this.Q;
    }

    protected t2 B0() {
        return new t2(this);
    }

    protected void D0() {
        if (this.S) {
            return;
        }
        this.S = true;
        ((fl1) e()).c((MetaTraderBaseActivity) l83.a(this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return A0().e();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.g
    public f0.c i() {
        return sd0.a(this, super.i());
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        A0().a();
    }
}
