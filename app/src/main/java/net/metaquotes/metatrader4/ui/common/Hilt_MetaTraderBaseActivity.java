package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.f0;
import defpackage.a3;
import defpackage.d82;
import defpackage.hf1;
import defpackage.mq1;
import defpackage.ub0;
import defpackage.xs0;
import defpackage.xu2;
import net.metaquotes.common.ui.BaseActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Hilt_MetaTraderBaseActivity extends BaseActivity implements xs0 {
    private d82 Q;
    private volatile a3 R;
    private final Object S = new Object();
    private boolean T = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements mq1 {
        a() {
        }

        @Override // defpackage.mq1
        public void a(Context context) {
            Hilt_MetaTraderBaseActivity.this.C0();
        }
    }

    Hilt_MetaTraderBaseActivity() {
        y0();
    }

    private void B0() {
        d82 b = z0().b();
        this.Q = b;
        if (b.b()) {
            this.Q.c(j());
        }
    }

    private void y0() {
        M(new a());
    }

    protected a3 A0() {
        return new a3(this);
    }

    protected void C0() {
        if (this.T) {
            return;
        }
        this.T = true;
        ((hf1) e()).c((MetaTraderBaseActivity) xu2.a(this));
    }

    @Override // defpackage.ws0
    public final Object e() {
        return z0().e();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.g
    public f0.c i() {
        return ub0.a(this, super.i());
    }

    @Override // net.metaquotes.common.ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        B0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        d82 d82Var = this.Q;
        if (d82Var != null) {
            d82Var.a();
        }
    }

    public final a3 z0() {
        if (this.R == null) {
            synchronized (this.S) {
                try {
                    if (this.R == null) {
                        this.R = A0();
                    }
                } finally {
                }
            }
        }
        return this.R;
    }
}
