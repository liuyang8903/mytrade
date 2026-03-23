package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tb0 implements ch1 {
    private static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    @Override // defpackage.ch1
    public void a(bh1 bh1Var) {
        v11.e(bh1Var, "builder");
        if (TextUtils.isEmpty(bh1Var.d())) {
            bh1Var.b("utm_campaign", "mt4android");
        }
        if (TextUtils.isEmpty(bh1Var.i())) {
            bh1Var.b("utm_source", "metaquotes.mt4.android");
        }
    }
}
