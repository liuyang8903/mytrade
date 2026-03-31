package net.metaquotes.metatrader4.ui;

import android.content.Context;
import defpackage.jg1;
import defpackage.l83;
import defpackage.ny1;
import defpackage.zw0;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_MainActivity extends MetaTraderBaseActivity {
    private boolean k0 = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ny1 {
        a() {
        }

        @Override // defpackage.ny1
        public void a(Context context) {
            Hilt_MainActivity.this.D0();
        }
    }

    Hilt_MainActivity() {
        z0();
    }

    private void z0() {
        O(new a());
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity
    protected void D0() {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        ((jg1) ((zw0) l83.a(this)).e()).d((MainActivity) l83.a(this));
    }
}
