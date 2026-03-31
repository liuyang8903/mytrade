package net.metaquotes.metatrader4.ui;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.f0;
import defpackage.l83;
import defpackage.ny1;
import defpackage.sd0;
import defpackage.t2;
import defpackage.ys2;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_StartupErrorActivity extends AppCompatActivity implements zw0 {
    private volatile t2 O;
    private final Object P = new Object();
    private boolean Q = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ny1 {
        a() {
        }

        @Override // defpackage.ny1
        public void a(Context context) {
            Hilt_StartupErrorActivity.this.y0();
        }
    }

    Hilt_StartupErrorActivity() {
        u0();
    }

    private void u0() {
        O(new a());
    }

    private void x0() {
        v0().c();
    }

    @Override // defpackage.yw0
    public final Object e() {
        return v0().e();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.g
    public f0.c i() {
        return sd0.a(this, super.i());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        v0().a();
    }

    public final t2 v0() {
        if (this.O == null) {
            synchronized (this.P) {
                try {
                    if (this.O == null) {
                        this.O = w0();
                    }
                } finally {
                }
            }
        }
        return this.O;
    }

    protected t2 w0() {
        return new t2(this);
    }

    protected void y0() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        ((ys2) e()).b((StartupErrorActivity) l83.a(this));
    }
}
