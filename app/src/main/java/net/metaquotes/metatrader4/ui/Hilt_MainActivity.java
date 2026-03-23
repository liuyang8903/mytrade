package net.metaquotes.metatrader4.ui;

import android.content.Context;
import defpackage.hb1;
import defpackage.mq1;
import defpackage.xs0;
import defpackage.xu2;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Hilt_MainActivity extends MetaTraderBaseActivity {
    private boolean m0 = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements mq1 {
        a() {
        }

        @Override // defpackage.mq1
        public void a(Context context) {
            Hilt_MainActivity.this.C0();
        }
    }

    Hilt_MainActivity() {
        y0();
    }

    private void y0() {
        M(new a());
    }

    @Override // net.metaquotes.metatrader4.ui.common.Hilt_MetaTraderBaseActivity
    protected void C0() {
        if (this.m0) {
            return;
        }
        this.m0 = true;
        ((hb1) ((xs0) xu2.a(this)).e()).d((MainActivity) xu2.a(this));
    }
}
